package omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums;

/**
 * This field is used to denote the sale condition associated with a trade transaction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleConditionLevel {

    /**
     * Regular Trade
     */
    REGULAR_TRADE('@'),

    /**
     * Cash Trade
     */
    CASH_TRADE('C'),

    /**
     * Next Day
     */
    NEXT_DAY('N'),

    /**
     * Seller
     */
    SELLER('R');

    private static final SaleConditionLevel[] BY_WIRE = new SaleConditionLevel[256];

    static {
        for (SaleConditionLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleConditionLevel(char wire) {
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
    public static SaleConditionLevel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
