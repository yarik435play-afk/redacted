package com.example.redacteddisc;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class RedactedDiscMod implements ModInitializer {
	public static final String MOD_ID = "redacteddisc";

	/** Шанс випадіння платівки при спрацюванні тотема безсмертя (0.5 = 50%). */
	public static final float DROP_CHANCE = 0.5f;

	public static final Identifier SOUND_ID = Identifier.of(MOD_ID, "music_disc.redacted");
	public static final SoundEvent REDACTED_SOUND = SoundEvent.of(SOUND_ID);

	// Має збігатися з data/redacteddisc/jukebox_song/redacted.json
	public static final RegistryKey<JukeboxSong> SONG_KEY =
			RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(MOD_ID, "redacted"));

	public static final RegistryKey<Item> DISC_KEY =
			RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "music_disc_redacted"));

	public static Item DISC;

	@Override
	public void onInitialize() {
		Registry.register(Registries.SOUND_EVENT, SOUND_ID, REDACTED_SOUND);

		DISC = Registry.register(Registries.ITEM, DISC_KEY, new Item(
				new Item.Settings()
						.registryKey(DISC_KEY)
						.maxCount(1)
						.rarity(Rarity.RARE)
						.jukeboxPlayable(SONG_KEY)
		));

		// Креативне меню: вкладка "Tools & Utilities" (де лежать усі ванільні платівки)
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> entries.add(DISC));
	}
}
