package omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums;

/**
 * The price increment for the Outright series for the underlying symbol: 0 - All Penny, 1 - Penny/Nickel, 5 - Nickel/Dime.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceResolution {

    /**
     * All Penny
     */
    ALL_PENNY((short) 0),

    /**
     * Penny Nickel
     */
    PENNY_NICKEL((short) 1),

    /**
     * Nickel Dime
     */
    NICKEL_DIME((short) 5);

    private static final PriceResolution[] BY_WIRE = new PriceResolution[256];

    static {
        for (PriceResolution value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceResolution(short wire) {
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
    public static PriceResolution get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
