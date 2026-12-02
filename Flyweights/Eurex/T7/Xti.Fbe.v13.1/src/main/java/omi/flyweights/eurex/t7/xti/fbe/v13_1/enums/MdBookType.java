package omi.flyweights.eurex.t7.xti.fbe.v13_1.enums;

/**
 * Defines the MdBookType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdBookType {

    /**
     * Top of book
     */
    TOP_OF_BOOK((short) 1),

    /**
     * Price depth (aggregated)
     */
    PRICE_DEPTH((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MdBookType[] BY_WIRE = new MdBookType[256];

    static {
        for (MdBookType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdBookType(short wire) {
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
    public static MdBookType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
