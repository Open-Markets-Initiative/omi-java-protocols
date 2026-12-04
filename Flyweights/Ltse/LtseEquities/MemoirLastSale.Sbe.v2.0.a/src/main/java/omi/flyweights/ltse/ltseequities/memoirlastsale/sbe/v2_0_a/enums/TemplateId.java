package omi.flyweights.ltse.ltseequities.memoirlastsale.sbe.v2_0_a.enums;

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
     * TradeReportMessage
     */
    TRADE_REPORT_MESSAGE((short) 10),

    /**
     * TradeCancelMessage
     */
    TRADE_CANCEL_MESSAGE((short) 11),

    /**
     * TradeCorrectMessage
     */
    TRADE_CORRECT_MESSAGE((short) 12),

    /**
     * AuctionTradeMessage
     */
    AUCTION_TRADE_MESSAGE((short) 13),

    /**
     * BrokenAuctionTradeMessage
     */
    BROKEN_AUCTION_TRADE_MESSAGE((short) 14),

    /**
     * CorrectedAuctionTradeMessage
     */
    CORRECTED_AUCTION_TRADE_MESSAGE((short) 15);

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
