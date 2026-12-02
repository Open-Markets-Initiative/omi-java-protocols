package omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums;

/**
 * Indicates the listing market of security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Market {

    /**
     * TSX
     */
    TSX('t'),

    /**
     * TSX Venture
     */
    TSX_VENTURE('v'),

    /**
     * CSE
     */
    CSE('c'),

    /**
     * Nasdaq Canada
     */
    NASDAQ_CANADA('q'),

    /**
     * Omega ATS
     */
    OMEGA_ATS('o'),

    /**
     * CBOE Canada
     */
    CBOE_CANADA('z');

    private static final Market[] BY_WIRE = new Market[256];

    static {
        for (Market value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Market(char wire) {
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
    public static Market get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
