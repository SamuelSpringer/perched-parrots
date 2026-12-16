package io.github.samuelspringer.perchedparrots;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;

public final class ParrotTags {
    /** Damage types that knock shoulder parrots off. Data packs can add to or replace this tag. */
    public static final TagKey<DamageType> DROPS_SHOULDER_ENTITIES = TagKey.create(Registries.DAMAGE_TYPE,
            Identifier.fromNamespaceAndPath("perched_parrots", "drops_shoulder_entities"));

    private ParrotTags() {}
}
