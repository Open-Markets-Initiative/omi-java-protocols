package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * shortSaleDetail
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSaleDetail {

    /**
     * NoPriceTest
     */
    NO_PRICE_TEST(' '),

    /**
     * IntradayPriceDrop
     */
    INTRADAY_PRICE_DROP('A'),

    /**
     * RemainsFromPriorDay
     */
    REMAINS_FROM_PRIOR_DAY('C'),

    /**
     * Deactivated
     */
    DEACTIVATED('D'),

    /**
     * NotAvailable
     */
    NOT_AVAILABLE('N');

    private static final ShortSaleDetail[] BY_WIRE = new ShortSaleDetail[256];

    static {
        for (ShortSaleDetail value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortSaleDetail(char wire) {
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
    public static ShortSaleDetail get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
