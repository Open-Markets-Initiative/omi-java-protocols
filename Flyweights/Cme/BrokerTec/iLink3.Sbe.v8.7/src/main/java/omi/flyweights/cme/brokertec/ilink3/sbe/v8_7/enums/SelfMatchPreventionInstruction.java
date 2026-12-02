package omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.enums;

/**
 * Used to act upon the outcome when a self-match is detected and an order is prevented from trading against another order with the same SelfMatchPreventionID (Tag 2362). 1=Cancel newest signifies that incoming order is cancelled. 2=Cancel Oldest signifies that the resting order is cancelled. Absence of this field (with Tag 2362) is interpreted as cancel oldest
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SelfMatchPreventionInstruction {

    /**
     * Cancel Newest
     */
    CANCEL_NEWEST('N'),

    /**
     * Cancel Oldest
     */
    CANCEL_OLDEST('O');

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
