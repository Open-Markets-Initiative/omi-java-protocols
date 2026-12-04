package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.enums;

/**
 * See Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * User requested cancel. Sent in response to a Cancel Message
     */
    USER_REQUESTED_CANCEL('U'),

    /**
     * Immediate or Cancel order. This order was originally sent with a TIF=I and no further matches were available on the book so the remaining unexecuted shares were immediately cancelled
     */
    IMMEDIATE_OR_CANCEL_ORDER('I'),

    /**
     * Supervisory. This order was manually cancelled by an Exchange supervisory terminal
     */
    SUPERVISORY('S'),

    /**
     * This order cannot be executed because of a regulatory restriction (e.g. trade through restrictions).
     */
    REGULATORY_RESTRICTION('D'),

    /**
     * Anti-Internalize. The order was cancelled by the system to avoid trading with another order or quote with the same firm Id
     */
    ANTI_INTERNALIZE('Q'),

    /**
     * ALO Order cancelled to avoid being displayed at the price other than its limit
     */
    ALO_ORDER_CANCELLED('B'),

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
    OPEN_DELAY_TIMER_CANCELLATION('O'),

    /**
     * ATR Limit Cancellation
     */
    ATR_LIMIT_CANCELLATION('R'),

    /**
     * Original Order Cancel due to rejected Cancel Replace Attempt
     */
    REJECTED_CANCEL_REPLACE_ATTEMPT('Z');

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
