import { GAME_CONFIG } from '$lib/game/config/constants';
import type { Coordinates } from '$lib/types/game';
import { getPathCells } from '$lib/utils/path_finding';
import * as PIXI from 'pixi.js';

export class MapRender {
	private mapLayer: PIXI.Container | null = null;

	render(app: PIXI.Application, waypoints: Coordinates[]): void {
		if (this.mapLayer) {
			return;
		}

		this.mapLayer = new PIXI.Container();

		this.drawGrass(this.mapLayer);

		this.drawPath(this.mapLayer, waypoints);

		app.stage.addChildAt(this.mapLayer, 0);
	}

	destroy(): void {
		if (this.mapLayer) {
			this.mapLayer.destroy({ children: true });
			this.mapLayer = null;
		}
	}

	private drawGrass(container: PIXI.Container): void {
		const { WIDTH, HEIGHT, TILE_SIZE } = GAME_CONFIG.GRID;

		for (let x = 0; x < WIDTH; x++) {
			for (let y = 0; y < HEIGHT; y++) {
				const grass = new PIXI.Graphics();
				grass.rect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
				grass.fill(GAME_CONFIG.COLORS.GRASS);
				container.addChild(grass);
			}
		}
	}

	private drawPath(container: PIXI.Container, waypoints: Coordinates[]): void {
		const pathCells = getPathCells(waypoints);
		const { TILE_SIZE } = GAME_CONFIG.GRID;

		pathCells.forEach(({ x, y }) => {
			const dirt = new PIXI.Graphics();
			dirt.rect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
			dirt.fill(GAME_CONFIG.COLORS.PATH);
			container.addChild(dirt);
		});
	}
}
