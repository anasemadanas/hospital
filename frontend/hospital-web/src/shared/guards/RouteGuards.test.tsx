import { MemoryRouter, Route, Routes } from "react-router-dom";
import { render, screen } from "@testing-library/react";
import { describe, it, expect } from "vitest";
import { AuthProvider } from "../../auth/AuthContext";
import { ProtectedRoute } from "./RouteGuards";
describe("ProtectedRoute", () => {
  it("redirects unauthenticated users to login", async () => {
    render(
      <MemoryRouter initialEntries={["/private"]}>
        <AuthProvider>
          <Routes>
            <Route path="/login" element={<span>Login</span>} />
            <Route element={<ProtectedRoute />}>
              <Route path="/private" element={<span>Private</span>} />
            </Route>
          </Routes>
        </AuthProvider>
      </MemoryRouter>,
    );
    expect(await screen.findByText("Login")).toBeInTheDocument();
  });
});
