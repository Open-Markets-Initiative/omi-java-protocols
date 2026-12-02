package omi.flyweights.databento.marketdata.normalized.dbn.v1.enums;

/**
 * Further information about a status update
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TradingEvent {

    /**
     * None
     */
    NONE(0),

    /**
     * No Cancel
     */
    NO_CANCEL(1),

    /**
     * Change Trading Session
     */
    CHANGE_TRADING_SESSION(2),

    /**
     * Implied Matching On
     */
    IMPLIED_MATCHING_ON(3),

    /**
     * Implied Matching Off
     */
    IMPLIED_MATCHING_OFF(4);

    private static final TradingEvent[] VALUES = values();

    private final int wire;

    TradingEvent(int wire) {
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
    public static TradingEvent get(int wire) {
        for (TradingEvent value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
