package omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.enums;

/**
 * Code identifying the TCPOut message sent by the client
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClientMessageType {

    /**
     * Login
     */
    LOGIN('L'),

    /**
     * Heartbeat
     */
    HEARTBEAT('R');

    private static final ClientMessageType[] BY_WIRE = new ClientMessageType[256];

    static {
        for (ClientMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClientMessageType(char wire) {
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
    public static ClientMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
