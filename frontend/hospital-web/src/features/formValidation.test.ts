import { describe, it, expect } from "vitest";
import { z } from "zod";
const patient = z.object({
  firstName: z.string().min(1),
  lastName: z.string().min(1),
  dateOfBirth: z.string().min(1),
});
describe("form validation", () => {
  it("rejects incomplete patient form", () =>
    expect(patient.safeParse({ firstName: "A" }).success).toBe(false));
  it("accepts valid patient form", () =>
    expect(
      patient.safeParse({
        firstName: "A",
        lastName: "B",
        dateOfBirth: "2000-01-01",
      }).success,
    ).toBe(true));
});
