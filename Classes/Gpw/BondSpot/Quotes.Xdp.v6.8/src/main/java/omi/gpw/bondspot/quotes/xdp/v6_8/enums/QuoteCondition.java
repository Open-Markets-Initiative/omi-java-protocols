package omi.gpw.bondspot.quotes.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Liquidity provider presence indicator, only provided for instruments traded on a LP quote driven book
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

    /**
     * No Liquidity Provider Lp
     */
    NO_LIQUIDITY_PROVIDER_LP('0', "No Liquidity Provider Lp"),

    /**
     * Lp Only On Ask Side
     */
    LP_ONLY_ON_ASK_SIDE('1', "Lp Only On Ask Side"),

    /**
     * Lp Only On Bid Side
     */
    LP_ONLY_ON_BID_SIDE('2', "Lp Only On Bid Side"),

    /**
     * Lp On Ask And Bid Sides
     */
    LP_ON_ASK_AND_BID_SIDES('3', "Lp On Ask And Bid Sides"),

    /**
     * Null (0x00), Not Provided Not Applicable
     */
    NOT_PROVIDED_NOT_APPLICABLE('0', "Null (0x00), Not Provided Not Applicable");

    private final char wire;

    private final String description;

    QuoteCondition(char wire, String description) {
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
    public static Optional<QuoteCondition> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NO_LIQUIDITY_PROVIDER_LP);
            case '1' -> Optional.of(LP_ONLY_ON_ASK_SIDE);
            case '2' -> Optional.of(LP_ONLY_ON_BID_SIDE);
            case '3' -> Optional.of(LP_ON_ASK_AND_BID_SIDES);
            default -> Optional.empty();
        };
    }
}
