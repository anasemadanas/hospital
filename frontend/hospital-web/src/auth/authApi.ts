import { api } from "../api/client";
import type { CurrentUser, TokenPair } from "../shared/types/api";
export const authApi = {
  login: async (username: string, password: string) =>
    (await api.post("/auth/login", { username, password })).data
      .data as TokenPair,
  me: async () => (await api.get("/auth/me")).data.data as CurrentUser,
  logout: async (refreshToken?: string) => {
    if (refreshToken) await api.post("/auth/logout", { refreshToken });
  },
};
