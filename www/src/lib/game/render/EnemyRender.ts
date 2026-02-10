import { ASSET_PATHS } from '$lib/game/config/assets';
import { GAME_CONFIG } from '$lib/game/config/constants';
import type { Enemy } from '$lib/types/game';
import { gridToPixel } from '$lib/utils/coordinates';
import * as PIXI from 'pixi.js';
export class EnemyRender {
	private enemySprites = new Map<string, PIXI.AnimatedSprite>();

	render(app: PIXI.Application, enemies: Enemy[]): void {
		const currentIds = new Set(enemies.map((e) => e.id));
		console.log('Enemy IDs:', Array.from(currentIds));
		this.enemySprites.forEach((sprite, id) => {
			if (!currentIds.has(id)) {
				sprite.destroy();
				app.stage.removeChild(sprite);
				this.enemySprites.delete(id);
			}
		});

		enemies.forEach((enemy) => {
			let sprite = this.enemySprites.get(enemy.id);

			if (!sprite) {
				sprite = this.createEnemySprite();
				app.stage.addChild(sprite);
				this.enemySprites.set(enemy.id, sprite);
			}

			this.updateEnemySprite(sprite, enemy);
		});
	}

	private createEnemySprite(): PIXI.AnimatedSprite {
		const frames = [];
		for (let i = 0; i < 18; i++) {
			frames.push(PIXI.Texture.from(ASSET_PATHS.ENEMIES.MONSTER_1_FRAME(i)));
		}

		const sprite = new PIXI.AnimatedSprite(frames);
		sprite.animationSpeed = GAME_CONFIG.ANIMATION.ENEMY_SPEED;
		sprite.play();

		sprite.anchor.set(0.5);
		sprite.width = GAME_CONFIG.GRID.TILE_SIZE * GAME_CONFIG.SPRITES.ENEMY_SCALE;
		sprite.height = GAME_CONFIG.GRID.TILE_SIZE * GAME_CONFIG.SPRITES.ENEMY_SCALE;

		return sprite;
	}

	private updateEnemySprite(sprite: PIXI.AnimatedSprite, enemy: Enemy): void {
		const pixel = gridToPixel(enemy.position.x, enemy.position.y);
		sprite.x = pixel.x;
		sprite.y = pixel.y;
	}

	destroy(): void {
		this.enemySprites.forEach((sprite) => sprite.destroy());
		this.enemySprites.clear();
	}
}
