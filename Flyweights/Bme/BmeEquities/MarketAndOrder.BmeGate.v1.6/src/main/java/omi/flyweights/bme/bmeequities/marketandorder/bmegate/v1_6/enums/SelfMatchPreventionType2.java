package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Self Match Prevention Type 2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SelfMatchPreventionType2 {

    /**
     * Na Or Default Behaviour Aggressive Order Is Rejected
     */
    NA_OR_DEFAULT_BEHAVIOUR_AGGRESSIVE_ORDER_IS_REJECTED(' '),

    /**
     * Reject Aggressive Order
     */
    REJECT_AGGRESSIVE_ORDER('1'),

    /**
     * Cancel pasive order
     */
    CANCEL_PASIVE_ORDER('2'),

    /**
     * Cancel Both Passive And Aggressive Order
     */
    CANCEL_BOTH_PASSIVE_AND_AGGRESSIVE_ORDER('3'),

    /**
     * no order gets cancelled, both aggressive and passive orders remain (only valid for SpainAtMid Direct orders)
     */
    NO_ORDER_CANCELLED('4');

    private static final SelfMatchPreventionType2[] BY_WIRE = new SelfMatchPreventionType2[256];

    static {
        for (SelfMatchPreventionType2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SelfMatchPreventionType2(char wire) {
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
    public static SelfMatchPreventionType2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
