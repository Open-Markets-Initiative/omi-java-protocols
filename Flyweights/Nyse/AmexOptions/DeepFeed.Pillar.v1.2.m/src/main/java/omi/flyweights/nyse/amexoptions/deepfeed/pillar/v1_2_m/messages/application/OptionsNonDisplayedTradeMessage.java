package omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application;

import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.enums.NonDisplayedTradeTradeCond;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.enums.PriceType;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.enums.PrintableFlag;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.types.Codec;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.types.Flyweight;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.types.Message;

/**
 * Represents the OptionsNonDisplayedTradeMessage message from the DeepFeed protocol.
 *
 * <p>
 * Published as a result of a match between two non-displayed orders.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsNonDisplayedTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Non Displayed Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 0;

    /**
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 4;

    /**
     * Where {@link #seriesSeqNum()} starts, from the message's start.
     */
    public static final int SERIES_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 20;

    /**
     * Where {@link #printableFlag()} starts, from the message's start.
     */
    public static final int PRINTABLE_FLAG_OFFSET = 24;

    /**
     * Where {@link #nonDisplayedTradeTradeCond()} starts, from the message's start.
     */
    public static final int NON_DISPLAYED_TRADE_TRADE_COND_OFFSET = 25;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 29;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsNonDisplayedTradeMessage() {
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
     * The nanosecond offset (UTC Time) from the Time Reference message.
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this series within this market.
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The sequence number of this message in the set of all messages for this series
     *
     * @return the value
     */
    public long seriesSeqNum() {
        return Codec.getIntLE(buffer, offset + SERIES_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique ID assigned by the matching engine to this execution.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The order price. Use with the Price Scale from the series index mapping.
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The order quantity in contracts
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates whether trade is included in total volume.
     *
     * @return the value, or null when the protocol declares none for {@link #printableFlagRaw()}
     */
    public PrintableFlag printableFlag() {
        return PrintableFlag.get(printableFlagRaw());
    }

    /**
     * Indicates whether trade is included in total volume.
     *
     * @return the value as it was sent
     */
    public short printableFlagRaw() {
        return (short) (buffer.getByte(offset + PRINTABLE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Settlement related conditions.
     *
     * @return the value, or null when the protocol declares none for {@link #nonDisplayedTradeTradeCondRaw()}
     */
    public NonDisplayedTradeTradeCond nonDisplayedTradeTradeCond() {
        return NonDisplayedTradeTradeCond.get(nonDisplayedTradeTradeCondRaw());
    }

    /**
     * Settlement related conditions.
     *
     * @return the value as it was sent
     */
    public char nonDisplayedTradeTradeCondRaw() {
        return (char) (buffer.getByte(offset + NON_DISPLAYED_TRADE_TRADE_COND_OFFSET) & 0xFF);
    }

    /**
     * Price type indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Price type indicator.
     *
     * @return the value as it was sent
     */
    public short priceTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", seriesSeqNum=").append(seriesSeqNum());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        PrintableFlag printableFlag = printableFlag();
        if (printableFlag == null) {
            builder.append(", printableFlag=").append(printableFlagRaw());
        }
        else {
            builder.append(", printableFlag=").append(printableFlag.name());
        }
        NonDisplayedTradeTradeCond nonDisplayedTradeTradeCond = nonDisplayedTradeTradeCond();
        if (nonDisplayedTradeTradeCond == null) {
            builder.append(", nonDisplayedTradeTradeCond=").append(nonDisplayedTradeTradeCondRaw());
        }
        else {
            builder.append(", nonDisplayedTradeTradeCond=").append(nonDisplayedTradeTradeCond.name());
        }
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
