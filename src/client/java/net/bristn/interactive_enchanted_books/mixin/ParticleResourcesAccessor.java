package net.bristn.interactive_enchanted_books.mixin;

import java.util.Map;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.resources.ResourceKey;

@Mixin(ParticleResources.class)
public interface ParticleResourcesAccessor {
    @Accessor("SPRITE_SETS")
    Map<ResourceKey<ParticleProvider<?>>, SpriteSet> getSpriteSets();
}