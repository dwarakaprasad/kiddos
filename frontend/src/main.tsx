import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import { StatusPage } from "./features/status/index.ts";

const root = document.createElement("div");
document.body.append(root);
createRoot(root).render(
  <StrictMode>
    <StatusPage />
  </StrictMode>,
);
