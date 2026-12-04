package omi.blueoceanats.blueequities.memo.sbe.v1_14.enums;

import java.util.Optional;

/**
 * Code identifying the reason a mass cancellation request was rejected
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRejectReason {

    /**
     * Other
     */
    OTHER((short) 0, "Other"),

    /**
     * UnknownProduct
     */
    UNKNOWN_PRODUCT((short) 1, "UnknownProduct"),

    /**
     * UnknownSide
     */
    UNKNOWN_SIDE((short) 2, "UnknownSide"),

    /**
     * UnknownGroupId
     */
    UNKNOWN_GROUP_ID((short) 3, "UnknownGroupId"),

    /**
     * HigherPriceLowerOrEqualToLowerPrice
     */
    HIGHER_PRICE_LOWER_OR_EQUAL_TO_LOWER_PRICE((short) 4, "HigherPriceLowerOrEqualToLowerPrice"),

    /**
     * ProductMissingForPriceRestriction
     */
    PRODUCT_MISSING_FOR_PRICE_RESTRICTION((short) 5, "ProductMissingForPriceRestriction"),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID((short) 6, "DuplicateClOrdID"),

    /**
     * MalformedRequestMissingClOrdIdField
     */
    MALFORMED_REQUEST_MISSING_CL_ORD_ID_FIELD((short) 7, "MalformedRequestMissingClOrdIdField"),

    /**
     * InvalidCancelGroupId
     */
    INVALID_CANCEL_GROUP_ID((short) 8, "InvalidCancelGroupId"),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 9, "InvalidClOrdId"),

    /**
     * InvalidLowerPrice
     */
    INVALID_LOWER_PRICE((short) 10, "InvalidLowerPrice"),

    /**
     * InvalidHigherPrice
     */
    INVALID_HIGHER_PRICE((short) 11, "InvalidHigherPrice"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    MassCancelRejectReason(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MassCancelRejectReason> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(OTHER);
            case 1 -> Optional.of(UNKNOWN_PRODUCT);
            case 2 -> Optional.of(UNKNOWN_SIDE);
            case 3 -> Optional.of(UNKNOWN_GROUP_ID);
            case 4 -> Optional.of(HIGHER_PRICE_LOWER_OR_EQUAL_TO_LOWER_PRICE);
            case 5 -> Optional.of(PRODUCT_MISSING_FOR_PRICE_RESTRICTION);
            case 6 -> Optional.of(DUPLICATE_CL_ORD_ID);
            case 7 -> Optional.of(MALFORMED_REQUEST_MISSING_CL_ORD_ID_FIELD);
            case 8 -> Optional.of(INVALID_CANCEL_GROUP_ID);
            case 9 -> Optional.of(INVALID_CL_ORD_ID);
            case 10 -> Optional.of(INVALID_LOWER_PRICE);
            case 11 -> Optional.of(INVALID_HIGHER_PRICE);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
