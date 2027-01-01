package omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums;

/**
 * This field is used to denote the sale condition associated with a trade transaction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleConditionLevel3 {

    /**
     * Executed Outside Normal Market Hours
     */
    EXECUTED_OUTSIDE_NORMAL_MARKET_HOURS('T'),

    /**
     * Executed Outside Normal Market Hours and Trade Reported Late
     */
    EXECUTED_OUTSIDE_NORMAL_MARKET_HOURS_AND_TRADE_REPORTED_LATE('U'),

    /**
     * Executed During Normal Market Hours and Trade Reported Late
     */
    EXECUTED_DURING_NORMAL_MARKET_HOURS_AND_TRADE_REPORTED_LATE('Z'),

    /**
     * Not Available
     */
    NOT_AVAILABLE(' ');

    private static final SaleConditionLevel3[] BY_WIRE = new SaleConditionLevel3[256];

    static {
        for (SaleConditionLevel3 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleConditionLevel3(char wire) {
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
    public static SaleConditionLevel3 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
