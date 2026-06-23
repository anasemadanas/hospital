import { render, screen } from "@testing-library/react";
import { describe, it, expect } from "vitest";
import { EmptyState } from "./Ui";
describe("EmptyState", () => {
  it("renders its title", () => {
    render(<EmptyState title="No patients" />);
    expect(screen.getByText("No patients")).toBeInTheDocument();
  });
});
