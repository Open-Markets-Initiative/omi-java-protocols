package omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.enums;

/**
 * Whether the turnover limit is about to exceed or has exceeded
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WarningType {

    /**
     * Turnover Limit About To Exceed
     */
    TURNOVER_LIMIT_ABOUT_TO_EXCEED((short) 1),

    /**
     * The broker has been deactivated
     */
    TURNOVER_LIMIT_EXCEEDED((short) 2);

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
