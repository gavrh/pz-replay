package com.gavrh.pzreplay;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

public final class WorldMods {
    public static final String FILE_NAME = "mods.txt";

    private WorldMods() {}

    public static String text(List<String> mods, List<String> maps) {
        StringBuilder builder = new StringBuilder();
        builder.append("VERSION = 1,\n\n");
        appendBlock(builder, "mods", "mod", mods);
        builder.append('\n');
        appendBlock(builder, "maps", "map", maps);
        return builder.toString();
    }

    public static void write(Path context, List<String> mods, List<String> maps) throws IOException {
        ReplayFiles.writeAtomically(context.resolve(FILE_NAME), text(mods, maps).getBytes(StandardCharsets.UTF_8));
    }

    private static void appendBlock(StringBuilder builder, String block, String key, List<String> values) {
        builder.append(block).append("\n{\n");
        if (values != null) {
            for (String value : values) {
                builder.append("    ").append(key).append(" = ").append(value).append(",\n");
            }
        }
        builder.append("}\n");
    }
}
