package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * tradeLiquidityIndicator
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TradeLiquidityIndicator {

    /**
     * AddedLiquidity
     */
    ADDED_LIQUIDITY((byte) 1),

    /**
     * RemovedLiquidity
     */
    REMOVED_LIQUIDITY((byte) 2),

    /**
     * Routed
     */
    ROUTED((byte) 3),

    /**
     * OpeningProcess
     */
    OPENING_PROCESS((byte) 4),

    /**
     * ReOpeningProcess
     */
    RE_OPENING_PROCESS((byte) 5),

    /**
     * SUMInitiating
     */
    SUM_INITIATING((byte) 6),

    /**
     * SUMResponse
     */
    SUM_RESPONSE((byte) 7),

    /**
     * SUMUnrelated
     */
    SUM_UNRELATED((byte) 8);

    private static final TradeLiquidityIndicator[] BY_WIRE = new TradeLiquidityIndicator[256];

    static {
        for (TradeLiquidityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    TradeLiquidityIndicator(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradeLiquidityIndicator get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
