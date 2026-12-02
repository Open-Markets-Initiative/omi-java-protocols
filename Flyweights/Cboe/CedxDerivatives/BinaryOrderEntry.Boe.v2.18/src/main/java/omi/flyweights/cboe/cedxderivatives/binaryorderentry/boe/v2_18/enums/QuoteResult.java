package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_18.enums;

/**
 * Result of the quote request. Acceptance: A = New Quote L = Modified; loss of priority R = Modified; retains priority (size reduction) N = No change, matches existing quote D = New Quote, but may remove liquidity d = Modified, but may remove liquidity Cancellation: U = User cancelled (zero size/price requested) Rejection: a = Admin P = Rejected, cannot post f = Risk management firm or Custom Group ID level S = Rejected, symbol not found p = Rejected, invalid price r = Invalid Remove s = Risk management underlying level u = Rejected, other reason Additional reasons indicating a reject may be added in the future with no notice.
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
     * Rejected, cannot post
     */
    REJECTED_CANNOT_POST('P'),

    /**
     * Risk management firm or Custom Group ID level
     */
    RISK_MANAGEMENT_FIRM_OR_CUSTOM_GROUP_ID('f'),

    /**
     * Rejected, symbol not found
     */
    REJECTED_SYMBOL_NOT_FOUND('S'),

    /**
     * Rejected, invalid price
     */
    REJECTED_INVALID_PRICE('p'),

    /**
     * Invalid Remove
     */
    INVALID_REMOVE('r'),

    /**
     * Risk management underlying level
     */
    RISK_MANAGEMENT_UNDERLYING_LEVEL('s'),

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
