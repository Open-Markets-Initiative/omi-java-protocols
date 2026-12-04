package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Indicates price update message variant
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceUpdateType {

    /**
     * Reference price placed in the value field
     */
    REFERENCE_PRICE((short) 1),

    /**
     * TBSP.Price price placed in the value field
     */
    REFERENCE_INDEX_PRICE((short) 2),

    /**
     * TBSP.FixPrice price placed in the value field
     */
    REFERENCE_FIXING_INDEX_PRICE((short) 3),

    /**
     * MidPrice price placed in the value field
     */
    MID_PRICE((short) 4),

    /**
     * The fixing prices placed appropriately in the value field as the average price, valueBid as the bid price, and valueAsk as the ask price
     */
    FIXING_PRICE((short) 5),

    /**
     * The fixing YTM (i.e
     */
    FIXING_YTM((short) 6);

    private static final PriceUpdateType[] BY_WIRE = new PriceUpdateType[256];

    static {
        for (PriceUpdateType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceUpdateType(short wire) {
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
    public static PriceUpdateType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
