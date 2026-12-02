package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Open price type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenPriceType {

    /**
     * Indicative price calculated and published every second during the pre-opening auction
     */
    INDICATIVE('I'),

    /**
     * Traded open price as a result of opening after the day pre-opening auction
     */
    TRADED('T'),

    /**
     * No price
     */
    NO_PRICE('N');

    private static final OpenPriceType[] BY_WIRE = new OpenPriceType[256];

    static {
        for (OpenPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenPriceType(char wire) {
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
    public static OpenPriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
