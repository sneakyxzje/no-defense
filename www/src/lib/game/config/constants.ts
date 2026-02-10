export const GAME_CONFIG = {
	GRID: {
		WIDTH: 20, // Number of columns
		HEIGHT: 15, // Number of rows
		TILE_SIZE: 64 // Size of each tile in pixels
	},

	SPRITES: {
		ENEMY_SCALE: 1.5,
		TOWER_SCALE: 1.0
	},

	// Demo color
	COLORS: {
		GRASS: 0x228b22,
		PATH: 0x8b4513,
		GRID: 0xffffff,
		BACKGROUND: 0x1099bb,
		HOVER_VALID: 0x00ff00,
		HOVER_INVALID: 0xff0000,
		ATTACK_LINE: 0xff0000
	},

	// Animation
	ANIMATION: {
		ENEMY_SPEED: 0.5
	},

	EFFECTS: {
		GRID_ALPHA: 0.2,
		HOVER_ALPHA: 0.3,
		ATTACK_LINE_ALPHA: 0.6,
		ATTACK_LINE_WIDTH: 3
	}
} as const;
