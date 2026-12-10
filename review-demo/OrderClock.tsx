import { useEffect, useState } from 'react';

export function OrderClock() {
  const [elapsed, setElapsed] = useState(0);

  useEffect(() => {
    setInterval(() => setElapsed((seconds) => seconds + 1), 1000);
  }, []);

  return <span>{elapsed} s</span>;
}