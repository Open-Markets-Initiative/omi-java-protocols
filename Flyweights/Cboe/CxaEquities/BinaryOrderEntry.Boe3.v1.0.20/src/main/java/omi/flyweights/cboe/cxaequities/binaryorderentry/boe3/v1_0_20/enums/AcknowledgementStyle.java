package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * 2nd character: Acknowledgement Style
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AcknowledgementStyle {

    /**
     * Individual Execution Reports are sent for each cancelled order (default)
     */
    INDIVIDUAL_EXECUTION_REPORTS('M'),

    /**
     * Single Purge Acknowledgement sent once all cancels have been processed
     */
    SINGLE_PURGE_ACKNOWLEDGEMENT('S'),

    /**
     * Both individual Execution Reports and single Purge Acknowledgement will be sent
     */
    EXECUTION_REPORTS_AND_PURGE_ACKNOWLEDGEMENT('B');

    private static final AcknowledgementStyle[] BY_WIRE = new AcknowledgementStyle[256];

    static {
        for (AcknowledgementStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AcknowledgementStyle(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AcknowledgementStyle get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
