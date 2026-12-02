package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums;

/**
 * Designates the account type to be used for the order when submitted to clearing
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClearingAccountType {

    /**
     * Designates the account type to be used for the order when submitted to clearing
     */
    NO_VALUE((short) 255),

    /**
     * Customer
     */
    CUSTOMER((short) 0),

    /**
     * Firm
     */
    FIRM((short) 1);

    private static final ClearingAccountType[] BY_WIRE = new ClearingAccountType[256];

    static {
        for (ClearingAccountType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClearingAccountType(short wire) {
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
    public static ClearingAccountType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
