package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Answers a login request.
     */
    LOGIN_RESPONSE_MESSAGE((short) 38, "Answers a login request."),

    /**
     * Answers a replay request; the replayed messages follow an accepted one.
     */
    REPLAY_RESPONSE_MESSAGE((short) 42, "Answers a replay request; the replayed messages follow an accepted one."),

    /**
     * Answers a snapshot request.
     */
    SNAPSHOT_RESPONSE_MESSAGE((short) 43, "Answers a snapshot request."),

    /**
     * Ends a snapshot with the sequence number it synchronizes with on the online channel.
     */
    SNAPSHOT_COMPLETE_MESSAGE((short) 63, "Ends a snapshot with the sequence number it synchronizes with on the online channel."),

    /**
     * The system of events message is used to inform that an event has occurred, which needs to be of public domain.
     */
    EVENTS_SYSTEM_MESSAGE((short) 83, "The system of events message is used to inform that an event has occurred, which needs to be of public domain."),

    /**
     * This message is sent when a transaction is cancelled from the BMV system.
     */
    TRADE_CANCELLATION_MESSAGE((short) 72, "This message is sent when a transaction is cancelled from the BMV system."),

    /**
     * All instruments are in a certain status before and during trading session.
     */
    STATUS_CHANGES_MESSAGE((short) 52, "All instruments are in a certain status before and during trading session."),

    /**
     * For equities market, this message will be sent for each operation containing weighted average price per instrument generated within WAP calculation period (last 20 minutes of trading).
     */
    WEIGHTED_AVERAGE_PRICE_SETTLEMENT_PRICES_MESSAGE((short) 77, "For equities market, this message will be sent for each operation containing weighted average price per instrument generated within WAP calculation period (last 20 minutes of trading)."),

    /**
     * Contains information on any BMV accepted transaction.
     */
    CAPITAL_TRADES_MESSAGE((short) 80, "Contains information on any BMV accepted transaction."),

    /**
     * Sent during any auction type (Opening, Continuous, Volatility and Intraday) and only on instruments where there is already a virtual match or pre-allocation.
     */
    PROBABLE_ALLOCATION_PRICE_MESSAGE((short) 50, "Sent during any auction type (Opening, Continuous, Volatility and Intraday) and only on instruments where there is already a virtual match or pre-allocation."),

    /**
     * Sent at the moment one of the Continuous, Volatility or SIC auctions is generated.
     */
    CONTINUOUS_AUCTIONS_BEGINNING_MESSAGE((short) 51, "Sent at the moment one of the Continuous, Volatility or SIC auctions is generated."),

    /**
     * Generated when an instrument enters a posture in the hidden electronic Middle Price book.
     */
    MIDDLE_PRICE_EXISTING_QUOTES_MESSAGE((short) 53, "Generated when an instrument enters a posture in the hidden electronic Middle Price book."),

    /**
     * Sent whenever there is a debt or capital instrument placement.
     */
    REGISTRY_OPERATIONS_MESSAGE((short) 90, "Sent whenever there is a debt or capital instrument placement."),

    /**
     * Contains any mutual funds operation realized.
     */
    MUTUAL_FUND_TRADES_MESSAGE((short) 89, "Contains any mutual funds operation realized."),

    /**
     * Message sent every half hour during trading session, informing general tradability by instrument.
     */
    TRADABILITY_MESSAGE((short) 69, "Message sent every half hour during trading session, informing general tradability by instrument."),

    /**
     * When an operation has been pre-assigned to the at closing and average day Price electronic books, a virtual trade message is sent, where also notifying of this operation.
     */
    VIRTUAL_TRADES_MESSAGE((short) 86, "When an operation has been pre-assigned to the at closing and average day Price electronic books, a virtual trade message is sent, where also notifying of this operation."),

    /**
     * The moment an order is being accepted by the BMV central system; this message is diffused to the corresponding media.
     */
    ORDER_ADDITION_MESSAGE((short) 65, "The moment an order is being accepted by the BMV central system; this message is diffused to the corresponding media."),

    /**
     * The message is disseminated at the time there is a matching or closing in BMV’s electronic system.
     */
    EXECUTION_OF_ORDERS_MESSAGE((short) 67, "The message is disseminated at the time there is a matching or closing in BMV\u2019s electronic system."),

    /**
     * This message fully eliminates the order from the trading floor.
     */
    ORDER_CANCELLATION_MESSAGE((short) 68, "This message fully eliminates the order from the trading floor."),

    /**
     * Message sent when the order changes one of its data, the system allocates to it a new priority in the electronic book, the order to be replaced is identified with the original Instrument, Date and Number, the new allocation of priority in the electronic book appears in the New Date and Number fields.
     */
    ORDER_CHANGE_MESSAGE((short) 70, "Message sent when the order changes one of its data, the system allocates to it a new priority in the electronic book, the order to be replaced is identified with the original Instrument, Date and Number, the new allocation of priority in the electronic book appears in the New Date and Number fields."),

    /**
     * Market depth: up to 20 best buy or sale price levels (10 on the derivatives groups 7, 8 and 19), as many as Purchase or sale levels.
     */
    DEPTH_MESSAGE((short) 49, "Market depth: up to 20 best buy or sale price levels (10 on the derivatives groups 7, 8 and 19), as many as Purchase or sale levels."),

    /**
     * Message sent by instrument when best offer changes in the electronic book.
     */
    BEST_OFFER_MESSAGE((short) 79, "Message sent by instrument when best offer changes in the electronic book."),

    /**
     * Trade from a Public offering.
     */
    PUBLIC_OFFERINGS_MESSAGE((short) 66, "Trade from a Public offering."),

    /**
     * Open Interest
     */
    OPEN_INTEREST_MESSAGE((short) 73, "Open Interest"),

    /**
     * Contains information on any MexDer accepted transaction.
     */
    DERIVATIVES_MARKET_TRADES_MESSAGE((short) 81, "Contains information on any MexDer accepted transaction."),

    /**
     * Update message from derivatives statistics sent each time there is an update on the trading floor at any level price.
     */
    STATISTICS_OF_INSTRUMENTS_MESSAGE((short) 82, "Update message from derivatives statistics sent each time there is an update on the trading floor at any level price."),

    /**
     * Information about the MSE Indices.
     */
    GENERAL_INDICES_MESSAGE((short) 85, "Information about the MSE Indices."),

    /**
     * Indices components obtained during the day.
     */
    INDICES_COMPONENTS_MESSAGE((short) 87, "Indices components obtained during the day."),

    /**
     * TRACS dissemination during continuous market trading hours.
     */
    INAV_MESSAGE((short) 71, "TRACS dissemination during continuous market trading hours."),

    /**
     * Dollar Buy/Sell
     */
    DOLLAR_BUY_SELL_MESSAGE((short) 114, "Dollar Buy/Sell"),

    /**
     * Short sales balances per instrument
     */
    SHORT_SALES_BALANCES_PER_INSTRUMENT_MESSAGE((short) 115, "Short sales balances per instrument"),

    /**
     * Capital Market Multiples
     */
    CAPITAL_MARKET_MULTIPLES_MESSAGE((short) 116, "Capital Market Multiples"),

    /**
     * Benchmark
     */
    BENCHMARK_MESSAGE((short) 120, "Benchmark"),

    /**
     * Capitalization Rules
     */
    CAPITALIZATION_RULES_MESSAGE((short) 122, "Capitalization Rules"),

    /**
     * Closing price origin
     */
    CLOSING_PRICE_ORIGIN_MESSAGE((short) 126, "Closing price origin"),

    /**
     * Any transaction made in mutual funds is reported.
     */
    MUTUAL_FUNDS_TRADES_MESSAGE((short) 40, "Any transaction made in mutual funds is reported."),

    /**
     * The message is sent when one of the ongoing, volatility or SIC bidding sessions is generated.
     */
    OPENING_OF_CONTINUOUS_AUCTIONS_MESSAGE((short) 41, "The message is sent when one of the ongoing, volatility or SIC bidding sessions is generated."),

    /**
     * This message is generated when an instrument enters a bid in the hidden electronic book At Mean Price.
     */
    EXISTENCE_OF_BIDS_AT_MID_PRICE_MESSAGE((short) 44, "This message is generated when an instrument enters a bid in the hidden electronic book At Mean Price."),

    /**
     * Catalogue sent for instruments pertaining to the Local Fixed rate, Global Fixed rate and metals markets.
     */
    CATALOGUE_OF_DEBT_AND_METALS_INSTRUMENTS_MESSAGE((short) 46, "Catalogue sent for instruments pertaining to the Local Fixed rate, Global Fixed rate and metals markets."),

    /**
     * Catalogue sent for instrument pertaining to the investment companies.
     */
    CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_MUTUAL_FUNDS_MESSAGE((short) 48, "Catalogue sent for instrument pertaining to the investment companies."),

    /**
     * This message will have the weighted average price (WAP) per instrument and is sent for each transaction generated within the calculation period of the WAP (last 20 minutes of the trading session); when there are no more trades in this period, the message is sent with the Weighted Average Price in zeros.
     */
    WEIGHTED_AVERAGE_PRICE_MESSAGE((short) 54, "This message will have the weighted average price (WAP) per instrument and is sent for each transaction generated within the calculation period of the WAP (last 20 minutes of the trading session); when there are no more trades in this period, the message is sent with the Weighted Average Price in zeros."),

    /**
     * The system events message is used to inform that an event has taken place, which needs to be disclosed to the public for its attention.
     */
    SYSTEM_EVENTS_MESSAGE((short) 55, "The system events message is used to inform that an event has taken place, which needs to be disclosed to the public for its attention."),

    /**
     * This message is sent to define the reference price of an instrument.
     */
    REFERENCE_PRICE_MESSAGE((short) 56, "This message is sent to define the reference price of an instrument."),

    /**
     * This message is sent when there has been a change in the status of the instruments.
     */
    CHANGES_IN_STATUS_MESSAGE((short) 57, "This message is sent when there has been a change in the status of the instruments."),

    /**
     * Catalogue for instruments pertaining to the Equities Warrants market.
     */
    CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_CAPITAL_WARRANTS_MARKET_MESSAGE((short) 84, "Catalogue for instruments pertaining to the Equities Warrants market."),

    /**
     * Catalogue sent for instruments pertaining to the equities TRACS.
     */
    CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_CAPITAL_TRACS_MESSAGE((short) 91, "Catalogue sent for instruments pertaining to the equities TRACS."),

    /**
     * Disclosure of the TRACS during the trading hours of the ongoing market.
     */
    CONSOLIDATED_INAV_MESSAGE((short) 93, "Disclosure of the TRACS during the trading hours of the ongoing market."),

    /**
     * Catalog of instruments from the local and global stock markets.
     */
    CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_LOCAL_AND_GLOBAL_STOCK_MARKET_MESSAGE((short) 104, "Catalog of instruments from the local and global stock markets."),

    /**
     * The message is sent during any type of bidding (Opening, Ongoing, Volatility and Intraday) and only in the instruments where there already is a virtual term matching or pre-allotment.
     */
    PROBABLE_PRICE_OF_ALLOCATION_MESSAGE((short) 105, "The message is sent during any type of bidding (Opening, Ongoing, Volatility and Intraday) and only in the instruments where there already is a virtual term matching or pre-allotment."),

    /**
     * Relation between identifiers of instruments between BIVA and BMV.
     */
    RELATION_BETWEEN_BMVBIVA_INSTRUMENTS_MESSAGE((short) 106, "Relation between identifiers of instruments between BIVA and BMV."),

    /**
     * Informs about any transaction which was accepted at the BMV or BIVA.
     */
    EQUITIES_MARKET_TRADES_MESSAGE((short) 112, "Informs about any transaction which was accepted at the BMV or BIVA."),

    /**
     * This message in sent when a transaction is cancelled from BMV or BIVA system.
     */
    CONSOLIDATED_TRADE_CANCELLATION_MESSAGE((short) 113, "This message in sent when a transaction is cancelled from BMV or BIVA system."),

    /**
     * Price/volume indicator for the messages coming from BIVA.
     */
    PRICEVOLUME_INDICATOR_MESSAGE((short) 92, "Price/volume indicator for the messages coming from BIVA."),

    /**
     * The message is published when there is a term matching or closing in the electronic system of the BMV or BIVA.
     */
    CONSOLIDATED_EXECUTION_OF_ORDERS_MESSAGE((short) 107, "The message is published when there is a term matching or closing in the electronic system of the BMV or BIVA."),

    /**
     * When the order is accepted by the central system of the BMV or BIVA, this message is sent to the appropriate media.
     */
    REGISTRATION_OF_ORDER_MESSAGE((short) 110, "When the order is accepted by the central system of the BMV or BIVA, this message is sent to the appropriate media."),

    /**
     * This message deletes the trading floor order.
     */
    CANCELLATIONS_OF_ORDERS_MESSAGE((short) 117, "This message deletes the trading floor order."),

    /**
     * Message sent by instrument when the best bid is modified in the electronic book by the Origin Exchange; denotes the side that is modified, the sale or the purchase.
     */
    LAST_QUOTE_MESSAGE((short) 109, "Message sent by instrument when the best bid is modified in the electronic book by the Origin Exchange; denotes the side that is modified, the sale or the purchase.");

    private final short wire;

    private final String description;

    MessageType(short wire, String description) {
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
    public static Optional<MessageType> fromWire(short wire) {
        return switch (wire) {
            case 38 -> Optional.of(LOGIN_RESPONSE_MESSAGE);
            case 42 -> Optional.of(REPLAY_RESPONSE_MESSAGE);
            case 43 -> Optional.of(SNAPSHOT_RESPONSE_MESSAGE);
            case 63 -> Optional.of(SNAPSHOT_COMPLETE_MESSAGE);
            case 83 -> Optional.of(EVENTS_SYSTEM_MESSAGE);
            case 72 -> Optional.of(TRADE_CANCELLATION_MESSAGE);
            case 52 -> Optional.of(STATUS_CHANGES_MESSAGE);
            case 77 -> Optional.of(WEIGHTED_AVERAGE_PRICE_SETTLEMENT_PRICES_MESSAGE);
            case 80 -> Optional.of(CAPITAL_TRADES_MESSAGE);
            case 50 -> Optional.of(PROBABLE_ALLOCATION_PRICE_MESSAGE);
            case 51 -> Optional.of(CONTINUOUS_AUCTIONS_BEGINNING_MESSAGE);
            case 53 -> Optional.of(MIDDLE_PRICE_EXISTING_QUOTES_MESSAGE);
            case 90 -> Optional.of(REGISTRY_OPERATIONS_MESSAGE);
            case 89 -> Optional.of(MUTUAL_FUND_TRADES_MESSAGE);
            case 69 -> Optional.of(TRADABILITY_MESSAGE);
            case 86 -> Optional.of(VIRTUAL_TRADES_MESSAGE);
            case 65 -> Optional.of(ORDER_ADDITION_MESSAGE);
            case 67 -> Optional.of(EXECUTION_OF_ORDERS_MESSAGE);
            case 68 -> Optional.of(ORDER_CANCELLATION_MESSAGE);
            case 70 -> Optional.of(ORDER_CHANGE_MESSAGE);
            case 49 -> Optional.of(DEPTH_MESSAGE);
            case 79 -> Optional.of(BEST_OFFER_MESSAGE);
            case 66 -> Optional.of(PUBLIC_OFFERINGS_MESSAGE);
            case 73 -> Optional.of(OPEN_INTEREST_MESSAGE);
            case 81 -> Optional.of(DERIVATIVES_MARKET_TRADES_MESSAGE);
            case 82 -> Optional.of(STATISTICS_OF_INSTRUMENTS_MESSAGE);
            case 85 -> Optional.of(GENERAL_INDICES_MESSAGE);
            case 87 -> Optional.of(INDICES_COMPONENTS_MESSAGE);
            case 71 -> Optional.of(INAV_MESSAGE);
            case 114 -> Optional.of(DOLLAR_BUY_SELL_MESSAGE);
            case 115 -> Optional.of(SHORT_SALES_BALANCES_PER_INSTRUMENT_MESSAGE);
            case 116 -> Optional.of(CAPITAL_MARKET_MULTIPLES_MESSAGE);
            case 120 -> Optional.of(BENCHMARK_MESSAGE);
            case 122 -> Optional.of(CAPITALIZATION_RULES_MESSAGE);
            case 126 -> Optional.of(CLOSING_PRICE_ORIGIN_MESSAGE);
            case 40 -> Optional.of(MUTUAL_FUNDS_TRADES_MESSAGE);
            case 41 -> Optional.of(OPENING_OF_CONTINUOUS_AUCTIONS_MESSAGE);
            case 44 -> Optional.of(EXISTENCE_OF_BIDS_AT_MID_PRICE_MESSAGE);
            case 46 -> Optional.of(CATALOGUE_OF_DEBT_AND_METALS_INSTRUMENTS_MESSAGE);
            case 48 -> Optional.of(CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_MUTUAL_FUNDS_MESSAGE);
            case 54 -> Optional.of(WEIGHTED_AVERAGE_PRICE_MESSAGE);
            case 55 -> Optional.of(SYSTEM_EVENTS_MESSAGE);
            case 56 -> Optional.of(REFERENCE_PRICE_MESSAGE);
            case 57 -> Optional.of(CHANGES_IN_STATUS_MESSAGE);
            case 84 -> Optional.of(CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_CAPITAL_WARRANTS_MARKET_MESSAGE);
            case 91 -> Optional.of(CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_CAPITAL_TRACS_MESSAGE);
            case 93 -> Optional.of(CONSOLIDATED_INAV_MESSAGE);
            case 104 -> Optional.of(CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_LOCAL_AND_GLOBAL_STOCK_MARKET_MESSAGE);
            case 105 -> Optional.of(PROBABLE_PRICE_OF_ALLOCATION_MESSAGE);
            case 106 -> Optional.of(RELATION_BETWEEN_BMVBIVA_INSTRUMENTS_MESSAGE);
            case 112 -> Optional.of(EQUITIES_MARKET_TRADES_MESSAGE);
            case 113 -> Optional.of(CONSOLIDATED_TRADE_CANCELLATION_MESSAGE);
            case 92 -> Optional.of(PRICEVOLUME_INDICATOR_MESSAGE);
            case 107 -> Optional.of(CONSOLIDATED_EXECUTION_OF_ORDERS_MESSAGE);
            case 110 -> Optional.of(REGISTRATION_OF_ORDER_MESSAGE);
            case 117 -> Optional.of(CANCELLATIONS_OF_ORDERS_MESSAGE);
            case 109 -> Optional.of(LAST_QUOTE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
