package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums;

/**
 * FINRA BBO Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BboIndicator {

    /**
     * No Finra Bbo Change
     */
    NO_FINRA_BBO_CHANGE('A'),

    /**
     * No Finra Bbo Exists
     */
    NO_FINRA_BBO_EXISTS('B');

    private static final BboIndicator[] BY_WIRE = new BboIndicator[256];

    static {
        for (BboIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BboIndicator(char wire) {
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
    public static BboIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
