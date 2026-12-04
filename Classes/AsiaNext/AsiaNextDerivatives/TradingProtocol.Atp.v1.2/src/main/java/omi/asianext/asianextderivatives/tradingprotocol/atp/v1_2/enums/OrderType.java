package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

import java.util.Optional;

/**
 * Order type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Limit Order
     */
    LIMIT_ORDER((short) 1, "Limit Order"),

    /**
     * Post-Only Cancel Replace (POCR)
     */
    POST_ONLY_CANCEL_REPLACE((short) 8, "Post-Only Cancel Replace (POCR)"),

    /**
     * Post-Only (PO)
     */
    POST_ONLY((short) 9, "Post-Only (PO)"),

    /**
     * Order Add Extended only
     */
    RFQ_LIMIT((short) 15, "Order Add Extended only"),

    /**
     * Order Add Extended only
     */
    RFQ_QUOTE((short) 16, "Order Add Extended only");

    private final short wire;

    private final String description;

    OrderType(short wire, String description) {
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
    public static Optional<OrderType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LIMIT_ORDER);
            case 8 -> Optional.of(POST_ONLY_CANCEL_REPLACE);
            case 9 -> Optional.of(POST_ONLY);
            case 15 -> Optional.of(RFQ_LIMIT);
            case 16 -> Optional.of(RFQ_QUOTE);
            default -> Optional.empty();
        };
    }
}
