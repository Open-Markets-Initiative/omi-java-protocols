package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums;

/**
 * massActionResponse
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassActionResponse {

    /**
     * REJECTED
     */
    REJECTED('0'),

    /**
     * ACCEPTED
     */
    ACCEPTED('1');

    private static final MassActionResponse[] BY_WIRE = new MassActionResponse[256];

    static {
        for (MassActionResponse value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassActionResponse(char wire) {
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
    public static MassActionResponse get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
