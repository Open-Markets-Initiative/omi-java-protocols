package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.enums;

/**
 * Code identifying the reason a mass cancellation request was rejected
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRejectReason {

    /**
     * Other
     */
    OTHER((short) 0),

    /**
     * UnknownProduct
     */
    UNKNOWN_PRODUCT((short) 1),

    /**
     * UnknownSide
     */
    UNKNOWN_SIDE((short) 2),

    /**
     * UnknownGroupId
     */
    UNKNOWN_GROUP_ID((short) 3),

    /**
     * HigherPriceLowerOrEqualToLowerPrice
     */
    HIGHER_PRICE_LOWER_OR_EQUAL_TO_LOWER_PRICE((short) 4),

    /**
     * ProductMissingForPriceRestriction
     */
    PRODUCT_MISSING_FOR_PRICE_RESTRICTION((short) 5),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID((short) 6),

    /**
     * MalformedRequestMissingClOrdIdField
     */
    MALFORMED_REQUEST_MISSING_CL_ORD_ID_FIELD((short) 7),

    /**
     * InvalidCancelGroupId
     */
    INVALID_CANCEL_GROUP_ID((short) 8),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 9),

    /**
     * InvalidLowerPrice
     */
    INVALID_LOWER_PRICE((short) 10),

    /**
     * InvalidHigherPrice
     */
    INVALID_HIGHER_PRICE((short) 11),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final MassCancelRejectReason[] BY_WIRE = new MassCancelRejectReason[256];

    static {
        for (MassCancelRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassCancelRejectReason(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MassCancelRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
