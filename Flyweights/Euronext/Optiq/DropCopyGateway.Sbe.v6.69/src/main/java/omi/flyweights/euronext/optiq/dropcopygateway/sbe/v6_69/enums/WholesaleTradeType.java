package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_69.enums;

/**
 * wholesaleTradeType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WholesaleTradeType {

    /**
     * Large_in_Scale_Trade_Formerly_Block_Trade
     */
    LARGE_IN_SCALE_TRADE_FORMERLY_BLOCK_TRADE((short) 0),

    /**
     * Against_Actual
     */
    AGAINST_ACTUAL((short) 1),

    /**
     * Exchange_For_Swaps
     */
    EXCHANGE_FOR_SWAPS((short) 2),

    /**
     * Block_Standard
     */
    BLOCK_STANDARD((short) 3),

    /**
     * Block_NFC_Auction
     */
    BLOCK_NFC_AUCTION((short) 4),

    /**
     * Block_Historical
     */
    BLOCK_HISTORICAL((short) 5),

    /**
     * wholesaleTradeType
     */
    NO_VALUE((short) 255);

    private static final WholesaleTradeType[] BY_WIRE = new WholesaleTradeType[256];

    static {
        for (WholesaleTradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    WholesaleTradeType(short wire) {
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
    public static WholesaleTradeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
