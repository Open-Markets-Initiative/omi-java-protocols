package omi.flyweights.nasdaq.uqdf.output.utp.v4_1_a.enums;

/**
 * Exchange Traded Product (ETP) Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExchangeTradedProductFlag {

    /**
     * Issue Is An Etp
     */
    ISSUE_IS_AN_ETP('Y'),

    /**
     * Issue Not An Etp
     */
    ISSUE_NOT_AN_ETP('N'),

    /**
     * No Value Provided
     */
    NO_VALUE_PROVIDED(' ');

    private static final ExchangeTradedProductFlag[] BY_WIRE = new ExchangeTradedProductFlag[256];

    static {
        for (ExchangeTradedProductFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExchangeTradedProductFlag(char wire) {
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
    public static ExchangeTradedProductFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
