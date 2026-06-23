import { describe, it, expect } from "vitest";
import { coreOperations } from "./coreOperations";
describe("operation configuration", () => {
  it("defines patient CRUD permissions", () => {
    const patients = coreOperations.find((x) => x.slug === "patients");
    expect(patients?.permissions.create).toBe("PATIENT_CREATE");
    expect(patients?.mutable).toBe(true);
  });
});
