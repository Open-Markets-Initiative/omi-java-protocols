package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * ackStyle
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AckStyleMassCancelAckStyle {

    /**
     * Send a single Mass Cancel Acknowledgement once all cancels have been processed.
     */
    SINGLE_ACK((short) 0),

    /**
     * Send both Order Cancel Acknowledgements messages for each canceled order and a single Mass Cancel Acknowledgement once all cancels have been processed.
     */
    PER_ORDER_ACK_AND_SINGLE_ACK((short) 1);

    private static final AckStyleMassCancelAckStyle[] BY_WIRE = new AckStyleMassCancelAckStyle[256];

    static {
        for (AckStyleMassCancelAckStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AckStyleMassCancelAckStyle(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AckStyleMassCancelAckStyle get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
