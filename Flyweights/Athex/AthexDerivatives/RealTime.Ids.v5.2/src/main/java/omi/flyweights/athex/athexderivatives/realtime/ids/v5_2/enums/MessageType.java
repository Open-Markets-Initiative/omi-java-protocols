package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The Category's type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * First message transmitted to the Data Vendors, signalling the start of the trading day and that the Ids is ready to process information packets sent by the trading platform
     */
    START_OF_DAY_CONTROL_MESSAGE('A'),

    /**
     * General information that may be of value to the investors, disseminated whenever the exchange decides
     */
    ADMINISTRATIVE_MESSAGE('F'),

    /**
     * Last message transmitted to the Data Vendors, signalling the end of the trading day and that the Ids has concluded its operation
     */
    END_OF_DAY_CONTROL_MESSAGE('H'),

    /**
     * Transmitted on a minute basis while the data dissemination line remains idle, verifying to the Data Vendors that the Ids continues uninterrupted. It does not increment the Sequence Number and is excluded from retransmission
     */
    LINE_VERIFICATION_CONTROL_MESSAGE('T');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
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
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
