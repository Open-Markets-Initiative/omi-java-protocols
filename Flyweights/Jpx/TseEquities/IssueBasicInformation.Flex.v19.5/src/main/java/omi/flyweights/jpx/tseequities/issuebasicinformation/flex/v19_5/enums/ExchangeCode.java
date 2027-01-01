package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Exchange the information belongs to. This section is a space in Control Message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExchangeCode {

    /**
     * Tokyo Stock Exchange
     */
    TOKYO_STOCK_EXCHANGE('1'),

    /**
     * Nagoya Stock Exchange
     */
    NAGOYA_STOCK_EXCHANGE('3'),

    /**
     * Fukuoka Stock Exchange
     */
    FUKUOKA_STOCK_EXCHANGE('6'),

    /**
     * Sapporo Securities Exchange
     */
    SAPPORO_SECURITIES_EXCHANGE('8'),

    /**
     * Do not use for the time being
     */
    OTHER('0'),

    /**
     * This section is a space in Control Message.
     */
    NOT_APPLICABLE(' ');

    private static final ExchangeCode[] BY_WIRE = new ExchangeCode[256];

    static {
        for (ExchangeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExchangeCode(char wire) {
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
    public static ExchangeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
