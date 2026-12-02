package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums;

/**
 * allocStatus
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllocStatus {

    /**
     * ACCEPTED
     */
    ACCEPTED('0'),

    /**
     * REJECTED_BY_INTERMEDIARY
     */
    REJECTED_BY_INTERMEDIARY('5');

    private static final AllocStatus[] BY_WIRE = new AllocStatus[256];

    static {
        for (AllocStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllocStatus(char wire) {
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
    public static AllocStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
