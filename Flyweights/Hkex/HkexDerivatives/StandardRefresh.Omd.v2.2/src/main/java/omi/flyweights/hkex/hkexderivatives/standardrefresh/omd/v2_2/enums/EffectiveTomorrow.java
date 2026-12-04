package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_2.enums;

/**
 * Declaration for instrument to be traded the next day
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EffectiveTomorrow {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1);

    private static final EffectiveTomorrow[] BY_WIRE = new EffectiveTomorrow[256];

    static {
        for (EffectiveTomorrow value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EffectiveTomorrow(short wire) {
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
    public static EffectiveTomorrow get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
