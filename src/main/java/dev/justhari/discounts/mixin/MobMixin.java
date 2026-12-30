package dev.justhari.discounts.mixin;

import dev.justhari.discounts.*;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(MobEntity.class)
abstract class MobMixin implements CureHistory {
    @Unique private int nd$cures;
    public int nd$count() { return nd$cures; }
    public void nd$count(int value) { nd$cures = Math.max(0, value); }

    @Inject(method="writeCustomDataToNbt", at=@At("TAIL"))
    private void nd$save(NbtCompound tag, CallbackInfo ci) {
        if (nd$cures > 0) tag.putInt("NoDiscountsCures", nd$cures);
    }

    @Inject(method="readCustomDataFromNbt", at=@At("TAIL"))
    private void nd$load(NbtCompound tag, CallbackInfo ci) {
        nd$count(tag.getInt("NoDiscountsCures"));
    }

    @Inject(method="convertTo", at=@At("RETURN"))
    private void nd$transfer(EntityType<?> type, boolean equipment, CallbackInfoReturnable<MobEntity> cir) {
        if (nd$cures > 0 && cir.getReturnValue() instanceof CureHistory target &&
                (type == EntityType.VILLAGER || type == EntityType.ZOMBIE_VILLAGER)) target.nd$count(nd$cures);
    }
}
