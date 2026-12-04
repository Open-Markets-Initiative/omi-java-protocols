package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums;

/**
 * The code for the rejection type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StreamRejectCode {

    /**
     * Stream requests are not allowed by this server. Must use replay requests to receive data
     */
    STREAM_REQUESTS_ARE_NOT_ALLOWED('R'),

    /**
     * The session ID on the request is not the active session
     */
    NOT_THE_ACTIVE_SESSION('P'),

    /**
     * Start sequence number out of range
     */
    SEQUENCE_NUMBER_OUT_OF_RANGE('S');

    private static final StreamRejectCode[] BY_WIRE = new StreamRejectCode[256];

    static {
        for (StreamRejectCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StreamRejectCode(char wire) {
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
    public static StreamRejectCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
