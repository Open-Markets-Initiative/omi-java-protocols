package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * Acknowledgement Style
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AcknowledgementStyle {

    /**
     * Order Cancelled messages are sent for each cancelled order (default)
     */
    ORDER_CANCELLED_MESSAGES('M'),

    /**
     * A single Mass Cancel Acknowledgement or Purge Acknowledgement message is sent once all cancels have been processed
     */
    SINGLE_ACKNOWLEDGEMENT('S'),

    /**
     * Both individual Order Cancelled and Mass Cancel Acknowledgement (or Purge Acknowledgement) messages will be sent
     */
    ORDER_CANCELLED_AND_ACKNOWLEDGEMENT('B'),

    /**
     * A single Purge Acknowledgement message is sent to the purge port and one Purge Notification message for each matching unit with cancelled orders is sent to the order entry ports that originated those orders
     */
    PURGE_ACKNOWLEDGEMENT_AND_PURGE_NOTIFICATIONS('A'),

    /**
     * A single Purge Acknowledgement message is sent for each matching unit impacted in a multi-unit cancel
     */
    PURGE_ACKNOWLEDGEMENT_PER_MATCHING_UNIT('I');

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
