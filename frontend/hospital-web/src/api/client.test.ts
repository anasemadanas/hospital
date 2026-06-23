import { describe, it, expect } from "vitest";
import { api } from "./client";
describe("API client", () => {
  it("uses environment supplied base URL", () => {
    expect(api.defaults.baseURL).toBeDefined();
  });
  it("has JSON defaults", () =>
    expect(api.defaults.headers["Content-Type"]).toBe("application/json"));
});
