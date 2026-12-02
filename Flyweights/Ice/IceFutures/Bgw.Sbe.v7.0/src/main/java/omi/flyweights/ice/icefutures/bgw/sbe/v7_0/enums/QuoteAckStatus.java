package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * quoteAckStatus
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteAckStatus {

    /**
     * Accepted
     */
    ACCEPTED(0),

    /**
     * CancelledAll
     */
    CANCELLED_ALL(4),

    /**
     * Rejected
     */
    REJECTED(5),

    /**
     * PartiallyCancelled
     */
    PARTIALLY_CANCELLED(200),

    /**
     * UnreasonableQuotes
     */
    UNREASONABLE_QUOTES(300);

    private static final QuoteAckStatus[] VALUES = values();

    private final int wire;

    QuoteAckStatus(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteAckStatus get(int wire) {
        for (QuoteAckStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
