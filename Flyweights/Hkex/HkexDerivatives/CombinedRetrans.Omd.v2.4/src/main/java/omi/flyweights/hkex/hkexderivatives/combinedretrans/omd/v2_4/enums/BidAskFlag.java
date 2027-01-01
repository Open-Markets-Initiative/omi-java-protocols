package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_4.enums;

/**
 * Indicates if the quote request is for a Bid or Ask or both
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BidAskFlag {

    /**
     * Bid
     */
    BID((short) 0),

    /**
     * Ask
     */
    ASK((short) 1),

    /**
     * Bid and Ask
     */
    BID_AND_ASK((short) 2);

    private static final BidAskFlag[] BY_WIRE = new BidAskFlag[256];

    static {
        for (BidAskFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BidAskFlag(short wire) {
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
    public static BidAskFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
