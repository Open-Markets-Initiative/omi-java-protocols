package omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums;

/**
 * Whether the order is entered on behalf of a client or is the broker's own
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProClientIndicator {

    /**
     * Clients Order
     */
    CLIENTS_ORDER((short) 1),

    /**
     * Brokers Order
     */
    BROKERS_ORDER((short) 2);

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
