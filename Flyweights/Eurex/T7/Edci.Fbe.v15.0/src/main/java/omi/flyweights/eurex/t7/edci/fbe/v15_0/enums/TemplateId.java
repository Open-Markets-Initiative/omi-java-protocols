package omi.flyweights.eurex.t7.edci.fbe.v15_0.enums;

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
     * Cross Request Notification TemplateId
     */
    CROSS_REQUEST_NOTIFICATION(10907),

    /**
     * Delete Order Broadcast TemplateId
     */
    DELETE_ORDER_BROADCAST(10902),

    /**
     * Enter Clip Request Notification TemplateId
     */
    ENTER_CLIP_REQUEST_NOTIFICATION(10906),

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
     * Legal Notification Broadcast TemplateId
     */
    LEGAL_NOTIFICATION_BROADCAST(10035),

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
     * Order Reject Notification TemplateId
     */
    ORDER_REJECT_NOTIFICATION(10014),

    /**
     * Partition List Notification TemplateId
     */
    PARTITION_LIST_NOTIFICATION(10037),

    /**
     * Party Action Report TemplateId
     */
    PARTY_ACTION_REPORT(10038),

    /**
     * Party Entitlements Update Report TemplateId
     */
    PARTY_ENTITLEMENTS_UPDATE_REPORT(10034),

    /**
     * Reject TemplateId
     */
    REJECT(10010),

    /**
     * Retransmit Request TemplateId
     */
    RETRANSMIT_REQUEST(10008),

    /**
     * Retransmit Response TemplateId
     */
    RETRANSMIT_RESPONSE(10009),

    /**
     * Rfq Notification TemplateId
     */
    RFQ_NOTIFICATION(10905),

    /**
     * Risk Notification Broadcast TemplateId
     */
    RISK_NOTIFICATION_BROADCAST(10033),

    /**
     * Service Availability Market Broadcast TemplateId
     */
    SERVICE_AVAILABILITY_MARKET_BROADCAST(10044),

    /**
     * Session List Notification TemplateId
     */
    SESSION_LIST_NOTIFICATION(10036),

    /**
     * Session Status Broadcast TemplateId
     */
    SESSION_STATUS_BROADCAST(10903),

    /**
     * Status Broadcast TemplateId
     */
    STATUS_BROADCAST(10045),

    /**
     * Trading Action Request TemplateId
     */
    TRADING_ACTION_REQUEST(10908),

    /**
     * Trading Action Response TemplateId
     */
    TRADING_ACTION_RESPONSE(10909),

    /**
     * User Login Request TemplateId
     */
    USER_LOGIN_REQUEST(10018),

    /**
     * User Login Response TemplateId
     */
    USER_LOGIN_RESPONSE(10019),

    /**
     * User Logout Request TemplateId
     */
    USER_LOGOUT_REQUEST(10029),

    /**
     * User Logout Response TemplateId
     */
    USER_LOGOUT_RESPONSE(10024);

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
