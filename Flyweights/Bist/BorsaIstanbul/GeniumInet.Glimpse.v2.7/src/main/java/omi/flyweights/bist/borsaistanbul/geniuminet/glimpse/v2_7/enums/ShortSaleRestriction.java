package omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.enums;

/**
 * Specifies Short Sell status and what Short Sell validation rule should be used
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ShortSaleRestriction {

    /**
     * Short selling is allowed with no price validation
     */
    NO_RESTRICTIONS((short) 0),

    /**
     * Short Selling Not Allowed
     */
    SHORT_SELLING_NOT_ALLOWED((short) 1),

    /**
     * Short Selling Allowed With Up Tick Rule
     */
    SHORT_SELLING_ALLOWED_WITH_UP_TICK_RULE((short) 2);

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
