export function refreshOrders(
  orderIds: string[],
  refresh: (id: string) => Promise<void>,
): void {
  orderIds.forEach(async (id) => {
    await refresh(id);
  });
}

export function requireOrderName(names: Map<string, string>, id: string): string {
  return names.get(id)!;
}