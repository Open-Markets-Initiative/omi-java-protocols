package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates delivery method, and a client reads it to determine whether the packet is ZliB compressed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DeliveryFlag {

    /**
     * Real Time message (Uncompressed)
     */
    REAL_TIME_MESSAGE_UNCOMPRESSED((short) 0, "Real Time message (Uncompressed)"),

    /**
     * Retransmission message (Uncompressed)
     */
    RETRANSMISSION_MESSAGE_UNCOMPRESSED((short) 2, "Retransmission message (Uncompressed)"),

    /**
     * Real Time message (ZliB Compressed)
     */
    REAL_TIME_MESSAGE_ZLIB_COMPRESSED((short) 16, "Real Time message (ZliB Compressed)"),

    /**
     * Refresh message (ZliB Compressed)
     */
    REFRESH_MESSAGE_ZLIB_COMPRESSED((short) 17, "Refresh message (ZliB Compressed)"),

    /**
     * Retransmission message (Compressed)
     */
    RETRANSMISSION_MESSAGE_COMPRESSED((short) 18, "Retransmission message (Compressed)");

    private final short wire;

    private final String description;

    DeliveryFlag(short wire, String description) {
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
    public static Optional<DeliveryFlag> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(REAL_TIME_MESSAGE_UNCOMPRESSED);
            case 2 -> Optional.of(RETRANSMISSION_MESSAGE_UNCOMPRESSED);
            case 16 -> Optional.of(REAL_TIME_MESSAGE_ZLIB_COMPRESSED);
            case 17 -> Optional.of(REFRESH_MESSAGE_ZLIB_COMPRESSED);
            case 18 -> Optional.of(RETRANSMISSION_MESSAGE_COMPRESSED);
            default -> Optional.empty();
        };
    }
}
