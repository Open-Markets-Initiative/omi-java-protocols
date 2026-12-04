package omi.gpw.bondspot.orderbook.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Type of Order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderType {

    /**
     * Market Order
     */
    MARKET_ORDER('1', "Market Order"),

    /**
     * Limit Order
     */
    LIMIT_ORDER('2', "Limit Order"),

    /**
     * Market To Limit Order
     */
    MARKET_TO_LIMIT_ORDER('K', "Market To Limit Order"),

    /**
     * Peg Order
     */
    PEG_ORDER('P', "Peg Order"),

    /**
     * Null (0x00), Not Provided Case Of Order Deletion Independently Of Reason
     */
    NOT_PROVIDED_CASE_OF_ORDER_DELETION_INDEPENDENTLY_OF_REASON('0', "Null (0x00), Not Provided Case Of Order Deletion Independently Of Reason");

    private final char wire;

    private final String description;

    OrderType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<OrderType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(MARKET_ORDER);
            case '2' -> Optional.of(LIMIT_ORDER);
            case 'K' -> Optional.of(MARKET_TO_LIMIT_ORDER);
            case 'P' -> Optional.of(PEG_ORDER);
            case '0' -> Optional.of(NOT_PROVIDED_CASE_OF_ORDER_DELETION_INDEPENDENTLY_OF_REASON);
            default -> Optional.empty();
        };
    }
}
