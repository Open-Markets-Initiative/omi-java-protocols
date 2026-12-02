package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.enums;

/**
 * Status of this request
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PurgeStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' '),

    /**
     * Matching Engine Is Not Available
     */
    MATCHING_ENGINE_IS_NOT_AVAILABLE('C'),

    /**
     * Exceeded Test Symbol Throttle Or Test Symbol Not Allowed
     */
    EXCEEDED_TEST_SYMBOL_THROTTLE_OR_TEST_SYMBOL_NOT_ALLOWED('E'),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('J'),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O'),

    /**
     * Request Is Not Permitted For This Session
     */
    REQUEST_IS_NOT_PERMITTED_FOR_THIS_SESSION('P'),

    /**
     * Invalid Symbol Id
     */
    INVALID_SYMBOL_ID('S'),

    /**
     * Mpid Not Permitted
     */
    MPID_NOT_PERMITTED('X'),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final PurgeStatus[] BY_WIRE = new PurgeStatus[256];

    static {
        for (PurgeStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PurgeStatus(char wire) {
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
    public static PurgeStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
