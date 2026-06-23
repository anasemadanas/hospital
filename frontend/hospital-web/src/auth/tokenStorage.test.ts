import { beforeEach, describe, expect, it } from "vitest";
import { tokenStorage } from "./tokenStorage";
describe("token storage", () => {
  beforeEach(() => sessionStorage.clear());
  it("round-trips JWT tokens", () => {
    tokenStorage.set({ accessToken: "access", refreshToken: "refresh" });
    expect(tokenStorage.get()).toEqual({
      accessToken: "access",
      refreshToken: "refresh",
    });
    tokenStorage.clear();
    expect(tokenStorage.get()).toBeNull();
  });
});
