package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Market model type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketModelType {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 1),

    /**
     * A Central Limit Order Book (CLOB)
     */
    CLOB((short) 2),

    /**
     * BLOCK
     */
    BLOCK((short) 3),

    /**
     * HYBRID market model
     */
    HYBRID((short) 4),

    /**
     * CROSS
     */
    CROSS((short) 5),

    /**
     * Initial public offering
     */
    IPO((short) 6),

    /**
     * Tender offer
     */
    TENDER_OFFER((short) 7),

    /**
     * Redistribution
     */
    REDISTRIBUTION((short) 8);

    private static final MarketModelType[] BY_WIRE = new MarketModelType[256];

    static {
        for (MarketModelType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketModelType(short wire) {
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
    public static MarketModelType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
