package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

/**
 * See Stock Execution Venues
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StockVenue {

    /**
     * Not Applicable (non-QCC stock leg execution)
     */
    NOT_APPLICABLE('X'),

    /**
     * Cheevers
     */
    CHEEVERS('G'),

    /**
     * Libucki
     */
    LIBUCKI('H'),

    /**
     * FOG Equities
     */
    FOG_EQUITIES('I'),

    /**
     * Nasdaq Execution Services
     */
    NASDAQ_EXECUTION_SERVICES('N');

    private static final StockVenue[] BY_WIRE = new StockVenue[256];

    static {
        for (StockVenue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StockVenue(char wire) {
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
    public static StockVenue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
