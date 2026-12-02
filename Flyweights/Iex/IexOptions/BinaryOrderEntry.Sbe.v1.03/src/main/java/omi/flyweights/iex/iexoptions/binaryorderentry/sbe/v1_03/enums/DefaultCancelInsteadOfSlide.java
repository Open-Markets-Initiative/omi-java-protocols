package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * defaultCancelInsteadOfSlide
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DefaultCancelInsteadOfSlide {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * defaultCancelInsteadOfSlide
     */
    NO_VALUE((short) 255);

    private static final DefaultCancelInsteadOfSlide[] BY_WIRE = new DefaultCancelInsteadOfSlide[256];

    static {
        for (DefaultCancelInsteadOfSlide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DefaultCancelInsteadOfSlide(short wire) {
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
    public static DefaultCancelInsteadOfSlide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
