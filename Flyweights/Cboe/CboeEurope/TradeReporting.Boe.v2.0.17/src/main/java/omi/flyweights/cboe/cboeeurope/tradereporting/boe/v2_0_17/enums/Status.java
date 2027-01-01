package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_17.enums;

/**
 * Indicates the acceptance or otherwise of a Quote or QuoteCancel message. 0 = Accepted in response to a Quote message 1 = Cancelled in response to a QuoteCancel message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Accepted in response to a Quote message
     */
    ACCEPTED_IN_RESPONSE_TO_A_QUOTE_MESSAGE('0'),

    /**
     * Cancelled in response to a QuoteCancel message
     */
    CANCELLED_IN_RESPONSE_TO_A_QUOTE_CANCEL_MESSAGE('1');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
