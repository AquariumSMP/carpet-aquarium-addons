package aquarium;

import com.google.common.collect.ImmutableMap;
import net.minecraft.block.enums.SculkSensorPhase;
import net.minecraft.state.State;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Property;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PacketErrorFilterTest
{
    private static final Property<?> SCULK_SENSOR_PHASE =
            EnumProperty.of("sculk_sensor_phase", SculkSensorPhase.class);

    // Minecraft's real State code, without the registries: those need Fabric Loader
    private static class EmptyState extends State<String, EmptyState>
    {
        EmptyState()
        {
            super("Block{minecraft:trapped_chest}", ImmutableMap.of(), null);
        }
    }

    @BeforeEach
    void enableRule()
    {
        AquariumSettings.suppressSculkSensorPacketError = true;
    }

    @AfterEach
    void disableRule()
    {
        AquariumSettings.suppressSculkSensorPacketError = false;
    }

    private static IllegalArgumentException missingProperty(Property<?> property)
    {
        return assertThrows(IllegalArgumentException.class,
                () -> new EmptyState().get(property));
    }

    @Test
    void hidesRealMinecraftError()
    {
        assertTrue(PacketErrorFilter.shouldHide(missingProperty(SCULK_SENSOR_PHASE)));
    }

    @Test
    void hidesProductionMessage()
    {
        assertTrue(PacketErrorFilter.shouldHide(new IllegalArgumentException(
                "Cannot get property class_2754{name=sculk_sensor_phase, clazz=class net.minecraft.class_5705, "
                        + "values=[inactive, active, cooldown]} as it does not exist in Block{minecraft:trapped_chest}")));
    }

    // Same constructor call as Carpet TIS Addition's IllegalArgumentSuppression (yeetUpdateSuppressionCrash)
    @Test
    void hidesErrorWrappedByTisAddition()
    {
        assertTrue(PacketErrorFilter.shouldHide(
                new IllegalArgumentException(missingProperty(SCULK_SENSOR_PHASE))));
    }

    @Test
    void showsOtherWrappedErrors()
    {
        assertFalse(PacketErrorFilter.shouldHide(
                new IllegalArgumentException(missingProperty(IntProperty.of("power", 0, 15)))));
    }

    @Test
    void showsErrorWhenRuleIsOff()
    {
        AquariumSettings.suppressSculkSensorPacketError = false;
        assertFalse(PacketErrorFilter.shouldHide(missingProperty(SCULK_SENSOR_PHASE)));
    }

    @Test
    void showsOtherErrors()
    {
        assertFalse(PacketErrorFilter.shouldHide(missingProperty(IntProperty.of("power", 0, 15))));
        assertFalse(PacketErrorFilter.shouldHide(new IllegalArgumentException()));
        assertFalse(PacketErrorFilter.shouldHide(
                new IllegalStateException(missingProperty(SCULK_SENSOR_PHASE).getMessage())));
        assertFalse(PacketErrorFilter.shouldHide(null));
    }
}
