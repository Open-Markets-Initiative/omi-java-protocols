package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Modification Indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtModificationIndicator {

    /**
     * C = Trade Cancellation
     */
    TRADE_CANCELLATION((short) 1),

    /**
     * A = Trade Amendment
     */
    TRADE_AMENDMENT((short) 2),

    /**
     * - = New Trade
     */
    NEW_TRADE((short) 3);

    private static final MmtModificationIndicator[] BY_WIRE = new MmtModificationIndicator[256];

    static {
        for (MmtModificationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtModificationIndicator(short wire) {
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
    public static MmtModificationIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
