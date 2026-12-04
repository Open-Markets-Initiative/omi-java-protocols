package omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.enums;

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
     * Contains information on any BMV accepted transaction.
     */
    CAPITAL_TRADES_MESSAGE((short) 80),

    /**
     * Sent during any auction type (Opening, Continuous, Volatility and Intraday) and only on instruments where there is already a virtual match or pre-allocation.
     */
    PROBABLE_ALLOCATION_PRICE_MESSAGE((short) 50),

    /**
     * Sent at the moment one of the Continuous, Volatility or SIC auctions is generated.
     */
    CONTINUOUS_AUCTIONS_BEGINNING_MESSAGE((short) 51),

    /**
     * Generated when an instrument enters a posture in the hidden electronic Middle Price book.
     */
    MIDDLE_PRICE_EXISTING_QUOTES_MESSAGE((short) 53),

    /**
     * Sent whenever there is a debt or capital instrument placement.
     */
    REGISTRY_OPERATIONS_MESSAGE((short) 90),

    /**
     * Contains any mutual funds operation realized.
     */
    MUTUAL_FUND_TRADES_MESSAGE((short) 89),

    /**
     * Message sent every half hour during trading session, informing general tradability by instrument.
     */
    TRADABILITY_MESSAGE((short) 69),

    /**
     * When an operation has been pre-assigned to the at closing and average day Price electronic books, a virtual trade message is sent, where also notifying of this operation.
     */
    VIRTUAL_TRADES_MESSAGE((short) 86),

    /**
     * The moment an order is being accepted by the BMV central system; this message is diffused to the corresponding media.
     */
    ORDER_ADDITION_MESSAGE((short) 65),

    /**
     * The message is disseminated at the time there is a matching or closing in BMV’s electronic system.
     */
    EXECUTION_OF_ORDERS_MESSAGE((short) 67),

    /**
     * This message fully eliminates the order from the trading floor.
     */
    ORDER_CANCELLATION_MESSAGE((short) 68),

    /**
     * Message sent when the order changes one of its data, the system allocates to it a new priority in the electronic book, the order to be replaced is identified with the original Instrument, Date and Number, the new allocation of priority in the electronic book appears in the New Date and Number fields.
     */
    ORDER_CHANGE_MESSAGE((short) 70);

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
