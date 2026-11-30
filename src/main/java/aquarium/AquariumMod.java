package aquarium;

import net.fabricmc.api.ModInitializer;

public class AquariumMod implements ModInitializer {
    @Override
    public void onInitialize() {
        AquariumAddons.noop(); // fuerza ejecución del bloque estático
    }
}
