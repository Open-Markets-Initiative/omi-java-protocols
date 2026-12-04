package omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.enums;

import java.util.Optional;

/**
 * Source Id of the Business message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SourceId {

    /**
     * “0” for non-source-related.
     */
    NON_SOURCE_RELATED('0', "\u201C0\u201D for non-source-related."),

    /**
     * Q for TSX
     */
    TSX('Q', "Q for TSX"),

    /**
     * V for TSX Venture
     */
    TSX_VENTURE('V', "V for TSX Venture"),

    /**
     * A for Alpha
     */
    ALPHA('A', "A for Alpha");

    private final char wire;

    private final String description;

    SourceId(char wire, String description) {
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
    public static Optional<SourceId> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NON_SOURCE_RELATED);
            case 'Q' -> Optional.of(TSX);
            case 'V' -> Optional.of(TSX_VENTURE);
            case 'A' -> Optional.of(ALPHA);
            default -> Optional.empty();
        };
    }
}
