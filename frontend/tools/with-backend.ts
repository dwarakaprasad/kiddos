/**
 * Runs a command while the real backend is running, so that types are generated from it and tests
 * talk to it. The command finds its address in KIDDOS_BACKEND_URL.
 *
 * Usage: node tools/with-backend.ts "<command>"
 *
 * Needs target/backend-classpath.txt, which the Maven build writes.
 */
import { spawn } from "node:child_process";
import { once } from "node:events";
import { readFileSync } from "node:fs";
import { join } from "node:path";
import { createInterface } from "node:readline";

const javaHome = process.env["JAVA_HOME"];
const java = javaHome === undefined ? "java" : join(javaHome, "bin", "java");
const command = process.argv.slice(2).join(" ");

const backend = spawn(
  java,
  [
    "io.github.dwarakaprasad.kiddos.KiddosApplication",
    "--server.port=0",
    "--kiddos.version=1.2.3",
  ],
  {
    env: {
      ...process.env,
      CLASSPATH: readFileSync("target/backend-classpath.txt", "utf8").trim(),
    },
    stdio: ["ignore", "pipe", "inherit"],
  },
);

async function backendPort(): Promise<string> {
  const output: string[] = [];
  for await (const line of createInterface({ input: backend.stdout })) {
    output.push(line);
    const port = /Tomcat started on port (\d+)/.exec(line)?.[1];
    if (port !== undefined) {
      return port;
    }
  }
  throw new Error(`The backend did not start:\n${output.join("\n")}`);
}

try {
  const port = await backendPort();
  // Keep reading, or the backend stops once the pipe is full.
  backend.stdout.resume();
  const child = spawn(command, {
    env: { ...process.env, KIDDOS_BACKEND_URL: `http://localhost:${port}` },
    shell: true,
    stdio: "inherit",
  });
  const [exitCode] = (await once(child, "exit")) as [number | null];
  process.exitCode = exitCode ?? 1;
} finally {
  backend.kill();
}
