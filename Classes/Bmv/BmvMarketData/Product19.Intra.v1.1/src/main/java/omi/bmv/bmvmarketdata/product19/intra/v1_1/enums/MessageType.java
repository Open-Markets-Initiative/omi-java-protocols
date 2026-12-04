package omi.bmv.bmvmarketdata.product19.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The system of events message is used to inform that an event has occurred, which needs to be of public domain.
     */
    EVENTS_SYSTEM_MESSAGE((short) 83, "The system of events message is used to inform that an event has occurred, which needs to be of public domain."),

    /**
     * This message is sent when a transaction is cancelled from the BMV system.
     */
    TRADE_CANCELLATION_MESSAGE((short) 72, "This message is sent when a transaction is cancelled from the BMV system."),

    /**
     * All instruments are in a certain status before and during trading session.
     */
    STATUS_CHANGES_MESSAGE((short) 52, "All instruments are in a certain status before and during trading session."),

    /**
     * For equities market, this message will be sent for each operation containing weighted average price per instrument generated within WAP calculation period (last 20 minutes of trading).
     */
    WEIGHTED_AVERAGE_PRICE_SETTLEMENT_PRICES_MESSAGE((short) 77, "For equities market, this message will be sent for each operation containing weighted average price per instrument generated within WAP calculation period (last 20 minutes of trading)."),

    /**
     * Market depth: up to 20 best buy or sale price levels (10 on the derivatives groups 7, 8 and 19), as many as Purchase or sale levels.
     */
    DEPTH_MESSAGE((short) 49, "Market depth: up to 20 best buy or sale price levels (10 on the derivatives groups 7, 8 and 19), as many as Purchase or sale levels."),

    /**
     * Open Interest
     */
    OPEN_INTEREST_MESSAGE((short) 73, "Open Interest"),

    /**
     * Contains information on any MexDer accepted transaction.
     */
    DERIVATIVES_MARKET_TRADES_MESSAGE((short) 81, "Contains information on any MexDer accepted transaction."),

    /**
     * Update message from derivatives statistics sent each time there is an update on the trading floor at any level price.
     */
    STATISTICS_OF_INSTRUMENTS_MESSAGE((short) 82, "Update message from derivatives statistics sent each time there is an update on the trading floor at any level price.");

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
            case 83 -> Optional.of(EVENTS_SYSTEM_MESSAGE);
            case 72 -> Optional.of(TRADE_CANCELLATION_MESSAGE);
            case 52 -> Optional.of(STATUS_CHANGES_MESSAGE);
            case 77 -> Optional.of(WEIGHTED_AVERAGE_PRICE_SETTLEMENT_PRICES_MESSAGE);
            case 49 -> Optional.of(DEPTH_MESSAGE);
            case 73 -> Optional.of(OPEN_INTEREST_MESSAGE);
            case 81 -> Optional.of(DERIVATIVES_MARKET_TRADES_MESSAGE);
            case 82 -> Optional.of(STATISTICS_OF_INSTRUMENTS_MESSAGE);
            default -> Optional.empty();
        };
    }
}
