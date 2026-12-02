package omi.flyweights.miax.onyxfutures.depthofmarket.mach.v1_0_b.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * used to disseminate all Simple Instruments traded on MIAX FuturesOnyx for the current trading session
     */
    SIMPLE_INSTRUMENT_DEFINITION_MESSAGE((short) 1),

    /**
     * Used to disseminate all Complex Instruments traded on MIAX Futures Onyx for the current trading session
     */
    COMPLEX_INSTRUMENT_DEFINITION_MESSAGE((short) 2),

    /**
     * System State Message
     */
    SYSTEM_STATE_MESSAGE((short) 3),

    /**
     * Used to notify firms of changes to the trading status of a particular Simple or Complex instrument
     */
    INSTRUMENT_TRADING_STATUS_NOTIFICATION_MESSAGE((short) 4),

    /**
     * used to publish Anticipated Opening Price Messages for each Simple Instrument and Complex Instrument before the start of trading
     */
    ANTICIPATED_OPENING_PRICE_MESSAGE((short) 5),

    /**
     * Used to publish a Settlement Price Update and will be disseminated for each Simple Instrument as the Settlement Price is calculated for the Futures Instrument
     */
    SETTLEMENT_PRICE_UPDATE_MESSAGE((short) 6),

    /**
     * Used to publish an Open Interest Update for each Simple Instrument once after the end of the last Trading Session
     */
    OPEN_INTEREST_UPDATE_MESSAGE((short) 7),

    /**
     * used to publish a Total Volume Update for each Simple Instrument at the end of the last Trading Session
     */
    TOTAL_VOLUME_UPDATE_MESSAGE((short) 8),

    /**
     * Used to indicate that the MIAX Futures Onyx book for a Simple or Complex instrument has been cleared of all orders
     */
    INSTRUMENT_CLEAR_MESSAGE((short) 9),

    /**
     * Used when an order is added to the MIAX Futures Onyx book
     */
    ADD_ORDER_MESSAGE((short) 10),

    /**
     * Modify Order Message
     */
    MODIFY_ORDER_MESSAGE((short) 11),

    /**
     * used to indicate that an order has been removed from the MIAX Futures Onyx book
     */
    DELETE_ORDER_MESSAGE((short) 12),

    /**
     * Used when a Simple or Complex order on the book executes in whole or in part
     */
    ORDER_EXECUTION_MESSAGE((short) 13),

    /**
     * used to publish cancellation of a Simple Instrument trade which was previously published via an Order Execution Message
     */
    TRADE_CANCEL_MESSAGE((short) 14);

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
