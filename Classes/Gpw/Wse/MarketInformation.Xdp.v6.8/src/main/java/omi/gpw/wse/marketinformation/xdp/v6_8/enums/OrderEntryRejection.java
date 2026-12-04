package omi.gpw.wse.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates whether order entry is allowed or forbidden
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderEntryRejection {

    /**
     * Order Entry Allowed
     */
    ORDER_ENTRY_ALLOWED('N', "Order Entry Allowed"),

    /**
     * Order Entry Forbidden
     */
    ORDER_ENTRY_FORBIDDEN('Y', "Order Entry Forbidden"),

    /**
     * Null (0x00), Not Provided
     */
    NOT_PROVIDED('0', "Null (0x00), Not Provided");

    private final char wire;

    private final String description;

    OrderEntryRejection(char wire, String description) {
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
    public static Optional<OrderEntryRejection> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(ORDER_ENTRY_ALLOWED);
            case 'Y' -> Optional.of(ORDER_ENTRY_FORBIDDEN);
            case '0' -> Optional.of(NOT_PROVIDED);
            default -> Optional.empty();
        };
    }
}
