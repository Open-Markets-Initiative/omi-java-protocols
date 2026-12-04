package omi.memx.memxoptions.riskcontrol.sbe.v1_6.enums;

import java.util.Optional;

/**
 * T8 Identifier of the message template
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * RiskSettingsQueryMessage
     */
    RISK_SETTINGS_QUERY_MESSAGE((short) 1, "RiskSettingsQueryMessage"),

    /**
     * ActiveRiskThresholdChangeReqMessage
     */
    ACTIVE_RISK_THRESHOLD_CHANGE_REQ_MESSAGE((short) 2, "ActiveRiskThresholdChangeReqMessage"),

    /**
     * ActiveRiskAcknowledgementReqMessage
     */
    ACTIVE_RISK_ACKNOWLEDGEMENT_REQ_MESSAGE((short) 3, "ActiveRiskAcknowledgementReqMessage"),

    /**
     * CPVolumeThresholdChangeReqMessage
     */
    CP_VOLUME_THRESHOLD_CHANGE_REQ_MESSAGE((short) 4, "CPVolumeThresholdChangeReqMessage"),

    /**
     * CPExecutedNotionalThresholdChangeReqMessage
     */
    CP_EXECUTED_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE((short) 5, "CPExecutedNotionalThresholdChangeReqMessage"),

    /**
     * CPTotalExecutionsThresholdChangeReqMessage
     */
    CP_TOTAL_EXECUTIONS_THRESHOLD_CHANGE_REQ_MESSAGE((short) 6, "CPTotalExecutionsThresholdChangeReqMessage"),

    /**
     * CPPercentOutstandingContractsThresholdChangeReqMessage
     */
    CP_PERCENT_OUTSTANDING_CONTRACTS_THRESHOLD_CHANGE_REQ_MESSAGE((short) 7, "CPPercentOutstandingContractsThresholdChangeReqMessage"),

    /**
     * CPBreachCountThresholdChangeReqMessage
     */
    CP_BREACH_COUNT_THRESHOLD_CHANGE_REQ_MESSAGE((short) 8, "CPBreachCountThresholdChangeReqMessage"),

    /**
     * ManualCPBreachTriggerReqMessage
     */
    MANUAL_CP_BREACH_TRIGGER_REQ_MESSAGE((short) 9, "ManualCPBreachTriggerReqMessage"),

    /**
     * CPClearBreachReqMessage
     */
    CP_CLEAR_BREACH_REQ_MESSAGE((short) 10, "CPClearBreachReqMessage"),

    /**
     * SingleOrderAllowISOOrdersChangeReqMessage
     */
    SINGLE_ORDER_ALLOW_ISO_ORDERS_CHANGE_REQ_MESSAGE((short) 11, "SingleOrderAllowISOOrdersChangeReqMessage"),

    /**
     * SingleOrderAllowOrdersInCrossedMarketChangeReqMessage
     */
    SINGLE_ORDER_ALLOW_ORDERS_IN_CROSSED_MARKET_CHANGE_REQ_MESSAGE((short) 12, "SingleOrderAllowOrdersInCrossedMarketChangeReqMessage"),

    /**
     * SingleOrderMaxNotionalChangeReqMessage
     */
    SINGLE_ORDER_MAX_NOTIONAL_CHANGE_REQ_MESSAGE((short) 13, "SingleOrderMaxNotionalChangeReqMessage"),

    /**
     * SingleOrderMaxContractsChangeReqMessage
     */
    SINGLE_ORDER_MAX_CONTRACTS_CHANGE_REQ_MESSAGE((short) 14, "SingleOrderMaxContractsChangeReqMessage"),

    /**
     * CPGrossNotionalThresholdChangeReqMessage
     */
    CP_GROSS_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE((short) 18, "CPGrossNotionalThresholdChangeReqMessage"),

    /**
     * CPMarketOrderGrossNotionalThresholdChangeReqMessage
     */
    CP_MARKET_ORDER_GROSS_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE((short) 19, "CPMarketOrderGrossNotionalThresholdChangeReqMessage"),

    /**
     * CPNetNotionalThresholdChangeReqMessage
     */
    CP_NET_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE((short) 20, "CPNetNotionalThresholdChangeReqMessage"),

    /**
     * CPMarketOrderNetNotionalThresholdChangeReqMessage
     */
    CP_MARKET_ORDER_NET_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE((short) 21, "CPMarketOrderNetNotionalThresholdChangeReqMessage"),

    /**
     * CPDuplicateOrderThresholdChangeReqMessage
     */
    CP_DUPLICATE_ORDER_THRESHOLD_CHANGE_REQ_MESSAGE((short) 22, "CPDuplicateOrderThresholdChangeReqMessage"),

    /**
     * CPOrderRateThresholdChangeReqMessage
     */
    CP_ORDER_RATE_THRESHOLD_CHANGE_REQ_MESSAGE((short) 23, "CPOrderRateThresholdChangeReqMessage"),

    /**
     * ActiveRiskThresholdStateMessage
     */
    ACTIVE_RISK_THRESHOLD_STATE_MESSAGE((short) 30, "ActiveRiskThresholdStateMessage"),

    /**
     * ActiveRiskThresholdChangeRejMessage
     */
    ACTIVE_RISK_THRESHOLD_CHANGE_REJ_MESSAGE((short) 31, "ActiveRiskThresholdChangeRejMessage"),

    /**
     * ActiveRiskAcknowledgedMessage
     */
    ACTIVE_RISK_ACKNOWLEDGED_MESSAGE((short) 32, "ActiveRiskAcknowledgedMessage"),

    /**
     * ActiveRiskAcknowledgeRejMessage
     */
    ACTIVE_RISK_ACKNOWLEDGE_REJ_MESSAGE((short) 33, "ActiveRiskAcknowledgeRejMessage"),

    /**
     * ActiveRiskQuantityUpdateNotificationMessage
     */
    ACTIVE_RISK_QUANTITY_UPDATE_NOTIFICATION_MESSAGE((short) 34, "ActiveRiskQuantityUpdateNotificationMessage"),

    /**
     * CPVolumeThresholdStateMessage
     */
    CP_VOLUME_THRESHOLD_STATE_MESSAGE((short) 35, "CPVolumeThresholdStateMessage"),

    /**
     * CPExecutedNotionalThresholdStateMessage
     */
    CP_EXECUTED_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 36, "CPExecutedNotionalThresholdStateMessage"),

    /**
     * CPTotalExecutionsThresholdStateMessage
     */
    CP_TOTAL_EXECUTIONS_THRESHOLD_STATE_MESSAGE((short) 37, "CPTotalExecutionsThresholdStateMessage"),

    /**
     * CPPercentOutstandingContractsThresholdStateMessage
     */
    CP_PERCENT_OUTSTANDING_CONTRACTS_THRESHOLD_STATE_MESSAGE((short) 38, "CPPercentOutstandingContractsThresholdStateMessage"),

    /**
     * CPBreachCountThresholdStateMessage
     */
    CP_BREACH_COUNT_THRESHOLD_STATE_MESSAGE((short) 39, "CPBreachCountThresholdStateMessage"),

    /**
     * ManualCPBreachTriggerPendingMessage
     */
    MANUAL_CP_BREACH_TRIGGER_PENDING_MESSAGE((short) 40, "ManualCPBreachTriggerPendingMessage"),

    /**
     * ManualCPBreachTriggerDoneMessage
     */
    MANUAL_CP_BREACH_TRIGGER_DONE_MESSAGE((short) 41, "ManualCPBreachTriggerDoneMessage"),

    /**
     * RiskThresholdUpdateRejMessage
     */
    RISK_THRESHOLD_UPDATE_REJ_MESSAGE((short) 42, "RiskThresholdUpdateRejMessage"),

    /**
     * PassiveRiskThresholdNotificationMessage
     */
    PASSIVE_RISK_THRESHOLD_NOTIFICATION_MESSAGE((short) 43, "PassiveRiskThresholdNotificationMessage"),

    /**
     * SingleOrderAllowISOOrdersStateMessage
     */
    SINGLE_ORDER_ALLOW_ISO_ORDERS_STATE_MESSAGE((short) 44, "SingleOrderAllowISOOrdersStateMessage"),

    /**
     * SingleOrderAllowOrdersInCrossedMarketStateMessage
     */
    SINGLE_ORDER_ALLOW_ORDERS_IN_CROSSED_MARKET_STATE_MESSAGE((short) 45, "SingleOrderAllowOrdersInCrossedMarketStateMessage"),

    /**
     * SingleOrderMaxNotionalThresholdStateMessage
     */
    SINGLE_ORDER_MAX_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 46, "SingleOrderMaxNotionalThresholdStateMessage"),

    /**
     * SingleOrderMaxContractsThresholdStateMessage
     */
    SINGLE_ORDER_MAX_CONTRACTS_THRESHOLD_STATE_MESSAGE((short) 47, "SingleOrderMaxContractsThresholdStateMessage"),

    /**
     * RiskSettingsQueryDoneMessage
     */
    RISK_SETTINGS_QUERY_DONE_MESSAGE((short) 48, "RiskSettingsQueryDoneMessage"),

    /**
     * RiskSettingsQueryRejMessage
     */
    RISK_SETTINGS_QUERY_REJ_MESSAGE((short) 49, "RiskSettingsQueryRejMessage"),

    /**
     * ManualCPBreachTriggerRejMessage
     */
    MANUAL_CP_BREACH_TRIGGER_REJ_MESSAGE((short) 50, "ManualCPBreachTriggerRejMessage"),

    /**
     * BreachClearRejMessage
     */
    BREACH_CLEAR_REJ_MESSAGE((short) 51, "BreachClearRejMessage"),

    /**
     * BreachClearedMessage
     */
    BREACH_CLEARED_MESSAGE((short) 52, "BreachClearedMessage"),

    /**
     * CPGrossNotionalThresholdStateMessage
     */
    CP_GROSS_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 60, "CPGrossNotionalThresholdStateMessage"),

    /**
     * CPMarketOrderGrossNotionalThresholdStateMessage
     */
    CP_MARKET_ORDER_GROSS_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 61, "CPMarketOrderGrossNotionalThresholdStateMessage"),

    /**
     * CPNetNotionalThresholdStateMessage
     */
    CP_NET_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 62, "CPNetNotionalThresholdStateMessage"),

    /**
     * CPMarketOrderNetNotionalThresholdStateMessage
     */
    CP_MARKET_ORDER_NET_NOTIONAL_THRESHOLD_STATE_MESSAGE((short) 63, "CPMarketOrderNetNotionalThresholdStateMessage"),

    /**
     * CPDuplicateOrderThresholdStateMessage
     */
    CP_DUPLICATE_ORDER_THRESHOLD_STATE_MESSAGE((short) 64, "CPDuplicateOrderThresholdStateMessage"),

    /**
     * CPOrderRateThresholdStateMessage
     */
    CP_ORDER_RATE_THRESHOLD_STATE_MESSAGE((short) 65, "CPOrderRateThresholdStateMessage");

    private final short wire;

    private final String description;

    TemplateId(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<TemplateId> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(RISK_SETTINGS_QUERY_MESSAGE);
            case 2 -> Optional.of(ACTIVE_RISK_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 3 -> Optional.of(ACTIVE_RISK_ACKNOWLEDGEMENT_REQ_MESSAGE);
            case 4 -> Optional.of(CP_VOLUME_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 5 -> Optional.of(CP_EXECUTED_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 6 -> Optional.of(CP_TOTAL_EXECUTIONS_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 7 -> Optional.of(CP_PERCENT_OUTSTANDING_CONTRACTS_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 8 -> Optional.of(CP_BREACH_COUNT_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 9 -> Optional.of(MANUAL_CP_BREACH_TRIGGER_REQ_MESSAGE);
            case 10 -> Optional.of(CP_CLEAR_BREACH_REQ_MESSAGE);
            case 11 -> Optional.of(SINGLE_ORDER_ALLOW_ISO_ORDERS_CHANGE_REQ_MESSAGE);
            case 12 -> Optional.of(SINGLE_ORDER_ALLOW_ORDERS_IN_CROSSED_MARKET_CHANGE_REQ_MESSAGE);
            case 13 -> Optional.of(SINGLE_ORDER_MAX_NOTIONAL_CHANGE_REQ_MESSAGE);
            case 14 -> Optional.of(SINGLE_ORDER_MAX_CONTRACTS_CHANGE_REQ_MESSAGE);
            case 18 -> Optional.of(CP_GROSS_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 19 -> Optional.of(CP_MARKET_ORDER_GROSS_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 20 -> Optional.of(CP_NET_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 21 -> Optional.of(CP_MARKET_ORDER_NET_NOTIONAL_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 22 -> Optional.of(CP_DUPLICATE_ORDER_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 23 -> Optional.of(CP_ORDER_RATE_THRESHOLD_CHANGE_REQ_MESSAGE);
            case 30 -> Optional.of(ACTIVE_RISK_THRESHOLD_STATE_MESSAGE);
            case 31 -> Optional.of(ACTIVE_RISK_THRESHOLD_CHANGE_REJ_MESSAGE);
            case 32 -> Optional.of(ACTIVE_RISK_ACKNOWLEDGED_MESSAGE);
            case 33 -> Optional.of(ACTIVE_RISK_ACKNOWLEDGE_REJ_MESSAGE);
            case 34 -> Optional.of(ACTIVE_RISK_QUANTITY_UPDATE_NOTIFICATION_MESSAGE);
            case 35 -> Optional.of(CP_VOLUME_THRESHOLD_STATE_MESSAGE);
            case 36 -> Optional.of(CP_EXECUTED_NOTIONAL_THRESHOLD_STATE_MESSAGE);
            case 37 -> Optional.of(CP_TOTAL_EXECUTIONS_THRESHOLD_STATE_MESSAGE);
            case 38 -> Optional.of(CP_PERCENT_OUTSTANDING_CONTRACTS_THRESHOLD_STATE_MESSAGE);
            case 39 -> Optional.of(CP_BREACH_COUNT_THRESHOLD_STATE_MESSAGE);
            case 40 -> Optional.of(MANUAL_CP_BREACH_TRIGGER_PENDING_MESSAGE);
            case 41 -> Optional.of(MANUAL_CP_BREACH_TRIGGER_DONE_MESSAGE);
            case 42 -> Optional.of(RISK_THRESHOLD_UPDATE_REJ_MESSAGE);
            case 43 -> Optional.of(PASSIVE_RISK_THRESHOLD_NOTIFICATION_MESSAGE);
            case 44 -> Optional.of(SINGLE_ORDER_ALLOW_ISO_ORDERS_STATE_MESSAGE);
            case 45 -> Optional.of(SINGLE_ORDER_ALLOW_ORDERS_IN_CROSSED_MARKET_STATE_MESSAGE);
            case 46 -> Optional.of(SINGLE_ORDER_MAX_NOTIONAL_THRESHOLD_STATE_MESSAGE);
            case 47 -> Optional.of(SINGLE_ORDER_MAX_CONTRACTS_THRESHOLD_STATE_MESSAGE);
            case 48 -> Optional.of(RISK_SETTINGS_QUERY_DONE_MESSAGE);
            case 49 -> Optional.of(RISK_SETTINGS_QUERY_REJ_MESSAGE);
            case 50 -> Optional.of(MANUAL_CP_BREACH_TRIGGER_REJ_MESSAGE);
            case 51 -> Optional.of(BREACH_CLEAR_REJ_MESSAGE);
            case 52 -> Optional.of(BREACH_CLEARED_MESSAGE);
            case 60 -> Optional.of(CP_GROSS_NOTIONAL_THRESHOLD_STATE_MESSAGE);
            case 61 -> Optional.of(CP_MARKET_ORDER_GROSS_NOTIONAL_THRESHOLD_STATE_MESSAGE);
            case 62 -> Optional.of(CP_NET_NOTIONAL_THRESHOLD_STATE_MESSAGE);
            case 63 -> Optional.of(CP_MARKET_ORDER_NET_NOTIONAL_THRESHOLD_STATE_MESSAGE);
            case 64 -> Optional.of(CP_DUPLICATE_ORDER_THRESHOLD_STATE_MESSAGE);
            case 65 -> Optional.of(CP_ORDER_RATE_THRESHOLD_STATE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
