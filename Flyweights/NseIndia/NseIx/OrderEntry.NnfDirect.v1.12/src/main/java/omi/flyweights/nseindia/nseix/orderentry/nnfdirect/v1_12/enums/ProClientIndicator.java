package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Whether the order is a client order or the broker's own
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProClientIndicator {

    /**
     * Client Order
     */
    CLIENT_ORDER((short) 1),

    /**
     * Broker Order
     */
    BROKER_ORDER((short) 2);

    private static final ProClientIndicator[] VALUES = values();

    private final short wire;

    ProClientIndicator(short wire) {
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
    public static ProClientIndicator get(short wire) {
        for (ProClientIndicator value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
