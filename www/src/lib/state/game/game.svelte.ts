import { api } from '$lib/services/api';

interface TowerState {
	id: string;
	targetId?: string;
	type: string;
	range: number;
	coordinates: {
		x: number;
		y: number;
	};
}

interface EnemyState {
	id: string;
	health: number;
	gold: number;
	position: {
		x: number;
		y: number;
	};
}

export class GameState {
	id = $state<string | null>(null);
	isLoading = $state(false);
	towers = $state<TowerState[]>([]);
	health = $state(100);
	golds = $state(200);
	enemies = $state<EnemyState[]>([]);
	waypoints = $state<{ x: number; y: number }[]>([]);
	startGame = async () => {
		this.isLoading = true;
		try {
			const data = await api.post<{ id: string }, null>(`games`, null);
			this.id = data.id;
			this.startPolling();
		} catch (error) {
			console.error('Game failed to start:', error);
		} finally {
			this.isLoading = false;
		}
	};

	placeTower = async (x: number, y: number) => {
		try {
			const response = await api.post<TowerState, unknown>(`games/${this.id}/towers`, {
				type: 'fire',
				x: x,
				y: y
			});
			this.towers.push(response);
		} catch (error) {
			console.error(error);
		}
	};

	sync = async () => {
		if (!this.id) return;

		try {
			const data = await api.get<any>(`games/${this.id}`);
			this.enemies = data.enemies;
			this.health = data.health;
			this.golds = data.golds;
			this.towers = data.towers;
			this.waypoints = data.waypoints;
			console.log(this.waypoints);
			console.log(data.waypoints);
		} catch (error) {
			console.log(error);
		}
	};

	startPolling = () => {
		setInterval(() => this.sync(), 100);
	};
}

export const gameState = new GameState();
