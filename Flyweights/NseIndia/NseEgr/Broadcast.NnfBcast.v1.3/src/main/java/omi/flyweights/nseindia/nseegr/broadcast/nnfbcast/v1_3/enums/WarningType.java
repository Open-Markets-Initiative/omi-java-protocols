package omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.enums;

/**
 * One if the turnover limit is about to be exceeded, two if it is exceeded and the broker is deactivated.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WarningType {

    /**
     * Turnover Limit About To Be Exceeded
     */
    TURNOVER_LIMIT_ABOUT_TO_BE_EXCEEDED((short) 1),

    /**
     * Turnover Limit Exceeded And The Broker Deactivated
     */
    TURNOVER_LIMIT_EXCEEDED_AND_THE_BROKER_DEACTIVATED((short) 2);

    private static final WarningType[] VALUES = values();

    private final short wire;

    WarningType(short wire) {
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
    public static WarningType get(short wire) {
        for (WarningType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
