package omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * Generated when a new order is inserted into the order book.
     */
    ADD_ORDER(330, "Generated when a new order is inserted into the order book."),

    /**
     * Generated whenever there is an update on implied order at the given implied price.
     */
    AGGREGATE_IMPLIED_ORDER(337, "Generated whenever there is an update on implied order at the given implied price."),

    /**
     * The aggregate order book is sent whenever there is a orderbook change
     */
    AGGREGATE_ORDER_BOOK_UPDATE_MESSAGE(353, "The aggregate order book is sent whenever there is a orderbook change"),

    /**
     * The Calculated Opening Price (COP) message indicates an instrument's theoretical opening price during the pre-opening phases of the market prior to an auction
     */
    CALCULATED_OPENING_PRICE_MESSAGE(364, "The Calculated Opening Price (COP) message indicates an instrument's theoretical opening price during the pre-opening phases of the market prior to an auction"),

    /**
     * The Sequence Reset message is sent on each multicast channel at start of day
     */
    SEQUENCE_RESET(100, "The Sequence Reset message is sent on each multicast channel at start of day"),

    /**
     * The Disaster Recovery Signal message is sent on a dedicated multicast channel whenever a site failover scenario is triggered
     */
    DISASTER_RECOVERY_SIGNAL_MESSAGE(105, "The Disaster Recovery Signal message is sent on a dedicated multicast channel whenever a site failover scenario is triggered"),

    /**
     * Generated when an existing order is deleted.
     */
    DELETE_ORDER(332, "Generated when an existing order is deleted."),

    /**
     * Contains implied volitility
     */
    IMPLIED_VOLATILITY_MESSAGE(367, "Contains implied volitility"),

    /**
     * The Market Alert message is generated periodically to relay market announcements and alerts
     */
    MARKET_ALERT_MESSAGE(323, "The Market Alert message is generated periodically to relay market announcements and alerts"),

    /**
     * Generated when an existing order identified by the OrderID is modified.
     */
    MODIFY_ORDER(331, "Generated when an existing order identified by the OrderID is modified."),

    /**
     * Issued to show the Previous Day settlement price and open interest
     */
    OPEN_INTEREST_MESSAGE(366, "Issued to show the Previous Day settlement price and open interest"),

    /**
     * The Orderbook Clear message is used to inform clients that all existing orders should be removed from both the bid and ask sides of the specified orderbook
     */
    ORDERBOOK_CLEAR_MESSAGE(335, "The Orderbook Clear message is used to inform clients that all existing orders should be removed from both the bid and ask sides of the specified orderbook"),

    /**
     * The Quote Request message is generated whenever market participants request a new quotation
     */
    QUOTE_REQUEST(336, "The Quote Request message is generated whenever market participants request a new quotation"),

    /**
     * Describes individual commodities available from the OMD-D system
     */
    COMMODITY_DEFINITION(301, "Describes individual commodities available from the OMD-D system"),

    /**
     * Describes individual instrument classes available from the OMD-D system.
     */
    CLASS_DEFINITION(302, "Describes individual instrument classes available from the OMD-D system."),

    /**
     * Describes instrument static data.
     */
    INSTRUMENT_DEFINITION(304, "Describes instrument static data."),

    /**
     * Describes the composition of a combination instrument.
     */
    COMBINATION_DEFINITION(305, "Describes the composition of a combination instrument."),

    /**
     * RefreshComplete
     */
    REFRESH_COMPLETE(203, "RefreshComplete"),

    /**
     * Logon
     */
    LOGON(101, "Logon"),

    /**
     * LogonResponse
     */
    LOGON_RESPONSE(102, "LogonResponse"),

    /**
     * RetransmissionRequest
     */
    RETRANSMISSION_REQUEST(201, "RetransmissionRequest"),

    /**
     * RetransmissionResponse
     */
    RETRANSMISSION_RESPONSE(202, "RetransmissionResponse"),

    /**
     * Indicates the state of the Exchange, Market, Instrument Type, or Class.
     */
    MARKET_STATUS(320, "Indicates the state of the Exchange, Market, Instrument Type, or Class."),

    /**
     * Generated whenever there is a change to suspension indicator or instrument status.
     */
    INSTRUMENT_STATUS(321, "Generated whenever there is a change to suspension indicator or instrument status."),

    /**
     * Generated whenever a commodity and / or instrument class status changes.
     */
    COMMODITY_AND_CLASS_STATUS(322, "Generated whenever a commodity and / or instrument class status changes."),

    /**
     * Generated when VCM is triggered on a particular instrument.
     */
    VCM_TRIGGER(324, "Generated when VCM is triggered on a particular instrument."),

    /**
     * Generated when VCM is ended on a particular instrument.
     */
    VCM_END(325, "Generated when VCM is ended on a particular instrument."),

    /**
     * Generated when trading halt is triggered on a particular instrument class.
     */
    THM_TRIGGER(326, "Generated when trading halt is triggered on a particular instrument class."),

    /**
     * The trade message is generated each time a trade has been performed
     */
    TRADE(350, "The trade message is generated each time a trade has been performed"),

    /**
     * Represents a trade amendment or cancellation
     */
    TRADE_AMENDMENT_MESSAGE(356, "Represents a trade amendment or cancellation"),

    /**
     * Trade information for completed deals
     */
    TRADE_STATISTICS_MESSAGE(360, "Trade information for completed deals");

    private final int wire;

    private final String description;

    MsgType(int wire, String description) {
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
    public static Optional<MsgType> fromWire(int wire) {
        return switch (wire) {
            case 330 -> Optional.of(ADD_ORDER);
            case 337 -> Optional.of(AGGREGATE_IMPLIED_ORDER);
            case 353 -> Optional.of(AGGREGATE_ORDER_BOOK_UPDATE_MESSAGE);
            case 364 -> Optional.of(CALCULATED_OPENING_PRICE_MESSAGE);
            case 100 -> Optional.of(SEQUENCE_RESET);
            case 105 -> Optional.of(DISASTER_RECOVERY_SIGNAL_MESSAGE);
            case 332 -> Optional.of(DELETE_ORDER);
            case 367 -> Optional.of(IMPLIED_VOLATILITY_MESSAGE);
            case 323 -> Optional.of(MARKET_ALERT_MESSAGE);
            case 331 -> Optional.of(MODIFY_ORDER);
            case 366 -> Optional.of(OPEN_INTEREST_MESSAGE);
            case 335 -> Optional.of(ORDERBOOK_CLEAR_MESSAGE);
            case 336 -> Optional.of(QUOTE_REQUEST);
            case 301 -> Optional.of(COMMODITY_DEFINITION);
            case 302 -> Optional.of(CLASS_DEFINITION);
            case 304 -> Optional.of(INSTRUMENT_DEFINITION);
            case 305 -> Optional.of(COMBINATION_DEFINITION);
            case 203 -> Optional.of(REFRESH_COMPLETE);
            case 101 -> Optional.of(LOGON);
            case 102 -> Optional.of(LOGON_RESPONSE);
            case 201 -> Optional.of(RETRANSMISSION_REQUEST);
            case 202 -> Optional.of(RETRANSMISSION_RESPONSE);
            case 320 -> Optional.of(MARKET_STATUS);
            case 321 -> Optional.of(INSTRUMENT_STATUS);
            case 322 -> Optional.of(COMMODITY_AND_CLASS_STATUS);
            case 324 -> Optional.of(VCM_TRIGGER);
            case 325 -> Optional.of(VCM_END);
            case 326 -> Optional.of(THM_TRIGGER);
            case 350 -> Optional.of(TRADE);
            case 356 -> Optional.of(TRADE_AMENDMENT_MESSAGE);
            case 360 -> Optional.of(TRADE_STATISTICS_MESSAGE);
            default -> Optional.empty();
        };
    }
}
