package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.enums;

/**
 * Used to set eligibility for Periodic Auctions
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossTradeFlag {

    /**
     * None To Override Port Setting As Necessary
     */
    NONE_TO_OVERRIDE_PORT_SETTING_AS_NECESSARY('0'),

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
