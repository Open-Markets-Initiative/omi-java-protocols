package omi.bmv.bmvmarketdata.product33.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Market share summary of the stock exchanges.
     */
    BIG_PICTURE_MESSAGE((short) 39, "Market share summary of the stock exchanges."),

    /**
     * Transaction cost analysis benchmark.
     */
    EFFECTIVE_SPREAD_MESSAGE((short) 61, "Transaction cost analysis benchmark."),

    /**
     * Quality of the quoted spread throughout the session.
     */
    SPREAD_QUALITY_MESSAGE((short) 123, "Quality of the quoted spread throughout the session."),

    /**
     * Evolution of the simple spread throughout the session.
     */
    SPREAD_MESSAGE((short) 59, "Evolution of the simple spread throughout the session.");

    private final short wire;

    private final String description;

    MessageType(short wire, String description) {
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
    public static Optional<MessageType> fromWire(short wire) {
        return switch (wire) {
            case 39 -> Optional.of(BIG_PICTURE_MESSAGE);
            case 61 -> Optional.of(EFFECTIVE_SPREAD_MESSAGE);
            case 123 -> Optional.of(SPREAD_QUALITY_MESSAGE);
            case 59 -> Optional.of(SPREAD_MESSAGE);
            default -> Optional.empty();
        };
    }
}
