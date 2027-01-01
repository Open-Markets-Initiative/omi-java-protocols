package omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums;

/**
 * Whether the order is a client, broker or warehousing order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProClient {

    /**
     * Clients Order
     */
    CLIENTS_ORDER((short) 1),

    /**
     * Brokers Order
     */
    BROKERS_ORDER((short) 2),

    /**
     * Warehousing Order
     */
    WAREHOUSING_ORDER((short) 4);

    private static final ProClient[] VALUES = values();

    private final short wire;

    ProClient(short wire) {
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
    public static ProClient get(short wire) {
        for (ProClient value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
