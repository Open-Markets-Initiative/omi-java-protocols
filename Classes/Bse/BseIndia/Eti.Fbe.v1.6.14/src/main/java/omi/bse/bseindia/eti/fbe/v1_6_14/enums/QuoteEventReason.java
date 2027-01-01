package omi.bse.bseindia.eti.fbe.v1_6_14.enums;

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
     * Self Trade Quote Deleted
     */
    SELF_TRADE_QUOTE_DELETED((short) 16, "Self Trade Quote Deleted"),

    /**
     * Reverse Trade Quote Deleted
     */
    REVERSE_TRADE_QUOTE_DELETED((short) 17, "Reverse Trade Quote Deleted"),

    /**
     * Client Rrm Quote Deleted
     */
    CLIENT_RRM_QUOTE_DELETED((short) 18, "Client Rrm Quote Deleted"),

    /**
     * Price Level Quantity Exceeded
     */
    PRICE_LEVEL_QUANTITY_EXCEEDED((short) 20, "Price Level Quantity Exceeded"),

    /**
     * Client Debarred
     */
    CLIENT_DEBARRED((short) 21, "Client Debarred"),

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
            case 16 -> Optional.of(SELF_TRADE_QUOTE_DELETED);
            case 17 -> Optional.of(REVERSE_TRADE_QUOTE_DELETED);
            case 18 -> Optional.of(CLIENT_RRM_QUOTE_DELETED);
            case 20 -> Optional.of(PRICE_LEVEL_QUANTITY_EXCEEDED);
            case 21 -> Optional.of(CLIENT_DEBARRED);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
