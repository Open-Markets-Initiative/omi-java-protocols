package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * N = MAQ; m = MAQ at touch (CXD only); t = MQ at touch (CXD only); z = Minimum Quantity (MQ). Default N
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MinQtyType {

    /**
     * MAQ (Minimum Acceptable Quantity), MinQty must be met on every partial execution
     */
    MAQ('N'),

    /**
     * MAQ at touch (CXD only)
     */
    MAQ_AT_TOUCH('m'),

    /**
     * MQ at touch (CXD only)
     */
    MQ_AT_TOUCH('t'),

    /**
     * Minimum Quantity (MQ), MinQty may be met in aggregate
     */
    MINIMUM_QUANTITY('z');

    private static final MinQtyType[] BY_WIRE = new MinQtyType[256];

    static {
        for (MinQtyType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MinQtyType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MinQtyType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
