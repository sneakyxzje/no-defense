export const ASSET_PATHS = {
	TOWERS: {
		BASE_01: '/assets/towers/Tower_Bases/PNGs/Tower_01.png',
		BASE_02: '/assets/towers/Tower_Bases/PNGs/Tower_02.png',
		WEAPON_01: '/assets/towers/Tower_Weapons/Tower_01/Spritesheets/Tower01_LV1.png'
	},

	ENEMIES: {
		MONSTER_1_FRAME: (frameIndex: number): string => {
			const frameNum = frameIndex.toString().padStart(3, '0');
			return `/assets/enemies/Monster_1/PNG/PNG_Sequences/Fly/0_Monster_Fly_${frameNum}.png`;
		},

		MONSTER_1_ALL_FRAMES: (): string[] => {
			const frames: string[] = [];
			for (let i = 0; i < 18; i++) {
				frames.push(ASSET_PATHS.ENEMIES.MONSTER_1_FRAME(i));
			}
			return frames;
		}
	},

	HUD: {
		LIFE_100: '/assets/hud/life.png',
		LIFE_80: '/assets/hud/life1.png',
		LIFE_60: '/assets/hud/life2.png',
		LIFE_40: '/assets/hud/life3.png',
		LIFE_20: '/assets/hud/life6.png'
	}
} as const;
