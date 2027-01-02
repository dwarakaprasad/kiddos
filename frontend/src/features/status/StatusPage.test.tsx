import { render, screen } from "@testing-library/react";
import { expect, test } from "vitest";
import { StatusPage } from "./index.ts";

test("the page says so when the server cannot be reached", async () => {
  // Nothing listens on port 1.
  jsdom.reconfigure({ url: "http://localhost:1" });

  render(<StatusPage />);

  await expect(
    screen.findByText("Kiddos cannot be reached."),
  ).resolves.toBeDefined();
});
