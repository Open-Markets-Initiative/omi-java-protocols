package omi.flyweights.eurex.t7.eti.fbe.v13_1.enums;

/**
 * Defines the RootPartySubIdType values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RootPartySubIdType {

    /**
     * Buyer
     */
    BUYER(4001),

    /**
     * Seller
     */
    SELLER(4002),

    /**
     * Broker
     */
    BROKER(4003),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final RootPartySubIdType[] VALUES = values();

    private final int wire;

    RootPartySubIdType(int wire) {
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
    public static RootPartySubIdType get(int wire) {
        for (RootPartySubIdType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
