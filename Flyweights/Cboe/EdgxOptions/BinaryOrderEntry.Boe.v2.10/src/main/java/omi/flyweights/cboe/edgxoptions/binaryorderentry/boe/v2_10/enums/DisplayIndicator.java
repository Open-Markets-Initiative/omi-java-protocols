package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums;

/**
 * Defines the DisplayIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisplayIndicator {

    /**
     * Determined By Port Level Setting
     */
    DETERMINED_BY_PORT_LEVEL_SETTING('V'),

    /**
     * Price Adjust
     */
    PRICE_ADJUST('P'),

    /**
     * Multiple Price Adjust
     */
    MULTIPLE_PRICE_ADJUST('m'),

    /**
     * Reject The Order If It Cannot Be Booked And Displayed Without Adjustment
     */
    REJECT_THE_ORDER_IF_IT_CANNOT_BE_BOOKED_AND_DISPLAYED_WITHOUT_ADJUSTMENT('R');

    private static final DisplayIndicator[] BY_WIRE = new DisplayIndicator[256];

    static {
        for (DisplayIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisplayIndicator(char wire) {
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
    public static DisplayIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
