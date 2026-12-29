package com.jason.swordssouls;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
public class Eventos {
    private static final Map<UUID, Integer> COMBO = new HashMap<>();
    private static final Map<UUID, Long> ULTIMO = new HashMap<>();
    @SubscribeEvent
    public static void aoAtacar(AttackEntityEvent e) {
        Player p = e.getEntity();
        if (p.level().isClientSide || !(p instanceof ServerPlayer sp)) return;
        if (!p.getMainHandItem().is(SwordsSoulsMod.LONG_DIAMOND_SWORD.get())) return;
        long agora = p.level().getGameTime();
        int combo = agora - ULTIMO.getOrDefault(p.getUUID(), -100L) > 40 ? 0 : (COMBO.getOrDefault(p.getUUID(), 0) + 1) % 3;
        COMBO.put(p.getUUID(), combo);
        ULTIMO.put(p.getUUID(), agora);
        // Com Better Combat, as animacoes dele assumem; sem ele, as nossas soulslike.
        if (!ModList.get().isLoaded("bettercombat")) Rede.avisarGolpe(sp, combo);
        p.level().playSound(null, p.getX(), p.getY(), p.getZ(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 0.9f, 0.55f);
    }
    @SubscribeEvent
    public static void aoFerir(LivingHurtEvent e) {
        if (!(e.getSource().getEntity() instanceof Player p)) return;
        if (!p.getMainHandItem().is(SwordsSoulsMod.LONG_DIAMOND_SWORD.get())) return;
        if (p.level() instanceof ServerLevel nivel) {
            nivel.sendParticles(ParticleTypes.SNOWFLAKE, e.getEntity().getX(), e.getEntity().getY() + 1.0, e.getEntity().getZ(), 10, 0.35, 0.45, 0.35, 0.02);
            nivel.sendParticles(ParticleTypes.CRIT, e.getEntity().getX(), e.getEntity().getY() + 1.0, e.getEntity().getZ(), 8, 0.3, 0.4, 0.3, 0.1);
        }
    }
}
