package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.enums;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' '),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A'),

    /**
     * Invalid Scope
     */
    INVALID_SCOPE('B'),

    /**
     * Invalid Purge Group
     */
    INVALID_PURGE_GROUP('C'),

    /**
     * Not In Live Order Window
     */
    NOT_IN_LIVE_ORDER_WINDOW('D'),

    /**
     * Invalid Product Group Code
     */
    INVALID_PRODUCT_GROUP_CODE('E'),

    /**
     * Invalid Product Type
     */
    INVALID_PRODUCT_TYPE('F'),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I'),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O'),

    /**
     * Invalid Operator Id
     */
    INVALID_OPERATOR_ID('g'),

    /**
     * Invalid Operator Location
     */
    INVALID_OPERATOR_LOCATION('h'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*'),

    /**
     * Undefined
     */
    UNDEFINED('Z');

    private static final MassCancelStatus[] BY_WIRE = new MassCancelStatus[256];

    static {
        for (MassCancelStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassCancelStatus(char wire) {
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
    public static MassCancelStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
