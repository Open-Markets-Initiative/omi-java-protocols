package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums;

/**
 * bidStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum BidStatus {

    /**
     * no active quote in book (before or after update)
     */
    INACTIVE((byte) 0),

    /**
     * live in book with no change
     */
    UNMODIFIED((byte) 1),

    /**
     * QTY_REDUCED
     */
    QTY_REDUCED((byte) 2),

    /**
     * live in book (possibly with fills)
     */
    UPDATED((byte) 3),

    /**
     * fully filled
     */
    FILLED((byte) 4),

    /**
     * existing quote/order was canceled by client request or because update was rejected
     */
    CANCELED_BY_REQUEST((byte) 5),

    /**
     * quote was accepted then canceled because MMP was triggered
     */
    CANCELED_BY_MMP((byte) 6),

    /**
     * quote was accepted then canceled due to self-match prevention
     */
    CANCELED_BY_SELF_MATCH((byte) 7),

    /**
     * quote is speed bumped (pending in book)
     */
    SPEED_BUMPED((byte) 8);

    private static final BidStatus[] BY_WIRE = new BidStatus[256];

    static {
        for (BidStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    BidStatus(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BidStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
