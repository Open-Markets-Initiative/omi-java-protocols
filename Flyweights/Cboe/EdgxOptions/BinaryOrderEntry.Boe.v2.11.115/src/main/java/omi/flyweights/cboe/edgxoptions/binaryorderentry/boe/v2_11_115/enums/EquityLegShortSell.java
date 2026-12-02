package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the EquityLegShortSell values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityLegShortSell {

    /**
     * Sell Short (for stock leg)
     */
    SELL_SHORT('5'),

    /**
     * Sell Short Exempt (for stock leg)
     */
    SELL_SHORT_EXEMPT('6');

    private static final EquityLegShortSell[] BY_WIRE = new EquityLegShortSell[256];

    static {
        for (EquityLegShortSell value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EquityLegShortSell(char wire) {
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
    public static EquityLegShortSell get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
