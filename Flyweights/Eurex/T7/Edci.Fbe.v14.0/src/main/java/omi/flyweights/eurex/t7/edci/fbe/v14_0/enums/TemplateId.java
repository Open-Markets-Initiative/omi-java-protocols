package omi.flyweights.eurex.t7.edci.fbe.v14_0.enums;

/**
 * Defines the TemplateId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * No Value
     */
    NO_VALUE(65535),

    /**
     * Delete Order Broadcast TemplateId
     */
    DELETE_ORDER_BROADCAST(10902),

    /**
     * Forced Logout Notification TemplateId
     */
    FORCED_LOGOUT_NOTIFICATION(10012),

    /**
     * Heartbeat TemplateId
     */
    HEARTBEAT(10011),

    /**
     * Heartbeat Notification TemplateId
     */
    HEARTBEAT_NOTIFICATION(10023),

    /**
     * Logon Request TemplateId
     */
    LOGON_REQUEST(10000),

    /**
     * Logon Response TemplateId
     */
    LOGON_RESPONSE(10001),

    /**
     * Logout Request TemplateId
     */
    LOGOUT_REQUEST(10002),

    /**
     * Logout Response TemplateId
     */
    LOGOUT_RESPONSE(10003),

    /**
     * Order Exec Report Broadcast TemplateId
     */
    ORDER_EXEC_REPORT_BROADCAST(10901),

    /**
     * Partition List Notification TemplateId
     */
    PARTITION_LIST_NOTIFICATION(10037),

    /**
     * Reject TemplateId
     */
    REJECT(10010),

    /**
     * Session List Notification TemplateId
     */
    SESSION_LIST_NOTIFICATION(10036),

    /**
     * Session Status Broadcast TemplateId
     */
    SESSION_STATUS_BROADCAST(10903);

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
