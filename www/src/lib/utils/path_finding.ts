export const getPathCells = (waypoints: { x: number; y: number }[]) => {
	const cells = new Set<string>();
	for (let i = 0; i < waypoints.length - 1; i++) {
		const start = waypoints[i];
		const end = waypoints[i + 1];

		if (start.y === end.y) {
			const minX = Math.min(start.x, end.x);
			const maxX = Math.max(start.x, end.x);
			for (let x = minX; x <= maxX; x++) {
				cells.add(`${x},${start.y}`);
			}
		} else if (start.x === end.x) {
			const minY = Math.min(start.y, end.y);
			const maxY = Math.max(start.y, end.y);
			for (let y = minY; y <= maxY; y++) {
				cells.add(`${start.x},${y}`);
			}
		}
	}
	return Array.from(cells).map((key) => {
		const [x, y] = key.split(',').map(Number);
		return { x, y };
	});
};
