package omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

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
     * Contains implied volitility
     */
    IMPLIED_VOLATILITY_MESSAGE(367, "Contains implied volitility"),

    /**
     * The Market Alert message is generated periodically to relay market announcements and alerts
     */
    MARKET_ALERT_MESSAGE(323, "The Market Alert message is generated periodically to relay market announcements and alerts"),

    /**
     * Issued to show the Previous Day settlement price and open interest
     */
    OPEN_INTEREST_MESSAGE(366, "Issued to show the Previous Day settlement price and open interest"),

    /**
     * The Add Order message is generated when a new order is inserted into the order book
     */
    ADD_ORDER_MESSAGE(330, "The Add Order message is generated when a new order is inserted into the order book"),

    /**
     * The Modify Order message is generated when an existing order identified by the OrderID is modified
     */
    MODIFY_ORDER_MESSAGE(331, "The Modify Order message is generated when an existing order identified by the OrderID is modified"),

    /**
     * The Delete Order message is generated when an existing order identified by the OrderBookID, OrderID and Side is deleted
     */
    DELETE_ORDER_MESSAGE(332, "The Delete Order message is generated when an existing order identified by the OrderBookID, OrderID and Side is deleted"),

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
    COMMODITY_DEFINITION_MESSAGE(301, "Describes individual commodities available from the OMD-D system"),

    /**
     * Describes individual instrument classes available from the OMD-D system
     */
    CLASS_DEFINITION_MESSAGE(302, "Describes individual instrument classes available from the OMD-D system"),

    /**
     * Describes basic series information
     */
    SERIES_DEFINITION_BASE_MESSAGE(303, "Describes basic series information"),

    /**
     * Describes series static data
     */
    SERIES_DEFINITION_EXTENDED_MESSAGE(304, "Describes series static data"),

    /**
     * Describes a combination orderbook
     */
    COMBINATION_DEFINITION_MESSAGE(305, "Describes a combination orderbook"),

    /**
     * This message is published to mark the end of a refresh cycle
     */
    REFRESH_COMPLETE(203, "This message is published to mark the end of a refresh cycle"),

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
     * Provides series information including high, low and open prices
     */
    SERIES_STATISTICS_MESSAGE(363, "Provides series information including high, low and open prices"),

    /**
     * The Market Status message can be used to derive the active state of a series
     */
    MARKET_STATUS_MESSAGE(320, "The Market Status message can be used to derive the active state of a series"),

    /**
     * The Series Status message is generated whenever there is a change to suspension indicator or series status, or when the date/time of last trading is changed
     */
    SERIES_STATUS_MESSAGE(321, "The Series Status message is generated whenever there is a change to suspension indicator or series status, or when the date/time of last trading is changed"),

    /**
     * The Commodity Status message is generated whenever a commodity status changes
     */
    COMMODITY_STATUS_MESSAGE(322, "The Commodity Status message is generated whenever a commodity status changes"),

    /**
     * The trade message is generated each time a trade has been performed
     */
    TRADE_MESSAGE(350, "The trade message is generated each time a trade has been performed"),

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
            case 353 -> Optional.of(AGGREGATE_ORDER_BOOK_UPDATE_MESSAGE);
            case 364 -> Optional.of(CALCULATED_OPENING_PRICE_MESSAGE);
            case 100 -> Optional.of(SEQUENCE_RESET);
            case 105 -> Optional.of(DISASTER_RECOVERY_SIGNAL_MESSAGE);
            case 367 -> Optional.of(IMPLIED_VOLATILITY_MESSAGE);
            case 323 -> Optional.of(MARKET_ALERT_MESSAGE);
            case 366 -> Optional.of(OPEN_INTEREST_MESSAGE);
            case 330 -> Optional.of(ADD_ORDER_MESSAGE);
            case 331 -> Optional.of(MODIFY_ORDER_MESSAGE);
            case 332 -> Optional.of(DELETE_ORDER_MESSAGE);
            case 335 -> Optional.of(ORDERBOOK_CLEAR_MESSAGE);
            case 336 -> Optional.of(QUOTE_REQUEST);
            case 301 -> Optional.of(COMMODITY_DEFINITION_MESSAGE);
            case 302 -> Optional.of(CLASS_DEFINITION_MESSAGE);
            case 303 -> Optional.of(SERIES_DEFINITION_BASE_MESSAGE);
            case 304 -> Optional.of(SERIES_DEFINITION_EXTENDED_MESSAGE);
            case 305 -> Optional.of(COMBINATION_DEFINITION_MESSAGE);
            case 203 -> Optional.of(REFRESH_COMPLETE);
            case 101 -> Optional.of(LOGON);
            case 102 -> Optional.of(LOGON_RESPONSE);
            case 201 -> Optional.of(RETRANSMISSION_REQUEST);
            case 202 -> Optional.of(RETRANSMISSION_RESPONSE);
            case 363 -> Optional.of(SERIES_STATISTICS_MESSAGE);
            case 320 -> Optional.of(MARKET_STATUS_MESSAGE);
            case 321 -> Optional.of(SERIES_STATUS_MESSAGE);
            case 322 -> Optional.of(COMMODITY_STATUS_MESSAGE);
            case 350 -> Optional.of(TRADE_MESSAGE);
            case 356 -> Optional.of(TRADE_AMENDMENT_MESSAGE);
            case 360 -> Optional.of(TRADE_STATISTICS_MESSAGE);
            default -> Optional.empty();
        };
    }
}
