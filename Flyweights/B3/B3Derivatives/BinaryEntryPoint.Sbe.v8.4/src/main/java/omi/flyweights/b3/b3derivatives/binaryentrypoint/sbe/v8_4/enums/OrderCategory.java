package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * orderCategory
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderCategory {

    /**
     * RESULT_OF_OPTIONS_EXERCISE
     */
    RESULT_OF_OPTIONS_EXERCISE('B'),

    /**
     * RESULT_OF_ASSIGNMENT_FROM_AN_OPTIONS_EXERCISE
     */
    RESULT_OF_ASSIGNMENT_FROM_AN_OPTIONS_EXERCISE('C'),

    /**
     * RESULT_OF_AUTOMATIC_OPTIONS_EXERCISE
     */
    RESULT_OF_AUTOMATIC_OPTIONS_EXERCISE('D'),

    /**
     * RESULT_OF_MIDPOINT_ORDER
     */
    RESULT_OF_MIDPOINT_ORDER('E'),

    /**
     * RESULT_OF_BLOCK_BOOK_TRADE
     */
    RESULT_OF_BLOCK_BOOK_TRADE('F'),

    /**
     * RESULT_OF_TRADE_AT_CLOSE
     */
    RESULT_OF_TRADE_AT_CLOSE('G'),

    /**
     * RESULT_OF_TRADE_AT_AVERAGE
     */
    RESULT_OF_TRADE_AT_AVERAGE('H'),

    /**
     * IMPLIED_ORDER
     */
    IMPLIED_ORDER('7'),

    /**
     * orderCategory
     */
    NO_VALUE('0');

    private static final OrderCategory[] BY_WIRE = new OrderCategory[256];

    static {
        for (OrderCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderCategory(char wire) {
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
    public static OrderCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
