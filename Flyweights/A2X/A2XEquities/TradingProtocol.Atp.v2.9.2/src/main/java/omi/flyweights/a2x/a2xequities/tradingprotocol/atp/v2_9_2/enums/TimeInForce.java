package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.enums;

/**
 * Time in force for this order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Day order
     */
    DAY((short) 1),

    /**
     * Fill or Kill (FOK)
     */
    FILL_OR_KILL((short) 2),

    /**
     * Immediate or Cancel (IOC)
     */
    IMMEDIATE_OR_CANCEL((short) 3),

    /**
     * Good for Auction (GFA)
     */
    GOOD_FOR_AUCTION((short) 9);

    private static final TimeInForce[] BY_WIRE = new TimeInForce[256];

    static {
        for (TimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TimeInForce(short wire) {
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
    public static TimeInForce get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
