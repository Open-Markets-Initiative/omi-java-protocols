package omi.eurex.t7.eti.fbe.v10_0.enums;

import java.util.Optional;

/**
 * Defines the QuoteEventReason values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteEventReason {

    /**
     * Pending Cancellation Executed
     */
    PENDING_CANCELLATION_EXECUTED((short) 14, "Pending Cancellation Executed"),

    /**
     * Invalid Price
     */
    INVALID_PRICE((short) 15, "Invalid Price"),

    /**
     * Quote subject to crossing and match prevented
     */
    CROSS_REJECTED((short) 16, "Quote subject to crossing and match prevented"),

    /**
     * Quote deleted due to Book-or-Cancel quote type
     */
    BOOK_OR_CANCEL((short) 17, "Quote deleted due to Book-or-Cancel quote type"),

    /**
     * Quote deleted due to passive liquidity protection
     */
    PLP((short) 18, "Quote deleted due to passive liquidity protection"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    QuoteEventReason(short wire, String description) {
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
    public static Optional<QuoteEventReason> fromWire(short wire) {
        return switch (wire) {
            case 14 -> Optional.of(PENDING_CANCELLATION_EXECUTED);
            case 15 -> Optional.of(INVALID_PRICE);
            case 16 -> Optional.of(CROSS_REJECTED);
            case 17 -> Optional.of(BOOK_OR_CANCEL);
            case 18 -> Optional.of(PLP);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
