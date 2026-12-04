package omi.gpw.bondspot.bonds.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates the value of the fields 'Price' and 'YTM'
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageIndicator {

    /**
     * Fixing
     */
    FIXING('F', "Fixing"),

    /**
     * Trade
     */
    TRADE('T', "Trade"),

    /**
     * Bid The Indicative Buy Price Or The Best Buy Quote Price Depending On The Field Level Of The Message
     */
    BID_THE_INDICATIVE_BUY_PRICE_OR_THE_BEST_BUY_QUOTE_PRICE_DEPENDING_ON_THE_FIELD_LEVEL_OF_THE_MESSAGE('K', "Bid The Indicative Buy Price Or The Best Buy Quote Price Depending On The Field Level Of The Message"),

    /**
     * Ask The Indicative Sell Price Or The Best Sell Quote Price Depending On The Field Level Of The Message
     */
    ASK_THE_INDICATIVE_SELL_PRICE_OR_THE_BEST_SELL_QUOTE_PRICE_DEPENDING_ON_THE_FIELD_LEVEL_OF_THE_MESSAGE('S', "Ask The Indicative Sell Price Or The Best Sell Quote Price Depending On The Field Level Of The Message");

    private final char wire;

    private final String description;

    MessageIndicator(char wire, String description) {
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
    public static Optional<MessageIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(FIXING);
            case 'T' -> Optional.of(TRADE);
            case 'K' -> Optional.of(BID_THE_INDICATIVE_BUY_PRICE_OR_THE_BEST_BUY_QUOTE_PRICE_DEPENDING_ON_THE_FIELD_LEVEL_OF_THE_MESSAGE);
            case 'S' -> Optional.of(ASK_THE_INDICATIVE_SELL_PRICE_OR_THE_BEST_SELL_QUOTE_PRICE_DEPENDING_ON_THE_FIELD_LEVEL_OF_THE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
