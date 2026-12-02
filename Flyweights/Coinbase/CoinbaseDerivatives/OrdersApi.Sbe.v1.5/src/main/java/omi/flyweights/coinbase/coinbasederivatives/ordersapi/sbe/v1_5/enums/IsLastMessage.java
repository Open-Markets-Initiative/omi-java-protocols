package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_5.enums;

/**
 * isLastMessage
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum IsLastMessage {

    /**
     * FALSE
     */
    FALSE((byte) 0),

    /**
     * TRUE
     */
    TRUE((byte) 1);

    private static final IsLastMessage[] BY_WIRE = new IsLastMessage[256];

    static {
        for (IsLastMessage value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    IsLastMessage(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static IsLastMessage get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
