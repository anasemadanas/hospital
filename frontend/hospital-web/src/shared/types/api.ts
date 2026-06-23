export interface ApiResponse<T> {
  success: boolean;
  data: T;
  message?: string;
}
export interface TokenPair {
  accessToken: string;
  refreshToken: string;
  expiresIn?: number;
}
export interface CurrentUser {
  id: number;
  username: string;
  displayName: string;
  permissions: string[];
  roles: string[];
  departmentId?: number;
  branchId?: number;
}
