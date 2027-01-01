package omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.enums;

/**
 * cMsgType. Code identifying message type [1, Char]
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClientMessageType {

    /**
     * Sent to the Recovery Server on Tcp whenever tick data is missed, with no header; when only one tick is missed Start and End Sequence Number are the same.
     */
    TICK_DATA_RECOVERY_REQUEST_MESSAGE('R');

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
