import { Route, Routes } from "react-router-dom";
import { LoginPage } from "../auth/LoginPage";
import { AppLayout } from "../layouts/AppLayout";
import { ProtectedRoute } from "../shared/guards/RouteGuards";
import { PlaceholderPage } from "../features/PlaceholderPage";
import { CrudDetailPage, CrudModulePage } from "../features/CrudModulePage";
import {
  administrationOperations,
  coreOperations,
  remainingOperations,
} from "../features/coreOperations";
const modules = ["dashboard"];
const title = (x: string) =>
  x
    .split("-")
    .map((v) => v[0].toUpperCase() + v.slice(1))
    .join(" ");
const operational = [
  ...coreOperations,
  ...remainingOperations,
  ...administrationOperations,
];
export function AppRoutes() {
  return (
    <Routes>
      <Route path="/login" element={<LoginPage />} />
      <Route element={<ProtectedRoute />}>
        <Route element={<AppLayout />}>
          {operational.flatMap((m) => [
            <Route
              key={m.slug}
              path={m.slug}
              element={<CrudModulePage config={m} />}
            />,
            <Route
              key={`${m.slug}-detail`}
              path={`${m.slug}/:id`}
              element={<CrudDetailPage config={m} />}
            />,
          ])}
          {modules.map((m) => (
            <Route
              key={m}
              path={m}
              element={<PlaceholderPage module={title(m)} />}
            />
          ))}
        </Route>
      </Route>
      <Route path="*" element={<LoginPage />} />
    </Routes>
  );
}
