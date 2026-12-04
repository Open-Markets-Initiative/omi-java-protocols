package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SeqMsgType {

    /**
     * Request to update gateway session configuration settings
     */
    SESSION_CONFIGURATION_REQUEST_MESSAGE(544),

    /**
     * This message type is used to increase the next expected sequence number of a TG stream by 1 on a given gateway session.
     */
    SEQUENCED_FILLER_MESSAGE(642),

    /**
     * Used to submit new single-leg or complex option orders and cancel/replace requests
     */
    NEW_ORDER_MESSAGE(584),

    /**
     * Request to cancel a single targeted single-leg or complex order
     */
    ORDER_CANCEL_REQUEST_MESSAGE(592),

    /**
     * Request to reduce order quantity while preserving order ranking and original OrderID
     */
    ORDER_MODIFY_REQUEST_MESSAGE(593),

    /**
     * Allows a market maker to submit up to 20 single-sided quotes for the same underlying in a single message
     */
    NEW_BULK_QUOTE_TYPE_243_MESSAGE(579),

    /**
     * Allows a market maker to submit up to 20 single-sided quotes for the same underlying in a single message
     */
    NEW_BULK_QUOTE_TYPE_259_MESSAGE(601),

    /**
     * Used to submit cross orders for single-leg or complex options
     */
    NEW_ORDER_CROSS_MESSAGE(546),

    /**
     * Request to cancel orders and/or market maker quotes in bulk based on specified criteria
     */
    BULK_CANCEL_REQUEST_TYPE_223_MESSAGE(547),

    /**
     * Request to cancel orders in bulk based on symbol, side, and user or firm criteria
     */
    BULK_CANCEL_REQUEST_TYPE_224_MESSAGE(548),

    /**
     * Request to create, update, activate, or deactivate Pillar risk control limits for entitled risk entities
     */
    RISK_LIMIT_UPDATE_REQUEST_MESSAGE(816),

    /**
     * Request to query risk entities, invoke kill switch actions, or approve reinstatement for Pillar risk controls
     */
    RISK_ACTION_REQUEST_MESSAGE(817),

    /**
     * Request to create a new complex options series with up to twelve legs
     */
    NEW_COMPLEX_SERIES_REQUEST_MESSAGE(855),

    /**
     * Publishes reference data for each underlying symbol configured for trading
     */
    UNDERLYING_SYMBOL_REFERENCE_DATA_MESSAGE(563),

    /**
     * Publishes reference data for each options series, including series index and symbology required for order entry
     */
    SERIES_REFERENCE_DATA_MESSAGE(564),

    /**
     * Defines a minimum price variant class and its identifying attributes
     */
    MINIMUM_PRICE_VARIANT_CLASS_REFERENCE_DATA_MESSAGE(560),

    /**
     * Defines one or more minimum price variant levels within a single MPV class
     */
    MINIMUM_PRICE_VARIANT_LEVEL_REFERENCE_DATA_MESSAGE(561),

    /**
     * Publishes the current configuration and status of each MPID configured on a gateway session
     */
    MPID_CONFIGURATION_MESSAGE(626),

    /**
     * Publishes appointment information for market makers for each appointed underlying symbol
     */
    OPTIONS_MARKET_MAKER_SYMBOL_APPOINTMENT_REFERENCE_DATA_MESSAGE(2099),

    /**
     * Provides the current configured session settings and acknowledgement status for a session configuration request
     */
    SESSION_CONFIGURATION_ACKNOWLEDGEMENT_MESSAGE(545),

    /**
     * Order and Cancel/Replace Acknowledgement Message
     */
    ORDER_AND_CANCEL_REPLACE_ACKNOWLEDGEMENT_MESSAGE(617),

    /**
     * Bulk Quote Acknowledgment Message
     */
    BULK_QUOTE_ACKNOWLEDGMENT_TYPE_294_MESSAGE(660),

    /**
     * Bulk Quote Acknowledgment Message
     */
    BULK_QUOTE_ACKNOWLEDGMENT_MESSAGE(776),

    /**
     * Order Single/Complex Modify/Cancel Request Acknowledgment and UROUT Message
     */
    ORDER_SINGLE_COMPLEX_MODIFY_CANCEL_REQUEST_ACKNOWLEDGMENT_AND_UROUT_MESSAGE(632),

    /**
     * Order Priority Update Acknowledgment Message
     */
    ORDER_PRIORITY_UPDATE_ACKNOWLEDGMENT_MESSAGE(616),

    /**
     * Execution Report Message
     */
    EXECUTION_REPORT_MESSAGE(661),

    /**
     * Trade Bust/Correct Message
     */
    TRADE_BUST_CORRECT_MESSAGE(659),

    /**
     * Application Layer Reject Message
     */
    APPLICATION_LAYER_REJECT_MESSAGE(615),

    /**
     * Risk Control Acknowledgement Message
     */
    RISK_CONTROL_ACKNOWLEDGEMENT_MESSAGE(818),

    /**
     * Risk Control Alert Message
     */
    RISK_CONTROL_ALERT_MESSAGE(819),

    /**
     * Complex Series Request Acknowledgement Message
     */
    COMPLEX_SERIES_REQUEST_ACKNOWLEDGEMENT_MESSAGE(856);

    private static final SeqMsgType[] VALUES = values();

    private final int wire;

    SeqMsgType(int wire) {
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
    public static SeqMsgType get(int wire) {
        for (SeqMsgType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
