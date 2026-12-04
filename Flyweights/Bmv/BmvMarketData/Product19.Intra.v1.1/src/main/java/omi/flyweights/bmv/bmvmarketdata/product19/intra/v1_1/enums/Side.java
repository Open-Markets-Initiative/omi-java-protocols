package omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.enums;

/**
 * O - Buy, 1 - Sell
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Side {

    /**
     * O - Buy (the document prints the letter O)
     */
    BUY((byte) 0),

    /**
     * Sell
     */
    SELL((byte) 1);

    private static final Side[] BY_WIRE = new Side[256];

    static {
        for (Side value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    Side(byte wire) {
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
    public static Side get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
