package omi.gpw.bondspot.bonds.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Defines the MessageLevel values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageLevel {

    /**
     * The Fields Price And Ytm Carry Values Depending On The Value Of Field Message Indicator
     */
    THE_FIELDS_PRICE_AND_YTM_CARRY_VALUES_DEPENDING_ON_THE_VALUE_OF_FIELD_MESSAGE_INDICATOR('0', "The Fields Price And Ytm Carry Values Depending On The Value Of Field Message Indicator"),

    /**
     * First Of The Five Best Buy Or Sell Price Limits
     */
    FIRST_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS('1', "First Of The Five Best Buy Or Sell Price Limits"),

    /**
     * Second Of The Five Best Buy Or Sell Price Limits
     */
    SECOND_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS('2', "Second Of The Five Best Buy Or Sell Price Limits"),

    /**
     * Third Of The Five Best Buy Or Sell Price Limits
     */
    THIRD_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS('3', "Third Of The Five Best Buy Or Sell Price Limits"),

    /**
     * Fourth Of The Five Best Buy Or Sell Price Limits
     */
    FOURTH_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS('4', "Fourth Of The Five Best Buy Or Sell Price Limits"),

    /**
     * Fifth Of The Five Best Buy Or Sell Price Limits
     */
    FIFTH_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS('5', "Fifth Of The Five Best Buy Or Sell Price Limits");

    private final char wire;

    private final String description;

    MessageLevel(char wire, String description) {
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
    public static Optional<MessageLevel> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(THE_FIELDS_PRICE_AND_YTM_CARRY_VALUES_DEPENDING_ON_THE_VALUE_OF_FIELD_MESSAGE_INDICATOR);
            case '1' -> Optional.of(FIRST_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS);
            case '2' -> Optional.of(SECOND_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS);
            case '3' -> Optional.of(THIRD_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS);
            case '4' -> Optional.of(FOURTH_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS);
            case '5' -> Optional.of(FIFTH_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS);
            default -> Optional.empty();
        };
    }
}
