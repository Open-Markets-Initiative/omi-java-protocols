package omi.bmv.bmvmarketdata.product18.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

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
     * Market depth: up to 20 best buy or sale price levels (10 on the derivatives groups 7, 8 and 19), as many as Purchase or sale levels.
     */
    DEPTH_MESSAGE((short) 49, "Market depth: up to 20 best buy or sale price levels (10 on the derivatives groups 7, 8 and 19), as many as Purchase or sale levels."),

    /**
     * Message sent by instrument when best offer changes in the electronic book.
     */
    BEST_OFFER_MESSAGE((short) 79, "Message sent by instrument when best offer changes in the electronic book."),

    /**
     * Information about the MSE Indices.
     */
    GENERAL_INDICES_MESSAGE((short) 85, "Information about the MSE Indices."),

    /**
     * TRACS dissemination during continuous market trading hours.
     */
    INAV_MESSAGE((short) 71, "TRACS dissemination during continuous market trading hours.");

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
            case 49 -> Optional.of(DEPTH_MESSAGE);
            case 79 -> Optional.of(BEST_OFFER_MESSAGE);
            case 85 -> Optional.of(GENERAL_INDICES_MESSAGE);
            case 71 -> Optional.of(INAV_MESSAGE);
            default -> Optional.empty();
        };
    }
}
