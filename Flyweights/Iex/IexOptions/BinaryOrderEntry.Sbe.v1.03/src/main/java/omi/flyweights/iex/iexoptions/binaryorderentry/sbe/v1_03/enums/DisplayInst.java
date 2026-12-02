package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * displayInst
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum DisplayInst {

    /**
     * PostOnly
     */
    POST_ONLY((byte) 1),

    /**
     * displayInst
     */
    NO_VALUE((byte) -128);

    private static final DisplayInst[] BY_WIRE = new DisplayInst[256];

    static {
        for (DisplayInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    DisplayInst(byte wire) {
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
    public static DisplayInst get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
