package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.enums;

/**
 * endDate
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum EndDate {

    /**
     * endDate
     */
    NO_VALUE(0),

    /**
     * 9999-12-31
     */
    NO_END_DATE(2932896);

    private static final EndDate[] VALUES = values();

    private final int wire;

    EndDate(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static EndDate get(int wire) {
        for (EndDate value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
