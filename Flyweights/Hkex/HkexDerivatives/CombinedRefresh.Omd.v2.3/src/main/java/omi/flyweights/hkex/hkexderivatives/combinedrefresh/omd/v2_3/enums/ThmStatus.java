package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_3.enums;

/**
 * Status of the THM
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ThmStatus {

    /**
     * Trading Halted
     */
    TRADING_HALTED((short) 0);

    private static final ThmStatus[] BY_WIRE = new ThmStatus[256];

    static {
        for (ThmStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ThmStatus(short wire) {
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
    public static ThmStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
