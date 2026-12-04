package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Agency Cross Trade Indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtAgencyCrossTradeIndicator {

    /**
     * X = Agency Cross Trade
     */
    AGENCY_CROSS_TRADE((short) 1),

    /**
     * - = No Agency Cross Trade
     */
    NO_AGENCY_CROSS_TRADE((short) 2);

    private static final MmtAgencyCrossTradeIndicator[] BY_WIRE = new MmtAgencyCrossTradeIndicator[256];

    static {
        for (MmtAgencyCrossTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtAgencyCrossTradeIndicator(short wire) {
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
    public static MmtAgencyCrossTradeIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
