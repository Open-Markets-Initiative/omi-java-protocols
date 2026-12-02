package omi.flyweights.jpx.sseequities.standard.flex.v19_5.enums;

/**
 * Indicates the type of the quote.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteFlag {

    /**
     * Quote 1 only.
     */
    QUOTE_BEFORE_OPENING('0'),

    /**
     * General Quote
     */
    GENERAL_QUOTE('1'),

    /**
     * Quote 1 only. It is set when it keeps changing in Q1 by a single order under Zaraba session.
     */
    GENERAL_QUOTE_UNDER_TRANSACTION('2'),

    /**
     * Quote 1 only.
     */
    SPECIAL_QUOTE('3'),

    /**
     * Quote 1 only.
     */
    SEQUENTIAL_TRADE_QUOTE('4'),

    /**
     * Quote 1 only.
     */
    TEMPORARY_QUOTE_AT_THE_BEGINNING_OF_PRE_CLOSING('5'),

    /**
     * Quote 1 only. It is set in case ask orders are executed by special execution method.
     */
    QUOTE_AFTER_SPECIAL_EXECUTION('6'),

    /**
     * Quote 1 only. It is set when Trading Halt or Trading Suspension occurs while Special Quote is displayed.
     */
    SPECIAL_QUOTE_BEFORE_TRADING_HALT('7'),

    /**
     * Quote 1 only. It is set when Trading Halt or Trading Suspension occurs while Sequential Trade Quote is displayed.
     */
    SEQUENTIAL_TRADE_QUOTE_BEFORE_TRADING_HALT('8'),

    /**
     * No Quotes Or All Quotes Are Cancelled
     */
    NO_QUOTES_OR_ALL_QUOTES_ARE_CANCELLED(' ');

    private static final QuoteFlag[] BY_WIRE = new QuoteFlag[256];

    static {
        for (QuoteFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteFlag(char wire) {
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
    public static QuoteFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
