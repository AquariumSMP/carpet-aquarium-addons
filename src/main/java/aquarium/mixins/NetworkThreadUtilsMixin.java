package aquarium.mixins;

import aquarium.PacketErrorFilter;
import net.minecraft.network.NetworkThreadUtils;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(NetworkThreadUtils.class)
public class NetworkThreadUtilsMixin
{
    // method_11072 is the lambda in forceMainThread that catches and logs packet errors
    @Redirect(
            method = "method_11072",
            at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;error(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", remap = false)
    )
    private static void skipSculkSensorPhaseError(Logger logger, String format, Object packet, Object error)
    {
        if (error instanceof Throwable throwable && PacketErrorFilter.shouldHide(throwable))
        {
            return;
        }
        logger.error(format, packet, error);
    }
}
