package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * How the order is displayed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisplayValue {

    /**
     * Display
     */
    DISPLAY('Y'),

    /**
     * Non Display
     */
    NON_DISPLAY('N'),

    /**
     * Auction On Demand
     */
    AUCTION_ON_DEMAND('A'),

    /**
     * Nordic Mid
     */
    NORDIC_MID('M'),

    /**
     * Pure Stream
     */
    PURE_STREAM('S'),

    /**
     * Auction Volume Discovery
     */
    AUCTION_VOLUME_DISCOVERY('V');

    private static final DisplayValue[] BY_WIRE = new DisplayValue[256];

    static {
        for (DisplayValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisplayValue(char wire) {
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
    public static DisplayValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
