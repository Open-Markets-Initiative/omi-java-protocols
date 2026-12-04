package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;

/**
 * Represents the VwapClosingPriceMessage message from the MarketData protocol.
 *
 * <p>
 * A VWAP - Closing Price message contains the real time Volume-Weighted Average Price for an instrument together with the current closing price. This message is used exclusively at Qatar Exchange.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VwapClosingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Vwap Closing Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #sendingIndicator()} starts, from the message's start.
     */
    public static final int SENDING_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #closingPriceRule()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_RULE_OFFSET = 14;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 16;

    /**
     * Where {@link #adjustedClosingPrice()} starts, from the message's start.
     */
    public static final int ADJUSTED_CLOSING_PRICE_OFFSET = 20;

    /**
     * Where {@link #nbTrades()} starts, from the message's start.
     */
    public static final int NB_TRADES_OFFSET = 24;

    /**
     * Where {@link #qtyShares()} starts, from the message's start.
     */
    public static final int QTY_SHARES_OFFSET = 28;

    /**
     * Where {@link #amountTraded()} starts, from the message's start.
     */
    public static final int AMOUNT_TRADED_OFFSET = 32;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 36;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VwapClosingPriceMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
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
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicate the "sending mode" that can be: 1 - Real Time 2 - Batch mode
     *
     * @return the value
     */
    public int sendingIndicator() {
        return Codec.getShortBE(buffer, offset + SENDING_INDICATOR_OFFSET) & 0xFFFF;
    }

    /**
     * Indicate the Closing Price calculation rule, that can be: 1 - LTP (Last Traded Price) 2 - VWAP (Volume Weighted Average Price)
     *
     * @return the value
     */
    public int closingPriceRule() {
        return Codec.getShortBE(buffer, offset + CLOSING_PRICE_RULE_OFFSET) & 0xFFFF;
    }

    /**
     * Current VWAP/Closing Price (To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long closingPrice() {
        return Codec.getIntBE(buffer, offset + CLOSING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Adjusted VWAP/Closing Price (To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long adjustedClosingPrice() {
        return Codec.getIntBE(buffer, offset + ADJUSTED_CLOSING_PRICE_OFFSET) & 0xFFFFFFFFL;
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
     * The ID of the originating Exchange/System of the message
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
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
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sendingIndicator=").append(sendingIndicator());
        builder.append(", closingPriceRule=").append(closingPriceRule());
        builder.append(", closingPrice=").append(closingPrice());
        builder.append(", adjustedClosingPrice=").append(adjustedClosingPrice());
        builder.append(", nbTrades=").append(nbTrades());
        builder.append(", qtyShares=").append(qtyShares());
        builder.append(", amountTraded=").append(amountTraded());
        builder.append(", systemId=").append(systemId());
        builder.append(", priceScaleCode=").append(priceScaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
