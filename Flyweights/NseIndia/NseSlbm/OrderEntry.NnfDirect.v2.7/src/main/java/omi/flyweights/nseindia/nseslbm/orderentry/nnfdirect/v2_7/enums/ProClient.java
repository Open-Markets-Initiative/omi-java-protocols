package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

/**
 * Whether the order is a client's, a broker's or a warehousing order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProClient {

    /**
     * Client's order
     */
    CLIENT((short) 1),

    /**
     * Broker's order
     */
    BROKER((short) 2),

    /**
     * Warehousing order
     */
    WAREHOUSING((short) 4);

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
