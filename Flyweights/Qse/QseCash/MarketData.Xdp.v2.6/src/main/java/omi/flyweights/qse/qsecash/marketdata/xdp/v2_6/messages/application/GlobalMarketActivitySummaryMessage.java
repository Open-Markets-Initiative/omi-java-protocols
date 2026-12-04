package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;

/**
 * Represents the GlobalMarketActivitySummaryMessage message from the MarketData protocol.
 *
 * <p>
 * A Global Market Activity Summary message provides an overall summary of the global market activity. This message is used only at Qatar Exchange.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GlobalMarketActivitySummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Global Market Activity Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 8;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 12;

    /**
     * Where {@link #nbTrades()} starts, from the message's start.
     */
    public static final int NB_TRADES_OFFSET = 14;

    /**
     * Where {@link #qtyShares()} starts, from the message's start.
     */
    public static final int QTY_SHARES_OFFSET = 18;

    /**
     * Where {@link #amountTraded()} starts, from the message's start.
     */
    public static final int AMOUNT_TRADED_OFFSET = 22;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GlobalMarketActivitySummaryMessage() {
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
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Number of Trades executed on the market since the beginning of the Trading Day
     *
     * @return the value
     */
    public long nbTrades() {
        return Codec.getIntBE(buffer, offset + NB_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cumulated Quantity traded (number of shares) on the market since the beginning of the Trading Day
     *
     * @return the value
     */
    public long qtyShares() {
        return Codec.getIntBE(buffer, offset + QTY_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total cumulated amount traded on the market since the beginning of the Trading day (To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long amountTraded() {
        return Codec.getIntBE(buffer, offset + AMOUNT_TRADED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * To be combined with IMPrice
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", systemId=").append(systemId());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", nbTrades=").append(nbTrades());
        builder.append(", qtyShares=").append(qtyShares());
        builder.append(", amountTraded=").append(amountTraded());
        builder.append(", priceScaleCode=").append(priceScaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
