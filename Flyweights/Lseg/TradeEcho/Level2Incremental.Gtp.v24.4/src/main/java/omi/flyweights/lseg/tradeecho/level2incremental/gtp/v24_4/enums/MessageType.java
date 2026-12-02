package omi.flyweights.lseg.tradeecho.level2incremental.gtp.v24_4.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Session transition is advertised via one system event message for all instruments allocated to the same multicast channel
     */
    SYSTEM_EVENT_MESSAGE((short) 83),

    /**
     * Used to disseminate a common and limited set of data for all configured instrument types (except strategy instruments) on the real time channels
     */
    INSTRUMENT_DIRECTORY_MESSAGE((short) 112),

    /**
     * A specific instrument be subject to individual status change
     */
    INSTRUMENT_STATUS_MESSAGE((short) 72),

    /**
     * Sent to instruct recipients to delete an order from the retrospective order book
     */
    ORDER_DELETE_MESSAGE((short) 68),

    /**
     * Sent to instruct recipients to remove all orders from the order book for the specified instrument
     */
    ORDER_BOOK_CLEAR_MESSAGE((short) 121),

    /**
     * Publishing systematic internaliser quotes
     */
    SYSTEMATIC_INTERNALISER_QUOTES_MESSAGE((short) 71);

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
