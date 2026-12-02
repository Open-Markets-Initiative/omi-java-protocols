package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Indicates which order flow type a Passive Dark order elects to interact with
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MatchingStateParticipation {

    /**
     * Active Orders Only
     */
    ACTIVE_ORDERS_ONLY('1'),

    /**
     * Passive Orders Only
     */
    PASSIVE_ORDERS_ONLY('2'),

    /**
     * Both Active And Passive Orders
     */
    BOTH_ACTIVE_AND_PASSIVE_ORDERS('3');

    private static final MatchingStateParticipation[] BY_WIRE = new MatchingStateParticipation[256];

    static {
        for (MatchingStateParticipation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MatchingStateParticipation(char wire) {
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
    public static MatchingStateParticipation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
