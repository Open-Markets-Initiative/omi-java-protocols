package omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.enums;

import java.util.Optional;

/**
 * Type of broadcast message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Carries a general message broadcast to the trading terminals
     */
    BROADCAST_JOURNAL_VCT_MESSAGE((short) 6501, "Carries a general message broadcast to the trading terminals"),

    /**
     * Sent whenever a parameter of any security is changed
     */
    SECURITY_MASTER_CHANGE_MESSAGE((short) 18720, "Sent whenever a parameter of any security is changed"),

    /**
     * Sent whenever there is any participant change
     */
    PARTICIPANT_MASTER_CHANGE_MESSAGE((short) 7306, "Sent whenever there is any participant change"),

    /**
     * Sent whenever the status of any security changes
     */
    SECURITY_STATUS_CHANGE_MESSAGE((short) 18130, "Sent whenever the status of any security changes"),

    /**
     * Sent whenever the status of any security changes during the preopen session
     */
    SECURITY_STATUS_CHANGE_PREOPEN_MESSAGE((short) 18707, "Sent whenever the status of any security changes during the preopen session"),

    /**
     * Sent when a broker turnover is about to exceed or has already exceeded the limit, deactivating the broker
     */
    TURNOVER_EXCEEDED_MESSAGE((short) 9010, "Sent when a broker turnover is about to exceed or has already exceeded the limit, deactivating the broker"),

    /**
     * Sent when a broker is reactivated after being deactivated
     */
    BROKER_REACTIVATED_MESSAGE((short) 9011, "Sent when a broker is reactivated after being deactivated"),

    /**
     * Sent whenever there is any auction related activity, including a change in the auction market by order
     */
    AUCTION_INQUIRY_MESSAGE((short) 18700, "Sent whenever there is any auction related activity, including a change in the auction market by order"),

    /**
     * Sent when the status of an auction changes
     */
    AUCTION_STATUS_CHANGE_MESSAGE((short) 6581, "Sent when the status of an auction changes"),

    /**
     * Sent when the market is preopened.
     */
    PREOPEN_SHUTDOWN_MESSAGE((short) 6531, "Sent when the market is preopened."),

    /**
     * Sent when the preopen period ends.
     */
    NORMAL_MARKET_PREOPEN_ENDED_MESSAGE((short) 6571, "Sent when the preopen period ends."),

    /**
     * Sent when the market is opened.
     */
    MARKET_OPEN_MESSAGE((short) 6511, "Sent when the market is opened."),

    /**
     * Sent when the market is closed.
     */
    MARKET_CLOSE_MESSAGE((short) 6521, "Sent when the market is closed."),

    /**
     * Sent when the closing session is opened.
     */
    CLOSING_START_MESSAGE((short) 6583, "Sent when the closing session is opened."),

    /**
     * Sent when the closing session is closed.
     */
    CLOSING_END_MESSAGE((short) 6584, "Sent when the closing session is closed."),

    /**
     * Carries a security level trading or market status change
     */
    SYMBOL_STATUS_CHANGE_ACTION_MESSAGE((short) 7764, "Carries a security level trading or market status change"),

    /**
     * Carries the best buy orders and the best sell orders of a security
     */
    MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE((short) 7200, "Carries the best buy orders and the best sell orders of a security"),

    /**
     * Carries the best buy and sell prices of a security without the order level detail
     */
    ONLY_MARKET_BY_PRICE_MESSAGE((short) 7208, "Carries the best buy and sell prices of a security without the order level detail"),

    /**
     * Carries the best buy and sell order, their quantities and the last trade price
     */
    MARKET_WATCH_ROUND_ROBIN_MESSAGE((short) 7201, "Carries the best buy and sell order, their quantities and the last trade price"),

    /**
     * Carries the open price of a security when the market opens. The document states this transaction code is not sent by the exchange
     */
    SECURITY_OPEN_PRICE_MESSAGE((short) 6013, "Carries the open price of a security when the market opens. The document states this transaction code is not sent by the exchange"),

    /**
     * Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header
     */
    CIRCUIT_CHECK_MESSAGE((short) 6541, "Pulse sent when there has been no data on the broadcast circuit for a stipulated period, carrying no body beyond the header");

    private final short wire;

    private final String description;

    TransactionCode(short wire, String description) {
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
    public static Optional<TransactionCode> fromWire(short wire) {
        return switch (wire) {
            case 6501 -> Optional.of(BROADCAST_JOURNAL_VCT_MESSAGE);
            case 18720 -> Optional.of(SECURITY_MASTER_CHANGE_MESSAGE);
            case 7306 -> Optional.of(PARTICIPANT_MASTER_CHANGE_MESSAGE);
            case 18130 -> Optional.of(SECURITY_STATUS_CHANGE_MESSAGE);
            case 18707 -> Optional.of(SECURITY_STATUS_CHANGE_PREOPEN_MESSAGE);
            case 9010 -> Optional.of(TURNOVER_EXCEEDED_MESSAGE);
            case 9011 -> Optional.of(BROKER_REACTIVATED_MESSAGE);
            case 18700 -> Optional.of(AUCTION_INQUIRY_MESSAGE);
            case 6581 -> Optional.of(AUCTION_STATUS_CHANGE_MESSAGE);
            case 6531 -> Optional.of(PREOPEN_SHUTDOWN_MESSAGE);
            case 6571 -> Optional.of(NORMAL_MARKET_PREOPEN_ENDED_MESSAGE);
            case 6511 -> Optional.of(MARKET_OPEN_MESSAGE);
            case 6521 -> Optional.of(MARKET_CLOSE_MESSAGE);
            case 6583 -> Optional.of(CLOSING_START_MESSAGE);
            case 6584 -> Optional.of(CLOSING_END_MESSAGE);
            case 7764 -> Optional.of(SYMBOL_STATUS_CHANGE_ACTION_MESSAGE);
            case 7200 -> Optional.of(MARKET_BY_ORDER_AND_MARKET_BY_PRICE_MESSAGE);
            case 7208 -> Optional.of(ONLY_MARKET_BY_PRICE_MESSAGE);
            case 7201 -> Optional.of(MARKET_WATCH_ROUND_ROBIN_MESSAGE);
            case 6013 -> Optional.of(SECURITY_OPEN_PRICE_MESSAGE);
            case 6541 -> Optional.of(CIRCUIT_CHECK_MESSAGE);
            default -> Optional.empty();
        };
    }
}
