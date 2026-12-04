package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.enums;

/**
 * Capacity of the customer placing the order; defaults to MemberTradingOnTheirOwnAccount when unspecified
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CustOrderCapacity {

    /**
     * MemberTradingOnTheirOwnAccount
     */
    MEMBER_TRADING_ON_THEIR_OWN_ACCOUNT((short) 1),

    /**
     * RetailCustomer
     */
    RETAIL_CUSTOMER((short) 5),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final CustOrderCapacity[] BY_WIRE = new CustOrderCapacity[256];

    static {
        for (CustOrderCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CustOrderCapacity(short wire) {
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
    public static CustOrderCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
