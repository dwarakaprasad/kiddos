import { screen } from "@testing-library/react";
import { expect, test } from "vitest";

test("the page shows the version of the running server", async () => {
  await import("./main.tsx");

  expect(await screen.findByText("Kiddos 1.2.3 is running.")).toBeDefined();
});
