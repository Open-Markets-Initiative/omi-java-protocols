package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * cancelInsteadOfSlide
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum CancelInsteadOfSlideOptional {

    /**
     * Slide
     */
    SLIDE((byte) 0),

    /**
     * Cancel
     */
    CANCEL((byte) 1),

    /**
     * cancelInsteadOfSlide
     */
    NO_VALUE((byte) -128);

    private static final CancelInsteadOfSlideOptional[] BY_WIRE = new CancelInsteadOfSlideOptional[256];

    static {
        for (CancelInsteadOfSlideOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    CancelInsteadOfSlideOptional(byte wire) {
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
    public static CancelInsteadOfSlideOptional get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
