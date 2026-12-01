package aquarium;

public class PacketErrorFilter
{
    public static boolean shouldHide(Throwable error)
    {
        if (!AquariumSettings.suppressSculkSensorPacketError)
        {
            return false;
        }
        // Other mods may wrap the error, e.g. Carpet TIS Addition with yeetUpdateSuppressionCrash on
        for (Throwable cause = error; cause != null; cause = cause.getCause())
        {
            if (isSculkSensorPhaseError(cause))
            {
                return true;
            }
        }
        return false;
    }

    private static boolean isSculkSensorPhaseError(Throwable error)
    {
        return error instanceof IllegalArgumentException
                && error.getMessage() != null
                && error.getMessage().startsWith("Cannot get property ")
                && error.getMessage().contains("name=sculk_sensor_phase,");
    }
}
