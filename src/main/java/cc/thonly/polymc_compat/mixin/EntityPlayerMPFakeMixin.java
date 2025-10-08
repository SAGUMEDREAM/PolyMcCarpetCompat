package cc.thonly.polymc_compat.mixin;

import carpet.patches.EntityPlayerMPFake;
import carpet.patches.FakeClientConnection;
import com.mojang.authlib.GameProfile;
import io.github.theepicblock.polymc.api.misc.PolyMapProvider;
import io.github.theepicblock.polymc.impl.NOPPolyMap;
import io.github.theepicblock.polymc.mixins.SCNetworkHandlerAccessor;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FakeClientConnection.class)
public abstract class EntityPlayerMPFakeMixin extends ClientConnection {


    public EntityPlayerMPFakeMixin(NetworkSide side) {
        super(side);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    public void initPolyMap(NetworkSide p, CallbackInfo ci) {
        FakeClientConnection connection = (FakeClientConnection) (Object)this;
        PolyMapProvider polyMapProvider = (PolyMapProvider) connection;
        polyMapProvider.setPolyMap(NOPPolyMap.INSTANCE);
    }

}
