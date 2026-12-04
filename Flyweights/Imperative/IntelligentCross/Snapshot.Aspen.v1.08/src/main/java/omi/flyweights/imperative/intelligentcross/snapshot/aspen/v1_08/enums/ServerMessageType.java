package omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.enums;

/**
 * Code identifying the TCPOut message sent by the server
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ServerMessageType {

    /**
     * Successful Login
     */
    SUCCESSFUL_LOGIN('A'),

    /**
     * Login Reject
     */
    LOGIN_REJECT('J'),

    /**
     * Heartbeat
     */
    HEARTBEAT('H'),

    /**
     * Binary Data
     */
    BINARY_DATA('S');

    private static final ServerMessageType[] BY_WIRE = new ServerMessageType[256];

    static {
        for (ServerMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ServerMessageType(char wire) {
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
    public static ServerMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
