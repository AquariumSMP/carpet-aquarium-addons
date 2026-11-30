package aquarium;

import carpet.settings.Rule;

public class AquariumSettings
{
    @Rule(desc = "Hides the sculk_sensor_phase packet error from the console and log", category = {"AQUARIUM"})
    public static boolean suppressSculkSensorPacketError = false;
}
