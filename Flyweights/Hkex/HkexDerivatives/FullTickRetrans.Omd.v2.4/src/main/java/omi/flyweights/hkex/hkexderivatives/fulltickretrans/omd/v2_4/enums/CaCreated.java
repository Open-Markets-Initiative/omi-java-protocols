package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums;

/**
 * Whether it is created by Capital Adjustment (CA) process
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CaCreated {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final CaCreated[] BY_WIRE = new CaCreated[256];

    static {
        for (CaCreated value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CaCreated(char wire) {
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
    public static CaCreated get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
