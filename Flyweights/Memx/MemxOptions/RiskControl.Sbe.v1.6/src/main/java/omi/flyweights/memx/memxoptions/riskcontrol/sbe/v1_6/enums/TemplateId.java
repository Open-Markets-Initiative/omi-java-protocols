package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.enums;

/**
 * T8 Identifier of the message template
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * RiskSettingsQueryMessage
     */
    RISK_SETTINGS_QUERY_MESSAGE((short) 1),

    /**
     * ActiveRiskThresholdChangeReqMessage
     */
    ACTIVE_RISK_THRESHOLD_CHANGE_REQ_MESSAGE((short) 2),

    /**
     * ActiveRiskAcknowledgementReqMessage
     */
    ACTIVE_RISK_ACKNOWLEDGEMENT_REQ_MESSAGE((short) 3),

    /**
     * CPVolumeThresholdChangeReqMessage
     */
    CP_VOLUME_THRESHOLD_CHANGE_REQ_MESSAGE((short) 4),

    /**
     * CPExecutedNotionalThresholdChangeReqMessage
     */
    CP_EXECUTED_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE((short) 5),

    /**
     * CPTotalExecutionsThresholdChangeReqMessage
     */
    CP_TOTAL_EXECUTIONS_THRESHOLD_CHANGE_REQ_MESSAGE((short) 6),

    /**
     * CPPercentOutstandingContractsThresholdChangeReqMessage
     */
    CP_PERCENT_OUTSTANDING_CONTRACTS_THRESHOLD_CHANGE_REQ_MESSAGE((short) 7),

    /**
     * CPBreachCountThresholdChangeReqMessage
     */
    CP_BREACH_COUNT_THRESHOLD_CHANGE_REQ_MESSAGE((short) 8),

    /**
     * ManualCPBreachTriggerReqMessage
     */
    MANUAL_CP_BREACH_TRIGGER_REQ_MESSAGE((short) 9),

    /**
     * CPClearBreachReqMessage
     */
    CP_CLEAR_BREACH_REQ_MESSAGE((short) 10),

    /**
     * SingleOrderAllowISOOrdersChangeReqMessage
     */
    SINGLE_ORDER_ALLOW_ISO_ORDERS_CHANGE_REQ_MESSAGE((short) 11),

    /**
     * SingleOrderAllowOrdersInCrossedMarketChangeReqMessage
     */
    SINGLE_ORDER_ALLOW_ORDERS_IN_CROSSED_MARKET_CHANGE_REQ_MESSAGE((short) 12),

    /**
     * SingleOrderMaxNotionalChangeReqMessage
     */
    SINGLE_ORDER_MAX_NOTIONAL_CHANGE_REQ_MESSAGE((short) 13),

    /**
     * SingleOrderMaxContractsChangeReqMessage
     */
    SINGLE_ORDER_MAX_CONTRACTS_CHANGE_REQ_MESSAGE((short) 14),

    /**
     * CPGrossNotionalThresholdChangeReqMessage
     */
    CP_GROSS_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE((short) 18),

    /**
     * CPMarketOrderGrossNotionalThresholdChangeReqMessage
     */
    CP_MARKET_ORDER_GROSS_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE((short) 19),

    /**
     * CPNetNotionalThresholdChangeReqMessage
     */
    CP_NET_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE((short) 20),

    /**
     * CPMarketOrderNetNotionalThresholdChangeReqMessage
     */
    CP_MARKET_ORDER_NET_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE((short) 21),

    /**
     * CPDuplicateOrderThresholdChangeReqMessage
     */
    CP_DUPLICATE_ORDER_THRESHOLD_CHANGE_REQ_MESSAGE((short) 22),

    /**
     * CPOrderRateThresholdChangeReqMessage
     */
    CP_ORDER_RATE_THRESHOLD_CHANGE_REQ_MESSAGE((short) 23),

    /**
     * ActiveRiskThresholdStateMessage
     */
    ACTIVE_RISK_THRESHOLD_STATE_MESSAGE((short) 30),

    /**
     * ActiveRiskThresholdChangeRejMessage
     */
    ACTIVE_RISK_THRESHOLD_CHANGE_REJ_MESSAGE((short) 31),

    /**
     * ActiveRiskAcknowledgedMessage
     */
    ACTIVE_RISK_ACKNOWLEDGED_MESSAGE((short) 32),

    /**
     * ActiveRiskAcknowledgeRejMessage
     */
    ACTIVE_RISK_ACKNOWLEDGE_REJ_MESSAGE((short) 33),

    /**
     * ActiveRiskQuantityUpdateNotificationMessage
     */
    ACTIVE_RISK_QUANTITY_UPDATE_NOTIFICATION_MESSAGE((short) 34),

    /**
     * CPVolumeThresholdStateMessage
     */
    CP_VOLUME_THRESHOLD_STATE_MESSAGE((short) 35),

    /**
     * CPExecutedNotionalThresholdStateMessage
     */
    CP_EXECUTED_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 36),

    /**
     * CPTotalExecutionsThresholdStateMessage
     */
    CP_TOTAL_EXECUTIONS_THRESHOLD_STATE_MESSAGE((short) 37),

    /**
     * CPPercentOutstandingContractsThresholdStateMessage
     */
    CP_PERCENT_OUTSTANDING_CONTRACTS_THRESHOLD_STATE_MESSAGE((short) 38),

    /**
     * CPBreachCountThresholdStateMessage
     */
    CP_BREACH_COUNT_THRESHOLD_STATE_MESSAGE((short) 39),

    /**
     * ManualCPBreachTriggerPendingMessage
     */
    MANUAL_CP_BREACH_TRIGGER_PENDING_MESSAGE((short) 40),

    /**
     * ManualCPBreachTriggerDoneMessage
     */
    MANUAL_CP_BREACH_TRIGGER_DONE_MESSAGE((short) 41),

    /**
     * RiskThresholdUpdateRejMessage
     */
    RISK_THRESHOLD_UPDATE_REJ_MESSAGE((short) 42),

    /**
     * PassiveRiskThresholdNotificationMessage
     */
    PASSIVE_RISK_THRESHOLD_NOTIFICATION_MESSAGE((short) 43),

    /**
     * SingleOrderAllowISOOrdersStateMessage
     */
    SINGLE_ORDER_ALLOW_ISO_ORDERS_STATE_MESSAGE((short) 44),

    /**
     * SingleOrderAllowOrdersInCrossedMarketStateMessage
     */
    SINGLE_ORDER_ALLOW_ORDERS_IN_CROSSED_MARKET_STATE_MESSAGE((short) 45),

    /**
     * SingleOrderMaxNotionalThresholdStateMessage
     */
    SINGLE_ORDER_MAX_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 46),

    /**
     * SingleOrderMaxContractsThresholdStateMessage
     */
    SINGLE_ORDER_MAX_CONTRACTS_THRESHOLD_STATE_MESSAGE((short) 47),

    /**
     * RiskSettingsQueryDoneMessage
     */
    RISK_SETTINGS_QUERY_DONE_MESSAGE((short) 48),

    /**
     * RiskSettingsQueryRejMessage
     */
    RISK_SETTINGS_QUERY_REJ_MESSAGE((short) 49),

    /**
     * ManualCPBreachTriggerRejMessage
     */
    MANUAL_CP_BREACH_TRIGGER_REJ_MESSAGE((short) 50),

    /**
     * BreachClearRejMessage
     */
    BREACH_CLEAR_REJ_MESSAGE((short) 51),

    /**
     * BreachClearedMessage
     */
    BREACH_CLEARED_MESSAGE((short) 52),

    /**
     * CPGrossNotionalThresholdStateMessage
     */
    CP_GROSS_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 60),

    /**
     * CPMarketOrderGrossNotionalThresholdStateMessage
     */
    CP_MARKET_ORDER_GROSS_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 61),

    /**
     * CPNetNotionalThresholdStateMessage
     */
    CP_NET_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 62),

    /**
     * CPMarketOrderNetNotionalThresholdStateMessage
     */
    CP_MARKET_ORDER_NET_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 63),

    /**
     * CPDuplicateOrderThresholdStateMessage
     */
    CP_DUPLICATE_ORDER_THRESHOLD_STATE_MESSAGE((short) 64),

    /**
     * CPOrderRateThresholdStateMessage
     */
    CP_ORDER_RATE_THRESHOLD_STATE_MESSAGE((short) 65);

    private static final TemplateId[] BY_WIRE = new TemplateId[256];

    static {
        for (TemplateId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TemplateId(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
