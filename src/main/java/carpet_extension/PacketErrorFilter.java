package carpet_extension;

public class PacketErrorFilter
{
    public static boolean shouldHide(Object error)
    {
        return ExampleSimpleSettings.suppressSculkSensorPacketError
                && error instanceof IllegalArgumentException e
                && e.getMessage() != null
                && e.getMessage().startsWith("Cannot get property ")
                && e.getMessage().contains("name=sculk_sensor_phase,");
    }
}
