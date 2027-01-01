package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * TimeInForce
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForceOptional {

    /**
     * Put in the queue
     */
    DAY((byte) 0),

    /**
     * Fill or kill
     */
    FO_K((byte) 4),

    /**
     * Withdraw the balance
     */
    IO_C((byte) 3),

    /**
     * Passive Only
     */
    PO((byte) 8);

    private static final TimeInForceOptional[] BY_WIRE = new TimeInForceOptional[256];

    static {
        for (TimeInForceOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    TimeInForceOptional(byte wire) {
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
    public static TimeInForceOptional get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
