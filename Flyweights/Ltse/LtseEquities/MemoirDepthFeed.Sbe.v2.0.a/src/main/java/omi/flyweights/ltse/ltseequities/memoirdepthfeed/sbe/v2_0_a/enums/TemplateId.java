package omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.enums;

/**
 * T8 Identifier of the message template
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * InstrumentDirectoryMessage
     */
    INSTRUMENT_DIRECTORY_MESSAGE((short) 1),

    /**
     * RegSHORestrictionMessage
     */
    REG_SHO_RESTRICTION_MESSAGE((short) 2),

    /**
     * SecurityTradingStatusMessage
     */
    SECURITY_TRADING_STATUS_MESSAGE((short) 3),

    /**
     * TradingSessionStatusMessage
     */
    TRADING_SESSION_STATUS_MESSAGE((short) 5),

    /**
     * OrderAddedMessage
     */
    ORDER_ADDED_MESSAGE((short) 10),

    /**
     * OrderDeletedMessage
     */
    ORDER_DELETED_MESSAGE((short) 11),

    /**
     * OrderReducedMessage
     */
    ORDER_REDUCED_MESSAGE((short) 12),

    /**
     * OrderExecutedMessage
     */
    ORDER_EXECUTED_MESSAGE((short) 13),

    /**
     * TradeMessage
     */
    TRADE_MESSAGE((short) 14),

    /**
     * BrokenTradeMessage
     */
    BROKEN_TRADE_MESSAGE((short) 15),

    /**
     * CorrectedTradeMessage
     */
    CORRECTED_TRADE_MESSAGE((short) 16),

    /**
     * ClearBookMessage
     */
    CLEAR_BOOK_MESSAGE((short) 18),

    /**
     * AuctionStatusMessage
     */
    AUCTION_STATUS_MESSAGE((short) 19),

    /**
     * AuctionTradeMessage
     */
    AUCTION_TRADE_MESSAGE((short) 20),

    /**
     * BrokenAuctionTradeMessage
     */
    BROKEN_AUCTION_TRADE_MESSAGE((short) 21),

    /**
     * CorrectedAuctionTradeMessage
     */
    CORRECTED_AUCTION_TRADE_MESSAGE((short) 22),

    /**
     * SnapshotCompleteMessage
     */
    SNAPSHOT_COMPLETE_MESSAGE((short) 100);

    private static final TemplateId[] BY_WIRE = new TemplateId[256];

    static {
        for (TemplateId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TemplateId(short wire) {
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
    public static TemplateId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
