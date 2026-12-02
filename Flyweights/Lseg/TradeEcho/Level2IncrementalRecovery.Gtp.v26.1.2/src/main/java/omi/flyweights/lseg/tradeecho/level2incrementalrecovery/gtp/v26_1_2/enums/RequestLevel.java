package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.enums;

/**
 * Defines the level of the request.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RequestLevel {

    /**
     * Instrument
     */
    INSTRUMENT((short) 0),

    /**
     * Group Segment
     */
    GROUP_SEGMENT((short) 1),

    /**
     * Multicast Channel
     */
    MULTICAST_CHANNEL((short) 2);

    private static final RequestLevel[] BY_WIRE = new RequestLevel[256];

    static {
        for (RequestLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RequestLevel(short wire) {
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
    public static RequestLevel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
