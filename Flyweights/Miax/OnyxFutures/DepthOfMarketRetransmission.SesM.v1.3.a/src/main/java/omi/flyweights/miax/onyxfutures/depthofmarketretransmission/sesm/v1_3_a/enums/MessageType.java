package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Simple Instrument Definition
     */
    SIMPLE_INSTRUMENT_DEFINITION_MESSAGE((short) 1),

    /**
     * Complex Instrument Definition
     */
    COMPLEX_INSTRUMENT_DEFINITION_MESSAGE((short) 17),

    /**
     * Complex Instrument Definition (deprecated)
     */
    COMPLEX_INSTRUMENT_DEFINITION_DEPRECATED_MESSAGE((short) 2),

    /**
     * System State
     */
    SYSTEM_STATE_MESSAGE((short) 3),

    /**
     * Instrument Trading Status Notification
     */
    INSTRUMENT_TRADING_STATUS_NOTIFICATION_MESSAGE((short) 4),

    /**
     * Anticipated Opening Price
     */
    ANTICIPATED_OPENING_PRICE_MESSAGE((short) 5),

    /**
     * Settlement Price Update
     */
    SETTLEMENT_PRICE_UPDATE_MESSAGE((short) 6),

    /**
     * Open Interest Update
     */
    OPEN_INTEREST_UPDATE_MESSAGE((short) 7),

    /**
     * Total Volume Update
     */
    TOTAL_VOLUME_UPDATE_MESSAGE((short) 8),

    /**
     * Instrument Clear Message
     */
    INSTRUMENT_CLEAR_MESSAGE((short) 9),

    /**
     * Add Order Message
     */
    ADD_ORDER_MESSAGE((short) 10),

    /**
     * Modify Order Message
     */
    MODIFY_ORDER_MESSAGE((short) 11),

    /**
     * Delete Order Message
     */
    DELETE_ORDER_MESSAGE((short) 12),

    /**
     * Order Execution Message
     */
    ORDER_EXECUTION_MESSAGE((short) 13),

    /**
     * Trade Cancel Message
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
