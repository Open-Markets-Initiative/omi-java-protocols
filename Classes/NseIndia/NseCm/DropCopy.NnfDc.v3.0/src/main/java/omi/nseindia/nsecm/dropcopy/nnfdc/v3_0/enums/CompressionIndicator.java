package omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums;

import java.util.Optional;

/**
 * Whether the message buffer behind this header is Lz4 compressed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CompressionIndicator {

    /**
     * No compression done
     */
    NO_COMPRESSION_DONE('0', "No compression done"),

    /**
     * Data is compressed
     */
    DATA_IS_COMPRESSED('1', "Data is compressed");

    private final char wire;

    private final String description;

    CompressionIndicator(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<CompressionIndicator> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NO_COMPRESSION_DONE);
            case '1' -> Optional.of(DATA_IS_COMPRESSED);
            default -> Optional.empty();
        };
    }
}
