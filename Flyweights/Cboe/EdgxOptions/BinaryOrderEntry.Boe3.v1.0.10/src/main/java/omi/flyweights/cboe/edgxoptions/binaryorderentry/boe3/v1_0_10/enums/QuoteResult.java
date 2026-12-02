package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums;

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
     * Ioc Quote Accepted
     */
    IOC_QUOTE_ACCEPTED('I'),

    /**
     * Modified Loss Of Priority
     */
    MODIFIED_LOSS_OF_PRIORITY('L'),

    /**
     * Modified Retains Priority
     */
    MODIFIED_RETAINS_PRIORITY('R'),

    /**
     * No Change Matches Existing Quote
     */
    NO_CHANGE_MATCHES_EXISTING_QUOTE('N'),

    /**
     * New Quote But May Remove Liquidity
     */
    NEW_QUOTE_BUT_MAY_REMOVE_LIQUIDITY('D'),

    /**
     * Modified But May Remove Liquidity
     */
    MODIFIED_BUT_MAY_REMOVE_LIQUIDITY('d'),

    /**
     * No Change Existing Constituent Series Quote Modify Attempt After
     */
    NO_CHANGE_EXISTING_CONSTITUENT_SERIES_QUOTE_MODIFY_ATTEMPT_AFTER('V'),

    /**
     * User Cancelled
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
     * Risk Management Firm Or Custom Group Id Level
     */
    RISK_MANAGEMENT_FIRM_OR_CUSTOM_GROUP_ID_LEVEL('f'),

    /**
     * Rejected Symbol Not Found
     */
    REJECTED_SYMBOL_NOT_FOUND('S'),

    /**
     * Rejected Invalid Price
     */
    REJECTED_INVALID_PRICE('p'),

    /**
     * Invalid Remove
     */
    INVALID_REMOVE('r'),

    /**
     * Risk Management Risk Root Level
     */
    RISK_MANAGEMENT_RISK_ROOT_LEVEL('s'),

    /**
     * Rejected Other Reason
     */
    REJECTED_OTHER_REASON('u'),

    /**
     * Risk Management Efid Group Level
     */
    RISK_MANAGEMENT_EFID_GROUP_LEVEL('+'),

    /**
     * Rejected Closing Only Series
     */
    REJECTED_CLOSING_ONLY_SERIES('c'),

    /**
     * Rejected Attempt To Add Constituent Series Quote After Cutoff
     */
    REJECTED_ATTEMPT_TO_ADD_CONSTITUENT_SERIES_QUOTE_AFTER_CUTOFF('v');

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
