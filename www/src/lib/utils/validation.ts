import { GAME_CONFIG } from '$lib/game/config/constants';
import type { Coordinates, Tower } from '$lib/types/game';
import { getPathCells } from '$lib/utils/path_finding';

export const canPlaceTower = (
	gridX: number,
	gridY: number,
	waypoints: Coordinates[],
	towers: Tower[]
) => {
	if (
		gridX < 0 ||
		gridX >= GAME_CONFIG.GRID.WIDTH ||
		gridY < 0 ||
		gridY >= GAME_CONFIG.GRID.HEIGHT
	) {
		return { valid: false, reason: 'Out of bounds' };
	}
	const pathCells = getPathCells(waypoints);
	const isOnPath = pathCells.some((c) => c.x === gridX && c.y === gridY);

	if (isOnPath) {
		return { valid: false, reason: 'Cannot place on path' };
	}

	const hasTower = towers.some((t) => t.coordinates.x === gridX && t.coordinates.y === gridY);
	if (hasTower) {
		return { valid: false, reason: 'Cell occupied' };
	}

	return { valid: true };
};
