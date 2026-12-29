package com.jason.swordssouls;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.common.ForgeMod;
import java.util.UUID;
/** Espada longa pesada soulslike: 12 de dano, lenta, alcance e empurrao maiores. */
public class LongDiamondSword extends SwordItem {
    private static final UUID ALCANCE_UUID = UUID.fromString("7d3a1c2e-5b4f-4a9d-8e6c-1f2a3b4c5d6e");
    private static final UUID EMPURRAO_UUID = UUID.fromString("8e4b2d3f-6c5a-4b0e-9f7d-2a3b4c5d6e7f");
    private final Multimap<Attribute, AttributeModifier> atributos;
    public LongDiamondSword() {
        super(Tiers.DIAMOND, 8, -3.2f, new Item.Properties().durability(2500));
        ImmutableMultimap.Builder<Attribute, AttributeModifier> b = ImmutableMultimap.builder();
        b.putAll(super.getDefaultAttributeModifiers(EquipmentSlot.MAINHAND));
        b.put(ForgeMod.ENTITY_REACH.get(), new AttributeModifier(ALCANCE_UUID, "Alcance da espada longa", 1.0, AttributeModifier.Operation.ADDITION));
        b.put(Attributes.ATTACK_KNOCKBACK, new AttributeModifier(EMPURRAO_UUID, "Empurrao da espada longa", 0.8, AttributeModifier.Operation.ADDITION));
        this.atributos = b.build();
    }
    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        return slot == EquipmentSlot.MAINHAND ? this.atributos : super.getDefaultAttributeModifiers(slot);
    }
}
