package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Result of the quote request. Acceptance: A = New Quote I = IOC Quote Accepted L = Modified; loss of priority R = Modified; retains priority (size reduction) N = No change, matches existing quote D = New Quote, but may remove liquidity d = Modified, but may remove liquidity V = No change, existing constituent series quote modify attempt after cutoff time (C1 only) Cancellation: U = User cancelled (zero size/price requested) Rejection: a = Admin O = Rejected, doesn’t match a known quote P = Rejected, can’t post f = Risk management firm or Custom Group ID level S = Rejected, symbol not found p = Rejected, invalid price r = Invalid Remove s = Risk management risk root level u = Rejected, other reason + = Risk management EFID Group level c = Rejected, closing only series v = Rejected, attempt to add constituent series quote after cutoff time (C1 only) Additional reasons indicating a reject may be added in the future with no notice.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteResult {

    /**
     * New Quote
     */
    NEW_QUOTE('A'),

    /**
     * IOC Quote Accepted
     */
    IOC_QUOTE_ACCEPTED('I'),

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
     * Modified, but may remove liquidity
     */
    MODIFIED_BUT_MAY_REMOVE_LIQUIDITY('d'),

    /**
     * No change, existing constituent series quote modify attempt after cutoff time (C1 only) Cancellation:
     */
    NO_CHANGE_EXISTING_CONSTITUENT_SERIES_QUOTE_MODIFY_ATTEMPT_AFTER_CUTOFF_TIME('V'),

    /**
     * User cancelled (zero size/price requested) Rejection:
     */
    USER_CANCELLED('U'),

    /**
     * Admin
     */
    ADMIN('a'),

    /**
     * Rejected, doesn’t match a known quote
     */
    REJECTED_DOESNT_MATCH_A_KNOWN_QUOTE('O'),

    /**
     * Rejected, can’t post
     */
    REJECTED_CANT_POST('P'),

    /**
     * Risk management firm or Custom Group ID level
     */
    RISK_MANAGEMENT_FIRM_OR_CUSTOM_GROUP_ID_LEVEL('f'),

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
     * Risk management risk root level
     */
    RISK_MANAGEMENT_RISK_ROOT_LEVEL('s'),

    /**
     * Rejected, other reason
     */
    REJECTED_OTHER_REASON('u'),

    /**
     * Risk management EFID Group level
     */
    RISK_MANAGEMENT_EFID_GROUP_LEVEL('+'),

    /**
     * Rejected, closing only series
     */
    REJECTED_CLOSING_ONLY_SERIES('c'),

    /**
     * Rejected, attempt to add constituent series quote after cutoff time (C1 only) Additional reasons indicating a reject may be added in the future with no notice.
     */
    REJECTED_ATTEMPT_TO_ADD_CONSTITUENT_SERIES_QUOTE_AFTER_CUTOFF_TIME('v');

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
