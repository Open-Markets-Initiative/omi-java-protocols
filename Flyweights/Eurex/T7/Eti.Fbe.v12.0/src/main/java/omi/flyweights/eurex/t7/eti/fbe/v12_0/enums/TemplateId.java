package omi.flyweights.eurex.t7.eti.fbe.v12_0.enums;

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
     * Add Complex Instrument Request TemplateId
     */
    ADD_COMPLEX_INSTRUMENT_REQUEST(10301),

    /**
     * Add Complex Instrument Response TemplateId
     */
    ADD_COMPLEX_INSTRUMENT_RESPONSE(10302),

    /**
     * Add Flexible Instrument Request TemplateId
     */
    ADD_FLEXIBLE_INSTRUMENT_REQUEST(10309),

    /**
     * Add Flexible Instrument Response TemplateId
     */
    ADD_FLEXIBLE_INSTRUMENT_RESPONSE(10310),

    /**
     * Add Scaled Simple Instrument Request TemplateId
     */
    ADD_SCALED_SIMPLE_INSTRUMENT_REQUEST(10327),

    /**
     * Add Scaled Simple Instrument Response TemplateId
     */
    ADD_SCALED_SIMPLE_INSTRUMENT_RESPONSE(10328),

    /**
     * Amend Basket Trade Request TemplateId
     */
    AMEND_BASKET_TRADE_REQUEST(10629),

    /**
     * Approve Basket Trade Request TemplateId
     */
    APPROVE_BASKET_TRADE_REQUEST(10623),

    /**
     * Approve Reverse Tes Trade Request TemplateId
     */
    APPROVE_REVERSE_TES_TRADE_REQUEST(10631),

    /**
     * Approve Tes Trade Request TemplateId
     */
    APPROVE_TES_TRADE_REQUEST(10603),

    /**
     * Basket Approve Broadcast TemplateId
     */
    BASKET_APPROVE_BROADCAST(10627),

    /**
     * Basket Broadcast TemplateId
     */
    BASKET_BROADCAST(10625),

    /**
     * Basket Delete Broadcast TemplateId
     */
    BASKET_DELETE_BROADCAST(10626),

    /**
     * Basket Execution Broadcast TemplateId
     */
    BASKET_EXECUTION_BROADCAST(10628),

    /**
     * Basket Response TemplateId
     */
    BASKET_RESPONSE(10624),

    /**
     * Broadcast Error Notification TemplateId
     */
    BROADCAST_ERROR_NOTIFICATION(10032),

    /**
     * Clip Deletion Notification TemplateId
     */
    CLIP_DELETION_NOTIFICATION(10134),

    /**
     * Clip Execution Notification TemplateId
     */
    CLIP_EXECUTION_NOTIFICATION(10135),

    /**
     * Clip Response TemplateId
     */
    CLIP_RESPONSE(10133),

    /**
     * Cross Request TemplateId
     */
    CROSS_REQUEST(10118),

    /**
     * Cross Request Response TemplateId
     */
    CROSS_REQUEST_RESPONSE(10119),

    /**
     * Delete All Order Broadcast TemplateId
     */
    DELETE_ALL_ORDER_BROADCAST(10122),

    /**
     * Delete All Order Nr Response TemplateId
     */
    DELETE_ALL_ORDER_NR_RESPONSE(10124),

    /**
     * Delete All Order Quote Event Broadcast TemplateId
     */
    DELETE_ALL_ORDER_QUOTE_EVENT_BROADCAST(10308),

    /**
     * Delete All Order Request TemplateId
     */
    DELETE_ALL_ORDER_REQUEST(10120),

    /**
     * Delete All Order Response TemplateId
     */
    DELETE_ALL_ORDER_RESPONSE(10121),

    /**
     * Delete All Quote Broadcast TemplateId
     */
    DELETE_ALL_QUOTE_BROADCAST(10410),

    /**
     * Delete All Quote Request TemplateId
     */
    DELETE_ALL_QUOTE_REQUEST(10408),

    /**
     * Delete All Quote Response TemplateId
     */
    DELETE_ALL_QUOTE_RESPONSE(10409),

    /**
     * Delete Basket Trade Request TemplateId
     */
    DELETE_BASKET_TRADE_REQUEST(10622),

    /**
     * Delete Clip Request TemplateId
     */
    DELETE_CLIP_REQUEST(10132),

    /**
     * Delete Order Broadcast TemplateId
     */
    DELETE_ORDER_BROADCAST(10112),

    /**
     * Delete Order Complex Request TemplateId
     */
    DELETE_ORDER_COMPLEX_REQUEST(10123),

    /**
     * Delete Order Nr Response TemplateId
     */
    DELETE_ORDER_NR_RESPONSE(10111),

    /**
     * Delete Order Request TemplateId
     */
    DELETE_ORDER_REQUEST(10142),

    /**
     * Delete Order Response TemplateId
     */
    DELETE_ORDER_RESPONSE(10110),

    /**
     * Delete Order Single Request TemplateId
     */
    DELETE_ORDER_SINGLE_REQUEST(10109),

    /**
     * Delete Tes Trade Request TemplateId
     */
    DELETE_TES_TRADE_REQUEST(10602),

    /**
     * Enter Basket Trade Request TemplateId
     */
    ENTER_BASKET_TRADE_REQUEST(10620),

    /**
     * Enter Clip Request TemplateId
     */
    ENTER_CLIP_REQUEST(10131),

    /**
     * Enter Tes Trade Request TemplateId
     */
    ENTER_TES_TRADE_REQUEST(10600),

    /**
     * Forced Logout Notification TemplateId
     */
    FORCED_LOGOUT_NOTIFICATION(10012),

    /**
     * Forced User Logout Notification TemplateId
     */
    FORCED_USER_LOGOUT_NOTIFICATION(10043),

    /**
     * Heartbeat TemplateId
     */
    HEARTBEAT(10011),

    /**
     * Heartbeat Notification TemplateId
     */
    HEARTBEAT_NOTIFICATION(10023),

    /**
     * Inquire Enrichment Rule Id List Request TemplateId
     */
    INQUIRE_ENRICHMENT_RULE_ID_LIST_REQUEST(10040),

    /**
     * Inquire Enrichment Rule Id List Response TemplateId
     */
    INQUIRE_ENRICHMENT_RULE_ID_LIST_RESPONSE(10041),

    /**
     * Inquire Mm Parameter Request TemplateId
     */
    INQUIRE_MM_PARAMETER_REQUEST(10305),

    /**
     * Inquire Mm Parameter Response TemplateId
     */
    INQUIRE_MM_PARAMETER_RESPONSE(10306),

    /**
     * Inquire Margin Based Risk Limit Request TemplateId
     */
    INQUIRE_MARGIN_BASED_RISK_LIMIT_REQUEST(10323),

    /**
     * Inquire Margin Based Risk Limit Response TemplateId
     */
    INQUIRE_MARGIN_BASED_RISK_LIMIT_RESPONSE(10324),

    /**
     * Inquire Pre Trade Risk Limits Request TemplateId
     */
    INQUIRE_PRE_TRADE_RISK_LIMITS_REQUEST(10311),

    /**
     * Inquire Session List Request TemplateId
     */
    INQUIRE_SESSION_LIST_REQUEST(10035),

    /**
     * Inquire Session List Response TemplateId
     */
    INQUIRE_SESSION_LIST_RESPONSE(10036),

    /**
     * Inquire User Request TemplateId
     */
    INQUIRE_USER_REQUEST(10038),

    /**
     * Inquire User Response TemplateId
     */
    INQUIRE_USER_RESPONSE(10039),

    /**
     * Legal Notification Broadcast TemplateId
     */
    LEGAL_NOTIFICATION_BROADCAST(10037),

    /**
     * Logon Request TemplateId
     */
    LOGON_REQUEST(10000),

    /**
     * Logon Request Encrypted TemplateId
     */
    LOGON_REQUEST_ENCRYPTED(19000),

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
     * Mm Parameter Definition Request TemplateId
     */
    MM_PARAMETER_DEFINITION_REQUEST(10303),

    /**
     * Mm Parameter Definition Response TemplateId
     */
    MM_PARAMETER_DEFINITION_RESPONSE(10304),

    /**
     * Mass Order TemplateId
     */
    MASS_ORDER(10115),

    /**
     * Mass Order Ack TemplateId
     */
    MASS_ORDER_ACK(10116),

    /**
     * Mass Quote Request TemplateId
     */
    MASS_QUOTE_REQUEST(10405),

    /**
     * Mass Quote Response TemplateId
     */
    MASS_QUOTE_RESPONSE(10406),

    /**
     * Modify Basket Trade Request TemplateId
     */
    MODIFY_BASKET_TRADE_REQUEST(10621),

    /**
     * Modify Order Complex Request TemplateId
     */
    MODIFY_ORDER_COMPLEX_REQUEST(10114),

    /**
     * Modify Order Complex Short Request TemplateId
     */
    MODIFY_ORDER_COMPLEX_SHORT_REQUEST(10130),

    /**
     * Modify Order Nr Response TemplateId
     */
    MODIFY_ORDER_NR_RESPONSE(10108),

    /**
     * Modify Order Request TemplateId
     */
    MODIFY_ORDER_REQUEST(10140),

    /**
     * Modify Order Response TemplateId
     */
    MODIFY_ORDER_RESPONSE(10107),

    /**
     * Modify Order Short Request TemplateId
     */
    MODIFY_ORDER_SHORT_REQUEST(10141),

    /**
     * Modify Order Single Request TemplateId
     */
    MODIFY_ORDER_SINGLE_REQUEST(10106),

    /**
     * Modify Order Single Short Request TemplateId
     */
    MODIFY_ORDER_SINGLE_SHORT_REQUEST(10126),

    /**
     * Modify Tes Trade Request TemplateId
     */
    MODIFY_TES_TRADE_REQUEST(10601),

    /**
     * New Order Complex Request TemplateId
     */
    NEW_ORDER_COMPLEX_REQUEST(10113),

    /**
     * New Order Complex Short Request TemplateId
     */
    NEW_ORDER_COMPLEX_SHORT_REQUEST(10129),

    /**
     * New Order Nr Response TemplateId
     */
    NEW_ORDER_NR_RESPONSE(10102),

    /**
     * New Order Request TemplateId
     */
    NEW_ORDER_REQUEST(10138),

    /**
     * New Order Response TemplateId
     */
    NEW_ORDER_RESPONSE(10101),

    /**
     * New Order Short Request TemplateId
     */
    NEW_ORDER_SHORT_REQUEST(10139),

    /**
     * New Order Single Request TemplateId
     */
    NEW_ORDER_SINGLE_REQUEST(10100),

    /**
     * New Order Single Short Request TemplateId
     */
    NEW_ORDER_SINGLE_SHORT_REQUEST(10125),

    /**
     * News Broadcast TemplateId
     */
    NEWS_BROADCAST(10031),

    /**
     * Order Exec Notification TemplateId
     */
    ORDER_EXEC_NOTIFICATION(10104),

    /**
     * Order Exec Report Broadcast TemplateId
     */
    ORDER_EXEC_REPORT_BROADCAST(10117),

    /**
     * Order Exec Response TemplateId
     */
    ORDER_EXEC_RESPONSE(10103),

    /**
     * Party Action Report TemplateId
     */
    PARTY_ACTION_REPORT(10042),

    /**
     * Party Entitlements Update Report TemplateId
     */
    PARTY_ENTITLEMENTS_UPDATE_REPORT(10034),

    /**
     * Ping Request TemplateId
     */
    PING_REQUEST(10320),

    /**
     * Ping Response TemplateId
     */
    PING_RESPONSE(10321),

    /**
     * Pre Trade Risk Limit Response TemplateId
     */
    PRE_TRADE_RISK_LIMIT_RESPONSE(10313),

    /**
     * Pre Trade Risk Limits Definition Request TemplateId
     */
    PRE_TRADE_RISK_LIMITS_DEFINITION_REQUEST(10312),

    /**
     * Quote Activation Notification TemplateId
     */
    QUOTE_ACTIVATION_NOTIFICATION(10411),

    /**
     * Quote Activation Request TemplateId
     */
    QUOTE_ACTIVATION_REQUEST(10403),

    /**
     * Quote Activation Response TemplateId
     */
    QUOTE_ACTIVATION_RESPONSE(10404),

    /**
     * Quote Execution Report TemplateId
     */
    QUOTE_EXECUTION_REPORT(10407),

    /**
     * Rfq Request TemplateId
     */
    RFQ_REQUEST(10401),

    /**
     * Rfq Response TemplateId
     */
    RFQ_RESPONSE(10402),

    /**
     * Reject TemplateId
     */
    REJECT(10010),

    /**
     * Retransmit Me Message Request TemplateId
     */
    RETRANSMIT_ME_MESSAGE_REQUEST(10026),

    /**
     * Retransmit Me Message Response TemplateId
     */
    RETRANSMIT_ME_MESSAGE_RESPONSE(10027),

    /**
     * Retransmit Request TemplateId
     */
    RETRANSMIT_REQUEST(10008),

    /**
     * Retransmit Response TemplateId
     */
    RETRANSMIT_RESPONSE(10009),

    /**
     * Reverse Tes Trade Request TemplateId
     */
    REVERSE_TES_TRADE_REQUEST(10630),

    /**
     * Risk Notification Broadcast TemplateId
     */
    RISK_NOTIFICATION_BROADCAST(10033),

    /**
     * Srqs Create Deal Notification TemplateId
     */
    SRQS_CREATE_DEAL_NOTIFICATION(10708),

    /**
     * Srqs Deal Notification TemplateId
     */
    SRQS_DEAL_NOTIFICATION(10709),

    /**
     * Srqs Deal Response TemplateId
     */
    SRQS_DEAL_RESPONSE(10705),

    /**
     * Srqs Enter Quote Request TemplateId
     */
    SRQS_ENTER_QUOTE_REQUEST(10702),

    /**
     * Srqs Hit Quote Request TemplateId
     */
    SRQS_HIT_QUOTE_REQUEST(10704),

    /**
     * Srqs Inquire Smart Respondent Request TemplateId
     */
    SRQS_INQUIRE_SMART_RESPONDENT_REQUEST(10718),

    /**
     * Srqs Inquire Smart Respondent Response TemplateId
     */
    SRQS_INQUIRE_SMART_RESPONDENT_RESPONSE(10719),

    /**
     * Srqs Negotiation Notification TemplateId
     */
    SRQS_NEGOTIATION_NOTIFICATION(10713),

    /**
     * Srqs Negotiation Requester Notification TemplateId
     */
    SRQS_NEGOTIATION_REQUESTER_NOTIFICATION(10712),

    /**
     * Srqs Negotiation Status Notification TemplateId
     */
    SRQS_NEGOTIATION_STATUS_NOTIFICATION(10715),

    /**
     * Srqs Open Negotiation Notification TemplateId
     */
    SRQS_OPEN_NEGOTIATION_NOTIFICATION(10711),

    /**
     * Srqs Open Negotiation Request TemplateId
     */
    SRQS_OPEN_NEGOTIATION_REQUEST(10700),

    /**
     * Srqs Open Negotiation Requester Notification TemplateId
     */
    SRQS_OPEN_NEGOTIATION_REQUESTER_NOTIFICATION(10710),

    /**
     * Srqs Quote Notification TemplateId
     */
    SRQS_QUOTE_NOTIFICATION(10707),

    /**
     * Srqs Quote Response TemplateId
     */
    SRQS_QUOTE_RESPONSE(10703),

    /**
     * Srqs Quote Snapshot Notification TemplateId
     */
    SRQS_QUOTE_SNAPSHOT_NOTIFICATION(10723),

    /**
     * Srqs Quote Snapshot Request TemplateId
     */
    SRQS_QUOTE_SNAPSHOT_REQUEST(10720),

    /**
     * Srqs Quoting Status Request TemplateId
     */
    SRQS_QUOTING_STATUS_REQUEST(10717),

    /**
     * Srqs Response TemplateId
     */
    SRQS_RESPONSE(10722),

    /**
     * Srqs Status Broadcast TemplateId
     */
    SRQS_STATUS_BROADCAST(10714),

    /**
     * Srqs Update Deal Status Request TemplateId
     */
    SRQS_UPDATE_DEAL_STATUS_REQUEST(10706),

    /**
     * Srqs Update Negotiation Request TemplateId
     */
    SRQS_UPDATE_NEGOTIATION_REQUEST(10701),

    /**
     * Service Availability Broadcast TemplateId
     */
    SERVICE_AVAILABILITY_BROADCAST(10030),

    /**
     * Service Availability Market Broadcast TemplateId
     */
    SERVICE_AVAILABILITY_MARKET_BROADCAST(10044),

    /**
     * Status Broadcast TemplateId
     */
    STATUS_BROADCAST(10045),

    /**
     * Subscribe Request TemplateId
     */
    SUBSCRIBE_REQUEST(10025),

    /**
     * Subscribe Response TemplateId
     */
    SUBSCRIBE_RESPONSE(10005),

    /**
     * Tes Approve Broadcast TemplateId
     */
    TES_APPROVE_BROADCAST(10607),

    /**
     * Tes Broadcast TemplateId
     */
    TES_BROADCAST(10604),

    /**
     * Tes Compression Run Status Broadcast TemplateId
     */
    TES_COMPRESSION_RUN_STATUS_BROADCAST(10618),

    /**
     * Tes Compression Run Status Request TemplateId
     */
    TES_COMPRESSION_RUN_STATUS_REQUEST(10616),

    /**
     * Tes Compression Run Status Response TemplateId
     */
    TES_COMPRESSION_RUN_STATUS_RESPONSE(10617),

    /**
     * Tes Delete Broadcast TemplateId
     */
    TES_DELETE_BROADCAST(10606),

    /**
     * Tes Execution Broadcast TemplateId
     */
    TES_EXECUTION_BROADCAST(10610),

    /**
     * Tes Response TemplateId
     */
    TES_RESPONSE(10611),

    /**
     * Tes Reversal Broadcast TemplateId
     */
    TES_REVERSAL_BROADCAST(10632),

    /**
     * Tes Trade Broadcast TemplateId
     */
    TES_TRADE_BROADCAST(10614),

    /**
     * Tes Trading Session Status Broadcast TemplateId
     */
    TES_TRADING_SESSION_STATUS_BROADCAST(10615),

    /**
     * Tes Upload Broadcast TemplateId
     */
    TES_UPLOAD_BROADCAST(10613),

    /**
     * Tm Trading Session Status Broadcast TemplateId
     */
    TM_TRADING_SESSION_STATUS_BROADCAST(10501),

    /**
     * Throttle Update Notification TemplateId
     */
    THROTTLE_UPDATE_NOTIFICATION(10028),

    /**
     * Trade Broadcast TemplateId
     */
    TRADE_BROADCAST(10500),

    /**
     * Trading Session Status Broadcast TemplateId
     */
    TRADING_SESSION_STATUS_BROADCAST(10307),

    /**
     * Unsubscribe Request TemplateId
     */
    UNSUBSCRIBE_REQUEST(10006),

    /**
     * Unsubscribe Response TemplateId
     */
    UNSUBSCRIBE_RESPONSE(10007),

    /**
     * Update Remaining Risk Allowance Base Request TemplateId
     */
    UPDATE_REMAINING_RISK_ALLOWANCE_BASE_REQUEST(10325),

    /**
     * Update Remaining Risk Allowance Base Response TemplateId
     */
    UPDATE_REMAINING_RISK_ALLOWANCE_BASE_RESPONSE(10326),

    /**
     * Upload Tes Trade Request TemplateId
     */
    UPLOAD_TES_TRADE_REQUEST(10612),

    /**
     * User Login Request TemplateId
     */
    USER_LOGIN_REQUEST(10018),

    /**
     * User Login Request Encrypted TemplateId
     */
    USER_LOGIN_REQUEST_ENCRYPTED(19018),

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
