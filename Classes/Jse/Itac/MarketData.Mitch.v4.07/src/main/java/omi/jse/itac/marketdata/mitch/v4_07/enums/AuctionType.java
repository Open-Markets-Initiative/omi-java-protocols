package omi.jse.itac.marketdata.mitch.v4_07.enums;

import java.util.Optional;

/**
 * Type of auction that produced the trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('C', "Closing Auction"),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O', "Opening Auction"),

    /**
     * Volatility Auction
     */
    VOLATILITY_AUCTION('A', "Volatility Auction"),

    /**
     * Re Opening Auction
     */
    RE_OPENING_AUCTION('E', "Re Opening Auction"),

    /**
     * Intra Day Auction
     */
    INTRA_DAY_AUCTION('K', "Intra Day Auction"),

    /**
     * Futures Close Out Auction
     */
    FUTURES_CLOSE_OUT_AUCTION('L', "Futures Close Out Auction"),

    /**
     * End Of Day Volume Auction Call
     */
    END_OF_DAY_VOLUME_AUCTION_CALL('D', "End Of Day Volume Auction Call");

    private final char wire;

    private final String description;

    AuctionType(char wire, String description) {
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
    public static Optional<AuctionType> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CLOSING_AUCTION);
            case 'O' -> Optional.of(OPENING_AUCTION);
            case 'A' -> Optional.of(VOLATILITY_AUCTION);
            case 'E' -> Optional.of(RE_OPENING_AUCTION);
            case 'K' -> Optional.of(INTRA_DAY_AUCTION);
            case 'L' -> Optional.of(FUTURES_CLOSE_OUT_AUCTION);
            case 'D' -> Optional.of(END_OF_DAY_VOLUME_AUCTION_CALL);
            default -> Optional.empty();
        };
    }
}
