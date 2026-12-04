package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_3.enums;

/**
 * Defines if the instrument is a tradable instrument
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Tradable {

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No
     */
    NO((short) 2);

    private static final Tradable[] BY_WIRE = new Tradable[256];

    static {
        for (Tradable value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Tradable(short wire) {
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
    public static Tradable get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
