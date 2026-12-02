package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums;

/**
 * Accepted, or the reason for the rejection.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginResponseStatus {

    /**
     * Accepted
     */
    ACCEPTED('A'),

    /**
     * Session In Use
     */
    SESSION_IN_USE('B'),

    /**
     * Disabled
     */
    DISABLED('D'),

    /**
     * Invalid Unit
     */
    INVALID_UNIT('I'),

    /**
     * Invalid Message
     */
    INVALID_MESSAGE('M'),

    /**
     * Not Authorized
     */
    NOT_AUTHORIZED('N'),

    /**
     * Sequence Ahead
     */
    SEQUENCE_AHEAD('Q'),

    /**
     * Replay Too Deep
     */
    REPLAY_TOO_DEEP('R'),

    /**
     * Invalid Session
     */
    INVALID_SESSION('S'),

    /**
     * Invalid Replay Instruction
     */
    INVALID_REPLAY_INSTRUCTION('X');

    private static final LoginResponseStatus[] BY_WIRE = new LoginResponseStatus[256];

    static {
        for (LoginResponseStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LoginResponseStatus(char wire) {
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
    public static LoginResponseStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
