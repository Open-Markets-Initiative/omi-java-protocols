package omi.flyweights.nasdaq.ntxequities.orders.ouch.v4_2.enums;

/**
 * Reason the order was reduced or canceled. See currently supported Cancel Order Reasons below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CanceledReason {

    /**
     * User requested cancel. Sent in response to a Cancel Order Message or a Replace Order Message
     */
    USER_REQUESTED_CANCEL('U'),

    /**
     * Immediate or Cancel order. This order was originally sent with a timeout of zero and no further matches were available on the book so the remaining unexecuted shares were immediately canceled
     */
    IMMEDIATE_OR_CANCEL_ORDER('I'),

    /**
     * Timeout. The Time In Force for this order has expired
     */
    TIMEOUT('T'),

    /**
     * Supervisory. This order was manually canceled or reduced by a NASDAQ supervisory terminal. This is usually in response to a participant request via telephone.
     */
    SUPERVISORY('S'),

    /**
     * This order cannot be executed because of a regulatory restriction (e.g.: trade through restrictions).
     */
    THIS_ORDER_CANNOT_BE_EXECUTED_BECAUSE_OF_A_REGULATORY_RESTRICTION('D'),

    /**
     * Self Match Prevention. The order was cancelled because it would have executed with an existing order entered by the same MPID.
     */
    SELF_MATCH_PREVENTION('Q'),

    /**
     * System cancel. This order was cancelled by the system.
     */
    SYSTEM_CANCEL('Z'),

    /**
     * Closed. Any DAY order that was received after the closing cross is complete in a given symbol will receive this cancel reason.
     */
    CLOSED('E');

    private static final CanceledReason[] BY_WIRE = new CanceledReason[256];

    static {
        for (CanceledReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CanceledReason(char wire) {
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
    public static CanceledReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
