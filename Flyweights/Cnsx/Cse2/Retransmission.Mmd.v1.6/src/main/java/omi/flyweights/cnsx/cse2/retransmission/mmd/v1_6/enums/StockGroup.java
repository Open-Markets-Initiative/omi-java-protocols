package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * Stock Group.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum StockGroup {

    /**
     * Stock Group.
     */
    CSE_LISTED_SECURITIES(0x1L),

    /**
     * Stock Group.
     */
    OTHER_CANADIAN_LISTED_SECURITIES(0x2L);

    private static final StockGroup[] VALUES = values();

    private final long wire;

    StockGroup(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static StockGroup get(long wire) {
        for (StockGroup value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
