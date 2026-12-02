package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums;

/**
 * Result of the quote request. Acceptance: A = New Quote L = Modified; loss of priority R = Modified; retains priority (size reduction) N = No change, matches existing quote D = New Quote, but may remove liquidity d = Modified, but may remove liquidity Cancellation: U = User cancelled (zero size/price requested) Rejection: a = Admin P = Rejected, can’t post f = Risk management EFID or Custom Group ID level S = Rejected, symbol not found p = Rejected, invalid price s = Risk management product root level n = Risk management configuration is not sufficient u = Rejected, other reason Additional reasons indicating a reject may be added in the future with no notice.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteResult {

    /**
     * New Quote
     */
    NEW_QUOTE('A'),

    /**
     * Modified; loss of priority
     */
    MODIFIED_LOSS_OF_PRIORITY('L'),

    /**
     * Modified; retains priority (size reduction)
     */
    MODIFIED_RETAINS_PRIORITY('R'),

    /**
     * No change, matches existing quote
     */
    NO_CHANGE_MATCHES_EXISTING_QUOTE('N'),

    /**
     * New Quote, but may remove liquidity
     */
    NEW_QUOTE_BUT_MAY_REMOVE_LIQUIDITY('D'),

    /**
     * Modified, but may remove liquidity Cancellation:
     */
    MODIFIED_BUT_MAY_REMOVE_LIQUIDITY('d'),

    /**
     * User cancelled (zero size/price requested) Rejection:
     */
    USER_CANCELLED('U'),

    /**
     * Admin
     */
    ADMIN('a'),

    /**
     * Rejected, can’t post
     */
    REJECTED_CANT_POST('P'),

    /**
     * Risk management EFID or Custom Group ID level
     */
    RISK_MANAGEMENT_EFID_OR_CUSTOM_GROUP_ID_LEVEL('f'),

    /**
     * Rejected, symbol not found
     */
    REJECTED_SYMBOL_NOT_FOUND('S'),

    /**
     * Rejected, invalid price
     */
    REJECTED_INVALID_PRICE('p'),

    /**
     * Risk management product root level
     */
    RISK_MANAGEMENT_PRODUCT_ROOT_LEVEL('s'),

    /**
     * Risk management configuration is not sufficient
     */
    RISK_MANAGEMENT_CONFIGURATION_IS_NOT_SUFFICIENT('n'),

    /**
     * Rejected, other reason Additional reasons indicating a reject may be added in the future with no notice.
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
