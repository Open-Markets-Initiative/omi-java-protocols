package omi.flyweights.eurex.t7.eti.fbe.v10_0.enums;

/**
 * Defines the PartySubIdType values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum PartySubIdType {

    /**
     * Buyer
     */
    BUYER(14001),

    /**
     * Seller
     */
    SELLER(14002),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final PartySubIdType[] VALUES = values();

    private final int wire;

    PartySubIdType(int wire) {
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
    public static PartySubIdType get(int wire) {
        for (PartySubIdType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
