package omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.enums;

/**
 * Specify Short Sell status and what Short Sell validation rule that should be used.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ShortSaleRestriction {

    /**
     * No Restrictions
     */
    NO_RESTRICTIONS((short) 0),

    /**
     * Short Selling Is Not Allowed
     */
    SHORT_SELLING_IS_NOT_ALLOWED((short) 1),

    /**
     * Short Selling Is Allowed With Up Tick Rule
     */
    SHORT_SELLING_IS_ALLOWED_WITH_UP_TICK_RULE((short) 2);

    private static final ShortSaleRestriction[] BY_WIRE = new ShortSaleRestriction[256];

    static {
        for (ShortSaleRestriction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ShortSaleRestriction(short wire) {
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
    public static ShortSaleRestriction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
