package omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_46.enums;

/**
 * Side of the order.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum Side {

    /**
     * Bid
     */
    BID(0),

    /**
     * Offer
     */
    OFFER(1);

    private static final Side[] VALUES = values();

    private final int wire;

    Side(int wire) {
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
    public static Side get(int wire) {
        for (Side value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
