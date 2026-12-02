package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the RrmState values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RrmState {

    /**
     * No RRM
     */
    NO_RRM((short) 0),

    /**
     * In RRM
     */
    IN_RRM((short) 1),

    /**
     * Out Of RRM
     */
    OUT_OF_RRM((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final RrmState[] BY_WIRE = new RrmState[256];

    static {
        for (RrmState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RrmState(short wire) {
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
    public static RrmState get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
