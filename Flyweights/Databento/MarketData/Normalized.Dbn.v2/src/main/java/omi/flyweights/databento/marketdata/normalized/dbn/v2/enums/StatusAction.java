package omi.flyweights.databento.marketdata.normalized.dbn.v2.enums;

/**
 * The type of status change
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum StatusAction {

    /**
     * None
     */
    NONE(0),

    /**
     * Pre Open
     */
    PRE_OPEN(1),

    /**
     * Pre Cross
     */
    PRE_CROSS(2),

    /**
     * Quoting
     */
    QUOTING(3),

    /**
     * Cross
     */
    CROSS(4),

    /**
     * Rotation
     */
    ROTATION(5),

    /**
     * New Price Indication
     */
    NEW_PRICE_INDICATION(6),

    /**
     * Trading
     */
    TRADING(7),

    /**
     * Halt
     */
    HALT(8),

    /**
     * Pause
     */
    PAUSE(9),

    /**
     * Suspend
     */
    SUSPEND(10),

    /**
     * Pre Close
     */
    PRE_CLOSE(11),

    /**
     * Close
     */
    CLOSE(12),

    /**
     * Post Close
     */
    POST_CLOSE(13),

    /**
     * Ssr Change
     */
    SSR_CHANGE(14),

    /**
     * Not Available For Trading
     */
    NOT_AVAILABLE_FOR_TRADING(15);

    private static final StatusAction[] VALUES = values();

    private final int wire;

    StatusAction(int wire) {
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
    public static StatusAction get(int wire) {
        for (StatusAction value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
