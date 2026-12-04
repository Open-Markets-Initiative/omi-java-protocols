package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0.enums;

/**
 * The reason the order was reduced or canceled. See Cancel Order Reasons.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * User requested cancel. Sent in response to a Cancel Request Message.
     */
    USER_REQUESTED_CANCEL('U'),

    /**
     * Immediate or Cancel Order.
     */
    IMMEDIATE_OR_CANCEL('I'),

    /**
     * Timeout. The Time In Force for this order has expired
     */
    TIMEOUT('T'),

    /**
     * Supervisory. The order was manually canceled or reduced by a supervisory terminal.
     */
    SUPERVISORY('S'),

    /**
     * This order cannot be executed because of a regulatory restriction (e.g.: trade through restrictions).
     */
    REGULATORY_RESTRICTION('D'),

    /**
     * Self Match Prevention. The order was cancelled because it would have executed with an existing order entered by the same MPID.
     */
    SELF_MATCH_PREVENTION('Q'),

    /**
     * System cancel. This order was cancelled by the system.
     */
    SYSTEM_CANCEL('Z'),

    /**
     * This order cannot be executed because of Market Collars
     */
    MARKET_COLLARS('K'),

    /**
     * Cross cancel
     */
    CROSS_CANCEL('C'),

    /**
     * Order cancelled due to insufficient quantity
     */
    INSUFFICIENT_QUANTITY('q'),

    /**
     * Halted. The on-open order was canceled because the symbol remained halted after the opening cross completed.
     */
    HALTED('H'),

    /**
     * Open Protection. Orders that are cancelled as a result of the Opening Price Protection Threshold.
     */
    OPEN_PROTECTION('X'),

    /**
     * Closed. Any DAY order that was received after the closing cross is complete in a given symbol will receive this cancel reason.
     */
    CLOSED('E'),

    /**
     * System cancel. This order was cancelled because it was rejected by an away destination; includes midpoint orders cancelled due to a crossed market.
     */
    REJECTED_BY_AWAY_DESTINATION('J'),

    /**
     * Administrative cancel. This order was cancelled by the system.
     */
    ADMINISTRATIVE_CANCEL('A'),

    /**
     * Post Only Cancel. This Post Only order was cancelled because it would have been price slid for NMS.
     */
    POST_ONLY_CANCEL_NMS('F'),

    /**
     * Post Only Cancel. This Post Only order was cancelled because it would have been price slid due to a contra side displayed order on the book.
     */
    POST_ONLY_CANCEL_CONTRA_DISPLAYED_ORDER('G');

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
