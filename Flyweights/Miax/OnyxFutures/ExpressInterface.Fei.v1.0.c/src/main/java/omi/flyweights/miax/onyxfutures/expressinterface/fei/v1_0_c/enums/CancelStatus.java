package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.enums;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' '),

    /**
     * Duplicate Client Order Id
     */
    DUPLICATE_CLIENT_ORDER_ID('A'),

    /**
     * Not In Live Order Window
     */
    NOT_IN_LIVE_ORDER_WINDOW('B'),

    /**
     * Cannot Find Order With Target Client Order Id
     */
    CANNOT_FIND_ORDER_WITH_TARGET_CLIENT_ORDER_ID('D'),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I'),

    /**
     * Mpid Does Not Match Target Order
     */
    MPID_DOES_NOT_MATCH_TARGET_ORDER('J'),

    /**
     * Invalid For Current Trading Status
     */
    INVALID_FOR_CURRENT_TRADING_STATUS('N'),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O'),

    /**
     * Invalid Instrument Id
     */
    INVALID_INSTRUMENT_ID('S'),

    /**
     * Invalid Target Order Id
     */
    INVALID_TARGET_ORDER_ID('T'),

    /**
     * Invalid Order Id Or Its Use
     */
    INVALID_ORDER_ID_OR_ITS_USE('e'),

    /**
     * Request Not Permitted
     */
    REQUEST_NOT_PERMITTED('f'),

    /**
     * Invalid Operator Id
     */
    INVALID_OPERATOR_ID('g'),

    /**
     * Invalid Operator Location
     */
    INVALID_OPERATOR_LOCATION('h'),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final CancelStatus[] BY_WIRE = new CancelStatus[256];

    static {
        for (CancelStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelStatus(char wire) {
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
    public static CancelStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
