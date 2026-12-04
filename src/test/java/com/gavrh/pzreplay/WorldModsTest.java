package com.gavrh.pzreplay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class WorldModsTest {
    @TempDir
    Path tempDir;

    @Test
    void writesModsAndMapsInEngineOrder() {
        String text = WorldMods.text(
                List.of("ZombieBuddy", "pz-replay", "pz-replay-test-harness"), List.of("Muldraugh", "WestPoint"));

        assertEquals(
                "VERSION = 1,\n\n"
                        + "mods\n"
                        + "{\n"
                        + "    mod = ZombieBuddy,\n"
                        + "    mod = pz-replay,\n"
                        + "    mod = pz-replay-test-harness,\n"
                        + "}\n"
                        + "\n"
                        + "maps\n"
                        + "{\n"
                        + "    map = Muldraugh,\n"
                        + "    map = WestPoint,\n"
                        + "}\n",
                text);
    }

    @Test
    void writesAValidEmptyFileForNoActiveMods() {
        String text = WorldMods.text(List.of(), List.of());

        assertEquals("VERSION = 1,\n\nmods\n{\n}\n\nmaps\n{\n}\n", text);
    }

    @Test
    void writesActiveModsAndMapsIntoTheContext() throws Exception {
        WorldMods.write(tempDir, List.of("ZombieBuddy", "pz-replay"), List.of("Muldraugh"));

        String text = Files.readString(tempDir.resolve(WorldMods.FILE_NAME));
        assertTrue(text.contains("mod = ZombieBuddy"));
        assertTrue(text.contains("mod = pz-replay"));
        assertTrue(text.contains("map = Muldraugh"));
    }
}
