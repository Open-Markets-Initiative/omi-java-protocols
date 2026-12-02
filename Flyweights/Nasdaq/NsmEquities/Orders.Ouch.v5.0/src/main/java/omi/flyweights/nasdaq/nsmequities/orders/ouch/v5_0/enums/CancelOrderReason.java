package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Reason the order was reduced or canceled.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelOrderReason {

    /**
     * Sent in response to a Cancel Request Message.
     */
    USER_REQUESTED_CANCEL('U'),

    /**
     * Immediate or Cancel Order.
     */
    IMMEDIATE_OR_CANCEL_ORDER('I'),

    /**
     * The Time In Force for this order has expired
     */
    TIMEOUT('T'),

    /**
     * The order was manually canceled or reduced by an NASDAQ supervisory terminal.
     */
    SUPERVISORY('S'),

    /**
     * This order cannot be executed because of a regulatory restriction (e.g.: trade through restrictions).
     */
    REGULATORY_RESTRICTION('D'),

    /**
     * The order was cancelled because it would have executed with an existing order entered by the same MPID.
     */
    SELF_MATCH_PREVENTION('Q'),

    /**
     * This order was cancelled by the system.
     */
    SYSTEM_CANCEL('Z'),

    /**
     * This order cannot be executed because of Market Collars
     */
    THIS_ORDER_CANNOT_BE_EXECUTED('K'),

    /**
     * The on-open order was canceled because the symbol remained halted after the opening cross completed.
     */
    HALTED('H'),

    /**
     * Orders that are cancelled as a result of the Opening Price Protection Threshold.
     */
    OPEN_PROTECTION('X'),

    /**
     * Any DAY order that was received after the closing cross is complete in a given symbol will receive this cancel reason.
     */
    CLOSED('E'),

    /**
     * This Post Only order was cancelled because it would have been price slid for NMS.
     */
    POST_ONLY_CANCEL('F'),

    /**
     * This Post Only order was cancelled because it would have been price slid due to a contra side displayed order on the book.
     */
    POST_ONLY_CANCEL_CONTRA_SIDE_DISPLAYED('G'),

    /**
     * Company Direct Listing Capital Raise order exceeds allowable shares offered
     */
    COMPANY_DIRECT_LISTING_CAPITAL_RAISE_ORDER_EXCEEDS_ALLOWABLE_SHARES_OFFERED('e');

    private static final CancelOrderReason[] BY_WIRE = new CancelOrderReason[256];

    static {
        for (CancelOrderReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelOrderReason(char wire) {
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
    public static CancelOrderReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
