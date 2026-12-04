package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.enums;

/**
 * N=Normal E=Excluded from Symbol Summary and ADAP updates I=Incomplete
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketStatus {

    /**
     * Normal
     */
    NORMAL('N'),

    /**
     * Excluded From Symbol Summary And Adap Updates
     */
    EXCLUDED_FROM_SYMBOL_SUMMARY_AND_ADAP_UPDATES('E'),

    /**
     * Incomplete
     */
    INCOMPLETE('I');

    private static final MarketStatus[] BY_WIRE = new MarketStatus[256];

    static {
        for (MarketStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketStatus(char wire) {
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
    public static MarketStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
