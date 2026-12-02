package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums;

/**
 * allocNoOrdersType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllocNoOrdersType {

    /**
     * NOT_SPECIFIED
     */
    NOT_SPECIFIED('0');

    private static final AllocNoOrdersType[] BY_WIRE = new AllocNoOrdersType[256];

    static {
        for (AllocNoOrdersType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllocNoOrdersType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AllocNoOrdersType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
