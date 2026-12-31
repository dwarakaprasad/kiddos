export function anything(value: any): string {
  return value.name;
}

export async function floating(): Promise<void> {
  Promise.resolve(1);
  await Promise.resolve();
}
