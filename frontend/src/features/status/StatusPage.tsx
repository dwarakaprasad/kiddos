import { useEffect, useState } from "react";
import { status } from "../../shared/api/generated/index.ts";

/** Shows that the server is running, and which version it is. */
export function StatusPage() {
  const [message, setMessage] = useState("Contacting Kiddos…");

  useEffect(() => {
    void status({ baseUrl: window.location.origin, throwOnError: true }).then(
      ({ data }) => {
        setMessage(`Kiddos ${data.version} is running.`);
      },
      () => {
        setMessage("Kiddos cannot be reached.");
      },
    );
  }, []);

  return <p role="status">{message}</p>;
}
