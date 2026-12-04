package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

import java.util.Optional;

/**
 * Denotes the Nasdaq Canada trading book that generated the trade message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginatingMarketCenterIdentifier {

    /**
     * The Nasdaq CXC Trading Book
     */
    THE_NASDAQ_CXC_TRADING_BOOK('C', "The Nasdaq CXC Trading Book"),

    /**
     * The Nasdaq CX2 Trading Book
     */
    THE_NASDAQ_CX_2_TRADING_BOOK('X', "The Nasdaq CX2 Trading Book"),

    /**
     * The Nasdaq CXD Trading Book
     */
    THE_NASDAQ_CXD_TRADING_BOOK('D', "The Nasdaq CXD Trading Book"),

    /**
     * All Markets (CXC, CX2, CXD); System Event Message only
     */
    ALL_MARKETS('A', "All Markets (CXC, CX2, CXD); System Event Message only");

    private final char wire;

    private final String description;

    OriginatingMarketCenterIdentifier(char wire, String description) {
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
    public static Optional<OriginatingMarketCenterIdentifier> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(THE_NASDAQ_CXC_TRADING_BOOK);
            case 'X' -> Optional.of(THE_NASDAQ_CX_2_TRADING_BOOK);
            case 'D' -> Optional.of(THE_NASDAQ_CXD_TRADING_BOOK);
            case 'A' -> Optional.of(ALL_MARKETS);
            default -> Optional.empty();
        };
    }
}
