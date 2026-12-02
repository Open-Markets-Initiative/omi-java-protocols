package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * C = Conditional Order (CXD only); X = eXtended Firm-up Time (XFT) conditional order (CXD only)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ConditionalOrder {

    /**
     * Conditional Order (CXD only)
     */
    CONDITIONAL_ORDER('C'),

    /**
     * eXtended Firm-up Time (XFT) conditional order (CXD only)
     */
    EXTENDED_FIRM_UP_TIME_CONDITIONAL_ORDER('X');

    private static final ConditionalOrder[] BY_WIRE = new ConditionalOrder[256];

    static {
        for (ConditionalOrder value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ConditionalOrder(char wire) {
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
    public static ConditionalOrder get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
