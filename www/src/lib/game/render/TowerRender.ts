import { ASSET_PATHS } from '$lib/game/config/assets';
import { GAME_CONFIG } from '$lib/game/config/constants';
import type { Enemy, Tower } from '$lib/types/game';
import { gridToPixel } from '$lib/utils/coordinates';
import * as PIXI from 'pixi.js';
interface TowerSprite {
	container: PIXI.Container;
	base: PIXI.Sprite;
	weapon: PIXI.Sprite;
}
export class TowerRender {
	private towerSprites = new Map<string, TowerSprite>();
	private attackLayer: PIXI.Graphics;

	constructor(app: PIXI.Application) {
		this.attackLayer = new PIXI.Graphics();
		app.stage.addChild(this.attackLayer);
	}

	render(app: PIXI.Application, towers: Tower[], enemies: Enemy[]): void {
		this.attackLayer.clear();

		const currentIds = new Set(towers.map((t) => t.id));

		this.towerSprites.forEach((sprite, id) => {
			if (!currentIds.has(id)) {
				sprite.container.destroy();
				app.stage.removeChild(sprite.container);
				this.towerSprites.delete(id);
			}
		});

		towers.forEach((tower) => {
			let sprite = this.towerSprites.get(tower.id);

			if (!sprite) {
				sprite = this.createTowerSprite(tower);
				app.stage.addChild(sprite.container);
				this.towerSprites.set(tower.id, sprite);
			}
			this.updateTowerSprite(sprite, tower, enemies);
		});
	}

	private createTowerSprite(tower: Tower): TowerSprite {
		const container = new PIXI.Container();

		const base = PIXI.Sprite.from(ASSET_PATHS.TOWERS.BASE_01);
		base.width = GAME_CONFIG.GRID.TILE_SIZE;
		base.height = GAME_CONFIG.GRID.TILE_SIZE;
		base.anchor.set(0.5);

		const weapon = PIXI.Sprite.from(ASSET_PATHS.TOWERS.WEAPON_01);
		weapon.anchor.set(0.5, 0.7);

		container.addChild(base);
		container.addChild(weapon);

		const pixel = gridToPixel(tower.coordinates.x, tower.coordinates.y);
		container.x = pixel.x;
		container.y = pixel.y;

		return { container, base, weapon };
	}
	private updateTowerSprite(sprite: TowerSprite, tower: Tower, enemies: Enemy[]): void {
		if (tower.targetId) {
			const enemy = enemies.find((e) => e.id === tower.targetId);

			if (enemy) {
				const dx = enemy.position.x - tower.coordinates.x;
				const dy = enemy.position.y - tower.coordinates.y;
				sprite.weapon.rotation = Math.atan2(dy, dx) + Math.PI / 2;

				const enemyPx = gridToPixel(enemy.position.x, enemy.position.y);
				this.drawAttackLine(
					new PIXI.Point(sprite.container.x, sprite.container.y),
					new PIXI.Point(enemyPx.x, enemyPx.y)
				);

				if (enemy.health <= 0) {
					alert('Ok');
				}
			}
		}
	}
	private drawAttackLine(from: PIXI.Point, to: PIXI.Point): void {
		this.attackLayer.setStrokeStyle({
			width: GAME_CONFIG.EFFECTS.ATTACK_LINE_WIDTH,
			color: GAME_CONFIG.COLORS.ATTACK_LINE,
			alpha: GAME_CONFIG.EFFECTS.ATTACK_LINE_ALPHA
		});
		this.attackLayer.moveTo(from.x, from.y);
		this.attackLayer.lineTo(to.x, to.y);
		this.attackLayer.stroke();
	}

	destroy(): void {
		this.towerSprites.forEach((sprite) => {
			sprite.container.destroy({ children: true });
		});
		this.towerSprites.clear();

		this.attackLayer.destroy();
	}
}
