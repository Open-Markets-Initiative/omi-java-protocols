package omi.flyweights.lseg.turquoise.level2incremental.gtp.v26_3.enums;

/**
 * Populated if the Statistic Type is 1:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionInfo {

    /**
     * Call Market
     */
    CALL_MARKET('M');

    private static final AuctionInfo[] BY_WIRE = new AuctionInfo[256];

    static {
        for (AuctionInfo value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AuctionInfo(char wire) {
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
    public static AuctionInfo get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
