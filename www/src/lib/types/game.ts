export interface Coordinates {
	x: number;
	y: number;
}

export interface Tower {
	id: string;
	targetId?: string;
	type: string;
	range: number;
	coordinates: Coordinates;
}

export interface Enemy {
	id: string;
	health: number;
	gold: number;
	position: Coordinates;
}

export interface GameState {
	id: string | null;
	isLoading: boolean;
	towers: Tower[];
	health: number;
	golds: number;
	enemies: Enemy[];
	waypoints: Coordinates[];
}
