package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * Identifier of the schema publishing the message (10000 market data, 20000 session, 20001 order entry business)
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SchemaId {

    /**
     * Sbe Schema Id for iex.options.boe.session
     */
    SESSION(20000),

    /**
     * Sbe Schema Id for iex.options.boe.business
     */
    BUSINESS(20001);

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
