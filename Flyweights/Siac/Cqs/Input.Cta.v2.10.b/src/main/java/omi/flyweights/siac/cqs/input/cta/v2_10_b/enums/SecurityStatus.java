package omi.flyweights.siac.cqs.input.cta.v2_10_b.enums;

/**
 * Trading action on the Trading Status (Category T Type S) message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatus {

    /**
     * Security Status Not Applicable
     */
    SECURITY_STATUS_NOT_APPLICABLE(' '),

    /**
     * Trading Halt
     */
    TRADING_HALT('2'),

    /**
     * Resume
     */
    RESUME('3'),

    /**
     * Price Indication
     */
    PRICE_INDICATION('5'),

    /**
     * Trading Range Indication
     */
    TRADING_RANGE_INDICATION('6'),

    /**
     * Market Imbalance Buy
     */
    MARKET_IMBALANCE_BUY('7'),

    /**
     * Market Imbalance Sell
     */
    MARKET_IMBALANCE_SELL('8'),

    /**
     * Closing Imbalance Buy
     */
    CLOSING_IMBALANCE_BUY('9'),

    /**
     * Closing Imbalance Sell
     */
    CLOSING_IMBALANCE_SELL('A'),

    /**
     * No Market Imbalance
     */
    NO_MARKET_IMBALANCE('C'),

    /**
     * No Closing Imbalance
     */
    NO_CLOSING_IMBALANCE('D'),

    /**
     * Short Sale Restriction
     */
    SHORT_SALE_RESTRICTION('E'),

    /**
     * Limit Up Limit Down Luld Reference Price
     */
    LIMIT_UP_LIMIT_DOWN_LULD_REFERENCE_PRICE('F');

    private static final SecurityStatus[] BY_WIRE = new SecurityStatus[256];

    static {
        for (SecurityStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityStatus(char wire) {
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
    public static SecurityStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
