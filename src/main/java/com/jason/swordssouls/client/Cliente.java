package com.jason.swordssouls.client;
import com.jason.swordssouls.SwordsSoulsMod;
import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
public class Cliente {
    @SuppressWarnings("unchecked")
    public static void golpe(int id, int combo) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;
        Entity ent = mc.level.getEntity(id);
        if (!(ent instanceof AbstractClientPlayer jogador)) return;
        String nome = combo == 0 ? "golpe_1" : combo == 1 ? "golpe_2" : "golpe_3";
        var anim = PlayerAnimationRegistry.getAnimation(new ResourceLocation(SwordsSoulsMod.ID, nome));
        if (anim == null) return;
        var camada = (ModifierLayer<IAnimation>) PlayerAnimationAccess.getPlayerAssociatedData(jogador).get(Registro.CAMADA);
        if (camada != null) camada.setAnimation(new KeyframeAnimationPlayer(anim));
    }
}
