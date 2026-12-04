package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Special Dividend Indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtSpecialDividendIndicator {

    /**
     * E = Special Dividend Trade
     */
    SPECIAL_DIVIDEND_TRADE((short) 1),

    /**
     * - = No Special Dividend Trade
     */
    NO_SPECIAL_DIVIDEND_TRADE((short) 2);

    private static final MmtSpecialDividendIndicator[] BY_WIRE = new MmtSpecialDividendIndicator[256];

    static {
        for (MmtSpecialDividendIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtSpecialDividendIndicator(short wire) {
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
    public static MmtSpecialDividendIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
