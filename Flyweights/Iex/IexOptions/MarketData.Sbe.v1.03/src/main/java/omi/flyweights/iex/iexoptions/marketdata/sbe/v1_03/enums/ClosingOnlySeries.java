package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums;

/**
 * closingOnlySeries
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClosingOnlySeries {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1);

    private static final ClosingOnlySeries[] BY_WIRE = new ClosingOnlySeries[256];

    static {
        for (ClosingOnlySeries value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClosingOnlySeries(short wire) {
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
    public static ClosingOnlySeries get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
