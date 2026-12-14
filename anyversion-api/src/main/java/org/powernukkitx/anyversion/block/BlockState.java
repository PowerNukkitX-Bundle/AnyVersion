package org.powernukkitx.anyversion.block;

import org.cloudburstmc.nbt.NBTOutputStream;
import org.cloudburstmc.nbt.NbtMap;
import org.cloudburstmc.nbt.NbtMapBuilder;
import org.cloudburstmc.nbt.NbtUtils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Map;
import java.util.TreeMap;

/**
 * A block state the way the network sees it: an identifier plus its serialized states.
 * Booleans are stored as bytes, ints as ints and enums as strings, so the hash matches the vanilla network hash.
 *
 * @author xRookieFight
 * @since 2.9.0
 */
public final class BlockState {

    public static final String UNKNOWN = "minecraft:unknown";

    private static final int FNV1_32_INIT = 0x811c9dc5;
    private static final int FNV1_PRIME_32 = 0x01000193;

    private final String identifier;
    private final NbtMap states;
    private int hash;
    private boolean hashed;

    private BlockState(String identifier, NbtMap states) {
        this.identifier = identifier;
        this.states = states;
    }

    public static BlockState of(String identifier) {
        return new BlockState(identifier, NbtMap.EMPTY);
    }

    public static BlockState of(String identifier, Map<String, ?> states) {
        return new BlockState(identifier, NbtMap.fromMap(new TreeMap<>(states)));
    }

    public String identifier() {
        return identifier;
    }

    public NbtMap states() {
        return states;
    }

    public boolean has(String name) {
        return states.containsKey(name);
    }

    public String getString(String name) {
        return states.getString(name);
    }

    public int getInt(String name) {
        return states.getInt(name);
    }

    public boolean getBoolean(String name) {
        return states.getByte(name) != 0;
    }

    public BlockState withIdentifier(String identifier) {
        return new BlockState(identifier, states);
    }

    public BlockState with(String name, String value) {
        return with0(name, value);
    }

    public BlockState with(String name, int value) {
        return with0(name, value);
    }

    public BlockState with(String name, boolean value) {
        return with0(name, (byte) (value ? 1 : 0));
    }

    /**
     * Copies the raw values of the named states from another state, keeping their serialized types.
     */
    public BlockState copy(BlockState from, String... names) {
        TreeMap<String, Object> copy = new TreeMap<>(states);
        for (String name : names) {
            Object value = from.states.get(name);
            if (value != null) copy.put(name, value);
        }
        return new BlockState(identifier, NbtMap.fromMap(copy));
    }

    public BlockState without(String name) {
        if (!states.containsKey(name)) return this;
        NbtMapBuilder builder = states.toBuilder();
        builder.remove(name);
        return new BlockState(identifier, builder.build());
    }

    private BlockState with0(String name, Object value) {
        TreeMap<String, Object> copy = new TreeMap<>(states);
        copy.put(name, value);
        return new BlockState(identifier, NbtMap.fromMap(copy));
    }

    /**
     * The tag sent in block definitions, with the given block state version.
     */
    public NbtMap tag(int version) {
        return NbtMap.builder()
                .putString("name", identifier)
                .putCompound("states", states)
                .putInt("version", version)
                .build();
    }

    public int hash() {
        if (!hashed) {
            hash = computeHash();
            hashed = true;
        }
        return hash;
    }

    private int computeHash() {
        // unknown never gets hashed, -2 is the special value PNX uses for it too
        if (identifier.equals(UNKNOWN)) {
            return -2;
        }
        NbtMap tag = NbtMap.builder()
                .putString("name", identifier)
                .putCompound("states", states)
                .build();
        try (ByteArrayOutputStream bytes = new ByteArrayOutputStream();
             NBTOutputStream out = NbtUtils.createWriterLE(bytes)) {
            out.writeTag(tag);
            out.close();
            int hash = FNV1_32_INIT;
            for (byte b : bytes.toByteArray()) {
                hash ^= (b & 0xff);
                hash *= FNV1_PRIME_32;
            }
            return hash;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof BlockState other && identifier.equals(other.identifier) && states.equals(other.states);
    }

    @Override
    public int hashCode() {
        return 31 * identifier.hashCode() + states.hashCode();
    }

    @Override
    public String toString() {
        return identifier + states;
    }
}
