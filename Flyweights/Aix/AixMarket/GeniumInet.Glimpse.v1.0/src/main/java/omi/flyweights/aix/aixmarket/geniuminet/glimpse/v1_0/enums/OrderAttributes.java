package omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums;

/**
 * Order attributes.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum OrderAttributes {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(0);

    private static final OrderAttributes[] VALUES = values();

    private final int wire;

    OrderAttributes(int wire) {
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
    public static OrderAttributes get(int wire) {
        for (OrderAttributes value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
