package omi.hkex.hkexsecurities.combinedretrans.omd.v1_47.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The Add Odd Lot Order message is generated when a new odd lot order is inserted into the order book.
     */
    ADD_ODD_LOT_ORDER_MESSAGE(33, "The Add Odd Lot Order message is generated when a new odd lot order is inserted into the order book."),

    /**
     * The Add Order message is generated when a new order is inserted into the order book. The OrderId is unique per security but will not increment consecutively. Note for Securities instruments the OrderBookPosition is always set to zero.
     */
    ADD_ORDER_MESSAGE(30, "The Add Order message is generated when a new order is inserted into the order book. The OrderId is unique per security but will not increment consecutively. Note for Securities instruments the OrderBookPosition is always set to zero."),

    /**
     * The Aggregate Order Book Update message is sent whenever there is an orderbook change. Applies to Board Lots only.
     */
    AGGREGATE_ORDER_BOOK_UPDATE_MESSAGE(53, "The Aggregate Order Book Update message is sent whenever there is an orderbook change. Applies to Board Lots only."),

    /**
     * The Broker Queue message contains the priority list of the (max) top 40 broker IDs for a given side, and is generated whenever any of the entries in the list are modified. Entries are ordered according to distance away from the best price. Spread level entries are marked with Type set to 'S'.
     */
    BROKER_QUEUE_MESSAGE(54, "The Broker Queue message contains the priority list of the (max) top 40 broker IDs for a given side, and is generated whenever any of the entries in the list are modified. Entries are ordered according to distance away from the best price. Spread level entries are marked with Type set to 'S'."),

    /**
     * The Closing Price message is generated near the end of the business day for each security. If the closing price is not available, ClosingPrice is set to 0. NumberOfTrades is not populated for SS (OMD Securities Standard) clients.
     */
    CLOSING_PRICE_MESSAGE(62, "The Closing Price message is generated near the end of the business day for each security. If the closing price is not available, ClosingPrice is set to 0. NumberOfTrades is not populated for SS (OMD Securities Standard) clients."),

    /**
     * The Sequence Reset message is sent on each multicast channel at start of day. It may also be sent when there is a need for the rectification of stock reference data before market open.
     */
    SEQUENCE_RESET_MESSAGE(100, "The Sequence Reset message is sent on each multicast channel at start of day. It may also be sent when there is a need for the rectification of stock reference data before market open."),

    /**
     * The Disaster Recovery (DR) Signal message is sent on a dedicated multicast channel whenever a site failover scenario is triggered.
     */
    DISASTER_RECOVERY_SIGNAL_MESSAGE(105, "The Disaster Recovery (DR) Signal message is sent on a dedicated multicast channel whenever a site failover scenario is triggered."),

    /**
     * The Delete Odd Lot Order message is generated when an existing odd lot order identified by the OrderId is deleted.
     */
    DELETE_ODD_LOT_ORDER_MESSAGE(34, "The Delete Odd Lot Order message is generated when an existing odd lot order identified by the OrderId is deleted."),

    /**
     * The Delete Order message is generated when an existing order identified by the OrderId is deleted.
     */
    DELETE_ORDER_MESSAGE(32, "The Delete Order message is generated when an existing order identified by the OrderId is deleted."),

    /**
     * The Index Definition message contains the static referential data for the given index and is generated at the start of the business day. May be re-disseminated during trading hours.
     */
    INDEX_DEFINITION_MESSAGE(70, "The Index Definition message contains the static referential data for the given index and is generated at the start of the business day. May be re-disseminated during trading hours."),

    /**
     * The Index Data message contains all the real-time data for a given index. Fields may be populated with null values to indicate when an update is not provided.
     */
    INDEX_DATA_MESSAGE(71, "The Index Data message contains all the real-time data for a given index. Fields may be populated with null values to indicate when an update is not provided."),

    /**
     * The Indicative Equilibrium Price (IEP) message is generated whenever there is change of the IEP or Indicative Equilibrium Volume (IEV) during Pre-Opening Session (POS) or Closing Auction Session (CAS). The IEP is 0 when IEP does not exist.
     */
    INDICATIVE_EQUILIBRIUM_PRICE_MESSAGE(41, "The Indicative Equilibrium Price (IEP) message is generated whenever there is change of the IEP or Indicative Equilibrium Volume (IEV) during Pre-Opening Session (POS) or Closing Auction Session (CAS). The IEP is 0 when IEP does not exist."),

    /**
     * The Modify Order message is generated when an existing order identified by the OrderId is modified. The only attribute that can be modified is the quantity. Note for Securities instruments the OrderBookPosition is always set to zero.
     */
    MODIFY_ORDER_MESSAGE(31, "The Modify Order message is generated when an existing order identified by the OrderId is modified. The only attribute that can be modified is the quantity. Note for Securities instruments the OrderBookPosition is always set to zero."),

    /**
     * The News message is generated whenever a news update occurs. The message indicates which markets and/or securities the news applies to. If NoMarketCode and NoSecurityCodes are both zero, the news applies to all markets. News may be fragmented across multiple consecutive messages; LastFragment is 'Y' in the message with the last fragment. Headline is only carried in the first message and blanked from the second message onwards.
     */
    NEWS_MESSAGE(22, "The News message is generated whenever a news update occurs. The message indicates which markets and/or securities the news applies to. If NoMarketCode and NoSecurityCodes are both zero, the news applies to all markets. News may be fragmented across multiple consecutive messages; LastFragment is 'Y' in the message with the last fragment. Headline is only carried in the first message and blanked from the second message onwards."),

    /**
     * The Nominal message may be generated when an order is added, deleted or modified in a book or when trade or trade cancel is performed. Before the first Nominal Price message, the nominal price should be the same as the previous closing price provided in Security Definition (11).
     */
    NOMINAL_PRICE_MESSAGE(40, "The Nominal message may be generated when an order is added, deleted or modified in a book or when trade or trade cancel is performed. Before the first Nominal Price message, the nominal price should be the same as the previous closing price provided in Security Definition (11)."),

    /**
     * The Order Imbalance message provides order imbalance information at the Indicative Equilibrium Price (IEP) during the Pre-Opening Session (POS) and Closing Auction Session (CAS).
     */
    ORDER_IMBALANCE_MESSAGE(56, "The Order Imbalance message provides order imbalance information at the Indicative Equilibrium Price (IEP) during the Pre-Opening Session (POS) and Closing Auction Session (CAS)."),

    /**
     * The Market Definition message is generated at the start of the business day for each market segment.
     */
    MARKET_DEFINITION_MESSAGE(10, "The Market Definition message is generated at the start of the business day for each market segment."),

    /**
     * The Security Definition message contains all the reference data for a security. Security Definition messages may be received intraday (for example the FreeText field may be updated during the day).
     */
    SECURITY_DEFINITION_MESSAGE(11, "The Security Definition message contains all the reference data for a security. Security Definition messages may be received intraday (for example the FreeText field may be updated during the day)."),

    /**
     * The Liquidity Provider message is generated at the start of the business day for securities that have at least one liquidity provider.
     */
    LIQUIDITY_PROVIDER_MESSAGE(13, "The Liquidity Provider message is generated at the start of the business day for securities that have at least one liquidity provider."),

    /**
     * The Currency Rate message provides the foreign exchange conversion rates between various foreign currencies and the Hong Kong dollar.
     */
    CURRENCY_RATE_MESSAGE(14, "The Currency Rate message provides the foreign exchange conversion rates between various foreign currencies and the Hong Kong dollar."),

    /**
     * Reference price, lower and upper price limits for order input during an applicable auction session (POS or CAS). Sent again when there is any change.
     */
    REFERENCE_PRICE_MESSAGE(43, "Reference price, lower and upper price limits for order input during an applicable auction session (POS or CAS). Sent again when there is any change."),

    /**
     * This message is published to mark the end of a refresh.
     */
    REFRESH_COMPLETE_MESSAGE(203, "This message is published to mark the end of a refresh."),

    /**
     * The Logon message enables client authentication. Not required for multicast channels; only used for retransmission requests.
     */
    LOGON_MESSAGE(101, "The Logon message enables client authentication. Not required for multicast channels; only used for retransmission requests."),

    /**
     * Response to a Logon request indicating session status.
     */
    LOGON_RESPONSE_MESSAGE(102, "Response to a Logon request indicating session status."),

    /**
     * Client-initiated request to retransmit a range of messages from a specific multicast channel.
     */
    RETRANSMISSION_REQUEST_MESSAGE(201, "Client-initiated request to retransmit a range of messages from a specific multicast channel."),

    /**
     * Server response to a Retransmission Request indicating whether the range can be resent.
     */
    RETRANSMISSION_RESPONSE_MESSAGE(202, "Server response to a Retransmission Request indicating whether the range can be resent."),

    /**
     * The Statistics message provides statistics including volume-weighted average price and turnover. Generated (excluding overseas trades) once after CTS/auction match, manual trade, odd lot trade, or trade cancel. VWAP is not populated for SS (OMD Securities Standard) clients.
     */
    STATISTICS_MESSAGE(60, "The Statistics message provides statistics including volume-weighted average price and turnover. Generated (excluding overseas trades) once after CTS/auction match, manual trade, odd lot trade, or trade cancel. VWAP is not populated for SS (OMD Securities Standard) clients."),

    /**
     * The Market Turnover message contains the total turnover (excluding overseas trades) for all securities on a given market segment for a given trading currency. When CurrencyCode is blank, the turnover represents the total for all trading currencies, expressed in HKD. Updates disseminated around every 2 seconds during trading hours.
     */
    MARKET_TURNOVER_MESSAGE(61, "The Market Turnover message contains the total turnover (excluding overseas trades) for all securities on a given market segment for a given trading currency. When CurrencyCode is blank, the turnover represents the total for all trading currencies, expressed in HKD. Updates disseminated around every 2 seconds during trading hours."),

    /**
     * The Yield message is generated for bond securities when their yield percentage changes.
     */
    YIELD_MESSAGE(44, "The Yield message is generated for bond securities when their yield percentage changes."),

    /**
     * The Trading Session Status provides information on the status of a market segment. It is sent whenever there is change of trading session. This message may be sent on a separate multicast channel from order and trade data and therefore may not be synchronized.
     */
    TRADING_SESSION_STATUS_MESSAGE(20, "The Trading Session Status provides information on the status of a market segment. It is sent whenever there is change of trading session. This message may be sent on a separate multicast channel from order and trade data and therefore may not be synchronized."),

    /**
     * The Security Status message is generated at the start of the business day if the security is not available for trading, and whenever a security state changes.
     */
    SECURITY_STATUS_MESSAGE(21, "The Security Status message is generated at the start of the business day if the security is not available for trading, and whenever a security state changes."),

    /**
     * Provides updates on the Northbound Daily Quota Balance (DQB) for Shanghai-Hong Kong Stock Connect and Shenzhen-Hong Kong Stock Connect separately. Updates disseminated around every 5 seconds during trading hours.
     */
    STOCK_CONNECT_DAILY_QUOTA_BALANCE_MESSAGE(80, "Provides updates on the Northbound Daily Quota Balance (DQB) for Shanghai-Hong Kong Stock Connect and Shenzhen-Hong Kong Stock Connect separately. Updates disseminated around every 5 seconds during trading hours."),

    /**
     * Provides aggregate turnover under Shanghai-Hong Kong and Shenzhen-Hong Kong Stock Connect programs. Aggregate turnover provided separately for Northbound and Southbound trading. For Northbound, Buy+Sell Turnover only provided after market close (typically by 16:00). For Southbound, updates disseminated around every minute during trading hours.
     */
    STOCK_CONNECT_MARKET_TURNOVER_MESSAGE(81, "Provides aggregate turnover under Shanghai-Hong Kong and Shenzhen-Hong Kong Stock Connect programs. Aggregate turnover provided separately for Northbound and Southbound trading. For Northbound, Buy+Sell Turnover only provided after market close (typically by 16:00). For Southbound, updates disseminated around every minute during trading hours."),

    /**
     * The Trade message is generated each time a trade has been performed.
     */
    TRADE_MESSAGE(50, "The Trade message is generated each time a trade has been performed."),

    /**
     * The Trade Cancel message is generated when a trade has been cancelled.
     */
    TRADE_CANCEL_MESSAGE(51, "The Trade Cancel message is generated when a trade has been cancelled."),

    /**
     * The Trade Ticker is an aggregation of several trades into one message, combining quantities of subsequent trades made on a given instrument at a given fixed price.
     */
    TRADE_TICKER_MESSAGE(52, "The Trade Ticker is an aggregation of several trades into one message, combining quantities of subsequent trades made on a given instrument at a given fixed price."),

    /**
     * The VCM Trigger message is generated whenever a cooling off period is triggered by Volatility Control Mechanism (VCM).
     */
    VCM_TRIGGER_MESSAGE(23, "The VCM Trigger message is generated whenever a cooling off period is triggered by Volatility Control Mechanism (VCM).");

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
            case 33 -> Optional.of(ADD_ODD_LOT_ORDER_MESSAGE);
            case 30 -> Optional.of(ADD_ORDER_MESSAGE);
            case 53 -> Optional.of(AGGREGATE_ORDER_BOOK_UPDATE_MESSAGE);
            case 54 -> Optional.of(BROKER_QUEUE_MESSAGE);
            case 62 -> Optional.of(CLOSING_PRICE_MESSAGE);
            case 100 -> Optional.of(SEQUENCE_RESET_MESSAGE);
            case 105 -> Optional.of(DISASTER_RECOVERY_SIGNAL_MESSAGE);
            case 34 -> Optional.of(DELETE_ODD_LOT_ORDER_MESSAGE);
            case 32 -> Optional.of(DELETE_ORDER_MESSAGE);
            case 70 -> Optional.of(INDEX_DEFINITION_MESSAGE);
            case 71 -> Optional.of(INDEX_DATA_MESSAGE);
            case 41 -> Optional.of(INDICATIVE_EQUILIBRIUM_PRICE_MESSAGE);
            case 31 -> Optional.of(MODIFY_ORDER_MESSAGE);
            case 22 -> Optional.of(NEWS_MESSAGE);
            case 40 -> Optional.of(NOMINAL_PRICE_MESSAGE);
            case 56 -> Optional.of(ORDER_IMBALANCE_MESSAGE);
            case 10 -> Optional.of(MARKET_DEFINITION_MESSAGE);
            case 11 -> Optional.of(SECURITY_DEFINITION_MESSAGE);
            case 13 -> Optional.of(LIQUIDITY_PROVIDER_MESSAGE);
            case 14 -> Optional.of(CURRENCY_RATE_MESSAGE);
            case 43 -> Optional.of(REFERENCE_PRICE_MESSAGE);
            case 203 -> Optional.of(REFRESH_COMPLETE_MESSAGE);
            case 101 -> Optional.of(LOGON_MESSAGE);
            case 102 -> Optional.of(LOGON_RESPONSE_MESSAGE);
            case 201 -> Optional.of(RETRANSMISSION_REQUEST_MESSAGE);
            case 202 -> Optional.of(RETRANSMISSION_RESPONSE_MESSAGE);
            case 60 -> Optional.of(STATISTICS_MESSAGE);
            case 61 -> Optional.of(MARKET_TURNOVER_MESSAGE);
            case 44 -> Optional.of(YIELD_MESSAGE);
            case 20 -> Optional.of(TRADING_SESSION_STATUS_MESSAGE);
            case 21 -> Optional.of(SECURITY_STATUS_MESSAGE);
            case 80 -> Optional.of(STOCK_CONNECT_DAILY_QUOTA_BALANCE_MESSAGE);
            case 81 -> Optional.of(STOCK_CONNECT_MARKET_TURNOVER_MESSAGE);
            case 50 -> Optional.of(TRADE_MESSAGE);
            case 51 -> Optional.of(TRADE_CANCEL_MESSAGE);
            case 52 -> Optional.of(TRADE_TICKER_MESSAGE);
            case 23 -> Optional.of(VCM_TRIGGER_MESSAGE);
            default -> Optional.empty();
        };
    }
}
