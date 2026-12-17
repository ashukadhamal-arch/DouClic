package dev.axedouble.mixin;

import dev.axedouble.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Shadow public LocalPlayer player;
    @Shadow public HitResult hitResult;
    @Shadow private boolean startAttack() { throw new AssertionError(); }

    @Unique private boolean axedouble$repeating;

    @Inject(method = "startAttack", at = @At("RETURN"))
    private void axedouble$attackAgain(CallbackInfoReturnable<Boolean> info) {
        if (axedouble$repeating || !Config.enabled || player == null || hitResult == null) return;
        if (hitResult.getType() != HitResult.Type.ENTITY) return;
        if (!player.getMainHandItem().is(ItemTags.AXES)) return;

        axedouble$repeating = true;
        try {
            startAttack();
        } finally {
            axedouble$repeating = false;
        }
    }
}
