package org.winglessbirds.dhsnowfix.mixin.client;

import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.SnowBlock;
import net.minecraft.state.State;
import net.minecraft.state.property.Property;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "net.minecraft.block.AbstractBlock$AbstractBlockState")
public abstract class AbstractBlockStateMixin extends State<Block, BlockState> {

    protected AbstractBlockStateMixin (Block owner, Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap, MapCodec<BlockState> codec) {
        super(owner, propertyMap, codec);
    }

    @Redirect(method = "initShapeCache()V", at = @At(value = "FIELD", target = "Lnet/minecraft/block/AbstractBlock$AbstractBlockState;opaque:Z", opcode = Opcodes.GETFIELD))
    private boolean inject_initShapeCache_opaque (AbstractBlock.AbstractBlockState instance) {
        return instance.getBlock() instanceof SnowBlock ? true : instance.isOpaque();
    }

}
