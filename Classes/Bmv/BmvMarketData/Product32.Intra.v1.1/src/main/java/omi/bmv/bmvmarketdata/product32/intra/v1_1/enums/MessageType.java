package omi.bmv.bmvmarketdata.product32.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Transaction cost analysis benchmark.
     */
    EFFECTIVE_SPREAD_MESSAGE((short) 61, "Transaction cost analysis benchmark."),

    /**
     * Quality of the quoted spread throughout the session.
     */
    SPREAD_QUALITY_MESSAGE((short) 123, "Quality of the quoted spread throughout the session."),

    /**
     * Measures time proportion that a stock Exchange maintains the best bid and (or) ask throughout the session.
     */
    PRICE_LEADERBOARD_MESSAGE((short) 64, "Measures time proportion that a stock Exchange maintains the best bid and (or) ask throughout the session."),

    /**
     * Time proportion in which an Exchange maintains quotes on both sides, bid and ask.
     */
    QUOTES_QUALITY_MESSAGE((short) 124, "Time proportion in which an Exchange maintains quotes on both sides, bid and ask.");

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
            case 61 -> Optional.of(EFFECTIVE_SPREAD_MESSAGE);
            case 123 -> Optional.of(SPREAD_QUALITY_MESSAGE);
            case 64 -> Optional.of(PRICE_LEADERBOARD_MESSAGE);
            case 124 -> Optional.of(QUOTES_QUALITY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
