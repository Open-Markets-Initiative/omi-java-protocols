package omi.flyweights.eurex.t7.xti.fbe.v10_0.enums;

/**
 * Defines the ApplIdStatus values.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ApplIdStatus {

    /**
     * Error converting response or broadcast
     */
    OUTBOUND_CONVERSION_ERROR(0x69L),

    /**
     * No Value
     */
    NO_VALUE(0xFFFFFFFFL);

    private static final ApplIdStatus[] VALUES = values();

    private final long wire;

    ApplIdStatus(long wire) {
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
    public static ApplIdStatus get(long wire) {
        for (ApplIdStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
