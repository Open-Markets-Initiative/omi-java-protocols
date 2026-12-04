package omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SeqMsgType {

    /**
     * Request to update gateway session configuration settings
     */
    SESSION_CONFIGURATION_REQUEST_MESSAGE(544, "Request to update gateway session configuration settings"),

    /**
     * This message type is used to increase the next expected sequence number of a TG stream by 1 on a given gateway session.
     */
    SEQUENCED_FILLER_MESSAGE(642, "This message type is used to increase the next expected sequence number of a TG stream by 1 on a given gateway session."),

    /**
     * Used to submit new single-leg or complex option orders and cancel/replace requests
     */
    NEW_ORDER_MESSAGE(584, "Used to submit new single-leg or complex option orders and cancel/replace requests"),

    /**
     * Request to cancel a single targeted single-leg or complex order
     */
    ORDER_CANCEL_REQUEST_MESSAGE(592, "Request to cancel a single targeted single-leg or complex order"),

    /**
     * Request to reduce order quantity while preserving order ranking and original OrderID
     */
    ORDER_MODIFY_REQUEST_MESSAGE(593, "Request to reduce order quantity while preserving order ranking and original OrderID"),

    /**
     * Allows a market maker to submit up to 20 single-sided quotes for the same underlying in a single message
     */
    NEW_BULK_QUOTE_TYPE_243_MESSAGE(579, "Allows a market maker to submit up to 20 single-sided quotes for the same underlying in a single message"),

    /**
     * Allows a market maker to submit up to 20 single-sided quotes for the same underlying in a single message
     */
    NEW_BULK_QUOTE_TYPE_259_MESSAGE(601, "Allows a market maker to submit up to 20 single-sided quotes for the same underlying in a single message"),

    /**
     * Used to submit cross orders for single-leg or complex options
     */
    NEW_ORDER_CROSS_MESSAGE(546, "Used to submit cross orders for single-leg or complex options"),

    /**
     * Request to cancel orders and/or market maker quotes in bulk based on specified criteria
     */
    BULK_CANCEL_REQUEST_TYPE_223_MESSAGE(547, "Request to cancel orders and/or market maker quotes in bulk based on specified criteria"),

    /**
     * Request to cancel orders in bulk based on symbol, side, and user or firm criteria
     */
    BULK_CANCEL_REQUEST_TYPE_224_MESSAGE(548, "Request to cancel orders in bulk based on symbol, side, and user or firm criteria"),

    /**
     * Request to create, update, activate, or deactivate Pillar risk control limits for entitled risk entities
     */
    RISK_LIMIT_UPDATE_REQUEST_MESSAGE(816, "Request to create, update, activate, or deactivate Pillar risk control limits for entitled risk entities"),

    /**
     * Request to query risk entities, invoke kill switch actions, or approve reinstatement for Pillar risk controls
     */
    RISK_ACTION_REQUEST_MESSAGE(817, "Request to query risk entities, invoke kill switch actions, or approve reinstatement for Pillar risk controls"),

    /**
     * Request to create a new complex options series with up to twelve legs
     */
    NEW_COMPLEX_SERIES_REQUEST_MESSAGE(855, "Request to create a new complex options series with up to twelve legs"),

    /**
     * Publishes reference data for each underlying symbol configured for trading
     */
    UNDERLYING_SYMBOL_REFERENCE_DATA_MESSAGE(563, "Publishes reference data for each underlying symbol configured for trading"),

    /**
     * Publishes reference data for each options series, including series index and symbology required for order entry
     */
    SERIES_REFERENCE_DATA_MESSAGE(564, "Publishes reference data for each options series, including series index and symbology required for order entry"),

    /**
     * Defines a minimum price variant class and its identifying attributes
     */
    MINIMUM_PRICE_VARIANT_CLASS_REFERENCE_DATA_MESSAGE(560, "Defines a minimum price variant class and its identifying attributes"),

    /**
     * Defines one or more minimum price variant levels within a single MPV class
     */
    MINIMUM_PRICE_VARIANT_LEVEL_REFERENCE_DATA_MESSAGE(561, "Defines one or more minimum price variant levels within a single MPV class"),

    /**
     * Publishes the current configuration and status of each MPID configured on a gateway session
     */
    MPID_CONFIGURATION_MESSAGE(626, "Publishes the current configuration and status of each MPID configured on a gateway session"),

    /**
     * Publishes appointment information for market makers for each appointed underlying symbol
     */
    OPTIONS_MARKET_MAKER_SYMBOL_APPOINTMENT_REFERENCE_DATA_MESSAGE(2099, "Publishes appointment information for market makers for each appointed underlying symbol"),

    /**
     * Provides the current configured session settings and acknowledgement status for a session configuration request
     */
    SESSION_CONFIGURATION_ACKNOWLEDGEMENT_MESSAGE(545, "Provides the current configured session settings and acknowledgement status for a session configuration request"),

    /**
     * Order and Cancel/Replace Acknowledgement Message
     */
    ORDER_AND_CANCEL_REPLACE_ACKNOWLEDGEMENT_MESSAGE(617, "Order and Cancel/Replace Acknowledgement Message"),

    /**
     * Bulk Quote Acknowledgment Message
     */
    BULK_QUOTE_ACKNOWLEDGMENT_TYPE_294_MESSAGE(660, "Bulk Quote Acknowledgment Message"),

    /**
     * Bulk Quote Acknowledgment Message
     */
    BULK_QUOTE_ACKNOWLEDGMENT_MESSAGE(776, "Bulk Quote Acknowledgment Message"),

    /**
     * Order Single/Complex Modify/Cancel Request Acknowledgment and UROUT Message
     */
    ORDER_SINGLE_COMPLEX_MODIFY_CANCEL_REQUEST_ACKNOWLEDGMENT_AND_UROUT_MESSAGE(632, "Order Single/Complex Modify/Cancel Request Acknowledgment and UROUT Message"),

    /**
     * Order Priority Update Acknowledgment Message
     */
    ORDER_PRIORITY_UPDATE_ACKNOWLEDGMENT_MESSAGE(616, "Order Priority Update Acknowledgment Message"),

    /**
     * Execution Report Message
     */
    EXECUTION_REPORT_MESSAGE(661, "Execution Report Message"),

    /**
     * Trade Bust/Correct Message
     */
    TRADE_BUST_CORRECT_MESSAGE(659, "Trade Bust/Correct Message"),

    /**
     * Application Layer Reject Message
     */
    APPLICATION_LAYER_REJECT_MESSAGE(615, "Application Layer Reject Message"),

    /**
     * Risk Control Acknowledgement Message
     */
    RISK_CONTROL_ACKNOWLEDGEMENT_MESSAGE(818, "Risk Control Acknowledgement Message"),

    /**
     * Risk Control Alert Message
     */
    RISK_CONTROL_ALERT_MESSAGE(819, "Risk Control Alert Message"),

    /**
     * Complex Series Request Acknowledgement Message
     */
    COMPLEX_SERIES_REQUEST_ACKNOWLEDGEMENT_MESSAGE(856, "Complex Series Request Acknowledgement Message");

    private final int wire;

    private final String description;

    SeqMsgType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<SeqMsgType> fromWire(int wire) {
        return switch (wire) {
            case 544 -> Optional.of(SESSION_CONFIGURATION_REQUEST_MESSAGE);
            case 642 -> Optional.of(SEQUENCED_FILLER_MESSAGE);
            case 584 -> Optional.of(NEW_ORDER_MESSAGE);
            case 592 -> Optional.of(ORDER_CANCEL_REQUEST_MESSAGE);
            case 593 -> Optional.of(ORDER_MODIFY_REQUEST_MESSAGE);
            case 579 -> Optional.of(NEW_BULK_QUOTE_TYPE_243_MESSAGE);
            case 601 -> Optional.of(NEW_BULK_QUOTE_TYPE_259_MESSAGE);
            case 546 -> Optional.of(NEW_ORDER_CROSS_MESSAGE);
            case 547 -> Optional.of(BULK_CANCEL_REQUEST_TYPE_223_MESSAGE);
            case 548 -> Optional.of(BULK_CANCEL_REQUEST_TYPE_224_MESSAGE);
            case 816 -> Optional.of(RISK_LIMIT_UPDATE_REQUEST_MESSAGE);
            case 817 -> Optional.of(RISK_ACTION_REQUEST_MESSAGE);
            case 855 -> Optional.of(NEW_COMPLEX_SERIES_REQUEST_MESSAGE);
            case 563 -> Optional.of(UNDERLYING_SYMBOL_REFERENCE_DATA_MESSAGE);
            case 564 -> Optional.of(SERIES_REFERENCE_DATA_MESSAGE);
            case 560 -> Optional.of(MINIMUM_PRICE_VARIANT_CLASS_REFERENCE_DATA_MESSAGE);
            case 561 -> Optional.of(MINIMUM_PRICE_VARIANT_LEVEL_REFERENCE_DATA_MESSAGE);
            case 626 -> Optional.of(MPID_CONFIGURATION_MESSAGE);
            case 2099 -> Optional.of(OPTIONS_MARKET_MAKER_SYMBOL_APPOINTMENT_REFERENCE_DATA_MESSAGE);
            case 545 -> Optional.of(SESSION_CONFIGURATION_ACKNOWLEDGEMENT_MESSAGE);
            case 617 -> Optional.of(ORDER_AND_CANCEL_REPLACE_ACKNOWLEDGEMENT_MESSAGE);
            case 660 -> Optional.of(BULK_QUOTE_ACKNOWLEDGMENT_TYPE_294_MESSAGE);
            case 776 -> Optional.of(BULK_QUOTE_ACKNOWLEDGMENT_MESSAGE);
            case 632 -> Optional.of(ORDER_SINGLE_COMPLEX_MODIFY_CANCEL_REQUEST_ACKNOWLEDGMENT_AND_UROUT_MESSAGE);
            case 616 -> Optional.of(ORDER_PRIORITY_UPDATE_ACKNOWLEDGMENT_MESSAGE);
            case 661 -> Optional.of(EXECUTION_REPORT_MESSAGE);
            case 659 -> Optional.of(TRADE_BUST_CORRECT_MESSAGE);
            case 615 -> Optional.of(APPLICATION_LAYER_REJECT_MESSAGE);
            case 818 -> Optional.of(RISK_CONTROL_ACKNOWLEDGEMENT_MESSAGE);
            case 819 -> Optional.of(RISK_CONTROL_ALERT_MESSAGE);
            case 856 -> Optional.of(COMPLEX_SERIES_REQUEST_ACKNOWLEDGEMENT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
