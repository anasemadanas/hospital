import { describe, it, expect } from "vitest";
import { administrationOperations } from "./coreOperations";
describe("permission-based UI configuration", () => {
  it("requires audit permission to view audit logs", () =>
    expect(
      administrationOperations.find((x) => x.slug === "audit-logs")?.permissions
        .view,
    ).toBe("AUDIT_VIEW"));
});
