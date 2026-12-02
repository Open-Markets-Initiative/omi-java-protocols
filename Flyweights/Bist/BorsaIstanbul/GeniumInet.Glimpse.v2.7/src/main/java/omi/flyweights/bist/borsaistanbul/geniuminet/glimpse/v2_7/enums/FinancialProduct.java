package omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.enums;

/**
 * Financial product type of the order book
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FinancialProduct {

    /**
     * Option
     */
    OPTION((short) 1),

    /**
     * Forward
     */
    FORWARD((short) 2),

    /**
     * Future
     */
    FUTURE((short) 3),

    /**
     * Fra
     */
    FRA((short) 4),

    /**
     * Cash
     */
    CASH((short) 5),

    /**
     * Payment
     */
    PAYMENT((short) 6),

    /**
     * Exchange Rate
     */
    EXCHANGE_RATE((short) 7),

    /**
     * Interest Rate Swap
     */
    INTEREST_RATE_SWAP((short) 8),

    /**
     * Repo
     */
    REPO((short) 9),

    /**
     * Synthetic Box Leg Or Reference
     */
    SYNTHETIC_BOX_LEG_OR_REFERENCE((short) 10),

    /**
     * Standard Combination
     */
    STANDARD_COMBINATION((short) 11),

    /**
     * Guarantee
     */
    GUARANTEE((short) 12),

    /**
     * Otc General
     */
    OTC_GENERAL((short) 13),

    /**
     * Equity Warrant
     */
    EQUITY_WARRANT((short) 14),

    /**
     * Security Lending
     */
    SECURITY_LENDING((short) 15),

    /**
     * Certificate
     */
    CERTIFICATE((short) 18);

    private static final FinancialProduct[] BY_WIRE = new FinancialProduct[256];

    static {
        for (FinancialProduct value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FinancialProduct(short wire) {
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
    public static FinancialProduct get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
