package omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.enums;

/**
 * source
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Source {

    /**
     * NORMAL
     */
    NORMAL((byte) 0),

    /**
     * ELP
     */
    ELP((byte) 1);

    private static final Source[] BY_WIRE = new Source[256];

    static {
        for (Source value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    Source(byte wire) {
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
    public static Source get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
