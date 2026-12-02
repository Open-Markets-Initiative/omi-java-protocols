package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.enums;

/**
 * trdSubType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TrdSubType {

    /**
     * Multi Asset Trade (Termo Vista).
     */
    MULTI_ASSET_TRADE((short) 101),

    /**
     * Leg Trade (UDS/EDS).
     */
    LEG_TRADE((short) 102),

    /**
     * Midpoint Trade (MP).
     */
    MIDPOINT_TRADE((short) 103),

    /**
     * Block Book Trade (PT).
     */
    BLOCK_BOOK_TRADE((short) 104),

    /**
     * Equities: RFQ Trade, Futures: Fixed Income Trade (RF).
     */
    RF_TRADE((short) 105),

    /**
     * RLP Trade (RL).
     */
    RLP_TRADE((short) 106),

    /**
     * Trade at Close Trade (TC).
     */
    TAC_TRADE((short) 107),

    /**
     * Trade at Average Trade (TA).
     */
    TAA_TRADE((short) 108),

    /**
     * Sweep Trade (SW).
     */
    SWEEP_TRADE((short) 109),

    /**
     * trdSubType
     */
    NO_VALUE((short) 0);

    private static final TrdSubType[] BY_WIRE = new TrdSubType[256];

    static {
        for (TrdSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TrdSubType(short wire) {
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
    public static TrdSubType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
