package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.enums;

/**
 * Trading capacity of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Capacity {

    /**
     * Client
     */
    CLIENT('1'),

    /**
     * Own Account
     */
    OWN_ACCOUNT('2'),

    /**
     * Market Maker
     */
    MARKET_MAKER('3'),

    /**
     * Issuer Holding
     */
    ISSUER_HOLDING('4'),

    /**
     * Issue Price Stabilizing
     */
    ISSUE_PRICE_STABILIZING('6'),

    /**
     * Riskless Principal
     */
    RISKLESS_PRINCIPAL('7'),

    /**
     * Issuer Holding Deal
     */
    ISSUER_HOLDING_DEAL('8'),

    /**
     * Issue Price Stabilizing Deal
     */
    ISSUE_PRICE_STABILIZING_DEAL('9');

    private static final Capacity[] BY_WIRE = new Capacity[256];

    static {
        for (Capacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Capacity(char wire) {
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
    public static Capacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
