package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Defined the type of auction or exposition.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Type {

    /**
     * Price Improvement Process
     */
    PRICE_IMPROVEMENT_PROCESS((short) 0),

    /**
     * Facilitation Crossing Mechanism
     */
    FACILITATION_CROSSING_MECHANISM((short) 1),

    /**
     * Solicitation Crossing Mechanism
     */
    SOLICITATION_CROSSING_MECHANISM((short) 2),

    /**
     * Exposition
     */
    EXPOSITION((short) 3);

    private static final Type[] BY_WIRE = new Type[256];

    static {
        for (Type value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Type(short wire) {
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
    public static Type get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
