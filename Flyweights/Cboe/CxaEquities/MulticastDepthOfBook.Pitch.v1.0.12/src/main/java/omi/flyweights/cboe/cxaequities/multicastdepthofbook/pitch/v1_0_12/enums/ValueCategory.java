package omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.enums;

/**
 * Category of the calculated value.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ValueCategory {

    /**
     * Closing Price
     */
    CLOSING_PRICE('1'),

    /**
     * I Nav Values Etf
     */
    I_NAV_VALUES_ETF('2'),

    /**
     * Index Values
     */
    INDEX_VALUES('3'),

    /**
     * Eod Nav From Issuer
     */
    EOD_NAV_FROM_ISSUER('4');

    private static final ValueCategory[] BY_WIRE = new ValueCategory[256];

    static {
        for (ValueCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ValueCategory(char wire) {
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
    public static ValueCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
