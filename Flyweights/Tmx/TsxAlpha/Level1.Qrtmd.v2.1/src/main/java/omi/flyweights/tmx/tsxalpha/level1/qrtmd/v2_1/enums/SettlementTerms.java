package omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.enums;

/**
 * Settlement terms associated with the order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementTerms {

    /**
     * Default
     */
    DEFAULT(' '),

    /**
     * Cash
     */
    CASH('C'),

    /**
     * Non Net
     */
    NON_NET('N'),

    /**
     * Derivatives Related Contingent Equity Trade
     */
    DERIVATIVES_RELATED_CONTINGENT_EQUITY_TRADE('M'),

    /**
     * Cash Today
     */
    CASH_TODAY('T'),

    /**
     * There is a valid Settlement Date associated with the order
     */
    SETTLEMENT_DATE('D');

    private static final SettlementTerms[] BY_WIRE = new SettlementTerms[256];

    static {
        for (SettlementTerms value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementTerms(char wire) {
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
    public static SettlementTerms get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
