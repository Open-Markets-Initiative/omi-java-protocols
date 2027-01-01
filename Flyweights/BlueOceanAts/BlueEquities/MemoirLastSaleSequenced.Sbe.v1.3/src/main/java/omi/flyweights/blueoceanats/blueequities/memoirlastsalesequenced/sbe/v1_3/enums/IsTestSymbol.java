package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums;

/**
 * Determines if this security is a test instrument
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IsTestSymbol {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1);

    private static final IsTestSymbol[] BY_WIRE = new IsTestSymbol[256];

    static {
        for (IsTestSymbol value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IsTestSymbol(short wire) {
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
    public static IsTestSymbol get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
