package omi.flyweights.txse.txseequities.seed.rake.v1_5.enums;

/**
 * Enum CancelReason.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum CancelReason {

    /**
     * Cancel due to request by client.
     */
    REQUESTED_BY_USER((byte) 1),

    /**
     * Cancel due to time in force expiration.
     */
    RELATED_TO_TIME_IN_FORCE((byte) 2),

    /**
     * Cancel due to inability to meet minimum quantity.
     */
    RELATED_TO_MIN_QTY((byte) 3),

    /**
     * Canceled as order would violate Regulation NMS Rule 610(d) by creating a locked or crossed market, and price sliding was either not selected or not applicable.
     */
    REG_NMS_VIOLATION_NO_SLIDE((byte) 4),

    /**
     * Reserve orders will be canceled when deemed marketable at another exchange either at new order entry or replenishment.
     */
    MARKETABLE_RESERVE((byte) 5),

    /**
     * Cancel due to self-match prevention instructions.
     */
    SELF_MATCH_PREVENTION((byte) 6),

    /**
     * Replenishment canceled related to the Reserve order being canceled or replaced.
     */
    REPLENISHMENT_CANCELED_DUE_TO_RESERVE((byte) 7),

    /**
     * Cancel due to order type e.g. Market Orders do not rest.
     */
    RELATED_TO_ORDER_TYPE((byte) 8),

    /**
     * Cancel due to client instruction on crossed markets.
     */
    CANCELED_DUE_TO_CROSSED_MARKETS((byte) 9),

    /**
     * Cancel due to a mass cancel request.
     */
    CANCELED_DUE_TO_MASS_CANCEL_REQUEST((byte) 10),

    /**
     * Canceled as order would lock or cross the Exchange book, and price sliding was either not selected or not applicable.
     */
    EXCHANGE_LOCKED_OR_CROSSED_NO_SLIDE((byte) 11),

    /**
     * Canceled as order would violate Regulation SHO Rule 201 by display at or below the National Best Bid during a short sale price test restriction, and price sliding was either not selected or not applicable.
     */
    REG_SHO_VIOLATION_NO_SLIDE((byte) 12),

    /**
     * Canceled as order would violate LULD (Limit Up-Limit Down) price bands per SEC Rule 608, and price sliding was either not selected or not applicable.
     */
    LULD_BREACHED_NO_SLIDE((byte) 13),

    /**
     * Canceled as the order's limit price is now outside LULD (Limit Up-Limit Down) price bands after bands narrowed.
     */
    CANCELED_AS_PRICE_BREACHED_LULD((byte) 14),

    /**
     * Cancel due to client disconnect from a port with cancel-on-disconnect instructions.
     */
    CANCELED_ON_DISCONNECT((byte) 15),

    /**
     * Auction order is canceled because the auction it was eligible for has concluded.
     */
    AUCTION_ORDER_POST_CROSS((byte) 16),

    /**
     * Pegged order canceled because its calculated reference price moved beyond the order's limit price (the limit price collared the peg).
     */
    PEG_REFERENCE_PRICE_BREACHES_LIMIT_PRICE((byte) 17),

    /**
     * Canceled as the order is of odd lot size and could not be executed against the contra-side liquidity on the TXSE Book.
     */
    ODD_LOT_NOT_EXECUTABLE((byte) 18);

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    CancelReason(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CancelReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
