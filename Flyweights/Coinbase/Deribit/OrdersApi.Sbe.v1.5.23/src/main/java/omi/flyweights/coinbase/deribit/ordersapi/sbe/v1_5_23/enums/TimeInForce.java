package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums;

/**
 * timeInForce
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Immediate-or-cancel
     */
    IMMEDIATE_OR_CANCEL((byte) -2),

    /**
     * Fill-or-kill
     */
    FILL_OR_KILL((byte) -1),

    /**
     * Good-til-cancel
     */
    GOOD_TIL_CANCEL((byte) 0),

    /**
     * Good-til-day, cancelled at the next 08:00 UTC settlement
     */
    GOOD_TIL_DAY((byte) 1);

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
