package omi.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

import java.util.Optional;

/**
 * 2nd character: Acknowledgement Style
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AcknowledgementStyle {

    /**
     * Individual Execution Reports are sent for each cancelled order (default)
     */
    INDIVIDUAL_EXECUTION_REPORTS('M', "Individual Execution Reports are sent for each cancelled order (default)"),

    /**
     * Single Purge Acknowledgement sent once all cancels have been processed
     */
    SINGLE_PURGE_ACKNOWLEDGEMENT('S', "Single Purge Acknowledgement sent once all cancels have been processed"),

    /**
     * Both individual Execution Reports and single Purge Acknowledgement will be sent
     */
    EXECUTION_REPORTS_AND_PURGE_ACKNOWLEDGEMENT('B', "Both individual Execution Reports and single Purge Acknowledgement will be sent");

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
            case 'M' -> Optional.of(INDIVIDUAL_EXECUTION_REPORTS);
            case 'S' -> Optional.of(SINGLE_PURGE_ACKNOWLEDGEMENT);
            case 'B' -> Optional.of(EXECUTION_REPORTS_AND_PURGE_ACKNOWLEDGEMENT);
            default -> Optional.empty();
        };
    }
}
