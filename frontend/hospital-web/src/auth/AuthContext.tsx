import {
  createContext,
  useContext,
  useEffect,
  useState,
  type ReactNode,
} from "react";
import { authApi } from "./authApi";
import { tokenStorage } from "./tokenStorage";
import type { CurrentUser } from "../shared/types/api";
type State = {
  user: CurrentUser | null;
  loading: boolean;
  login: (u: string, p: string) => Promise<void>;
  logout: () => Promise<void>;
  can: (permission: string) => boolean;
};
const C = createContext<State | null>(null);
export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<CurrentUser | null>(null),
    [loading, setLoading] = useState(true);
  useEffect(() => {
    const tokens = tokenStorage.get();
    if (!tokens) {
      setLoading(false);
      return;
    }
    authApi
      .me()
      .then(setUser)
      .catch(tokenStorage.clear)
      .finally(() => setLoading(false));
  }, []);
  const login = async (u: string, p: string) => {
    tokenStorage.set(await authApi.login(u, p));
    setUser(await authApi.me());
  };
  const logout = async () => {
    try {
      await authApi.logout(tokenStorage.get()?.refreshToken);
    } finally {
      tokenStorage.clear();
      setUser(null);
    }
  };
  return (
    <C.Provider
      value={{
        user,
        loading,
        login,
        logout,
        can: (p) => !!user?.permissions.includes(p),
      }}
    >
      {children}
    </C.Provider>
  );
}
export const useAuth = () => {
  const x = useContext(C);
  if (!x) throw new Error("useAuth must be used inside AuthProvider");
  return x;
};
