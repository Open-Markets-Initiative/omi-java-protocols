package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums;

/**
 * See Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * User requested cancel. Sent in response to a Cancel Message
     */
    USER_REQUESTED('U'),

    /**
     * Immediate or Cancel order. No further matches were available on the book so the remaining unexecuted contracts were immediately canceled
     */
    IMMEDIATE_OR_CANCEL('I'),

    /**
     * Supervisory. This order was manually canceled by an Exchange supervisory terminal
     */
    SUPERVISORY('S'),

    /**
     * This order cannot be executed because of a regulatory restriction (e.g. trade through restrictions)
     */
    REGULATORY_RESTRICTION('D'),

    /**
     * Anti-Internalize. The order was cancelled by the system to avoid trading with another order or quote with the same firm Id
     */
    ANTI_INTERNALIZE('Q'),

    /**
     * ALO Order canceled to avoid being displayed at the price other than its limit
     */
    ALO_NOT_DISPLAYABLE('B'),

    /**
     * Unexecuted Auction Response
     */
    UNEXECUTED_AUCTION_RESPONSE('A'),

    /**
     * Cancel triggered by Kill Switch
     */
    KILL_SWITCH('K'),

    /**
     * Cancel on Disconnect
     */
    CANCEL_ON_DISCONNECT('C'),

    /**
     * Open Delay Timer Cancellation
     */
    OPEN_DELAY_TIMER('O'),

    /**
     * ATR Limit Cancellation
     */
    ATR_LIMIT('P'),

    /**
     * Original Order Cancel due to rejected Cancel Replace Attempt
     */
    REJECTED_CANCEL_REPLACE('Z');

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelReason(char wire) {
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
    public static CancelReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
