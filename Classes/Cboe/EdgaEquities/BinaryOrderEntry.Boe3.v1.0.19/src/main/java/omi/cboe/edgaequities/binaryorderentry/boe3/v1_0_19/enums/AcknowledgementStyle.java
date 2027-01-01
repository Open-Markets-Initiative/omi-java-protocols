package omi.cboe.edgaequities.binaryorderentry.boe3.v1_0_19.enums;

import java.util.Optional;

/**
 * 2nd character: Acknowledgment Style
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AcknowledgementStyle {

    /**
     * Order Cancelled messages are sent for each cancelled order (default)
     */
    ORDER_CANCELLED_MESSAGES('M', "Order Cancelled messages are sent for each cancelled order (default)"),

    /**
     * A single Purge Acknowledgment message is sent once all cancels have been processed
     */
    SINGLE_PURGE_ACKNOWLEDGMENT('S', "A single Purge Acknowledgment message is sent once all cancels have been processed"),

    /**
     * Both individual Order Cancelled and Purge Acknowledgment messages will be sent
     */
    ORDER_CANCELLED_AND_PURGE_ACKNOWLEDGMENT('B', "Both individual Order Cancelled and Purge Acknowledgment messages will be sent");

    private final char wire;

    private final String description;

    AcknowledgementStyle(char wire, String description) {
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
    public static Optional<AcknowledgementStyle> fromWire(char wire) {
        return switch (wire) {
            case 'M' -> Optional.of(ORDER_CANCELLED_MESSAGES);
            case 'S' -> Optional.of(SINGLE_PURGE_ACKNOWLEDGMENT);
            case 'B' -> Optional.of(ORDER_CANCELLED_AND_PURGE_ACKNOWLEDGMENT);
            default -> Optional.empty();
        };
    }
}
