package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Competitive bidding declaration method
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Bidexecinsttype {

    /**
     * Single winning entity
     */
    SINGLE_WINNING_ENTITY((short) 1),

    /**
     * Multiple winning entities at a single price
     */
    MULTIPLE_WINNING_ENTITIES_AT_A_SINGLE_PRICE((short) 2),

    /**
     * Multiple winning entities at multiple prices
     */
    MULTIPLE_WINNING_ENTITIES_AT_MULTIPLE_PRICES((short) 3);

    private static final Bidexecinsttype[] BY_WIRE = new Bidexecinsttype[256];

    static {
        for (Bidexecinsttype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Bidexecinsttype(short wire) {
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
    public static Bidexecinsttype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
