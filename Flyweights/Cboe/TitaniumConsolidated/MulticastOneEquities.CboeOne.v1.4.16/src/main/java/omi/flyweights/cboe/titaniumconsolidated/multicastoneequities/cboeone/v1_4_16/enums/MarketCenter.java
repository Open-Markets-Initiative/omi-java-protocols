package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.enums;

/**
 * * = All Cboe Markets for this feed Y=BYX Z=BZX A=EDGA X=EDGX
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenter {

    /**
     * All Cboe Markets for this feed
     */
    ALL_CBOE_MARKETS('*'),

    /**
     * Byx
     */
    BYX('Y'),

    /**
     * Bzx
     */
    BZX('Z'),

    /**
     * Edga
     */
    EDGA('A'),

    /**
     * Edgx
     */
    EDGX('X'),

    /**
     * Cta
     */
    CTA('C'),

    /**
     * Utp
     */
    UTP('U');

    private static final MarketCenter[] BY_WIRE = new MarketCenter[256];

    static {
        for (MarketCenter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCenter(char wire) {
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
    public static MarketCenter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
