package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Defines the TypeOfAskPrice values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfAskPrice {

    /**
     * Limit Order
     */
    LIMIT_ORDER((short) 0),

    /**
     * Market Order
     */
    MARKET_ORDER((short) 1),

    /**
     * At Opening Order Nsc Only
     */
    AT_OPENING_ORDER_NSC_ONLY((short) 2);

    private static final TypeOfAskPrice[] BY_WIRE = new TypeOfAskPrice[256];

    static {
        for (TypeOfAskPrice value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TypeOfAskPrice(short wire) {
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
    public static TypeOfAskPrice get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
