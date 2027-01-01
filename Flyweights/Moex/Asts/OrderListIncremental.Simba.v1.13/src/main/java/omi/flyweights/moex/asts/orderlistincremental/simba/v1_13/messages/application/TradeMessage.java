package omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.messages.application;

import omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.enums.MdUpdateAction;
import omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.types.Codec;
import omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.types.Flyweight;
import omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.types.Message;
import omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.types.TextView;

/**
 * Represents the TradeMessage message from the OrderListIncremental protocol.
 *
 * <p>
 * TradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 49;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 0;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 9;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #mdFlags()} starts, from the message's start.
     */
    public static final int MD_FLAGS_OFFSET = 24;

    /**
     * Where {@link #rptSeqOptional()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #mdUpdateAction()} starts, from the message's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 32;

    /**
     * Where {@link #board()} starts, from the message's start.
     */
    public static final int BOARD_OFFSET = 33;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 37;

    private final TextView boardView = new TextView(4, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * LastPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * LastQty
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * TradeID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * MDFlagSet bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public int mdFlags() {
        return Codec.getIntLE(buffer, offset + MD_FLAGS_OFFSET);
    }

    /**
     * Order
     *
     * @return bit 0 of {@link #mdFlags()}
     */
    public boolean mdFlagsOrder() {
        return (mdFlags() & 1L) != 0L;
    }

    /**
     * Quote
     *
     * @return bit 1 of {@link #mdFlags()}
     */
    public boolean mdFlagsQuote() {
        return ((mdFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * MarketInAuction
     *
     * @return bit 2 of {@link #mdFlags()}
     */
    public boolean mdFlagsMarketInAuction() {
        return ((mdFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * LastFragment
     *
     * @return bit 3 of {@link #mdFlags()}
     */
    public boolean mdFlagsMdLastFragment() {
        return ((mdFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Negotiated
     *
     * @return bit 4 of {@link #mdFlags()}
     */
    public boolean mdFlagsNegotiated() {
        return ((mdFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Confirmed
     *
     * @return bit 5 of {@link #mdFlags()}
     */
    public boolean mdFlagsConfirmed() {
        return ((mdFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * DarkPool
     *
     * @return bit 6 of {@link #mdFlags()}
     */
    public boolean mdFlagsDarkPool() {
        return ((mdFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * AuctionResult
     *
     * @return bit 7 of {@link #mdFlags()}
     */
    public boolean mdFlagsAuctionResult() {
        return ((mdFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * 24 reserved bits
     *
     * @return bits 8 through 31 of {@link #mdFlags()}
     */
    public int mdFlagsReserved9To() {
        return (int) ((mdFlags() >>> 8) & 0xFFFFFFL);
    }

    /**
     * RptSeq
     *
     * @return the value
     */
    public long rptSeqOptional() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MDUpdateAction
     *
     * @return the value, or null when the protocol declares none for {@link #mdUpdateActionRaw()}
     */
    public MdUpdateAction mdUpdateAction() {
        return MdUpdateAction.get(mdUpdateActionRaw());
    }

    /**
     * MDUpdateAction
     *
     * @return the value as it was sent
     */
    public short mdUpdateActionRaw() {
        return (short) (buffer.getByte(offset + MD_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Board
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView board() {
        return boardView.wrap(buffer, offset + BOARD_OFFSET);
    }

    /**
     * Board
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardRaw() {
        return (Codec.getIntBE(buffer, offset + BOARD_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", mdFlags=").append(mdFlags());
        builder.append(", rptSeqOptional=").append(rptSeqOptional());
        MdUpdateAction mdUpdateAction = mdUpdateAction();
        if (mdUpdateAction == null) {
            builder.append(", mdUpdateAction=").append(mdUpdateActionRaw());
        }
        else {
            builder.append(", mdUpdateAction=").append(mdUpdateAction.name());
        }
        builder.append(", board=").append(board());
        builder.append(", symbol=").append(symbol());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
