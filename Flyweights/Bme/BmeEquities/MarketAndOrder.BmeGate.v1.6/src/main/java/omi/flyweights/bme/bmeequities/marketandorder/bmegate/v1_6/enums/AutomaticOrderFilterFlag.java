package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Automatic Order Filter Flag
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AutomaticOrderFilterFlag {

    /**
     * For Orders Entered By An Authorized Trader
     */
    FOR_ORDERS_ENTERED_BY_AN_AUTHORIZED_TRADER('2'),

    /**
     * For Authorized Arbitration Orders
     */
    FOR_AUTHORIZED_ARBITRATION_ORDERS('g'),

    /**
     * For Orders Not Entered By An Authorized Trader
     */
    FOR_ORDERS_NOT_ENTERED_BY_AN_AUTHORIZED_TRADER('C'),

    /**
     * N/A
     */
    NOT_APPLICABLE(' ');

    private static final AutomaticOrderFilterFlag[] BY_WIRE = new AutomaticOrderFilterFlag[256];

    static {
        for (AutomaticOrderFilterFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AutomaticOrderFilterFlag(char wire) {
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
    public static AutomaticOrderFilterFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
