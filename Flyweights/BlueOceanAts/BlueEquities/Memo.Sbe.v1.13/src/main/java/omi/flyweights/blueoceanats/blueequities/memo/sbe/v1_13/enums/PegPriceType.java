package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.enums;

/**
 * Defines the type of peg used in a peg order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PegPriceType {

    /**
     * MidPricePeg
     */
    MID_PRICE_PEG((short) 2),

    /**
     * PrimaryPeg
     */
    PRIMARY_PEG((short) 5),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * PegPriceType
     */
    NO_VALUE((short) 255);

    private static final PegPriceType[] BY_WIRE = new PegPriceType[256];

    static {
        for (PegPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PegPriceType(short wire) {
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
    public static PegPriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
