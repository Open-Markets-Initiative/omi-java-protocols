package omi.bmv.bmvmarketdata.product34.intra.v1_1.enums;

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
     * Trading statistics by trade.
     */
    BENCHMARK_TRADE_MESSAGE((short) 58, "Trading statistics by trade."),

    /**
     * Trading performance evolution per hour.
     */
    HOUR_TRACKER_MESSAGE((short) 47, "Trading performance evolution per hour."),

    /**
     * Message to trade ratio conversion.
     */
    MESSAGE_RATIO_MESSAGE((short) 125, "Message to trade ratio conversion.");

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
            case 58 -> Optional.of(BENCHMARK_TRADE_MESSAGE);
            case 47 -> Optional.of(HOUR_TRACKER_MESSAGE);
            case 125 -> Optional.of(MESSAGE_RATIO_MESSAGE);
            default -> Optional.empty();
        };
    }
}
