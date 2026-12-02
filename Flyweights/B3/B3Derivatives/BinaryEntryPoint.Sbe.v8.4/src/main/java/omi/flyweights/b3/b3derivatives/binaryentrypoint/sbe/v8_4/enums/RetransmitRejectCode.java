package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * retransmitRejectCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RetransmitRejectCode {

    /**
     * OUT_OF_RANGE
     */
    OUT_OF_RANGE((short) 0),

    /**
     * INVALID_SESSION
     */
    INVALID_SESSION((short) 1),

    /**
     * REQUEST_LIMIT_EXCEEDED
     */
    REQUEST_LIMIT_EXCEEDED((short) 2),

    /**
     * RETRANSMIT_IN_PROGRESS
     */
    RETRANSMIT_IN_PROGRESS((short) 3),

    /**
     * INVALID_TIMESTAMP
     */
    INVALID_TIMESTAMP((short) 4),

    /**
     * INVALID_FROMSEQNO
     */
    INVALID_FROMSEQNO((short) 5),

    /**
     * INVALID_COUNT
     */
    INVALID_COUNT((short) 9),

    /**
     * THROTTLE_REJECT
     */
    THROTTLE_REJECT((short) 10),

    /**
     * SYSTEM_BUSY
     */
    SYSTEM_BUSY((short) 11);

    private static final RetransmitRejectCode[] BY_WIRE = new RetransmitRejectCode[256];

    static {
        for (RetransmitRejectCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RetransmitRejectCode(short wire) {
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
    public static RetransmitRejectCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
