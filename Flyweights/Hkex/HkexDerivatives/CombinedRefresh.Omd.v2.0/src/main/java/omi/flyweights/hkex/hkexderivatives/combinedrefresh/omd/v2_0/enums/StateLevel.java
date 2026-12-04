package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_0.enums;

/**
 * Indicates the level which a state applies to
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StateLevel {

    /**
     * Exchange
     */
    EXCHANGE('E'),

    /**
     * Market
     */
    MARKET('M'),

    /**
     * Instrument Type
     */
    INSTRUMENT_TYPE('T'),

    /**
     * Combo Type
     */
    COMBO_TYPE('t'),

    /**
     * Instrument Class
     */
    INSTRUMENT_CLASS('C'),

    /**
     * Combo Class
     */
    COMBO_CLASS('c');

    private static final StateLevel[] BY_WIRE = new StateLevel[256];

    static {
        for (StateLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StateLevel(char wire) {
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
    public static StateLevel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
