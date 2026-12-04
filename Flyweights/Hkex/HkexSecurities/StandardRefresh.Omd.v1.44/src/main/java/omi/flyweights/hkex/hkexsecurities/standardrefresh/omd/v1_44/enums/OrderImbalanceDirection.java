package omi.flyweights.hkex.hkexsecurities.standardrefresh.omd.v1_44.enums;

/**
 * Indicates the imbalance direction when the matchable buy quantity and sell quantity at IEP are not equal.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderImbalanceDirection {

    /**
     * Buy Equals Sell
     */
    BUY_EQUALS_SELL('N'),

    /**
     * Buy Surplus
     */
    BUY_SURPLUS('B'),

    /**
     * Sell Surplus
     */
    SELL_SURPLUS('S'),

    /**
     * Not Applicable Iep Not Available
     */
    NOT_APPLICABLE_IEP_NOT_AVAILABLE(' ');

    private static final OrderImbalanceDirection[] BY_WIRE = new OrderImbalanceDirection[256];

    static {
        for (OrderImbalanceDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderImbalanceDirection(char wire) {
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
    public static OrderImbalanceDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
