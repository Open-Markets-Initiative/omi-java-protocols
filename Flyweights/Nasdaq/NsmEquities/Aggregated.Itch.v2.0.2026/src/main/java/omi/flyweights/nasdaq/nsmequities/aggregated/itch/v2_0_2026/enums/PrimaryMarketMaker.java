package omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.enums;

/**
 * Indicates if the market participant firm qualifies as a Primary Market Maker in accordance with Nasdaq marketplace rules
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrimaryMarketMaker {

    /**
     * Primary market maker
     */
    PRIMARY_MARKET_MAKER('Y'),

    /**
     * Non-primary market maker
     */
    NON_PRIMARY_MARKET_MAKER('N');

    private static final PrimaryMarketMaker[] BY_WIRE = new PrimaryMarketMaker[256];

    static {
        for (PrimaryMarketMaker value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PrimaryMarketMaker(char wire) {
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
    public static PrimaryMarketMaker get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
