package com.carmesim;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import java.util.UUID;

/** Roupas 3D vestidas no peito. */
public class OutfitItem extends Item implements Equipable {
    public static final String[] IDS = {"moletom_preto", "moletom_vermelho", "jaqueta_couro", "jaqueta_jeans", "capa_capuz", "colete_tatico"};
    public static final String[] NAMES = {"Moletom Preto", "Moletom Vermelho", "Jaqueta de Couro", "Jaqueta Jeans", "Capa com Capuz", "Colete Tático"};
    public static final int[] PRICES = {120, 120, 250, 200, 350, 500};
    public final int style;

    public OutfitItem(int style) {
        super(new Item.Properties().stacksTo(1));
        this.style = style;
    }

    @Override
    public EquipmentSlot getEquipmentSlot() { return EquipmentSlot.CHEST; }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return swapWithEquipmentSlot(this, level, player, hand);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
        if (slot != EquipmentSlot.CHEST) return ImmutableMultimap.of();
        return ImmutableMultimap.of(Attributes.ARMOR, new AttributeModifier(new UUID(0x524F555041L, 1), "roupa",
                style == 5 ? 5 : style == 2 ? 3 : 2, AttributeModifier.Operation.ADDITION));
    }
}
