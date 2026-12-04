package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Indicates if the market is an Index Market.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IndexMarket {

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No
     */
    NO((short) 2);

    private static final IndexMarket[] BY_WIRE = new IndexMarket[256];

    static {
        for (IndexMarket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IndexMarket(short wire) {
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
    public static IndexMarket get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
