import { helper } from "./helper.ts";

export const pure = (day: string): number => helper(new Date(day));
