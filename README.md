# Aquarium Carpet Addons

[![build](https://github.com/AquariumSMP/carpet-aquarium-addons/actions/workflows/build.yml/badge.svg)](https://github.com/AquariumSMP/carpet-aquarium-addons/actions/workflows/build.yml)

Extensión de [Carpet](https://github.com/gnembon/fabric-carpet) para Minecraft 1.20.1, hecha para AquariumSMP.

## Instalación

Requiere Fabric Loader 0.14.21 o superior, Carpet `1.20-1.4.112+v230608` (compatible con 1.20.1) y Java 17. No necesita Fabric API.

Copia el jar del mod y el de Carpet a la carpeta `mods/` del servidor y reinícialo. No uses el jar que termina en `-sources`.

## Reglas

### `suppressSculkSensorPacketError`

Oculta en la consola y en el log este error, junto con su stack trace:

```
Failed to handle packet ..., suppressing error
java.lang.IllegalArgumentException: Cannot get property ...{name=sculk_sensor_phase, ...} as it does not exist in Block{...}
```

Se aplica a cualquier bloque que aparezca en el mensaje. También lo oculta si otro mod lo envuelve en otro error, como hace Carpet TIS Addition con `yeetUpdateSuppressionCrash`. No oculta los avisos propios de TIS. Los demás errores se siguen mostrando. **Solo oculta el mensaje:** no corrige la causa y el paquete sigue fallando.

- Tipo: `boolean`
- Valor por defecto: `false`
- Categoría: `AQUARIUM`

Para activarla hasta el próximo reinicio:

```
/carpet suppressSculkSensorPacketError true
```

Para activarla y guardarla en el `carpet.conf` del mundo:

```
/carpet setDefault suppressSculkSensorPacketError true
```

## Desarrollo

Requiere JDK 17.

```
./gradlew build   # compila, ejecuta los tests y genera el jar en build/libs/
./gradlew test    # solo ejecuta los tests
./gradlew test --tests aquarium.PacketErrorFilterTest.hidesRealMinecraftError
```

GitHub Actions compila el mod y ejecuta los tests en cada push y pull request. Los jars quedan como artefacto de cada ejecución correcta.

Los tests comprueban el filtro con el error real de Minecraft, pero no aplican el mixin ni arrancan un servidor.

## Licencia

[CC0-1.0](LICENSE). Basado en [fabric-carpet-extension-example-mod](https://github.com/gnembon/fabric-carpet-extension-example-mod).
