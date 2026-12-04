package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Competitive bidding declaration category
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Bidtranstype {

    /**
     * Competitive bidding reservation
     */
    COMPETITIVE_BIDDING_RESERVATION((short) 1),

    /**
     * Competitive bidding declaration
     */
    COMPETITIVE_BIDDING_DECLARATION((short) 2),

    /**
     * Response price declaration for a single winning entity
     */
    RESPONSE_PRICE_DECLARATION_FOR_A_SINGLE_WINNING_ENTITY((short) 3);

    private static final Bidtranstype[] BY_WIRE = new Bidtranstype[256];

    static {
        for (Bidtranstype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Bidtranstype(short wire) {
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
    public static Bidtranstype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
