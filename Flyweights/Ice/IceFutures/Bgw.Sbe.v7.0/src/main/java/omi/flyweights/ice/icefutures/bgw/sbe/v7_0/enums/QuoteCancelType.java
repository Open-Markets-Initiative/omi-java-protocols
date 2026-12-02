package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * quoteCancelType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteCancelType {

    /**
     * CancelByUnderlyingMarket
     */
    CANCEL_BY_UNDERLYING_MARKET((short) 3),

    /**
     * CancelAll
     */
    CANCEL_ALL((short) 4),

    /**
     * CancelByProductID
     */
    CANCEL_BY_PRODUCT_ID((short) 5);

    private static final QuoteCancelType[] BY_WIRE = new QuoteCancelType[256];

    static {
        for (QuoteCancelType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteCancelType(short wire) {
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
    public static QuoteCancelType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
