package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * side
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SideOptional {

    /**
     * Buy
     */
    BUY((byte) 1),

    /**
     * Sell
     */
    SELL((byte) 2),

    /**
     * side
     */
    NO_VALUE((byte) -128);

    private static final SideOptional[] BY_WIRE = new SideOptional[256];

    static {
        for (SideOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SideOptional(byte wire) {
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
    public static SideOptional get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
