package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.enums;

/**
 * Special dividend indicator short code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialDividendIndicator {

    /**
     * Special Dividend Trade
     */
    SPECIAL_DIVIDEND_TRADE('E'),

    /**
     * No Special Dividend Trade
     */
    NO_SPECIAL_DIVIDEND_TRADE('-');

    private static final SpecialDividendIndicator[] BY_WIRE = new SpecialDividendIndicator[256];

    static {
        for (SpecialDividendIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpecialDividendIndicator(char wire) {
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
    public static SpecialDividendIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
