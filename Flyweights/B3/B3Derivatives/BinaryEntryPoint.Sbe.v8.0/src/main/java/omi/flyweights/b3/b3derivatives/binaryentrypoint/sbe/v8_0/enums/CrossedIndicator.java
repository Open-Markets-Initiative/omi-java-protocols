package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.enums;

/**
 * crossedIndicator
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum CrossedIndicator {

    /**
     * STRUCTURED_TRANSACTION
     */
    STRUCTURED_TRANSACTION(1001),

    /**
     * OPERATIONAL_ERROR
     */
    OPERATIONAL_ERROR(1002),

    /**
     * TWAP_VWAP
     */
    TWAP_VWAP(1003),

    /**
     * crossedIndicator
     */
    NO_VALUE(0);

    private static final CrossedIndicator[] VALUES = values();

    private final int wire;

    CrossedIndicator(int wire) {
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
    public static CrossedIndicator get(int wire) {
        for (CrossedIndicator value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
