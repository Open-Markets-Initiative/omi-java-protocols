package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the Triggered values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Triggered {

    /**
     * Not Triggered
     */
    NOT_TRIGGERED((short) 0),

    /**
     * Triggered Stop Order
     */
    TRIGGERED_STOP((short) 1),

    /**
     * Triggered OCO
     */
    TRIGGERED_OCO((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final Triggered[] BY_WIRE = new Triggered[256];

    static {
        for (Triggered value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Triggered(short wire) {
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
    public static Triggered get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
