package io.github.defalt.autotorch.client.torch;

import io.github.defalt.autotorch.domain.AutoTorchSettings;
import io.github.defalt.autotorch.domain.TorchPlacementPolicy;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class AutoTorchPlacement {

    private AutoTorchPlacement() {
    }

    public static void tryPlace(Minecraft client, AutoTorchSettings settings) {
        if (!settings.enabled() || client.player == null || client.level == null || client.gameMode == null) {
            return;
        }
        var offhand = client.player.getOffhandItem();
        if (!offhand.is(Items.TORCH) && !offhand.is(Items.SOUL_TORCH)) {
            return;
        }
        BlockPos pos = client.player.blockPosition();
        int blockLight = client.level.getBrightness(LightLayer.BLOCK, pos);
        boolean hasFluid = !client.level.getBlockState(pos).getFluidState().isEmpty();
        boolean hasSupport = Block.canSupportCenter(client.level, pos.below(), Direction.UP);
        if (TorchPlacementPolicy.shouldPlace(settings, blockLight, hasFluid, hasSupport)) {
            offHandRightClickBlock(client, settings.accuratePlacement(), pos);
        }
    }

    private static void offHandRightClickBlock(Minecraft client, boolean accuratePlacement, BlockPos pos) {
        Vec3 vec3 = Vec3.atBottomCenterOf(pos);
        if (accuratePlacement) {
            ServerboundMovePlayerPacket.Rot packet = new ServerboundMovePlayerPacket.Rot(client.player.getYRot(), 90.0F, true, false);
            client.player.connection.send(packet);
        }
        client.gameMode.useItemOn(client.player, InteractionHand.OFF_HAND, new BlockHitResult(vec3, Direction.DOWN, pos, false));
        client.gameMode.useItem(client.player, InteractionHand.OFF_HAND);
    }

}
