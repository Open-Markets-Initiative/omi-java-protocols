package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums;

/**
 * Information Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InfoType {

    /**
     * Not Specified
     */
    NOT_SPECIFIED((short) 0),

    /**
     * Market Message
     */
    MARKET_MESSAGE((short) 1);

    private static final InfoType[] BY_WIRE = new InfoType[256];

    static {
        for (InfoType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InfoType(short wire) {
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
    public static InfoType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
