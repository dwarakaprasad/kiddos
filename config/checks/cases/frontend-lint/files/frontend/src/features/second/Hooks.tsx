import { useState } from "react";

export function Hooks({ show, names }: { show: boolean; names: string[] }) {
  if (show) {
    useState(1);
  }
  return names.map((name) => <p>{name}</p>);
}
