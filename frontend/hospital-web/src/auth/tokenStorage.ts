import type { TokenPair } from "../shared/types/api";
const key = "hospital.auth";
export const tokenStorage = {
  get: (): TokenPair | null => {
    const raw = sessionStorage.getItem(key);
    return raw ? (JSON.parse(raw) as TokenPair) : null;
  },
  set: (t: TokenPair) => sessionStorage.setItem(key, JSON.stringify(t)),
  clear: () => sessionStorage.removeItem(key),
};
