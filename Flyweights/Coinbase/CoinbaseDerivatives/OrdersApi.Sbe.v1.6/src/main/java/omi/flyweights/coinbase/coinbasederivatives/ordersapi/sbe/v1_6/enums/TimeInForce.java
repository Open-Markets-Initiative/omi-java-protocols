package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.enums;

/**
 * timeInForce
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Good for trading day
     */
    DAY((byte) 0),

    /**
     * Good until the specified date
     */
    GOOD_TILL_DATE((byte) 1),

    /**
     * timeInForce
     */
    NO_VALUE((byte) -128);

    private static final TimeInForce[] BY_WIRE = new TimeInForce[256];

    static {
        for (TimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    TimeInForce(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TimeInForce get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
