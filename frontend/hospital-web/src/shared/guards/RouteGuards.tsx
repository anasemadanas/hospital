import { Navigate, Outlet } from "react-router-dom";
import { useAuth } from "../../auth/AuthContext";
import { Loading, ErrorState } from "../../components/Ui";
export function ProtectedRoute() {
  const { user, loading } = useAuth();
  if (loading) return <Loading />;
  return user ? <Outlet /> : <Navigate to="/login" replace />;
}
export function PermissionRoute({ permission }: { permission: string }) {
  const { can } = useAuth();
  return can(permission) ? (
    <Outlet />
  ) : (
    <ErrorState message="You do not have permission to access this module." />
  );
}
