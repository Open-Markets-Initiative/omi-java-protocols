package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.enums;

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
     * ActiveRiskThresholdChangeRequestMessage
     */
    ACTIVE_RISK_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 2),

    /**
     * ActiveRiskAcknowledgementRequestMessage
     */
    ACTIVE_RISK_ACKNOWLEDGEMENT_REQUEST_MESSAGE((short) 3),

    /**
     * CPVolumeThresholdChangeRequestMessage
     */
    CP_VOLUME_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 4),

    /**
     * CPExecutedNotionalThresholdChangeRequestMessage
     */
    CP_EXECUTED_NOTIONAL_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 5),

    /**
     * CPTotalExecutionsThresholdChangeRequestMessage
     */
    CP_TOTAL_EXECUTIONS_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 6),

    /**
     * CPPercentOutstandingContractsThresholdChangeRequestMessage
     */
    CP_PERCENT_OUTSTANDING_CONTRACTS_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 7),

    /**
     * CPBreachCountThresholdChangeRequestMessage
     */
    CP_BREACH_COUNT_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 8),

    /**
     * ManualCPBreachTriggerRequestMessage
     */
    MANUAL_CP_BREACH_TRIGGER_REQUEST_MESSAGE((short) 9),

    /**
     * CPClearBreachRequestMessage
     */
    CP_CLEAR_BREACH_REQUEST_MESSAGE((short) 10),

    /**
     * SingleOrderAllowISOOrdersChangeRequestMessage
     */
    SINGLE_ORDER_ALLOW_ISO_ORDERS_CHANGE_REQUEST_MESSAGE((short) 11),

    /**
     * SingleOrderAllowOrdersInCrossedMarketChangeRequestMessage
     */
    SINGLE_ORDER_ALLOW_ORDERS_IN_CROSSED_MARKET_CHANGE_REQUEST_MESSAGE((short) 12),

    /**
     * SingleOrderMaxNotionalChangeRequestMessage
     */
    SINGLE_ORDER_MAX_NOTIONAL_CHANGE_REQUEST_MESSAGE((short) 13),

    /**
     * SingleOrderMaxContractsChangeRequestMessage
     */
    SINGLE_ORDER_MAX_CONTRACTS_CHANGE_REQUEST_MESSAGE((short) 14),

    /**
     * SingleOrderAllowMarketOrdersChangeRequestMessage
     */
    SINGLE_ORDER_ALLOW_MARKET_ORDERS_CHANGE_REQUEST_MESSAGE((short) 15),

    /**
     * SingleOrderRestrictedUnderlierChangeRequestMessage
     */
    SINGLE_ORDER_RESTRICTED_UNDERLIER_CHANGE_REQUEST_MESSAGE((short) 16),

    /**
     * CPGrossNotionalThresholdChangeRequestMessage
     */
    CP_GROSS_NOTIONAL_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 18),

    /**
     * CPMarketOrderGrossNotionalThresholdChangeRequestMessage
     */
    CP_MARKET_ORDER_GROSS_NOTIONAL_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 19),

    /**
     * CPNetNotionalThresholdChangeRequestMessage
     */
    CP_NET_NOTIONAL_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 20),

    /**
     * CPMarketOrderNetNotionalThresholdChangeRequestMessage
     */
    CP_MARKET_ORDER_NET_NOTIONAL_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 21),

    /**
     * CPDuplicateOrderThresholdChangeRequestMessage
     */
    CP_DUPLICATE_ORDER_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 22),

    /**
     * CPOrderRateThresholdChangeRequestMessage
     */
    CP_ORDER_RATE_THRESHOLD_CHANGE_REQUEST_MESSAGE((short) 23),

    /**
     * CPClearAllBreachesRequestMessage
     */
    CP_CLEAR_ALL_BREACHES_REQUEST_MESSAGE((short) 24),

    /**
     * CPClearAllBreachesByEFIDOrUnderlierRequestMessage
     */
    CP_CLEAR_ALL_BREACHES_BY_EFID_OR_UNDERLIER_REQUEST_MESSAGE((short) 25),

    /**
     * ActiveRiskAcknowledgeAllRequestMessage
     */
    ACTIVE_RISK_ACKNOWLEDGE_ALL_REQUEST_MESSAGE((short) 26),

    /**
     * ActiveRiskThresholdStateMessage
     */
    ACTIVE_RISK_THRESHOLD_STATE_MESSAGE((short) 30),

    /**
     * ActiveRiskThresholdChangeRejectedMessage
     */
    ACTIVE_RISK_THRESHOLD_CHANGE_REJECTED_MESSAGE((short) 31),

    /**
     * ActiveRiskAcknowledgedMessage
     */
    ACTIVE_RISK_ACKNOWLEDGED_MESSAGE((short) 32),

    /**
     * ActiveRiskAcknowledgeRejectedMessage
     */
    ACTIVE_RISK_ACKNOWLEDGE_REJECTED_MESSAGE((short) 33),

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
     * RiskThresholdUpdateRejectedMessage
     */
    RISK_THRESHOLD_UPDATE_REJECTED_MESSAGE((short) 42),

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
     * SingleOrderAllowMarketOrdersStateMessage
     */
    SINGLE_ORDER_ALLOW_MARKET_ORDERS_STATE_MESSAGE((short) 66),

    /**
     * SingleOrderRestrictedUnderlierStateMessage
     */
    SINGLE_ORDER_RESTRICTED_UNDERLIER_STATE_MESSAGE((short) 67),

    /**
     * RiskSettingsQueryDoneMessage
     */
    RISK_SETTINGS_QUERY_DONE_MESSAGE((short) 48),

    /**
     * RiskSettingsQueryRejectedMessage
     */
    RISK_SETTINGS_QUERY_REJECTED_MESSAGE((short) 49),

    /**
     * ManualCPBreachTriggerRejectedMessage
     */
    MANUAL_CP_BREACH_TRIGGER_REJECTED_MESSAGE((short) 50),

    /**
     * BreachClearRejectedMessage
     */
    BREACH_CLEAR_REJECTED_MESSAGE((short) 51),

    /**
     * BreachClearedMessage
     */
    BREACH_CLEARED_MESSAGE((short) 52),

    /**
     * BreachClearAllAcceptedMessage
     */
    BREACH_CLEAR_ALL_ACCEPTED_MESSAGE((short) 53),

    /**
     * BreachClearAllRejectedMessage
     */
    BREACH_CLEAR_ALL_REJECTED_MESSAGE((short) 69),

    /**
     * BreachClearAllByEFIDOrUnderlierAcceptedMessage
     */
    BREACH_CLEAR_ALL_BY_EFID_OR_UNDERLIER_ACCEPTED_MESSAGE((short) 54),

    /**
     * BreachClearAllByEFIDOrUnderlierRejectedMessage
     */
    BREACH_CLEAR_ALL_BY_EFID_OR_UNDERLIER_REJECTED_MESSAGE((short) 68),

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
