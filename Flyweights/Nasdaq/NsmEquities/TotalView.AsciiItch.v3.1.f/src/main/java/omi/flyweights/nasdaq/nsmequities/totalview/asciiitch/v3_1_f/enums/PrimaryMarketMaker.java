package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.enums;

/**
 * Indicates if the market participant firm qualifies as a Primary Market Maker in accordance with NASDAQ marketplace rules.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrimaryMarketMaker {

    /**
     * Primary market maker
     */
    PRIMARY('Y'),

    /**
     * Non-primary market maker
     */
    NON_PRIMARY('N');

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
