package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_4.enums;

/**
 * Indicates whether the trade is involved in a combo trade execution.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ComboTrade {

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No
     */
    NO((short) 2);

    private static final ComboTrade[] BY_WIRE = new ComboTrade[256];

    static {
        for (ComboTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ComboTrade(short wire) {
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
    public static ComboTrade get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
