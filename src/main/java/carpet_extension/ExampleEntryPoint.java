package carpet_extension;

import net.fabricmc.api.ModInitializer;

public class ExampleEntryPoint implements ModInitializer {
    @Override
    public void onInitialize() {
        ExampleExtension.noop(); // fuerza ejecución del bloque estático
    }
}
