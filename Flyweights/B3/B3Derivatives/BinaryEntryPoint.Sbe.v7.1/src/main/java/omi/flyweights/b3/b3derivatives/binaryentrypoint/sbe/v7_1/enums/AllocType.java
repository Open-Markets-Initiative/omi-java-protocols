package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums;

/**
 * allocType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllocType {

    /**
     * REQUEST_TO_INTERMEDIARY
     */
    REQUEST_TO_INTERMEDIARY('8');

    private static final AllocType[] BY_WIRE = new AllocType[256];

    static {
        for (AllocType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllocType(char wire) {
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
    public static AllocType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
