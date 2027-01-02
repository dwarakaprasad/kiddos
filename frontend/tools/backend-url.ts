const url = process.env["KIDDOS_BACKEND_URL"];
if (url === undefined) {
  throw new Error("Run this through tools/with-backend.ts");
}

/** The address of the backend that tools/with-backend.ts started. */
export const backendUrl = url;
