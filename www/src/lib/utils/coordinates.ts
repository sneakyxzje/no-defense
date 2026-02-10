import { GAME_CONFIG } from '$lib/game/config/constants';

export const pixelToGrid = (pixelX: number, pixelY: number) => {
	return {
		x: Math.floor(pixelX / GAME_CONFIG.GRID.TILE_SIZE),
		y: Math.floor(pixelY / GAME_CONFIG.GRID.TILE_SIZE)
	};
};

export const gridToPixel = (gridX: number, gridY: number) => {
	const TILE_SIZE = GAME_CONFIG.GRID.TILE_SIZE;
	return {
		x: gridX * TILE_SIZE + TILE_SIZE / 2,
		y: gridY * TILE_SIZE + TILE_SIZE / 2
	};
};
