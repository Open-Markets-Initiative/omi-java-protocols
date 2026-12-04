package omi.flyweights.omi.sbe.example.sbe.v1.enums;

/**
 * boosterEnabled
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BoosterEnabled {

    /**
     * False value representation.
     */
    F((short) 0),

    /**
     * True value representation.
     */
    T((short) 1),

    /**
     * Unset value representation.
     */
    U((short) 2);

    private static final BoosterEnabled[] BY_WIRE = new BoosterEnabled[256];

    static {
        for (BoosterEnabled value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BoosterEnabled(short wire) {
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
    public static BoosterEnabled get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
