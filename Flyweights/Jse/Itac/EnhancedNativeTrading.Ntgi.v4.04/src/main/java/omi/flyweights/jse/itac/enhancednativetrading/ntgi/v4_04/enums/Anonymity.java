package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums;

/**
 * Whether the order is anonymous or named
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Anonymity {

    /**
     * Anonymous
     */
    ANONYMOUS((short) 0),

    /**
     * Named
     */
    NAMED((short) 1);

    private static final Anonymity[] BY_WIRE = new Anonymity[256];

    static {
        for (Anonymity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Anonymity(short wire) {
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
    public static Anonymity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
