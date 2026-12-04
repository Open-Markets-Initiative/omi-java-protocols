package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * How the opening or closing price was derived.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenCloseIndicator {

    /**
     * Ut
     */
    UT('A'),

    /**
     * At
     */
    AT('B'),

    /**
     * Mid Of Bbo
     */
    MID_OF_BBO('C'),

    /**
     * Last At
     */
    LAST_AT('D'),

    /**
     * Last Ut
     */
    LAST_UT('E'),

    /**
     * Manual
     */
    MANUAL('F'),

    /**
     * Vwap
     */
    VWAP('H'),

    /**
     * Previous Close
     */
    PREVIOUS_CLOSE('I'),

    /**
     * Zero
     */
    ZERO('J'),

    /**
     * Vwap Of N Volume
     */
    VWAP_OF_N_VOLUME('L'),

    /**
     * Best Bid
     */
    BEST_BID('U'),

    /**
     * Best Offer
     */
    BEST_OFFER('V'),

    /**
     * Reference Price
     */
    REFERENCE_PRICE('Y');

    private static final OpenCloseIndicator[] BY_WIRE = new OpenCloseIndicator[256];

    static {
        for (OpenCloseIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenCloseIndicator(char wire) {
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
    public static OpenCloseIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
