package dev.justhari.discounts.mixin;

import dev.justhari.discounts.*;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityInteraction;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.village.VillageGossipType;
import net.minecraft.village.TradeOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VillagerEntity.class)
abstract class VillagerMixin {
    @Inject(method="onInteractionWith", at=@At("HEAD"), cancellable=true)
    private void nd$cure(EntityInteraction interaction, Entity player, CallbackInfo ci) {
        if (interaction != EntityInteraction.ZOMBIE_VILLAGER_CURED) return;
        ci.cancel();
        var c = Discounts.settings;
        var history = (CureHistory)this;
        if (c.disableCureDiscount || c.nerfCureDiscount <= 0 ||
                (c.capCureAtempts && history.nd$count() >= c.maxCureAttempts)) return;
        var gossip = ((VillagerEntity)(Object)this).getGossip();
        gossip.startGossip(player.getUuid(), VillageGossipType.MAJOR_POSITIVE, Math.round(20*c.nerfCureDiscount));
        gossip.startGossip(player.getUuid(), VillageGossipType.MINOR_POSITIVE, Math.round(25*c.nerfCureDiscount));
        history.nd$count(history.nd$count()+1);
    }

    // Only change the hero bonus. Ordinary reputation adjustments stay vanilla.
    @Redirect(method="prepareOffersFor", at=@At(value="INVOKE",
        target="Lnet/minecraft/village/TradeOffer;increaseSpecialPrice(I)V", ordinal=1))
    private void nd$hero(TradeOffer offer, int vanilla, net.minecraft.entity.player.PlayerEntity player) {
        var c = Discounts.settings;
        if (c.disableHeroOfTheVillage || c.nerfHeroOfTheVillage <= 0) return;
        var effect = player.getStatusEffect(net.minecraft.entity.effect.StatusEffects.HERO_OF_THE_VILLAGE);
        if (effect == null) return;
        double factor = (0.3 + 0.0625 * effect.getAmplifier()) * c.nerfHeroOfTheVillage;
        offer.increaseSpecialPrice(-Math.max(1, (int)Math.floor(offer.getOriginalFirstBuyItem().getCount()*factor)));
    }
}
