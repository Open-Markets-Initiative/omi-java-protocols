package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v28_2_1.enums;

/**
 * Off book automated indicator.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OffBookAutomatedIndicator {

    /**
     * Off Book Non Automated
     */
    OFF_BOOK_NON_AUTOMATED('M'),

    /**
     * Off Book Automated
     */
    OFF_BOOK_AUTOMATED('Q'),

    /**
     * Unspecified Or Does Not Apply
     */
    UNSPECIFIED_OR_DOES_NOT_APPLY('-');

    private static final OffBookAutomatedIndicator[] BY_WIRE = new OffBookAutomatedIndicator[256];

    static {
        for (OffBookAutomatedIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OffBookAutomatedIndicator(char wire) {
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
    public static OffBookAutomatedIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
