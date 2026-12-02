package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.enums;

/**
 * Acknowledgement Style
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AcknowledgementStyle {

    /**
     * Order Cancelled Messages Are Sent For Each Cancelled Order
     */
    ORDER_CANCELLED_MESSAGES_ARE_SENT_FOR_EACH_CANCELLED_ORDER('M'),

    /**
     * A Single Mass Cancel Acknowledgement Message Is Sent
     */
    A_SINGLE_MASS_CANCEL_ACKNOWLEDGEMENT_MESSAGE_IS_SENT('S'),

    /**
     * Both Individual Order Cancelled And Mass Cancel Acknowledgement Messages Will Be Sent
     */
    BOTH_INDIVIDUAL_ORDER_CANCELLED_AND_MASS_CANCEL_ACKNOWLEDGEMENT_MESSAGES_WILL_BE_SENT('B');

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
