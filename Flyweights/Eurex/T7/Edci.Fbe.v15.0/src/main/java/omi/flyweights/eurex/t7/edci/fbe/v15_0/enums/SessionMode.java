package omi.flyweights.eurex.t7.edci.fbe.v15_0.enums;

/**
 * Defines the SessionMode values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionMode {

    /**
     * ETI HF
     */
    ETI_HF((short) 1),

    /**
     * ETI LF
     */
    ETI_LF((short) 2),

    /**
     * GUI
     */
    GUI((short) 3),

    /**
     * FIX LF
     */
    FIX_LF((short) 4),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final SessionMode[] BY_WIRE = new SessionMode[256];

    static {
        for (SessionMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionMode(short wire) {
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
    public static SessionMode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
