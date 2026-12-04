package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Answers a login request.
     */
    LOGIN_RESPONSE_MESSAGE((short) 38),

    /**
     * Answers a replay request; the replayed messages follow an accepted one.
     */
    REPLAY_RESPONSE_MESSAGE((short) 42),

    /**
     * Answers a snapshot request.
     */
    SNAPSHOT_RESPONSE_MESSAGE((short) 43),

    /**
     * Ends a snapshot with the sequence number it synchronizes with on the online channel.
     */
    SNAPSHOT_COMPLETE_MESSAGE((short) 63),

    /**
     * The system of events message is used to inform that an event has occurred, which needs to be of public domain.
     */
    EVENTS_SYSTEM_MESSAGE((short) 83),

    /**
     * This message is sent when a transaction is cancelled from the BMV system.
     */
    TRADE_CANCELLATION_MESSAGE((short) 72),

    /**
     * All instruments are in a certain status before and during trading session.
     */
    STATUS_CHANGES_MESSAGE((short) 52),

    /**
     * For equities market, this message will be sent for each operation containing weighted average price per instrument generated within WAP calculation period (last 20 minutes of trading).
     */
    WEIGHTED_AVERAGE_PRICE_SETTLEMENT_PRICES_MESSAGE((short) 77),

    /**
     * Contains information on any BMV accepted transaction.
     */
    CAPITAL_TRADES_MESSAGE((short) 80),

    /**
     * Sent during any auction type (Opening, Continuous, Volatility and Intraday) and only on instruments where there is already a virtual match or pre-allocation.
     */
    PROBABLE_ALLOCATION_PRICE_MESSAGE((short) 50),

    /**
     * Sent at the moment one of the Continuous, Volatility or SIC auctions is generated.
     */
    CONTINUOUS_AUCTIONS_BEGINNING_MESSAGE((short) 51),

    /**
     * Generated when an instrument enters a posture in the hidden electronic Middle Price book.
     */
    MIDDLE_PRICE_EXISTING_QUOTES_MESSAGE((short) 53),

    /**
     * Sent whenever there is a debt or capital instrument placement.
     */
    REGISTRY_OPERATIONS_MESSAGE((short) 90),

    /**
     * Contains any mutual funds operation realized.
     */
    MUTUAL_FUND_TRADES_MESSAGE((short) 89),

    /**
     * Message sent every half hour during trading session, informing general tradability by instrument.
     */
    TRADABILITY_MESSAGE((short) 69),

    /**
     * When an operation has been pre-assigned to the at closing and average day Price electronic books, a virtual trade message is sent, where also notifying of this operation.
     */
    VIRTUAL_TRADES_MESSAGE((short) 86),

    /**
     * The moment an order is being accepted by the BMV central system; this message is diffused to the corresponding media.
     */
    ORDER_ADDITION_MESSAGE((short) 65),

    /**
     * The message is disseminated at the time there is a matching or closing in BMV’s electronic system.
     */
    EXECUTION_OF_ORDERS_MESSAGE((short) 67),

    /**
     * This message fully eliminates the order from the trading floor.
     */
    ORDER_CANCELLATION_MESSAGE((short) 68),

    /**
     * Message sent when the order changes one of its data, the system allocates to it a new priority in the electronic book, the order to be replaced is identified with the original Instrument, Date and Number, the new allocation of priority in the electronic book appears in the New Date and Number fields.
     */
    ORDER_CHANGE_MESSAGE((short) 70),

    /**
     * Market depth: up to 20 best buy or sale price levels (10 on the derivatives groups 7, 8 and 19), as many as Purchase or sale levels.
     */
    DEPTH_MESSAGE((short) 49),

    /**
     * Message sent by instrument when best offer changes in the electronic book.
     */
    BEST_OFFER_MESSAGE((short) 79),

    /**
     * Trade from a Public offering.
     */
    PUBLIC_OFFERINGS_MESSAGE((short) 66),

    /**
     * Open Interest
     */
    OPEN_INTEREST_MESSAGE((short) 73),

    /**
     * Contains information on any MexDer accepted transaction.
     */
    DERIVATIVES_MARKET_TRADES_MESSAGE((short) 81),

    /**
     * Update message from derivatives statistics sent each time there is an update on the trading floor at any level price.
     */
    STATISTICS_OF_INSTRUMENTS_MESSAGE((short) 82),

    /**
     * Information about the MSE Indices.
     */
    GENERAL_INDICES_MESSAGE((short) 85),

    /**
     * Indices components obtained during the day.
     */
    INDICES_COMPONENTS_MESSAGE((short) 87),

    /**
     * TRACS dissemination during continuous market trading hours.
     */
    INAV_MESSAGE((short) 71),

    /**
     * Dollar Buy/Sell
     */
    DOLLAR_BUY_SELL_MESSAGE((short) 114),

    /**
     * Short sales balances per instrument
     */
    SHORT_SALES_BALANCES_PER_INSTRUMENT_MESSAGE((short) 115),

    /**
     * Capital Market Multiples
     */
    CAPITAL_MARKET_MULTIPLES_MESSAGE((short) 116),

    /**
     * Benchmark
     */
    BENCHMARK_MESSAGE((short) 120),

    /**
     * Capitalization Rules
     */
    CAPITALIZATION_RULES_MESSAGE((short) 122),

    /**
     * Closing price origin
     */
    CLOSING_PRICE_ORIGIN_MESSAGE((short) 126),

    /**
     * Any transaction made in mutual funds is reported.
     */
    MUTUAL_FUNDS_TRADES_MESSAGE((short) 40),

    /**
     * The message is sent when one of the ongoing, volatility or SIC bidding sessions is generated.
     */
    OPENING_OF_CONTINUOUS_AUCTIONS_MESSAGE((short) 41),

    /**
     * This message is generated when an instrument enters a bid in the hidden electronic book At Mean Price.
     */
    EXISTENCE_OF_BIDS_AT_MID_PRICE_MESSAGE((short) 44),

    /**
     * Catalogue sent for instruments pertaining to the Local Fixed rate, Global Fixed rate and metals markets.
     */
    CATALOGUE_OF_DEBT_AND_METALS_INSTRUMENTS_MESSAGE((short) 46),

    /**
     * Catalogue sent for instrument pertaining to the investment companies.
     */
    CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_MUTUAL_FUNDS_MESSAGE((short) 48),

    /**
     * This message will have the weighted average price (WAP) per instrument and is sent for each transaction generated within the calculation period of the WAP (last 20 minutes of the trading session); when there are no more trades in this period, the message is sent with the Weighted Average Price in zeros.
     */
    WEIGHTED_AVERAGE_PRICE_MESSAGE((short) 54),

    /**
     * The system events message is used to inform that an event has taken place, which needs to be disclosed to the public for its attention.
     */
    SYSTEM_EVENTS_MESSAGE((short) 55),

    /**
     * This message is sent to define the reference price of an instrument.
     */
    REFERENCE_PRICE_MESSAGE((short) 56),

    /**
     * This message is sent when there has been a change in the status of the instruments.
     */
    CHANGES_IN_STATUS_MESSAGE((short) 57),

    /**
     * Catalogue for instruments pertaining to the Equities Warrants market.
     */
    CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_CAPITAL_WARRANTS_MARKET_MESSAGE((short) 84),

    /**
     * Catalogue sent for instruments pertaining to the equities TRACS.
     */
    CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_CAPITAL_TRACS_MESSAGE((short) 91),

    /**
     * Disclosure of the TRACS during the trading hours of the ongoing market.
     */
    CONSOLIDATED_INAV_MESSAGE((short) 93),

    /**
     * Catalog of instruments from the local and global stock markets.
     */
    CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_LOCAL_AND_GLOBAL_STOCK_MARKET_MESSAGE((short) 104),

    /**
     * The message is sent during any type of bidding (Opening, Ongoing, Volatility and Intraday) and only in the instruments where there already is a virtual term matching or pre-allotment.
     */
    PROBABLE_PRICE_OF_ALLOCATION_MESSAGE((short) 105),

    /**
     * Relation between identifiers of instruments between BIVA and BMV.
     */
    RELATION_BETWEEN_BMVBIVA_INSTRUMENTS_MESSAGE((short) 106),

    /**
     * Informs about any transaction which was accepted at the BMV or BIVA.
     */
    EQUITIES_MARKET_TRADES_MESSAGE((short) 112),

    /**
     * This message in sent when a transaction is cancelled from BMV or BIVA system.
     */
    CONSOLIDATED_TRADE_CANCELLATION_MESSAGE((short) 113),

    /**
     * Price/volume indicator for the messages coming from BIVA.
     */
    PRICEVOLUME_INDICATOR_MESSAGE((short) 92),

    /**
     * The message is published when there is a term matching or closing in the electronic system of the BMV or BIVA.
     */
    CONSOLIDATED_EXECUTION_OF_ORDERS_MESSAGE((short) 107),

    /**
     * When the order is accepted by the central system of the BMV or BIVA, this message is sent to the appropriate media.
     */
    REGISTRATION_OF_ORDER_MESSAGE((short) 110),

    /**
     * This message deletes the trading floor order.
     */
    CANCELLATIONS_OF_ORDERS_MESSAGE((short) 117),

    /**
     * Message sent by instrument when the best bid is modified in the electronic book by the Origin Exchange; denotes the side that is modified, the sale or the purchase.
     */
    LAST_QUOTE_MESSAGE((short) 109);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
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
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
