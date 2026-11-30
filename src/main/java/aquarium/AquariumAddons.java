package aquarium;

import carpet.CarpetExtension;
import carpet.CarpetServer;

public class AquariumAddons implements CarpetExtension
{
    public static void noop() { }
    static
    {
        CarpetServer.manageExtension(new AquariumAddons());
    }

    @Override
    public void onGameStarted()
    {
        CarpetServer.settingsManager.parseSettingsClass(AquariumSettings.class);
    }
}
