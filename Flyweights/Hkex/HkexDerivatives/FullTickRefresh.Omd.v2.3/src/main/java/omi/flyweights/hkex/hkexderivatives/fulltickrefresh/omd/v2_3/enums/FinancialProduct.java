package omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_3.enums;

/**
 * Financial Product
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialProduct {

    /**
     * Options
     */
    OPTIONS('O'),

    /**
     * Forward
     */
    FORWARD('F'),

    /**
     * Futures
     */
    FUTURES('U'),

    /**
     * Fra
     */
    FRA('A'),

    /**
     * Cash
     */
    CASH('C'),

    /**
     * Payment
     */
    PAYMENT('P'),

    /**
     * Exchange Rate
     */
    EXCHANGE_RATE('E'),

    /**
     * Interest Rate Swap
     */
    INTEREST_RATE_SWAP('S'),

    /**
     * Not Available
     */
    NOT_AVAILABLE(' ');

    private static final FinancialProduct[] BY_WIRE = new FinancialProduct[256];

    static {
        for (FinancialProduct value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FinancialProduct(char wire) {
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
    public static FinancialProduct get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
