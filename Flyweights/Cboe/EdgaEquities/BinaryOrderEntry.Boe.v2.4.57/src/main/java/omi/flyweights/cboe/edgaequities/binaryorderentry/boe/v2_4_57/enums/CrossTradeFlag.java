package omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums;

/**
 * Defines the CrossTradeFlag values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossTradeFlag {

    /**
     * None (to override port setting as necessary)
     */
    NONE('0'),

    /**
     * Periodic Auction Only
     */
    PERIODIC_AUCTION_ONLY('1'),

    /**
     * Periodic Auction Eligible
     */
    PERIODIC_AUCTION_ELIGIBLE('2');

    private static final CrossTradeFlag[] BY_WIRE = new CrossTradeFlag[256];

    static {
        for (CrossTradeFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossTradeFlag(char wire) {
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
    public static CrossTradeFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
