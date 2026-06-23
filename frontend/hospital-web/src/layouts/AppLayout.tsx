import { NavLink, Outlet } from "react-router-dom";
import { useAuth } from "../auth/AuthContext";
const nav = [
  ["dashboard", "Dashboard"],
  ["patients", "Patients"],
  ["pharmacy", "Pharmacy"],
  ["laboratory", "Laboratory"],
  ["radiology", "Radiology"],
  ["emergency", "Emergency"],
  ["inpatient-admissions", "Admissions"],
  ["users", "Users"],
  ["roles", "Roles"],
  ["audit-logs", "Audit Logs"],
  ["branches", "Branches"],
  ["settings", "Settings"],
  ["notifications", "Notifications"],
  ["reports", "Reports"],
  ["dashboards", "Dashboards"],
  ["files", "File Archive"],
  ["warehouses", "Warehouses"],
  ["inventory-items", "Inventory"],
  ["maintenance-requests", "Maintenance"],
  ["it-support-tickets", "IT Support"],
  ["employees", "HR Employees"],
  ["attendance", "Attendance"],
  ["leave-requests", "Leave Requests"],
];
export function AppLayout() {
  const { user, logout } = useAuth();
  return (
    <div className="shell">
      <aside>
        <div className="brand">HMS</div>
        <nav>
          {nav.map(([to, label]) => (
            <NavLink key={to} to={`/${to}`}>
              {label}
            </NavLink>
          ))}
        </nav>
      </aside>
      <div className="workspace">
        <header className="topbar">
          <span>{user?.displayName ?? user?.username}</span>
          <button onClick={() => void logout()}>Logout</button>
        </header>
        <main>
          <Outlet />
        </main>
      </div>
    </div>
  );
}
