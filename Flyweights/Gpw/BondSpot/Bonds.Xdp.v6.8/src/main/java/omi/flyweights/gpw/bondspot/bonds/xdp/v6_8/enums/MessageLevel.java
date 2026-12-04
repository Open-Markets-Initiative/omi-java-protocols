package omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums;

/**
 * Defines the MessageLevel values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageLevel {

    /**
     * The Fields Price And Ytm Carry Values Depending On The Value Of Field Message Indicator
     */
    THE_FIELDS_PRICE_AND_YTM_CARRY_VALUES_DEPENDING_ON_THE_VALUE_OF_FIELD_MESSAGE_INDICATOR('0'),

    /**
     * First Of The Five Best Buy Or Sell Price Limits
     */
    FIRST_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS('1'),

    /**
     * Second Of The Five Best Buy Or Sell Price Limits
     */
    SECOND_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS('2'),

    /**
     * Third Of The Five Best Buy Or Sell Price Limits
     */
    THIRD_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS('3'),

    /**
     * Fourth Of The Five Best Buy Or Sell Price Limits
     */
    FOURTH_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS('4'),

    /**
     * Fifth Of The Five Best Buy Or Sell Price Limits
     */
    FIFTH_OF_THE_FIVE_BEST_BUY_OR_SELL_PRICE_LIMITS('5');

    private static final MessageLevel[] BY_WIRE = new MessageLevel[256];

    static {
        for (MessageLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageLevel(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageLevel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
