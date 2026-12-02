package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums;

/**
 * Flag indicating whether the order quantity stipulated on replace request should be entered into the market as stated without reduction for any fills that have occurred. Also once enabled in the order chain it cannot be disabled
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OfmOverride {

    /**
     * Disabled
     */
    DISABLED((short) 0),

    /**
     * Enabled
     */
    ENABLED((short) 1);

    private static final OfmOverride[] BY_WIRE = new OfmOverride[256];

    static {
        for (OfmOverride value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OfmOverride(short wire) {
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
    public static OfmOverride get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
