import { useState } from "react";
import { status } from "../../../shared/api/generated/index.ts";
import { secret } from "../internal/secret.ts";

export const impure = [useState, status, secret];
export const browser = [window.location.href, globalThis.fetch];
export const clock = [Date.now(), new Date()];
