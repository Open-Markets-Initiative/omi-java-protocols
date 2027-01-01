package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums;

/**
 * Request or response type of the refresh message the unsequenced data packet carries
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Sent by MIAX Sapphire over the cToM Retransmission Interface (SesM Unsequenced Data Packet) when the refresh response is complete.
     */
    END_OF_REFRESH_NOTIFICATION_MESSAGE('E'),

    /**
     * Refresh request from the firm or refresh response from the exchange
     */
    REFRESH('R');

    private static final UnsequencedMessageType[] BY_WIRE = new UnsequencedMessageType[256];

    static {
        for (UnsequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnsequencedMessageType(char wire) {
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
    public static UnsequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
