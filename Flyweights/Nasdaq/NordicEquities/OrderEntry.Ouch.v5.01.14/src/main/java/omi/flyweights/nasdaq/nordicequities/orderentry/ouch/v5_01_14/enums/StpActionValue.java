package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.enums;

/**
 * Action taken when self trade prevention triggers
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StpActionValue {

    /**
     * Cancel Passive Order
     */
    CANCEL_PASSIVE_ORDER('1'),

    /**
     * Cancel Aggressive Order
     */
    CANCEL_AGGRESSIVE_ORDER('2'),

    /**
     * Cancel Both Orders
     */
    CANCEL_BOTH_ORDERS('3'),

    /**
     * Create A Transfer Transaction
     */
    CREATE_A_TRANSFER_TRANSACTION('4');

    private static final StpActionValue[] BY_WIRE = new StpActionValue[256];

    static {
        for (StpActionValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StpActionValue(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static StpActionValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
