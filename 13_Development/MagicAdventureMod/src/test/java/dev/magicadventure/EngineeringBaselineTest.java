package dev.magicadventure;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/** Engineering packaging contract, not a gameplay acceptance suite. */
final class EngineeringBaselineTest {
    @Test
    void expandedMetadataIsUsableAndHonest() throws IOException {
        try (var input = getClass().getResourceAsStream("/META-INF/neoforge.mods.toml")) {
            assertNotNull(input, "processed NeoForge metadata must be on the classpath");
            String metadata = new String(input.readAllBytes(), StandardCharsets.UTF_8);
            String quote = Character.toString(34);
            assertAll(
                    () -> assertFalse(metadata.contains("${"), "no unresolved build placeholders"),
                    () -> assertTrue(metadata.contains("modId=" + quote + "magicadventure" + quote)),
                    () -> assertTrue(metadata.contains("displayName=" + quote + "MagicAdventure" + quote)),
                    () -> assertTrue(metadata.contains("0.1.0-dev")),
                    () -> assertTrue(metadata.contains("LicenseRef-MagicAdventure-Pending")),
                    () -> assertFalse(metadata.contains("examplemod")),
                    () -> assertFalse(metadata.contains("YourName")));
        }
    }

    @Test
    void bootstrapBytecodeTargetsJava21WithoutClientTypes() throws IOException {
        try (var input = getClass().getResourceAsStream("/dev/magicadventure/MagicAdventure.class")) {
            assertNotNull(input, "bootstrap must be compiled");
            byte[] bytes = input.readAllBytes();
            assertEquals(65, (Byte.toUnsignedInt(bytes[6]) << 8) | Byte.toUnsignedInt(bytes[7]));
            assertFalse(new String(bytes, StandardCharsets.ISO_8859_1).contains("net/minecraft/client/"));
        }
    }

    @Test
    void failureSignalFixture() {
        assumeTrue(Boolean.getBoolean("magicadventure.fixture.forceFailure"), "only run by verifyFailureSignal");
        fail("INTENTIONAL_P10_B1_FAILURE_SIGNAL: Gradle must return nonzero");
    }
}
