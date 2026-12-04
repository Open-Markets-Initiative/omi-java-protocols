package omi.flyweights.bmv.bmvmarketdata.product24.intra.v1_1.enums;

/**
 * See the table of Type of Operation Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OperationType {

    /**
     * Cash
     */
    CASH('C'),

    /**
     * Public Offering
     */
    PUBLIC_OFFERING('O'),

    /**
     * Registration Operation
     */
    REGISTRATION_OPERATION('R'),

    /**
     * Overallocation
     */
    OVERALLOCATION('A'),

    /**
     * Reciprocal Subscription
     */
    RECIPROCAL_SUBSCRIPTION('S'),

    /**
     * Public Buy Offering
     */
    PUBLIC_BUY_OFFERING('F'),

    /**
     * Trades At Closing
     */
    TRADES_AT_CLOSING('H'),

    /**
     * Medium Price
     */
    MEDIUM_PRICE('M'),

    /**
     * Operation By Exception
     */
    OPERATION_BY_EXCEPTION('X'),

    /**
     * Average For The Day
     */
    AVERAGE_FOR_THE_DAY('P'),

    /**
     * After Closing
     */
    AFTER_CLOSING('D'),

    /**
     * Inav Trading
     */
    INAV_TRADING('N');

    private static final OperationType[] BY_WIRE = new OperationType[256];

    static {
        for (OperationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OperationType(char wire) {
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
    public static OperationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
