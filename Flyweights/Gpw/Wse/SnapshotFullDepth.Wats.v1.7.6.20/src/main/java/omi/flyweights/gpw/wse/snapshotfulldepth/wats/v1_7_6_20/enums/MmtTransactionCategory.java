package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Transaction Category
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtTransactionCategory {

    /**
     * D = Dark Trade
     */
    DARK_TRADE((short) 1),

    /**
     * R = Trade that has received price improvement
     */
    TRADE_PRICE_IMPROVEMENT((short) 2),

    /**
     * Z = Package Trade (excluding Exchange For Physicals)
     */
    PACKAGE_TRADE((short) 3),

    /**
     * Y = Exchange For Physicals Trade
     */
    EXCHANGE_FOR_PHYSICALS_TRADE((short) 4),

    /**
     * - = None apply (a standard trade for the Market Mechanism and Trading Mode)
     */
    NONE((short) 5);

    private static final MmtTransactionCategory[] BY_WIRE = new MmtTransactionCategory[256];

    static {
        for (MmtTransactionCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtTransactionCategory(short wire) {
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
    public static MmtTransactionCategory get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
