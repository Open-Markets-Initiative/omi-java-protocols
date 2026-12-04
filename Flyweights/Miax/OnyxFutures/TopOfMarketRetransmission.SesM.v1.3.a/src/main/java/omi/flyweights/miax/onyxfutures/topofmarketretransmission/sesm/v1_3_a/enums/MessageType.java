package omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.enums;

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
     * Top of Market (Best Bid and Offer) Message
     */
    BEST_BID_AND_OFFER_MESSAGE((short) 15),

    /**
     * Last Sale (Trade) Message
     */
    LAST_SALE_MESSAGE((short) 16),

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
