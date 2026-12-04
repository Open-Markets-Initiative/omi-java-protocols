package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradingSessionId;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the RfqMarketPreTransparencyInformationMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Used by the server to communicate price information about RFQs. The contents of the RFQID field match those of the field IOIID in the corresponding Indication of Interest message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RfqMarketPreTransparencyInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rfq Market Pre Transparency Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 189;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #rfqid()} starts, from the message's start.
     */
    public static final int RFQID_OFFSET = 4;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 8;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 9;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 13;

    /**
     * Where {@link #midBuyPrice()} starts, from the message's start.
     */
    public static final int MID_BUY_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #midBuyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MID_BUY_PRICE_DECIMALS = 6;

    /**
     * Where {@link #midBuyVolume()} starts, from the message's start.
     */
    public static final int MID_BUY_VOLUME_OFFSET = 29;

    /**
     * Where {@link #buyRfQsNumber()} starts, from the message's start.
     */
    public static final int BUY_RF_QS_NUMBER_OFFSET = 33;

    /**
     * Where {@link #midSellPrice()} starts, from the message's start.
     */
    public static final int MID_SELL_PRICE_OFFSET = 35;

    /**
     * The decimal places of {@link #midSellPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MID_SELL_PRICE_DECIMALS = 6;

    /**
     * Where {@link #midSellVolume()} starts, from the message's start.
     */
    public static final int MID_SELL_VOLUME_OFFSET = 43;

    /**
     * Where {@link #sellRfQsNumber()} starts, from the message's start.
     */
    public static final int SELL_RF_QS_NUMBER_OFFSET = 47;

    /**
     * Where {@link #bidOrders1()} starts, from the message's start.
     */
    public static final int BID_ORDERS_1_OFFSET = 49;

    /**
     * Where {@link #bidSize1()} starts, from the message's start.
     */
    public static final int BID_SIZE_1_OFFSET = 51;

    /**
     * Where {@link #bidPx1()} starts, from the message's start.
     */
    public static final int BID_PX_1_OFFSET = 55;

    /**
     * The decimal places of {@link #bidPx1()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_1_DECIMALS = 6;

    /**
     * Where {@link #askOrders1()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_1_OFFSET = 63;

    /**
     * Where {@link #askSize1()} starts, from the message's start.
     */
    public static final int ASK_SIZE_1_OFFSET = 65;

    /**
     * Where {@link #askPx1()} starts, from the message's start.
     */
    public static final int ASK_PX_1_OFFSET = 69;

    /**
     * The decimal places of {@link #askPx1()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_1_DECIMALS = 6;

    /**
     * Where {@link #bidOrders2()} starts, from the message's start.
     */
    public static final int BID_ORDERS_2_OFFSET = 77;

    /**
     * Where {@link #bidSize2()} starts, from the message's start.
     */
    public static final int BID_SIZE_2_OFFSET = 79;

    /**
     * Where {@link #bidPx2()} starts, from the message's start.
     */
    public static final int BID_PX_2_OFFSET = 83;

    /**
     * The decimal places of {@link #bidPx2()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_2_DECIMALS = 6;

    /**
     * Where {@link #askOrders2()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_2_OFFSET = 91;

    /**
     * Where {@link #askSize2()} starts, from the message's start.
     */
    public static final int ASK_SIZE_2_OFFSET = 93;

    /**
     * Where {@link #askPx2()} starts, from the message's start.
     */
    public static final int ASK_PX_2_OFFSET = 97;

    /**
     * The decimal places of {@link #askPx2()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_2_DECIMALS = 6;

    /**
     * Where {@link #bidOrders3()} starts, from the message's start.
     */
    public static final int BID_ORDERS_3_OFFSET = 105;

    /**
     * Where {@link #bidSize3()} starts, from the message's start.
     */
    public static final int BID_SIZE_3_OFFSET = 107;

    /**
     * Where {@link #bidPx3()} starts, from the message's start.
     */
    public static final int BID_PX_3_OFFSET = 111;

    /**
     * The decimal places of {@link #bidPx3()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_3_DECIMALS = 6;

    /**
     * Where {@link #askOrders3()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_3_OFFSET = 119;

    /**
     * Where {@link #askSize3()} starts, from the message's start.
     */
    public static final int ASK_SIZE_3_OFFSET = 121;

    /**
     * Where {@link #askPx3()} starts, from the message's start.
     */
    public static final int ASK_PX_3_OFFSET = 125;

    /**
     * The decimal places of {@link #askPx3()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_3_DECIMALS = 6;

    /**
     * Where {@link #bidOrders4()} starts, from the message's start.
     */
    public static final int BID_ORDERS_4_OFFSET = 133;

    /**
     * Where {@link #bidSize4()} starts, from the message's start.
     */
    public static final int BID_SIZE_4_OFFSET = 135;

    /**
     * Where {@link #bidPx4()} starts, from the message's start.
     */
    public static final int BID_PX_4_OFFSET = 139;

    /**
     * The decimal places of {@link #bidPx4()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_4_DECIMALS = 6;

    /**
     * Where {@link #askOrders4()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_4_OFFSET = 147;

    /**
     * Where {@link #askSize4()} starts, from the message's start.
     */
    public static final int ASK_SIZE_4_OFFSET = 149;

    /**
     * Where {@link #askPx4()} starts, from the message's start.
     */
    public static final int ASK_PX_4_OFFSET = 153;

    /**
     * The decimal places of {@link #askPx4()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_4_DECIMALS = 6;

    /**
     * Where {@link #bidOrders5()} starts, from the message's start.
     */
    public static final int BID_ORDERS_5_OFFSET = 161;

    /**
     * Where {@link #bidSize5()} starts, from the message's start.
     */
    public static final int BID_SIZE_5_OFFSET = 163;

    /**
     * Where {@link #bidPx5()} starts, from the message's start.
     */
    public static final int BID_PX_5_OFFSET = 167;

    /**
     * The decimal places of {@link #bidPx5()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_5_DECIMALS = 6;

    /**
     * Where {@link #askOrders5()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_5_OFFSET = 175;

    /**
     * Where {@link #askSize5()} starts, from the message's start.
     */
    public static final int ASK_SIZE_5_OFFSET = 177;

    /**
     * Where {@link #askPx5()} starts, from the message's start.
     */
    public static final int ASK_PX_5_OFFSET = 181;

    /**
     * The decimal places of {@link #askPx5()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_5_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RfqMarketPreTransparencyInformationMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * RFQ identifier
     *
     * @return the value
     */
    public long rfqid() {
        return Codec.getIntLE(buffer, offset + RFQID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * Trading mode
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * Mid price of buying RFQs
     *
     * @return the raw integer, the value times ten to the power of MID_BUY_PRICE_DECIMALS
     */
    public long midBuyPrice() {
        return Codec.getLongLE(buffer, offset + MID_BUY_PRICE_OFFSET);
    }

    /**
     * Mid volume of buying RFQs
     *
     * @return the value
     */
    public long midBuyVolume() {
        return Codec.getIntLE(buffer, offset + MID_BUY_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of buying RFQs
     *
     * @return the value
     */
    public int buyRfQsNumber() {
        return Codec.getShortLE(buffer, offset + BUY_RF_QS_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Mid price of selling RFQs
     *
     * @return the raw integer, the value times ten to the power of MID_SELL_PRICE_DECIMALS
     */
    public long midSellPrice() {
        return Codec.getLongLE(buffer, offset + MID_SELL_PRICE_OFFSET);
    }

    /**
     * Mid volume of selling RFQs
     *
     * @return the value
     */
    public long midSellVolume() {
        return Codec.getIntLE(buffer, offset + MID_SELL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of selling RFQs
     *
     * @return the value
     */
    public int sellRfQsNumber() {
        return Codec.getShortLE(buffer, offset + SELL_RF_QS_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Buy number of orders
     *
     * @return the value
     */
    public int bidOrders1() {
        return Codec.getShortLE(buffer, offset + BID_ORDERS_1_OFFSET) & 0xFFFF;
    }

    /**
     * Buy volume
     *
     * @return the value
     */
    public long bidSize1() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_1_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy price
     *
     * @return the raw integer, the value times ten to the power of BID_PX_1_DECIMALS
     */
    public long bidPx1() {
        return Codec.getLongLE(buffer, offset + BID_PX_1_OFFSET);
    }

    /**
     * Sell number of orders
     *
     * @return the value
     */
    public int askOrders1() {
        return Codec.getShortLE(buffer, offset + ASK_ORDERS_1_OFFSET) & 0xFFFF;
    }

    /**
     * Sell volume
     *
     * @return the value
     */
    public long askSize1() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_1_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sell price
     *
     * @return the raw integer, the value times ten to the power of ASK_PX_1_DECIMALS
     */
    public long askPx1() {
        return Codec.getLongLE(buffer, offset + ASK_PX_1_OFFSET);
    }

    /**
     * Buy number of orders level 2
     *
     * @return the value
     */
    public int bidOrders2() {
        return Codec.getShortLE(buffer, offset + BID_ORDERS_2_OFFSET) & 0xFFFF;
    }

    /**
     * Buy volume level 2
     *
     * @return the value
     */
    public long bidSize2() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy price level 2
     *
     * @return the raw integer, the value times ten to the power of BID_PX_2_DECIMALS
     */
    public long bidPx2() {
        return Codec.getLongLE(buffer, offset + BID_PX_2_OFFSET);
    }

    /**
     * Sell number of orders level 2
     *
     * @return the value
     */
    public int askOrders2() {
        return Codec.getShortLE(buffer, offset + ASK_ORDERS_2_OFFSET) & 0xFFFF;
    }

    /**
     * Sell volume level 2
     *
     * @return the value
     */
    public long askSize2() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sell price level 2
     *
     * @return the raw integer, the value times ten to the power of ASK_PX_2_DECIMALS
     */
    public long askPx2() {
        return Codec.getLongLE(buffer, offset + ASK_PX_2_OFFSET);
    }

    /**
     * Buy number of orders level 3
     *
     * @return the value
     */
    public int bidOrders3() {
        return Codec.getShortLE(buffer, offset + BID_ORDERS_3_OFFSET) & 0xFFFF;
    }

    /**
     * Buy volume level 3
     *
     * @return the value
     */
    public long bidSize3() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_3_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy price level 3
     *
     * @return the raw integer, the value times ten to the power of BID_PX_3_DECIMALS
     */
    public long bidPx3() {
        return Codec.getLongLE(buffer, offset + BID_PX_3_OFFSET);
    }

    /**
     * Sell number of orders level 3
     *
     * @return the value
     */
    public int askOrders3() {
        return Codec.getShortLE(buffer, offset + ASK_ORDERS_3_OFFSET) & 0xFFFF;
    }

    /**
     * Sell volume level 3
     *
     * @return the value
     */
    public long askSize3() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_3_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sell price level 3
     *
     * @return the raw integer, the value times ten to the power of ASK_PX_3_DECIMALS
     */
    public long askPx3() {
        return Codec.getLongLE(buffer, offset + ASK_PX_3_OFFSET);
    }

    /**
     * Buy number of orders level 4
     *
     * @return the value
     */
    public int bidOrders4() {
        return Codec.getShortLE(buffer, offset + BID_ORDERS_4_OFFSET) & 0xFFFF;
    }

    /**
     * Buy volume level 4
     *
     * @return the value
     */
    public long bidSize4() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_4_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy price level 4
     *
     * @return the raw integer, the value times ten to the power of BID_PX_4_DECIMALS
     */
    public long bidPx4() {
        return Codec.getLongLE(buffer, offset + BID_PX_4_OFFSET);
    }

    /**
     * Sell number of orders level 4
     *
     * @return the value
     */
    public int askOrders4() {
        return Codec.getShortLE(buffer, offset + ASK_ORDERS_4_OFFSET) & 0xFFFF;
    }

    /**
     * Sell volume level 4
     *
     * @return the value
     */
    public long askSize4() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_4_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sell price level 4
     *
     * @return the raw integer, the value times ten to the power of ASK_PX_4_DECIMALS
     */
    public long askPx4() {
        return Codec.getLongLE(buffer, offset + ASK_PX_4_OFFSET);
    }

    /**
     * Buy number of orders level 5
     *
     * @return the value
     */
    public int bidOrders5() {
        return Codec.getShortLE(buffer, offset + BID_ORDERS_5_OFFSET) & 0xFFFF;
    }

    /**
     * Buy volume level 5
     *
     * @return the value
     */
    public long bidSize5() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_5_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy price level 5
     *
     * @return the raw integer, the value times ten to the power of BID_PX_5_DECIMALS
     */
    public long bidPx5() {
        return Codec.getLongLE(buffer, offset + BID_PX_5_OFFSET);
    }

    /**
     * Sell number of orders level 5
     *
     * @return the value
     */
    public int askOrders5() {
        return Codec.getShortLE(buffer, offset + ASK_ORDERS_5_OFFSET) & 0xFFFF;
    }

    /**
     * Sell volume level 5
     *
     * @return the value
     */
    public long askSize5() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_5_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sell price level 5
     *
     * @return the raw integer, the value times ten to the power of ASK_PX_5_DECIMALS
     */
    public long askPx5() {
        return Codec.getLongLE(buffer, offset + ASK_PX_5_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", rfqid=").append(rfqid());
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", midBuyPrice=").append(midBuyPrice());
        builder.append(", midBuyVolume=").append(midBuyVolume());
        builder.append(", buyRfQsNumber=").append(buyRfQsNumber());
        builder.append(", midSellPrice=").append(midSellPrice());
        builder.append(", midSellVolume=").append(midSellVolume());
        builder.append(", sellRfQsNumber=").append(sellRfQsNumber());
        builder.append(", bidOrders1=").append(bidOrders1());
        builder.append(", bidSize1=").append(bidSize1());
        builder.append(", bidPx1=").append(bidPx1());
        builder.append(", askOrders1=").append(askOrders1());
        builder.append(", askSize1=").append(askSize1());
        builder.append(", askPx1=").append(askPx1());
        builder.append(", bidOrders2=").append(bidOrders2());
        builder.append(", bidSize2=").append(bidSize2());
        builder.append(", bidPx2=").append(bidPx2());
        builder.append(", askOrders2=").append(askOrders2());
        builder.append(", askSize2=").append(askSize2());
        builder.append(", askPx2=").append(askPx2());
        builder.append(", bidOrders3=").append(bidOrders3());
        builder.append(", bidSize3=").append(bidSize3());
        builder.append(", bidPx3=").append(bidPx3());
        builder.append(", askOrders3=").append(askOrders3());
        builder.append(", askSize3=").append(askSize3());
        builder.append(", askPx3=").append(askPx3());
        builder.append(", bidOrders4=").append(bidOrders4());
        builder.append(", bidSize4=").append(bidSize4());
        builder.append(", bidPx4=").append(bidPx4());
        builder.append(", askOrders4=").append(askOrders4());
        builder.append(", askSize4=").append(askSize4());
        builder.append(", askPx4=").append(askPx4());
        builder.append(", bidOrders5=").append(bidOrders5());
        builder.append(", bidSize5=").append(bidSize5());
        builder.append(", bidPx5=").append(bidPx5());
        builder.append(", askOrders5=").append(askOrders5());
        builder.append(", askSize5=").append(askSize5());
        builder.append(", askPx5=").append(askPx5());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
