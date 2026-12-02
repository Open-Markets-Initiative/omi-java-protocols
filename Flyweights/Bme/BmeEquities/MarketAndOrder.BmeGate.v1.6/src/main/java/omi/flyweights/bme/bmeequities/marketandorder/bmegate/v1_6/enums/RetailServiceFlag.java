package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Availability of Retail Service for the security
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RetailServiceFlag {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * 0xFF: Undefined (Only for optional, not mandatory, Flag/Boolean fields)
     */
    NO_VALUE((short) 255);

    private static final RetailServiceFlag[] BY_WIRE = new RetailServiceFlag[256];

    static {
        for (RetailServiceFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RetailServiceFlag(short wire) {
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
    public static RetailServiceFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
