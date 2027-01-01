package omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums;

/**
 * This field indicates the market center responsible for the closing price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClosingPriceMarketCenter {

    /**
     * OTCBB
     */
    OTCBB('U'),

    /**
     * OOTC
     */
    OOTC('u'),

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' ');

    private static final ClosingPriceMarketCenter[] BY_WIRE = new ClosingPriceMarketCenter[256];

    static {
        for (ClosingPriceMarketCenter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClosingPriceMarketCenter(char wire) {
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
    public static ClosingPriceMarketCenter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
