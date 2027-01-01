package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums;

/**
 * Market the trade belongs to
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MktType {

    /**
     * Normal Market
     */
    NORMAL_MARKET('1'),

    /**
     * Odd Lot Market
     */
    ODD_LOT_MARKET('2'),

    /**
     * Spot Market
     */
    SPOT_MARKET('3'),

    /**
     * Auction Market
     */
    AUCTION_MARKET('4');

    private static final MktType[] BY_WIRE = new MktType[256];

    static {
        for (MktType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MktType(char wire) {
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
    public static MktType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
