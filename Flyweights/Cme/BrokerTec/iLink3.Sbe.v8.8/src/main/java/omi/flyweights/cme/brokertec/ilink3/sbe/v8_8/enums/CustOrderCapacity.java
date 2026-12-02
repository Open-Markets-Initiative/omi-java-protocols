package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums;

/**
 * Capacity of customer placing the order. Used by futures exchanges to indicate the CTICode (customer type indicator) as required by the US CFTC (Commodity Futures Trading Commission)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CustOrderCapacity {

    /**
     * Capacity of customer placing the order. Used by futures exchanges to indicate the CTICode (customer type indicator) as required by the US CFTC (Commodity Futures Trading Commission)
     */
    NO_VALUE((short) 255),

    /**
     * Member trading for their own account
     */
    MEMBERTRADINGFORTHEIROWNACCOUNT((short) 1),

    /**
     * Member firm trading for its proprietary account
     */
    MEMBERFIRMTRADINGFORITSPROPRIETARYACCOUNT((short) 2),

    /**
     * Member trading for another member or non member
     */
    MEMBERTRADINGFORANOTHERMEMBERORNONMEMBER((short) 3),

    /**
     * All other
     */
    ALLOTHER((short) 4);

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
