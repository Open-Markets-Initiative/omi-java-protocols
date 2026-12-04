package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * Identifier for the type of data contained in the packet. Section 1.1 states one value, 501 for Market Data messages, for every feed the document specifies
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum PacketType {

    /**
     * Market Data messages
     */
    MARKET_DATA_MESSAGES(501);

    private static final PacketType[] VALUES = values();

    private final int wire;

    PacketType(int wire) {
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
    public static PacketType get(int wire) {
        for (PacketType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
