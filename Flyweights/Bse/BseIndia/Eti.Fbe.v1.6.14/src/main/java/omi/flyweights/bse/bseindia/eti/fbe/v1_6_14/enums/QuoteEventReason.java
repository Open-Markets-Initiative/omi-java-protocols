package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the QuoteEventReason values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteEventReason {

    /**
     * Pending Cancellation Executed
     */
    PENDING_CANCELLATION_EXECUTED((short) 14),

    /**
     * Invalid Price
     */
    INVALID_PRICE((short) 15),

    /**
     * Self Trade Quote Deleted
     */
    SELF_TRADE_QUOTE_DELETED((short) 16),

    /**
     * Reverse Trade Quote Deleted
     */
    REVERSE_TRADE_QUOTE_DELETED((short) 17),

    /**
     * Client Rrm Quote Deleted
     */
    CLIENT_RRM_QUOTE_DELETED((short) 18),

    /**
     * Price Level Quantity Exceeded
     */
    PRICE_LEVEL_QUANTITY_EXCEEDED((short) 20),

    /**
     * Client Debarred
     */
    CLIENT_DEBARRED((short) 21),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteEventReason[] BY_WIRE = new QuoteEventReason[256];

    static {
        for (QuoteEventReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteEventReason(short wire) {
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
    public static QuoteEventReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
