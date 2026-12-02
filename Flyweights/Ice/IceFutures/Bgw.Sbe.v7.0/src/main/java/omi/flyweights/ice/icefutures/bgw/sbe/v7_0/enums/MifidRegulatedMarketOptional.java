package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * mifidRegulatedMarket
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MifidRegulatedMarketOptional {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * mifidRegulatedMarket
     */
    NO_VALUE((short) 255);

    private static final MifidRegulatedMarketOptional[] BY_WIRE = new MifidRegulatedMarketOptional[256];

    static {
        for (MifidRegulatedMarketOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MifidRegulatedMarketOptional(short wire) {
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
    public static MifidRegulatedMarketOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
