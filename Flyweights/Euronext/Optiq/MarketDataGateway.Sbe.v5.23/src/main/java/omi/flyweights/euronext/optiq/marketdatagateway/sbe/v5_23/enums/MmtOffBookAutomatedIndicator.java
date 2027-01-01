package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_23.enums;

/**
 * mMTOffBookAutomatedIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MmtOffBookAutomatedIndicator {

    /**
     * Off_Book_Non_Automated
     */
    OFF_BOOK_NON_AUTOMATED('M'),

    /**
     * Off_Book_Automated
     */
    OFF_BOOK_AUTOMATED('Q'),

    /**
     * Unspecified_or_does_not_apply
     */
    UNSPECIFIED_OR_DOES_NOT_APPLY('-'),

    /**
     * mMTOffBookAutomatedIndicator
     */
    NO_VALUE('0');

    private static final MmtOffBookAutomatedIndicator[] BY_WIRE = new MmtOffBookAutomatedIndicator[256];

    static {
        for (MmtOffBookAutomatedIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MmtOffBookAutomatedIndicator(char wire) {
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
    public static MmtOffBookAutomatedIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
