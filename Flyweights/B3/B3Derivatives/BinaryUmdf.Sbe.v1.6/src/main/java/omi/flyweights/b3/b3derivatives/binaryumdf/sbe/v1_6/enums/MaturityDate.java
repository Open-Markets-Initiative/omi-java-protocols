package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.enums;

/**
 * maturityDate
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MaturityDate {

    /**
     * maturityDate
     */
    NO_VALUE(0),

    /**
     * 9999-12-31
     */
    NO_END_DATE(2932896);

    private static final MaturityDate[] VALUES = values();

    private final int wire;

    MaturityDate(int wire) {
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
    public static MaturityDate get(int wire) {
        for (MaturityDate value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
