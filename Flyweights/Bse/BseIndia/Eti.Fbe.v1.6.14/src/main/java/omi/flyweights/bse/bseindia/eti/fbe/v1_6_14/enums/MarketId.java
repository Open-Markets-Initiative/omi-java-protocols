package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the MarketId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MarketId {

    /**
     * BSE
     */
    XEUR(1),

    /**
     * XEEE
     */
    XEEE(2),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final MarketId[] VALUES = values();

    private final int wire;

    MarketId(int wire) {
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
    public static MarketId get(int wire) {
        for (MarketId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
