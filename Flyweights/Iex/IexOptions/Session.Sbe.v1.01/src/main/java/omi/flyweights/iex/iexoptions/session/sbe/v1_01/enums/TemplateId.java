package omi.flyweights.iex.iexoptions.session.sbe.v1_01.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * LoginRequestMessage
     */
    LOGIN_REQUEST_MESSAGE(1),

    /**
     * LoginResponseMessage
     */
    LOGIN_RESPONSE_MESSAGE(2),

    /**
     * GatewayHeartbeatMessage
     */
    GATEWAY_HEARTBEAT_MESSAGE(3),

    /**
     * ClientHeartbeatMessage
     */
    CLIENT_HEARTBEAT_MESSAGE(4),

    /**
     * LogoutRequestMessage
     */
    LOGOUT_REQUEST_MESSAGE(5),

    /**
     * TerminateMessage
     */
    TERMINATE_MESSAGE(6),

    /**
     * SequencedMessageHeaderMessage
     */
    SEQUENCED_MESSAGE_HEADER_MESSAGE(7),

    /**
     * SubsessionJoinMessage
     */
    SUBSESSION_JOIN_MESSAGE(8),

    /**
     * SubsessionJoinResponseMessage
     */
    SUBSESSION_JOIN_RESPONSE_MESSAGE(9),

    /**
     * SubsessionLeaveMessage
     */
    SUBSESSION_LEAVE_MESSAGE(10),

    /**
     * SubsessionLeaveResponseMessage
     */
    SUBSESSION_LEAVE_RESPONSE_MESSAGE(11);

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
