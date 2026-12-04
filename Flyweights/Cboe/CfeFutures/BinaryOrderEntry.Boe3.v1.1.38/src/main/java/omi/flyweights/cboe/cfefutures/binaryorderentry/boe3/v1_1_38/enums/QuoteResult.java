package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.enums;

/**
 * Result of the quote request
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteResult {

    /**
     * New Quote
     */
    NEW_QUOTE('A'),

    /**
     * Modified Loss Of Priority
     */
    MODIFIED_LOSS_OF_PRIORITY('L'),

    /**
     * Size reduction
     */
    MODIFIED_RETAINS_PRIORITY('R'),

    /**
     * Matches existing quote
     */
    NO_CHANGE('N'),

    /**
     * May remove liquidity
     */
    NEW_QUOTE_BUT_MAY_REMOVE_LIQUIDITY('D'),

    /**
     * Modified But May Remove Liquidity
     */
    MODIFIED_BUT_MAY_REMOVE_LIQUIDITY('d'),

    /**
     * zero size/price
     */
    USER_CANCELLED('U'),

    /**
     * Admin
     */
    ADMIN('a'),

    /**
     * Rejected Doesnt Match A Known Quote
     */
    REJECTED_DOESNT_MATCH_A_KNOWN_QUOTE('O'),

    /**
     * Rejected Cant Post
     */
    REJECTED_CANT_POST('P'),

    /**
     * Risk Management Efid Or Custom Group Id Level
     */
    RISK_MANAGEMENT_EFID_OR_CUSTOM_GROUP_ID_LEVEL('f'),

    /**
     * Rejected Symbol Not Found
     */
    REJECTED_SYMBOL_NOT_FOUND('S'),

    /**
     * Rejected Invalid Price
     */
    REJECTED_INVALID_PRICE('p'),

    /**
     * Risk Management Product Root Level
     */
    RISK_MANAGEMENT_PRODUCT_ROOT_LEVEL('s'),

    /**
     * Risk Management Configuration Is Insuffcient
     */
    RISK_MANAGEMENT_CONFIGURATION_IS_INSUFFICIENT('n'),

    /**
     * Rejected Other Reason
     */
    REJECTED_OTHER_REASON('u');

    private static final QuoteResult[] BY_WIRE = new QuoteResult[256];

    static {
        for (QuoteResult value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteResult(char wire) {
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
    public static QuoteResult get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
