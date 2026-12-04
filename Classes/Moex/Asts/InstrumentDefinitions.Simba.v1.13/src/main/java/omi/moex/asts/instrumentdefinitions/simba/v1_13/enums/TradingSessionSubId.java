package omi.moex.asts.instrumentdefinitions.simba.v1_13.enums;

import java.util.Optional;

/**
 * TradingSessionSubID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingSessionSubId {

    /**
     * Unavailable for trading
     */
    UNAVAILABLE('N', "Unavailable for trading"),

    /**
     * Opening period
     */
    OPENING('O', "Opening period"),

    /**
     * The trading session is closed
     */
    CLOSED('C', "The trading session is closed"),

    /**
     * Closing period
     */
    CLOSING('F', "Closing period"),

    /**
     * Trading break
     */
    BREAK('B', "Trading break"),

    /**
     * The trading session
     */
    TRADING('T', "The trading session"),

    /**
     * Opening Auction
     */
    A_OPENING('S', "Opening Auction"),

    /**
     * Closing Auction
     */
    A_CLOSING('L', "Closing Auction"),

    /**
     * Auction in large packages
     */
    A_LARGE_PACKAGES('D', "Auction in large packages"),

    /**
     * Discrete auction
     */
    A_DISCRETE('I', "Discrete auction"),

    /**
     * Auction: Trading at the Closing price
     */
    A_CLOSING_PRICE('E', "Auction: Trading at the Closing price"),

    /**
     * Auction: Bid Collection
     */
    A_BID_COLLECTION('A', "Auction: Bid Collection"),

    /**
     * Auction: Making trades
     */
    A_TRADES('a', "Auction: Making trades"),

    /**
     * Auction: Bids are blocked
     */
    A_BIDS_BLOCKED('b', "Auction: Bids are blocked"),

    /**
     * Auction: Bids execute
     */
    A_BIDS_EXCECUTE('p', "Auction: Bids execute");

    private final char wire;

    private final String description;

    TradingSessionSubId(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<TradingSessionSubId> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(UNAVAILABLE);
            case 'O' -> Optional.of(OPENING);
            case 'C' -> Optional.of(CLOSED);
            case 'F' -> Optional.of(CLOSING);
            case 'B' -> Optional.of(BREAK);
            case 'T' -> Optional.of(TRADING);
            case 'S' -> Optional.of(A_OPENING);
            case 'L' -> Optional.of(A_CLOSING);
            case 'D' -> Optional.of(A_LARGE_PACKAGES);
            case 'I' -> Optional.of(A_DISCRETE);
            case 'E' -> Optional.of(A_CLOSING_PRICE);
            case 'A' -> Optional.of(A_BID_COLLECTION);
            case 'a' -> Optional.of(A_TRADES);
            case 'b' -> Optional.of(A_BIDS_BLOCKED);
            case 'p' -> Optional.of(A_BIDS_EXCECUTE);
            default -> Optional.empty();
        };
    }
}
