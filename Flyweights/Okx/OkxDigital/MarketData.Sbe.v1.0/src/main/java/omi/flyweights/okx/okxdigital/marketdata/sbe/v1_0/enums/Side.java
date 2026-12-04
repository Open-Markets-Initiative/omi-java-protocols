package omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.enums;

/**
 * side
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Side {

    /**
     * SELL
     */
    SELL((byte) 0),

    /**
     * BUY
     */
    BUY((byte) 1);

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
