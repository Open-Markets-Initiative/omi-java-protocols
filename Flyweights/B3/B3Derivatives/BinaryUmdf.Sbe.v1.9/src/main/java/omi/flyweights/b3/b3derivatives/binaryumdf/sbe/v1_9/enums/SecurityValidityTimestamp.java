package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_9.enums;

/**
 * securityValidityTimestamp
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityValidityTimestamp {

    /**
     * securityValidityTimestamp
     */
    NO_VALUE(0x8000000000000000L),

    /**
     * 9999-12-31 23:59:59
     */
    NO_END_DATE(253402300799L);

    private static final SecurityValidityTimestamp[] VALUES = values();

    private final long wire;

    SecurityValidityTimestamp(long wire) {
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
    public static SecurityValidityTimestamp get(long wire) {
        for (SecurityValidityTimestamp value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
