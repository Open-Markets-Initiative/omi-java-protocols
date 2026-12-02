package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.enums;

/**
 * governanceIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum GovernanceIndicator {

    /**
     * Unspecified.
     */
    NO((short) 0),

    /**
     * Level 1.
     */
    N1((short) 1),

    /**
     * Level 2.
     */
    N2((short) 2),

    /**
     * New Market.
     */
    NM((short) 4),

    /**
     * Bovespa Mais.
     */
    MA((short) 5),

    /**
     * Over the counter (SOMA Market).
     */
    MB((short) 6),

    /**
     * Bovespa Mais Level 2.
     */
    M2((short) 7),

    /**
     * governanceIndicator
     */
    NO_VALUE((short) 255);

    private static final GovernanceIndicator[] BY_WIRE = new GovernanceIndicator[256];

    static {
        for (GovernanceIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    GovernanceIndicator(short wire) {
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
    public static GovernanceIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
