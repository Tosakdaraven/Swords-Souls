package com.jason.swordssouls;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;
import java.util.function.Supplier;
public class Rede {
    private static final String VERSAO = "1";
    public static final SimpleChannel CANAL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(SwordsSoulsMod.ID, "rede"), () -> VERSAO, VERSAO::equals, VERSAO::equals);
    public static void registrar() {
        CANAL.registerMessage(0, PacoteGolpe.class, PacoteGolpe::escrever, PacoteGolpe::ler, PacoteGolpe::tratar);
    }
    public static void avisarGolpe(ServerPlayer jogador, int combo) {
        CANAL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> jogador), new PacoteGolpe(jogador.getId(), combo));
    }
    public record PacoteGolpe(int id, int combo) {
        static void escrever(PacoteGolpe p, FriendlyByteBuf buf) { buf.writeInt(p.id); buf.writeInt(p.combo); }
        static PacoteGolpe ler(FriendlyByteBuf buf) { return new PacoteGolpe(buf.readInt(), buf.readInt()); }
        static void tratar(PacoteGolpe p, Supplier<net.minecraftforge.network.NetworkEvent.Context> ctx) {
            ctx.get().enqueueWork(() -> com.jason.swordssouls.client.Cliente.golpe(p.id, p.combo));
            ctx.get().setPacketHandled(true);
        }
    }
}
