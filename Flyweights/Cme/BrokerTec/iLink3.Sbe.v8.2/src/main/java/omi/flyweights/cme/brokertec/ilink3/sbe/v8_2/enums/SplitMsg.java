package omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.enums;

/**
 * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SplitMsg {

    /**
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     */
    NO_VALUE((short) 255),

    /**
     * Split Message Delayed
     */
    SPLIT_MESSAGE_DELAYED((short) 0),

    /**
     * Out of Order Message Delayed
     */
    OUTOF_ORDER_MESSAGE_DELAYED((short) 1),

    /**
     * Complete Message Delayed
     */
    COMPLETE_MESSAGE_DELAYED((short) 2);

    private static final SplitMsg[] BY_WIRE = new SplitMsg[256];

    static {
        for (SplitMsg value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SplitMsg(short wire) {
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
    public static SplitMsg get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
