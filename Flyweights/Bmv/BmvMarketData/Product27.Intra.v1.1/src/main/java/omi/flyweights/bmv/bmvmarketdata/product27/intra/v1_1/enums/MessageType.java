package omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.enums;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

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
    CANCELLATIONS_OF_ORDERS_MESSAGE((short) 117);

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
