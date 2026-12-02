package omi.flyweights.coinbase.coinbasederivatives.session.tcp.v1_2.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * LogonMessage
     */
    SESSION_LOGON_MESSAGE(100),

    /**
     * LogonConfMessage
     */
    SESSION_LOGON_CONF_MESSAGE(200),

    /**
     * LogoutMessage
     */
    SESSION_LOGOUT_MESSAGE(101),

    /**
     * LoggedOutMessage
     */
    SESSION_LOGGED_OUT_MESSAGE(201),

    /**
     * HeartbeatMessage
     */
    SESSION_HEARTBEAT_MESSAGE(10),

    /**
     * TestRequestMessage
     */
    SESSION_TEST_REQUEST_MESSAGE(11),

    /**
     * ResendRequestMessage
     */
    SESSION_RESEND_REQUEST_MESSAGE(102),

    /**
     * GapFillMessage
     */
    SESSION_GAP_FILL_MESSAGE(202),

    /**
     * RejectMessage
     */
    REJECT_MESSAGE(210);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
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
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
