package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

/**
 * Re-transmitting status, only effective when the Market Data GateWay front-end processor returns to the Vendor Supplied System server
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResendStatus {

    /**
     * Finished
     */
    FINISHED((short) 1),

    /**
     * Part of requested data has not been returned yet
     */
    PARTLY_FINISHED((short) 2),

    /**
     * No Authority Rights
     */
    NO_AUTHORITY_RIGHTS((short) 3),

    /**
     * Data Is Not Applicable
     */
    DATA_IS_NOT_APPLICABLE((short) 4);

    private static final ResendStatus[] BY_WIRE = new ResendStatus[256];

    static {
        for (ResendStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ResendStatus(short wire) {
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
    public static ResendStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
