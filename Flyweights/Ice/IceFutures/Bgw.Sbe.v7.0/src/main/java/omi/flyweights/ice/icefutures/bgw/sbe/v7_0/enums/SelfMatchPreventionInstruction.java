package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * selfMatchPreventionInstruction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SelfMatchPreventionInstruction {

    /**
     * CancelRestingOrder
     */
    CANCEL_RESTING_ORDER('R'),

    /**
     * CancelTakingOrder
     */
    CANCEL_TAKING_ORDER('T'),

    /**
     * CancelBothOrders
     */
    CANCEL_BOTH_ORDERS('B'),

    /**
     * selfMatchPreventionInstruction
     */
    NO_VALUE('0');

    private static final SelfMatchPreventionInstruction[] BY_WIRE = new SelfMatchPreventionInstruction[256];

    static {
        for (SelfMatchPreventionInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SelfMatchPreventionInstruction(char wire) {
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
    public static SelfMatchPreventionInstruction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
