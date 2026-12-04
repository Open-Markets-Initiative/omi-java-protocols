package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Type of auction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionType {

    /**
     * NotApplicable
     */
    NOT_APPLICABLE((short) 1),

    /**
     * Opening auction
     */
    AUCTION_OPENING((short) 2),

    /**
     * Closing auction
     */
    AUCTION_CLOSING((short) 3),

    /**
     * Intraday auction
     */
    AUCTION_INTRADAY((short) 4),

    /**
     * Volatility auction after static collars breach
     */
    AUCTION_VOLATILITY_STATIC((short) 5),

    /**
     * Volatility auction after dynamic collars breach
     */
    AUCTION_VOLATILITY_DYNAMIC((short) 6),

    /**
     * Additional volatility auction after static collar breach
     */
    AUCTION_EXTENDED_VOLATILITY_STATIC((short) 7),

    /**
     * Additional volatility auction after dynamic collar breach
     */
    AUCTION_EXTENDED_VOLATILITY_DYNAMIC((short) 8),

    /**
     * A phase triggered whenever an instrument’s changes its status from RegulatorySuspension or MarketOperationSuspension before entering into continuous phase
     */
    UNSUSPENSION_AUCTION((short) 9);

    private static final AuctionType[] BY_WIRE = new AuctionType[256];

    static {
        for (AuctionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AuctionType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AuctionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
