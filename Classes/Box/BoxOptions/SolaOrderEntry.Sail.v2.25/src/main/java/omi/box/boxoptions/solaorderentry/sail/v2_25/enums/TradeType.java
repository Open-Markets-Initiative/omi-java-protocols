package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * Identifies the origin of the trade A: Traded during a Guaranteed Auction B: Solicitation Auction C: Facilitation Auction F: Traded during Continuous Trading following FIFO algorithm M: Trade entered by Market Operations O: Traded during Opening
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Traded During A Guaranteed Auction
     */
    TRADED_DURING_A_GUARANTEED_AUCTION('A', "Traded During A Guaranteed Auction"),

    /**
     * Solicitation Auction
     */
    SOLICITATION_AUCTION('B', "Solicitation Auction"),

    /**
     * Facilitation Auction
     */
    FACILITATION_AUCTION('C', "Facilitation Auction"),

    /**
     * Traded During Continuous Trading Following Fifo Algorithm
     */
    TRADED_DURING_CONTINUOUS_TRADING_FOLLOWING_FIFO_ALGORITHM('F', "Traded During Continuous Trading Following Fifo Algorithm"),

    /**
     * Trade Entered By Market Operations
     */
    TRADE_ENTERED_BY_MARKET_OPERATIONS('M', "Trade Entered By Market Operations"),

    /**
     * Traded During Opening
     */
    TRADED_DURING_OPENING('O', "Traded During Opening");

    private final char wire;

    private final String description;

    TradeType(char wire, String description) {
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
    public static Optional<TradeType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(TRADED_DURING_A_GUARANTEED_AUCTION);
            case 'B' -> Optional.of(SOLICITATION_AUCTION);
            case 'C' -> Optional.of(FACILITATION_AUCTION);
            case 'F' -> Optional.of(TRADED_DURING_CONTINUOUS_TRADING_FOLLOWING_FIFO_ALGORITHM);
            case 'M' -> Optional.of(TRADE_ENTERED_BY_MARKET_OPERATIONS);
            case 'O' -> Optional.of(TRADED_DURING_OPENING);
            default -> Optional.empty();
        };
    }
}
