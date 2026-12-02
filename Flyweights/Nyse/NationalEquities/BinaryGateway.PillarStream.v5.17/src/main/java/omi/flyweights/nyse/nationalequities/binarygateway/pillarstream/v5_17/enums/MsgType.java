package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Pillar stream message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * Login
     */
    LOGIN(513),

    /**
     * Login Response
     */
    LOGIN_RESPONSE(514),

    /**
     * Stream Avail
     */
    STREAM_AVAIL(515),

    /**
     * Heartbeat
     */
    HEARTBEAT(516),

    /**
     * Open
     */
    OPEN(517),

    /**
     * Open Response
     */
    OPEN_RESPONSE(518),

    /**
     * Close
     */
    CLOSE(519),

    /**
     * Close Response
     */
    CLOSE_RESPONSE(520),

    /**
     * Sequenced Message
     */
    SEQ_MSG(2309);

    private static final MsgType[] VALUES = values();

    private final int wire;

    MsgType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MsgType get(int wire) {
        for (MsgType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
