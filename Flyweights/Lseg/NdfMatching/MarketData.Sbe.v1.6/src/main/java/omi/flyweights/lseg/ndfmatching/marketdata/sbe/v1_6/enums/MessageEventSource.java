package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * MessageEventSource
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageEventSource {

    /**
     * Normal
     */
    NORMAL((short) 0),

    /**
     * MDReplenishment
     */
    MD_REPLENISHMENT((short) 1),

    /**
     * BufferedConnection
     */
    BUFFERED_CONNECTION((short) 2),

    /**
     * PeriodicMDUpdate
     */
    PERIODIC_MD_UPDATE((short) 3),

    /**
     * MessageEventSource
     */
    NO_VALUE((short) 255);

    private static final MessageEventSource[] BY_WIRE = new MessageEventSource[256];

    static {
        for (MessageEventSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageEventSource(short wire) {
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
    public static MessageEventSource get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
