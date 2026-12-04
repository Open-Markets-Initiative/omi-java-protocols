package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.enums;

/**
 * Identifier of the schema publishing the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SchemaId {

    /**
     * Sbe Schema Id for fairx.gateway.sbe.codec.session
     */
    SESSION(1100),

    /**
     * Sbe Schema Id for cb.dcm.gateway.sbe.codec.order
     */
    ORDERS_API(1101);

    private static final SchemaId[] VALUES = values();

    private final int wire;

    SchemaId(int wire) {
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
    public static SchemaId get(int wire) {
        for (SchemaId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
