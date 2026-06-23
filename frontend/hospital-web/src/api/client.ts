import axios from "axios";
import { tokenStorage } from "../auth/tokenStorage";
const baseURL = import.meta.env.VITE_API_BASE_URL;
if (!baseURL) console.warn("VITE_API_BASE_URL is not configured.");
export const api = axios.create({
  baseURL,
  headers: { "Content-Type": "application/json" },
});
api.interceptors.request.use((c) => {
  const t = tokenStorage.get()?.accessToken;
  if (t) c.headers.Authorization = `Bearer ${t}`;
  return c;
});
let refreshPromise: Promise<string> | null = null;
api.interceptors.response.use(
  (r) => r,
  async (error) => {
    const request = error.config;
    if (error.response?.status !== 401 || request._retry)
      return Promise.reject(error);
    const tokens = tokenStorage.get();
    if (!tokens?.refreshToken) return Promise.reject(error);
    request._retry = true;
    refreshPromise ??= axios
      .post(`${baseURL}/auth/refresh-token`, {
        refreshToken: tokens.refreshToken,
      })
      .then((r) => {
        const next = r.data.data ?? r.data;
        tokenStorage.set(next);
        return next.accessToken;
      })
      .finally(() => {
        refreshPromise = null;
      });
    try {
      request.headers.Authorization = `Bearer ${await refreshPromise}`;
      return api(request);
    } catch (e) {
      tokenStorage.clear();
      window.location.assign("/login");
      return Promise.reject(e);
    }
  },
);
