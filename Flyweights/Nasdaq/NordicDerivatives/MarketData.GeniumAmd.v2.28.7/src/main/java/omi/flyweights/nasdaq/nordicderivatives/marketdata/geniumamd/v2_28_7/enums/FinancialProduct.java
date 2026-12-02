package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums;

/**
 * Values: 0 = Not applicable 1 = Option 2 = Forward 3 = Future 4 = FRA 5 = Cash 6 = Payment 7 = Exchange Rate 8 = Interest Rate Swap 9 = REPO 10 = Synthetic Box Leg/Reference 11 = Standard Combination 12 = Guarantee 13 = OTC General 14 = Equity Warrant 15 = Security Lending 16 = Non deliverable rolling spot 17 = Strip
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FinancialProduct {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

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
     * Synthetic Box Leg Reference
     */
    SYNTHETIC_BOX_LEG_REFERENCE((short) 10),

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
     * Non Deliverable Rolling Spot
     */
    NON_DELIVERABLE_ROLLING_SPOT((short) 16),

    /**
     * Strip
     */
    STRIP((short) 17);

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
