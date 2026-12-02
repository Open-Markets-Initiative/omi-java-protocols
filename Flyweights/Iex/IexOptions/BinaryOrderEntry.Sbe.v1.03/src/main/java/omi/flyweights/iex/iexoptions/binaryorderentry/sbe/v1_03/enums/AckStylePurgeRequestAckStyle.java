package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * ackStyle
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AckStylePurgeRequestAckStyle {

    /**
     * Send a single Purge Acknowledgement on the Purge Session once all cancels have been processed.
     */
    SINGLE_ACK((short) 0),

    /**
     * Send a single Purge Acknowledgement on the Purge Session once all cancels have been processed. Separately, send a Purge Acknowledgment to each Market Maker Quoting Session with this MPID on this Trading Ring once all cancels have been processed.
     */
    SINGLE_ACK_WITH_MMQS((short) 1);

    private static final AckStylePurgeRequestAckStyle[] BY_WIRE = new AckStylePurgeRequestAckStyle[256];

    static {
        for (AckStylePurgeRequestAckStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AckStylePurgeRequestAckStyle(short wire) {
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
    public static AckStylePurgeRequestAckStyle get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
