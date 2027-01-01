package omi.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.enums;

import java.util.Optional;

/**
 * Acknowledgement Style
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AcknowledgementStyle {

    /**
     * Order Cancelled messages are sent for each cancelled order (default)
     */
    ORDER_CANCELLED_MESSAGES('M', "Order Cancelled messages are sent for each cancelled order (default)"),

    /**
     * A single Mass Cancel Acknowledgement or Purge Acknowledgement message is sent once all cancels have been processed
     */
    SINGLE_ACKNOWLEDGEMENT('S', "A single Mass Cancel Acknowledgement or Purge Acknowledgement message is sent once all cancels have been processed"),

    /**
     * Both individual Order Cancelled and Mass Cancel Acknowledgement (or Purge Acknowledgement) messages will be sent
     */
    ORDER_CANCELLED_AND_ACKNOWLEDGEMENT('B', "Both individual Order Cancelled and Mass Cancel Acknowledgement (or Purge Acknowledgement) messages will be sent"),

    /**
     * A single Purge Acknowledgement message is sent to the purge port and one Purge Notification message for each matching unit with cancelled orders is sent to the order entry ports that originated those orders
     */
    PURGE_ACKNOWLEDGEMENT_AND_PURGE_NOTIFICATIONS('A', "A single Purge Acknowledgement message is sent to the purge port and one Purge Notification message for each matching unit with cancelled orders is sent to the order entry ports that originated those orders"),

    /**
     * A single Purge Acknowledgement message is sent for each matching unit impacted in a multi-unit cancel
     */
    PURGE_ACKNOWLEDGEMENT_PER_MATCHING_UNIT('I', "A single Purge Acknowledgement message is sent for each matching unit impacted in a multi-unit cancel");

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
            case 'S' -> Optional.of(SINGLE_ACKNOWLEDGEMENT);
            case 'B' -> Optional.of(ORDER_CANCELLED_AND_ACKNOWLEDGEMENT);
            case 'A' -> Optional.of(PURGE_ACKNOWLEDGEMENT_AND_PURGE_NOTIFICATIONS);
            case 'I' -> Optional.of(PURGE_ACKNOWLEDGEMENT_PER_MATCHING_UNIT);
            default -> Optional.empty();
        };
    }
}
