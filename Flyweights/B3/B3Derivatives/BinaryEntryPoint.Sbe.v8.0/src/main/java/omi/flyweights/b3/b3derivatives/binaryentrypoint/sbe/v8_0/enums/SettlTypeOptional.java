package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.enums;

/**
 * settlType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlTypeOptional {

    /**
     * BUYERS_DISCRETION
     */
    BUYERS_DISCRETION('0'),

    /**
     * SELLERS_DISCRETION
     */
    SELLERS_DISCRETION('8'),

    /**
     * MUTUAL
     */
    MUTUAL('X'),

    /**
     * settlType
     */
    NO_VALUE('0');

    private static final SettlTypeOptional[] BY_WIRE = new SettlTypeOptional[256];

    static {
        for (SettlTypeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlTypeOptional(char wire) {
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
    public static SettlTypeOptional get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
