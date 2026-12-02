package omi.flyweights.databento.marketdata.normalized.dbn.v3.enums;

/**
 * Type of system message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SystemCode {

    /**
     * Heartbeat
     */
    HEARTBEAT((short) 0),

    /**
     * Subscription Ack
     */
    SUBSCRIPTION_ACK((short) 1),

    /**
     * Slow Reader Warning
     */
    SLOW_READER_WARNING((short) 2),

    /**
     * Replay Completed
     */
    REPLAY_COMPLETED((short) 3),

    /**
     * End Of Interval
     */
    END_OF_INTERVAL((short) 4),

    /**
     * Unsubscribe Ack
     */
    UNSUBSCRIBE_ACK((short) 5),

    /**
     * Unset
     */
    UNSET((short) 255);

    private static final SystemCode[] BY_WIRE = new SystemCode[256];

    static {
        for (SystemCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SystemCode(short wire) {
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
    public static SystemCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
