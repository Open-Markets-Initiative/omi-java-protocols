package omi.jse.itac.marketdata.mitch.v4_07.enums;

import java.util.Optional;

/**
 * Indicated only when the message is sent as a book level complete and the Snapshot Type is Order Book or Statistics.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Halt
     */
    HALT('H', "Halt"),

    /**
     * Regular Trading Or Start Trade Reporting
     */
    REGULAR_TRADING_OR_START_TRADE_REPORTING('T', "Regular Trading Or Start Trade Reporting"),

    /**
     * Opening Auction Call
     */
    OPENING_AUCTION_CALL('a', "Opening Auction Call"),

    /**
     * Post Close
     */
    POST_CLOSE('b', "Post Close"),

    /**
     * Market Close
     */
    MARKET_CLOSE('c', "Market Close"),

    /**
     * Closing Auction Call
     */
    CLOSING_AUCTION_CALL('d', "Closing Auction Call"),

    /**
     * Volatility Auction Call
     */
    VOLATILITY_AUCTION_CALL('e', "Volatility Auction Call"),

    /**
     * End Of Day Volume Auction Call
     */
    END_OF_DAY_VOLUME_AUCTION_CALL('E', "End Of Day Volume Auction Call"),

    /**
     * Re Opening Auction Call
     */
    RE_OPENING_AUCTION_CALL('f', "Re Opening Auction Call"),

    /**
     * Pause
     */
    PAUSE('l', "Pause"),

    /**
     * Futures Close Out
     */
    FUTURES_CLOSE_OUT('p', "Futures Close Out"),

    /**
     * Closing Price Cross
     */
    CLOSING_PRICE_CROSS('s', "Closing Price Cross"),

    /**
     * Intra Day Auction Call
     */
    INTRA_DAY_AUCTION_CALL('u', "Intra Day Auction Call"),

    /**
     * End Trade Reporting
     */
    END_TRADE_REPORTING('v', "End Trade Reporting"),

    /**
     * No Active Session
     */
    NO_ACTIVE_SESSION('w', "No Active Session"),

    /**
     * End Of Post Close
     */
    END_OF_POST_CLOSE('x', "End Of Post Close"),

    /**
     * Start Of Trading
     */
    START_OF_TRADING('y', "Start Of Trading"),

    /**
     * Closing Price Publication
     */
    CLOSING_PRICE_PUBLICATION('z', "Closing Price Publication"),

    /**
     * Fx Auction Call
     */
    FX_AUCTION_CALL('Z', "Fx Auction Call");

    private final char wire;

    private final String description;

    TradingStatus(char wire, String description) {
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
    public static Optional<TradingStatus> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(HALT);
            case 'T' -> Optional.of(REGULAR_TRADING_OR_START_TRADE_REPORTING);
            case 'a' -> Optional.of(OPENING_AUCTION_CALL);
            case 'b' -> Optional.of(POST_CLOSE);
            case 'c' -> Optional.of(MARKET_CLOSE);
            case 'd' -> Optional.of(CLOSING_AUCTION_CALL);
            case 'e' -> Optional.of(VOLATILITY_AUCTION_CALL);
            case 'E' -> Optional.of(END_OF_DAY_VOLUME_AUCTION_CALL);
            case 'f' -> Optional.of(RE_OPENING_AUCTION_CALL);
            case 'l' -> Optional.of(PAUSE);
            case 'p' -> Optional.of(FUTURES_CLOSE_OUT);
            case 's' -> Optional.of(CLOSING_PRICE_CROSS);
            case 'u' -> Optional.of(INTRA_DAY_AUCTION_CALL);
            case 'v' -> Optional.of(END_TRADE_REPORTING);
            case 'w' -> Optional.of(NO_ACTIVE_SESSION);
            case 'x' -> Optional.of(END_OF_POST_CLOSE);
            case 'y' -> Optional.of(START_OF_TRADING);
            case 'z' -> Optional.of(CLOSING_PRICE_PUBLICATION);
            case 'Z' -> Optional.of(FX_AUCTION_CALL);
            default -> Optional.empty();
        };
    }
}
