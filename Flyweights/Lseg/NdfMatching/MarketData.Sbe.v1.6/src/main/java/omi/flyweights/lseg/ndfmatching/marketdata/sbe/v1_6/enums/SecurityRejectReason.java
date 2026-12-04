package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * SecurityRejectReason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityRejectReason {

    /**
     * Market_Data_Subscription_Already_Requested
     */
    MARKET_DATA_SUBSCRIPTION_ALREADY_REQUESTED('1'),

    /**
     * Security_Definition_Subscription_Already_Active
     */
    SECURITY_DEFINITION_SUBSCRIPTION_ALREADY_ACTIVE('2'),

    /**
     * Inexistent_Security_Definition_Subscription
     */
    INEXISTENT_SECURITY_DEFINITION_SUBSCRIPTION('3'),

    /**
     * Incorrect_Subscription_Request_Type
     */
    INCORRECT_SUBSCRIPTION_REQUEST_TYPE('4'),

    /**
     * Incorrect_Security_Request_Type
     */
    INCORRECT_SECURITY_REQUEST_TYPE('5'),

    /**
     * SecurityRejectReason
     */
    NO_VALUE('0');

    private static final SecurityRejectReason[] BY_WIRE = new SecurityRejectReason[256];

    static {
        for (SecurityRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityRejectReason(char wire) {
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
    public static SecurityRejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
