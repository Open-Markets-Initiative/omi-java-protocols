package omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.enums;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Market share summary of the stock exchanges.
     */
    BIG_PICTURE_MESSAGE((short) 39),

    /**
     * Transaction cost analysis benchmark.
     */
    EFFECTIVE_SPREAD_MESSAGE((short) 61),

    /**
     * Quality of the quoted spread throughout the session.
     */
    SPREAD_QUALITY_MESSAGE((short) 123),

    /**
     * Evolution of the simple spread throughout the session.
     */
    SPREAD_MESSAGE((short) 59);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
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
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
