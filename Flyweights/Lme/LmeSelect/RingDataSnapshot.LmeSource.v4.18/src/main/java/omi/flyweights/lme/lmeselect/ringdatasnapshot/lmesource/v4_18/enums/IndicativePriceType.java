package omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.enums;

/**
 * Indicative trade price type.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IndicativePriceType {

    /**
     * Indicative Trade Price
     */
    INDICATIVE_TRADE_PRICE((short) 0),

    /**
     * Indicative Trade Price Deleted
     */
    INDICATIVE_TRADE_PRICE_DELETED((short) 1);

    private static final IndicativePriceType[] BY_WIRE = new IndicativePriceType[256];

    static {
        for (IndicativePriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IndicativePriceType(short wire) {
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
    public static IndicativePriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
