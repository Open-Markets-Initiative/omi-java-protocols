package omi.euronext.optiq.orderentrygateway.sbe.v5_38.enums;

import java.util.Optional;

/**
 * orderCategory
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCategory {

    /**
     * Lit_Order
     */
    LIT_ORDER((short) 1, "Lit_Order"),

    /**
     * LIS_Order
     */
    LIS_ORDER((short) 2, "LIS_Order"),

    /**
     * Quote_Request
     */
    QUOTE_REQUEST((short) 3, "Quote_Request"),

    /**
     * RFQ_LP_Answer
     */
    RFQ_LP_ANSWER((short) 4, "RFQ_LP_Answer"),

    /**
     * orderCategory
     */
    NO_VALUE((short) 255, "orderCategory");

    private final short wire;

    private final String description;

    OrderCategory(short wire, String description) {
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
    public static Optional<OrderCategory> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LIT_ORDER);
            case 2 -> Optional.of(LIS_ORDER);
            case 3 -> Optional.of(QUOTE_REQUEST);
            case 4 -> Optional.of(RFQ_LP_ANSWER);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
