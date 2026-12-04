package omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v1_47.enums;

/**
 * Indicates the level which a state applies
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum StateLevel {

    /**
     * Market
     */
    MARKET(1),

    /**
     * Instrument Type
     */
    INSTRUMENT_TYPE(2),

    /**
     * Instrument Class
     */
    INSTRUMENT_CLASS(3),

    /**
     * Instrument Series
     */
    INSTRUMENT_SERIES(4),

    /**
     * Underlying
     */
    UNDERLYING(5),

    /**
     * End Of Business Day
     */
    END_OF_BUSINESS_DAY(99);

    private static final StateLevel[] VALUES = values();

    private final int wire;

    StateLevel(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static StateLevel get(int wire) {
        for (StateLevel value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
