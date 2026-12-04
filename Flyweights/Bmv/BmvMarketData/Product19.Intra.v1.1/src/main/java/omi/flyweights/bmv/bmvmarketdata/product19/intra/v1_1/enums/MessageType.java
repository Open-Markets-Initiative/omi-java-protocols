package omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.enums;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The system of events message is used to inform that an event has occurred, which needs to be of public domain.
     */
    EVENTS_SYSTEM_MESSAGE((short) 83),

    /**
     * This message is sent when a transaction is cancelled from the BMV system.
     */
    TRADE_CANCELLATION_MESSAGE((short) 72),

    /**
     * All instruments are in a certain status before and during trading session.
     */
    STATUS_CHANGES_MESSAGE((short) 52),

    /**
     * For equities market, this message will be sent for each operation containing weighted average price per instrument generated within WAP calculation period (last 20 minutes of trading).
     */
    WEIGHTED_AVERAGE_PRICE_SETTLEMENT_PRICES_MESSAGE((short) 77),

    /**
     * Market depth: up to 20 best buy or sale price levels (10 on the derivatives groups 7, 8 and 19), as many as Purchase or sale levels.
     */
    DEPTH_MESSAGE((short) 49),

    /**
     * Open Interest
     */
    OPEN_INTEREST_MESSAGE((short) 73),

    /**
     * Contains information on any MexDer accepted transaction.
     */
    DERIVATIVES_MARKET_TRADES_MESSAGE((short) 81),

    /**
     * Update message from derivatives statistics sent each time there is an update on the trading floor at any level price.
     */
    STATISTICS_OF_INSTRUMENTS_MESSAGE((short) 82);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
