package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Indicates the prohibition status for all orders including modification and cancel orders.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllOrdersProhibition {

    /**
     * Prohibited For All Orders
     */
    PROHIBITED_FOR_ALL_ORDERS('1'),

    /**
     * Nothing is prohibited for this type of order.
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final AllOrdersProhibition[] BY_WIRE = new AllOrdersProhibition[256];

    static {
        for (AllOrdersProhibition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllOrdersProhibition(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AllOrdersProhibition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
