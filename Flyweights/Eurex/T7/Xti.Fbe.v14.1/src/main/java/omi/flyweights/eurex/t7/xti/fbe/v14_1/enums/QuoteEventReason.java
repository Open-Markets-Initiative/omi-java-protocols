package omi.flyweights.eurex.t7.xti.fbe.v14_1.enums;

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
     * Quote subject to crossing and match prevented
     */
    CROSS_REJECTED((short) 16),

    /**
     * Quote deleted due to passive liquidity protection
     */
    PLP((short) 18),

    /**
     * Price was not top of quote book.
     */
    PRICE_NOT_TOP_OF_BOOK((short) 19),

    /**
     * Requester choose selection by the random algorithm.
     */
    RANDOM_SELECTION((short) 20),

    /**
     * Requester manually selected the quote
     */
    MANUAL_SELECTION((short) 21),

    /**
     * Retail Liquidity Provider Quote deletion outside Continuous
     */
    RLP_QUOTE_CLEANUP((short) 23),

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
