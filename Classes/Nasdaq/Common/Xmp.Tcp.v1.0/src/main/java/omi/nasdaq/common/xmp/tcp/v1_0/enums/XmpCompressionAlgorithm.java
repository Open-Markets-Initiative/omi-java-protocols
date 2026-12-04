package omi.nasdaq.common.xmp.tcp.v1_0.enums;

import java.util.Optional;

/**
 * Compression algorithm, specified once before application logon
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum XmpCompressionAlgorithm {

    /**
     * No compression
     */
    NONE((short) 0, "No compression"),

    /**
     * Compression with LZ1, an optimized LZ77 variant
     */
    LZ_1((short) 1, "Compression with LZ1, an optimized LZ77 variant");

    private final short wire;

    private final String description;

    XmpCompressionAlgorithm(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<XmpCompressionAlgorithm> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NONE);
            case 1 -> Optional.of(LZ_1);
            default -> Optional.empty();
        };
    }
}
