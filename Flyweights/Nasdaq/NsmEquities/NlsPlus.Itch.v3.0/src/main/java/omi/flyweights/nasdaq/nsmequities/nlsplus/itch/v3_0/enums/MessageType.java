package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * System Event Messages is used to signal key market or data feed control events.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Relays Nasdaq execution system and Trf trade transactions reported for the current business day. Nasdaq reports only one side of a trade execution on the Nls Plus feed.
     */
    TRADE_REPORT_MESSAGE('T'),

    /**
     * Trade Report carrying an eight byte trade price, used when the price breaches the maximum value the four byte form can carry.
     */
    LONG_FORM_TRADE_REPORT_MESSAGE('t'),

    /**
     * Relays trade transactions for NextShares exchange traded managed funds, reported as a proxy price with the Nav offset to apply to it.
     */
    NEXT_SHARES_TRADE_REPORT_MESSAGE('M'),

    /**
     * Indicates that a previously reported trade transaction has been cancelled or was reported in error.
     */
    TRADE_CANCEL_ERROR_MESSAGE('X'),

    /**
     * Trade Cancel/Error carrying an eight byte original trade price.
     */
    LONG_FORM_TRADE_CANCEL_ERROR_MESSAGE('x'),

    /**
     * Indicates that a previously reported NextShares trade transaction has been cancelled or was reported in error.
     */
    NEXT_SHARES_TRADE_CANCEL_ERROR_MESSAGE('O'),

    /**
     * Indicates that a previously reported trade transaction has been corrected, carrying both the original and the corrected transaction.
     */
    TRADE_CORRECTION_MESSAGE('C'),

    /**
     * Trade Correction carrying eight byte original and corrected trade prices.
     */
    LONG_FORM_TRADE_CORRECTION_MESSAGE('c'),

    /**
     * Indicates that a previously reported NextShares trade transaction has been corrected.
     */
    NEXT_SHARES_TRADE_CORRECTION_MESSAGE('Z'),

    /**
     * Indicates the current trading status of a security to the trading community. Clients should initialize all securities as halted at the start of the session.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Identifies the securities eligible for the trading session, disseminated at the start of each day.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Indicates the Reg Sho short sale price test restriction status for an issue, under Rule 201 of Regulation Sho.
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTED_INDICATOR_MESSAGE('Y'),

    /**
     * Denotes the adjusted previous close price to be used for intraday net change calculations.
     */
    ADJUSTED_CLOSING_PRICE_MESSAGE('G'),

    /**
     * Adjusted Closing Price carrying an eight byte price.
     */
    LONG_FORM_ADJUSTED_CLOSING_PRICE_MESSAGE('g'),

    /**
     * Summarises the consolidated trading activity for an issue at the end of the trading day.
     */
    END_OF_DAY_TRADE_SUMMARY_MESSAGE('J'),

    /**
     * End of Day Trade Summary carrying eight byte prices.
     */
    LONG_FORM_END_OF_DAY_TRADE_SUMMARY_MESSAGE('j'),

    /**
     * Summarises the consolidated trading activity for a NextShares issue, each price paired with the Nav offset to apply to it.
     */
    NEXT_SHARES_END_OF_DAY_TRADE_SUMMARY_MESSAGE('N'),

    /**
     * Denotes the reference price to be used for intraday net change calculations for an issue.
     */
    IPO_INFORMATION_MESSAGE('I'),

    /**
     * Informs the market of the daily market wide circuit breaker decline levels, disseminated at the start of the trading day.
     */
    MWCB_DECLINE_LEVEL_MESSAGE('V'),

    /**
     * Informs the market that a market wide circuit breaker decline level has been breached.
     */
    MWCB_STATUS_MESSAGE('W'),

    /**
     * Indicates the anticipated Ipo quotation release time of a security.
     */
    IPO_QUOTING_PERIOD_UPDATE_MESSAGE('K'),

    /**
     * Indicates the current operational status of a security to the trading community. An operational halt is specific to the market centre for which it is declared and does not interrupt trading of the instrument on any other market place.
     */
    OPERATIONAL_HALT_MESSAGE('h');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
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
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
