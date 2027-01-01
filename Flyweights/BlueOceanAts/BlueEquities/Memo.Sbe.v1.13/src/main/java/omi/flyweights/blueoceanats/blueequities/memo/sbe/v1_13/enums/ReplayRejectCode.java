package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.enums;

/**
 * The code for the rejection type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReplayRejectCode {

    /**
     * Replay requests are not allowed by this server. Must use stream requests to receive data
     */
    REPLAY_REQUESTS_ARE_NOT_ALLOWED('R'),

    /**
     * Replay all requests are not allowed by this server. Must use ranged replay requests to receive data
     */
    REPLAY_ALL_REQUESTS_ARE_NOT_ALLOWED('A'),

    /**
     * The session ID on the request is not the active session
     */
    NOT_THE_ACTIVE_SESSION('P'),

    /**
     * The start sequence number is out of range
     */
    SEQUENCE_NUMBER_OUT_OF_RANGE('S');

    private static final ReplayRejectCode[] BY_WIRE = new ReplayRejectCode[256];

    static {
        for (ReplayRejectCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReplayRejectCode(char wire) {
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
    public static ReplayRejectCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
