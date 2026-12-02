package omi.flyweights.databento.marketdata.normalized.dbn.v2.enums;

/**
 * The input symbology type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StypeIn {

    /**
     * Instrument Id
     */
    INSTRUMENT_ID((short) 0),

    /**
     * Raw Symbol
     */
    RAW_SYMBOL((short) 1),

    /**
     * Smart
     */
    SMART((short) 2),

    /**
     * Continuous
     */
    CONTINUOUS((short) 3),

    /**
     * Parent
     */
    PARENT((short) 4),

    /**
     * Nasdaq Symbol
     */
    NASDAQ_SYMBOL((short) 5),

    /**
     * Cms Symbol
     */
    CMS_SYMBOL((short) 6),

    /**
     * Isin
     */
    ISIN((short) 7),

    /**
     * Us Code
     */
    US_CODE((short) 8),

    /**
     * Bbg Comp Id
     */
    BBG_COMP_ID((short) 9),

    /**
     * Bbg Comp Ticker
     */
    BBG_COMP_TICKER((short) 10),

    /**
     * Figi
     */
    FIGI((short) 11),

    /**
     * Figi Ticker
     */
    FIGI_TICKER((short) 12),

    /**
     * Listing Id
     */
    LISTING_ID((short) 13),

    /**
     * Issuer Id
     */
    ISSUER_ID((short) 14),

    /**
     * Security Id
     */
    SECURITY_ID((short) 15),

    /**
     * The input symbology type
     */
    NO_VALUE((short) 255);

    private static final StypeIn[] BY_WIRE = new StypeIn[256];

    static {
        for (StypeIn value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StypeIn(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static StypeIn get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
