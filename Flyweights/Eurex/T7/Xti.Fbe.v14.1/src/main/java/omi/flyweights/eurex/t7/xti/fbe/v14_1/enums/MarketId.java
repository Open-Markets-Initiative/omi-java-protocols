package omi.flyweights.eurex.t7.xti.fbe.v14_1.enums;

/**
 * Defines the MarketId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MarketId {

    /**
     * XETR
     */
    XETR(3),

    /**
     * XVIE
     */
    XVIE(4),

    /**
     * XMAL
     */
    XMAL(6),

    /**
     * XBUL
     */
    XBUL(7),

    /**
     * XBUD
     */
    XBUD(8),

    /**
     * XLJU
     */
    XLJU(9),

    /**
     * XPRA
     */
    XPRA(10),

    /**
     * XZAG
     */
    XZAG(11),

    /**
     * XFRA
     */
    XFRA(13),

    /**
     * XDUS
     */
    XDUS(14),

    /**
     * XHAM
     */
    XHAM(15),

    /**
     * XHAN
     */
    XHAN(16),

    /**
     * XMUN
     */
    XMUN(17),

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
