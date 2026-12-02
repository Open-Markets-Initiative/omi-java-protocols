package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * Reason the order was reduced or cancelled
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * User Requested Cancel
     */
    USER_REQUESTED_CANCEL('U'),

    /**
     * Immediate Or Cancel Order
     */
    IMMEDIATE_OR_CANCEL_ORDER('I'),

    /**
     * Timeout
     */
    TIMEOUT('T'),

    /**
     * Supervisory
     */
    SUPERVISORY('S'),

    /**
     * Self Match Prevention
     */
    SELF_MATCH_PREVENTION('Q'),

    /**
     * Hidden Peg Not Lis
     */
    HIDDEN_PEG_NOT_LIS('L'),

    /**
     * Bad Quote
     */
    BAD_QUOTE('N'),

    /**
     * State Management
     */
    STATE_MANAGEMENT('R'),

    /**
     * Pure Stream Firm Up Request
     */
    PURE_STREAM_FIRM_UP_REQUEST('F'),

    /**
     * Price
     */
    PRICE('P');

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
