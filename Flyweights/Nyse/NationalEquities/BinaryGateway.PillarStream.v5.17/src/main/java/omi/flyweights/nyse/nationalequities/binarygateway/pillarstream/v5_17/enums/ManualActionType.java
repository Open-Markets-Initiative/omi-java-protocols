package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Type of manual action performed by the DMM.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ManualActionType {

    /**
     * New Manual DMM Order entered via DMM Interest Template
     */
    NEW_MANUAL_DMM_ORDER((short) 1),

    /**
     * Aggregate reduction in Manual DMM Order(s) Quantity via DMM Interest Template
     */
    REDUCE_MANUAL_DMM_QTY((short) 2),

    /**
     * Opening Auction via Opening Template
     */
    OPENING_AUCTION((short) 3),

    /**
     * Re-opening Auction via Opening Template
     */
    REOPENING_AUCTION((short) 4),

    /**
     * Closing Auction via Closing Template
     */
    CLOSING_AUCTION((short) 5),

    /**
     * Manual Cross DMM against NYSE Floor Broker via G-Key Template
     */
    MANUAL_CROSS((short) 6),

    /**
     * Cancel all Manual DMM Orders per Side via DMM Interest Template
     */
    CANCEL_ALL_MANUAL_ORDERS((short) 7);

    private static final ManualActionType[] BY_WIRE = new ManualActionType[256];

    static {
        for (ManualActionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ManualActionType(short wire) {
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
    public static ManualActionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
