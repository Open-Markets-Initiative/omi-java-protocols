package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * End of month count convention.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum EndOfMonthCountConvention {

    /**
     * Blank
     */
    BLANK(0x0L),

    /**
     * SAME
     */
    SAME(0x1L),

    /**
     * LAST360
     */
    LAST_360(0x2L),

    /**
     * LAST
     */
    LAST(0x3L);

    private static final EndOfMonthCountConvention[] VALUES = values();

    private final long wire;

    EndOfMonthCountConvention(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static EndOfMonthCountConvention get(long wire) {
        for (EndOfMonthCountConvention value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
