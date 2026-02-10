<script lang="ts">
	import { ASSET_PATHS } from '$lib/game/config/assets';
	import { GAME_CONFIG } from '$lib/game/config/constants';
	import { EnemyRender } from '$lib/game/render/EnemyRender';
	import { MapRender } from '$lib/game/render/MapRender';
	import { TowerRender } from '$lib/game/render/TowerRender';
	import { gameState } from '$lib/state/game/game.svelte';
	import { pixelToGrid } from '$lib/utils/coordinates';
	import { canPlaceTower } from '$lib/utils/validation';
	import * as PIXI from 'pixi.js';
	import { onDestroy, onMount } from 'svelte';

	let container = $state<HTMLDivElement>();
	let app = $state<PIXI.Application>();
	let towerRender: TowerRender;
	let mapRender: MapRender;
	let enemyRender: EnemyRender;
	const TILE_SIZE = GAME_CONFIG.GRID.TILE_SIZE;
	onMount(async () => {
		if (!container) return;
		app = new PIXI.Application();
		await app.init({
			width: GAME_CONFIG.GRID.WIDTH * GAME_CONFIG.GRID.TILE_SIZE,
			height: GAME_CONFIG.GRID.HEIGHT * GAME_CONFIG.GRID.TILE_SIZE,
			background: GAME_CONFIG.COLORS.BACKGROUND,
			antialias: true
		});
		container?.appendChild(app.canvas);
		drawGrid();
		app.stage.eventMode = 'static';
		app.stage.hitArea = app.screen;
		app.stage.on('pointerdown', handlePointerDown);
		app?.stage.on('pointermove', handlePointerMove);

		await PIXI.Assets.load([
			ASSET_PATHS.TOWERS.BASE_01,
			ASSET_PATHS.TOWERS.BASE_02,
			ASSET_PATHS.TOWERS.WEAPON_01
		]);
		await PIXI.Assets.load([
			ASSET_PATHS.HUD.LIFE_100,
			ASSET_PATHS.HUD.LIFE_80,
			ASSET_PATHS.HUD.LIFE_60,
			ASSET_PATHS.HUD.LIFE_40,
			ASSET_PATHS.HUD.LIFE_20
		]);

		await PIXI.Assets.load(ASSET_PATHS.ENEMIES.MONSTER_1_ALL_FRAMES());

		towerRender = new TowerRender(app);
		enemyRender = new EnemyRender();
		mapRender = new MapRender();
		mapRender.render(app, gameState.waypoints);
	});

	$effect(() => {
		const _ = gameState.towers.length + gameState.enemies.length;
		if (!app || !app.stage || !towerRender || !enemyRender) return;

		towerRender.render(app, gameState.towers, gameState.enemies);
		enemyRender.render(app, gameState.enemies);
	});

	const handlePointerDown = (event: any) => {
		if (!gameState.id) {
			console.warn('Please start the game first!');
			return;
		}
		const pixelX = event.global.x;
		const pixelY = event.global.y;
		const grid = pixelToGrid(pixelX, pixelY);
		const validation = canPlaceTower(grid.x, grid.y, gameState.waypoints, gameState.towers);
		if (!validation.valid) {
			console.warn(validation.reason);
			return;
		}
		gameState.placeTower(grid.x, grid.y);
	};

	let hoverIndicator: PIXI.Graphics | null = null;
	const handlePointerMove = (event: any) => {
		const grid = pixelToGrid(event.global.x, event.global.y);

		if (hoverIndicator) app?.stage.removeChild(hoverIndicator);

		const validation = canPlaceTower(grid.x, grid.y, gameState.waypoints, gameState.towers);

		hoverIndicator = new PIXI.Graphics();
		hoverIndicator.rect(grid.x * TILE_SIZE, grid.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
		hoverIndicator.fill(
			validation.valid ? GAME_CONFIG.COLORS.HOVER_VALID : GAME_CONFIG.COLORS.HOVER_INVALID
		);
		hoverIndicator.alpha = GAME_CONFIG.EFFECTS.HOVER_ALPHA;
		app?.stage.addChild(hoverIndicator);
	};
	const drawGrid = () => {
		if (!app) return;

		const grid = new PIXI.Graphics();

		grid.setStrokeStyle({
			width: 1,
			color: GAME_CONFIG.COLORS.GRID,
			alpha: GAME_CONFIG.EFFECTS.GRID_ALPHA
		});

		for (let i = 0; i <= GAME_CONFIG.GRID.WIDTH; i++) {
			grid.moveTo(i * TILE_SIZE, 0).lineTo(i * TILE_SIZE, GAME_CONFIG.GRID.HEIGHT * TILE_SIZE);
		}
		for (let j = 0; j <= GAME_CONFIG.GRID.HEIGHT; j++) {
			grid.moveTo(0, j * TILE_SIZE).lineTo(GAME_CONFIG.GRID.WIDTH * TILE_SIZE, j * TILE_SIZE);
		}

		grid.stroke();
		app.stage.addChild(grid);
	};
	const getHealthIcon = (hp: number) => {
		if (hp > 80) return ASSET_PATHS.HUD.LIFE_100;
		if (hp > 60) return ASSET_PATHS.HUD.LIFE_80;
		if (hp > 40) return ASSET_PATHS.HUD.LIFE_60;
		if (hp > 20) return ASSET_PATHS.HUD.LIFE_40;
		return ASSET_PATHS.HUD.LIFE_20;
	};
	onDestroy(() => {
		if (app) app.destroy(true, { children: true, texture: true });
		towerRender?.destroy();
		mapRender?.destroy();
		enemyRender?.destroy();
	});
</script>

<div class="viewport-wrapper">
	<div bind:this={container}></div>
	{#if gameState.isLoading}
		<div class="overlay">Connecting to Server...</div>
	{/if}
	<button onclick={() => gameState.startGame()}> Start game </button>

	<div class="hud">
		<div class="stat">
			<img src={getHealthIcon(gameState.health)} alt="HP" class="hud-icon" />
		</div>
		<div class="stat">
			<span class="hud-emoji">💰</span>
			<span class="hud-text gold">{gameState.golds}</span>
		</div>
	</div>
</div>

<style>
	.viewport-wrapper {
		display: flex;
		justify-content: center;
		align-items: center;
		height: 100vh;
		background: #222;
		position: relative;
	}
	.overlay {
		position: absolute;
		background: rgba(0, 0, 0, 0.7);
		color: white;
		padding: 20px;
		border-radius: 10px;
	}

	.hud {
		position: absolute;
		top: 30px;
		left: 30px;
		display: flex;
		flex-direction: column;
		gap: 15px;
		pointer-events: none;
	}

	.stat {
		display: flex;
		align-items: center;
		gap: 12px;
		background: rgba(0, 0, 0, 0.5);
		backdrop-filter: blur(5px);
		padding: 8px 16px;
		border-radius: 50px;
		border: 2px solid rgba(255, 255, 255, 0.1);
		box-shadow: 0 4px 15px rgba(0, 0, 0, 0.3);
	}

	.hud-text {
		color: white;
		font-family: 'Inter', sans-serif;
		font-weight: 800;
		font-size: 24px;
	}
	.gold {
		color: #ffd700;
	}
</style>
