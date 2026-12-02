package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums;

/**
 * quoteStatusResponseTo
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteStatusResponseTo {

    /**
     * QUOTE
     */
    QUOTE('0'),

    /**
     * QUOTE_REQUEST
     */
    QUOTE_REQUEST('1'),

    /**
     * QUOTE_CANCEL
     */
    QUOTE_CANCEL('2'),

    /**
     * QUOTE_REQUEST_REJECT
     */
    QUOTE_REQUEST_REJECT('3'),

    /**
     * quoteStatusResponseTo
     */
    NO_VALUE('0');

    private static final QuoteStatusResponseTo[] BY_WIRE = new QuoteStatusResponseTo[256];

    static {
        for (QuoteStatusResponseTo value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteStatusResponseTo(char wire) {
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
    public static QuoteStatusResponseTo get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
