package omi.bmv.bmvmarketdata.product27.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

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
    CANCELLATIONS_OF_ORDERS_MESSAGE((short) 117, "This message deletes the trading floor order.");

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
            default -> Optional.empty();
        };
    }
}
