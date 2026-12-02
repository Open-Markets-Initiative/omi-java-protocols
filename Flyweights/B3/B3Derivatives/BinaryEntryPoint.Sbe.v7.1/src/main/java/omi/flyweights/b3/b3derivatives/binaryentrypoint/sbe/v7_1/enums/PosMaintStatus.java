package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums;

/**
 * posMaintStatus
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PosMaintStatus {

    /**
     * ACCEPTED
     */
    ACCEPTED('0'),

    /**
     * REJECTED
     */
    REJECTED('2'),

    /**
     * COMPLETED
     */
    COMPLETED('3'),

    /**
     * NOT_EXECUTED
     */
    NOT_EXECUTED('9');

    private static final PosMaintStatus[] BY_WIRE = new PosMaintStatus[256];

    static {
        for (PosMaintStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PosMaintStatus(char wire) {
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
    public static PosMaintStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
