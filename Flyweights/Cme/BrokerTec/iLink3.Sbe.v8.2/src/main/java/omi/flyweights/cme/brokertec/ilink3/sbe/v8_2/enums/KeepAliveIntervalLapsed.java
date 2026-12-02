package omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.enums;

/**
 * This indicates if the Sequence message being sent by CME is to warn that one keep alive interval has lapsed without any message received from customer (this can also be sent from customer to CME)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum KeepAliveIntervalLapsed {

    /**
     * NotLapsed
     */
    NOT_LAPSED((short) 0),

    /**
     * Lapsed
     */
    LAPSED((short) 1);

    private static final KeepAliveIntervalLapsed[] BY_WIRE = new KeepAliveIntervalLapsed[256];

    static {
        for (KeepAliveIntervalLapsed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    KeepAliveIntervalLapsed(short wire) {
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
    public static KeepAliveIntervalLapsed get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
