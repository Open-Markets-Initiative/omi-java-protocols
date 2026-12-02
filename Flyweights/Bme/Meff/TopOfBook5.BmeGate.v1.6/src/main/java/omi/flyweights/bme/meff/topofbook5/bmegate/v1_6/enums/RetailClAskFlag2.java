package omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums;

/**
 * The price is retail or has part of retail
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RetailClAskFlag2 {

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

    private static final RetailClAskFlag2[] BY_WIRE = new RetailClAskFlag2[256];

    static {
        for (RetailClAskFlag2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RetailClAskFlag2(short wire) {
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
    public static RetailClAskFlag2 get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
