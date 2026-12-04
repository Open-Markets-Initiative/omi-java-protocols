package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Algorithmic Indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtAlgorithmicIndicator {

    /**
     * H = Algorithmic Trade
     */
    ALGORITHMIC_TRADE((short) 1),

    /**
     * - = No Algorithmic Trade
     */
    NO_ALGORITHMIC_TRADE((short) 2);

    private static final MmtAlgorithmicIndicator[] BY_WIRE = new MmtAlgorithmicIndicator[256];

    static {
        for (MmtAlgorithmicIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtAlgorithmicIndicator(short wire) {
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
    public static MmtAlgorithmicIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
