export function toIsoDate(date: Date = new Date()): string {
  const y = date.getFullYear();
  const m = String(date.getMonth() + 1).padStart(2, '0');
  const d = String(date.getDate()).padStart(2, '0');
  return `${y}-${m}-${d}`;
}

export function toIsoTime(date: Date | null): string | null {
  if (!date) return null;
  const h = String(date.getHours()).padStart(2, '0');
  const m = String(date.getMinutes()).padStart(2, '0');
  return `${h}:${m}`;
}

export function toUTC(date: string, time: string) {
  const local = new Date(`${date}T${time}:00`);

  return {
    date: local.toISOString().slice(0, 10),
    time: local.toISOString().slice(11, 16),
  };
}

export function fromUTC(date: string, time: string) {
  const utc = new Date(`${date}T${time}:00Z`);

  return {
    date: new Date(
      utc.getFullYear(),
      utc.getMonth(),
      utc.getDate()
    ),
    time: [
      String(utc.getHours()).padStart(2, '0'),
      String(utc.getMinutes()).padStart(2, '0'),
    ].join(':'),
  };
}