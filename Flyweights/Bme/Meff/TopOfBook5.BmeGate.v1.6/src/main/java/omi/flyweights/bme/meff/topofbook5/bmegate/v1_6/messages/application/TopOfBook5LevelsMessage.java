package omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.messages.application;

import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums.RetailClAskFlag;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums.RetailClAskFlag2;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums.RetailClAskFlag3;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums.RetailClAskFlag4;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums.RetailClAskFlag5;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums.RetailClBidFlag;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums.RetailClBidFlag2;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums.RetailClBidFlag3;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums.RetailClBidFlag4;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.enums.RetailClBidFlag5;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.meff.topofbook5.bmegate.v1_6.types.Message;

/**
 * Represents the TopOfBook5LevelsMessage message from the TopOfBook5 protocol.
 *
 * <p>
 * Used by the UDP 5 level top-of-book Servers to communicate Top-of-book price information during open market. During auctions, only the first level is shown, and therefore this message is not published, and the message Top-of-book (Msg Type = 0x82) is used instead
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopOfBook5LevelsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Of Book 5 Levels Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 166;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 4;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 8;

    /**
     * Where {@link #bidOrders1()} starts, from the message's start.
     */
    public static final int BID_ORDERS_1_OFFSET = 16;

    /**
     * Where {@link #bidSize1()} starts, from the message's start.
     */
    public static final int BID_SIZE_1_OFFSET = 18;

    /**
     * Where {@link #bidPx1()} starts, from the message's start.
     */
    public static final int BID_PX_1_OFFSET = 22;

    /**
     * The decimal places of {@link #bidPx1()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_1_DECIMALS = 6;

    /**
     * Where {@link #retailClBidFlag1()} starts, from the message's start.
     */
    public static final int RETAIL_CL_BID_FLAG_1_OFFSET = 30;

    /**
     * Where {@link #askOrders1()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_1_OFFSET = 31;

    /**
     * Where {@link #askSize1()} starts, from the message's start.
     */
    public static final int ASK_SIZE_1_OFFSET = 33;

    /**
     * Where {@link #askPx1()} starts, from the message's start.
     */
    public static final int ASK_PX_1_OFFSET = 37;

    /**
     * The decimal places of {@link #askPx1()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_1_DECIMALS = 6;

    /**
     * Where {@link #retailClAskFlag1()} starts, from the message's start.
     */
    public static final int RETAIL_CL_ASK_FLAG_1_OFFSET = 45;

    /**
     * Where {@link #bidOrders2()} starts, from the message's start.
     */
    public static final int BID_ORDERS_2_OFFSET = 46;

    /**
     * Where {@link #bidSize2()} starts, from the message's start.
     */
    public static final int BID_SIZE_2_OFFSET = 48;

    /**
     * Where {@link #bidPx2()} starts, from the message's start.
     */
    public static final int BID_PX_2_OFFSET = 52;

    /**
     * The decimal places of {@link #bidPx2()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_2_DECIMALS = 6;

    /**
     * Where {@link #retailClBidFlag2()} starts, from the message's start.
     */
    public static final int RETAIL_CL_BID_FLAG_2_OFFSET = 60;

    /**
     * Where {@link #askOrders2()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_2_OFFSET = 61;

    /**
     * Where {@link #askSize2()} starts, from the message's start.
     */
    public static final int ASK_SIZE_2_OFFSET = 63;

    /**
     * Where {@link #askPx2()} starts, from the message's start.
     */
    public static final int ASK_PX_2_OFFSET = 67;

    /**
     * The decimal places of {@link #askPx2()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_2_DECIMALS = 6;

    /**
     * Where {@link #retailClAskFlag2()} starts, from the message's start.
     */
    public static final int RETAIL_CL_ASK_FLAG_2_OFFSET = 75;

    /**
     * Where {@link #bidOrders3()} starts, from the message's start.
     */
    public static final int BID_ORDERS_3_OFFSET = 76;

    /**
     * Where {@link #bidSize3()} starts, from the message's start.
     */
    public static final int BID_SIZE_3_OFFSET = 78;

    /**
     * Where {@link #bidPx3()} starts, from the message's start.
     */
    public static final int BID_PX_3_OFFSET = 82;

    /**
     * The decimal places of {@link #bidPx3()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_3_DECIMALS = 6;

    /**
     * Where {@link #retailClBidFlag3()} starts, from the message's start.
     */
    public static final int RETAIL_CL_BID_FLAG_3_OFFSET = 90;

    /**
     * Where {@link #askOrders3()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_3_OFFSET = 91;

    /**
     * Where {@link #askSize3()} starts, from the message's start.
     */
    public static final int ASK_SIZE_3_OFFSET = 93;

    /**
     * Where {@link #askPx3()} starts, from the message's start.
     */
    public static final int ASK_PX_3_OFFSET = 97;

    /**
     * The decimal places of {@link #askPx3()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_3_DECIMALS = 6;

    /**
     * Where {@link #retailClAskFlag3()} starts, from the message's start.
     */
    public static final int RETAIL_CL_ASK_FLAG_3_OFFSET = 105;

    /**
     * Where {@link #bidOrders4()} starts, from the message's start.
     */
    public static final int BID_ORDERS_4_OFFSET = 106;

    /**
     * Where {@link #bidSize4()} starts, from the message's start.
     */
    public static final int BID_SIZE_4_OFFSET = 108;

    /**
     * Where {@link #bidPx4()} starts, from the message's start.
     */
    public static final int BID_PX_4_OFFSET = 112;

    /**
     * The decimal places of {@link #bidPx4()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_4_DECIMALS = 6;

    /**
     * Where {@link #retailClBidFlag4()} starts, from the message's start.
     */
    public static final int RETAIL_CL_BID_FLAG_4_OFFSET = 120;

    /**
     * Where {@link #askOrders4()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_4_OFFSET = 121;

    /**
     * Where {@link #askSize4()} starts, from the message's start.
     */
    public static final int ASK_SIZE_4_OFFSET = 123;

    /**
     * Where {@link #askPx4()} starts, from the message's start.
     */
    public static final int ASK_PX_4_OFFSET = 127;

    /**
     * The decimal places of {@link #askPx4()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_4_DECIMALS = 6;

    /**
     * Where {@link #retailClAskFlag4()} starts, from the message's start.
     */
    public static final int RETAIL_CL_ASK_FLAG_4_OFFSET = 135;

    /**
     * Where {@link #bidOrders5()} starts, from the message's start.
     */
    public static final int BID_ORDERS_5_OFFSET = 136;

    /**
     * Where {@link #bidSize5()} starts, from the message's start.
     */
    public static final int BID_SIZE_5_OFFSET = 138;

    /**
     * Where {@link #bidPx5()} starts, from the message's start.
     */
    public static final int BID_PX_5_OFFSET = 142;

    /**
     * The decimal places of {@link #bidPx5()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_5_DECIMALS = 6;

    /**
     * Where {@link #retailClBidFlag5()} starts, from the message's start.
     */
    public static final int RETAIL_CL_BID_FLAG_5_OFFSET = 150;

    /**
     * Where {@link #askOrders5()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_5_OFFSET = 151;

    /**
     * Where {@link #askSize5()} starts, from the message's start.
     */
    public static final int ASK_SIZE_5_OFFSET = 153;

    /**
     * Where {@link #askPx5()} starts, from the message's start.
     */
    public static final int ASK_PX_5_OFFSET = 157;

    /**
     * The decimal places of {@link #askPx5()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_5_DECIMALS = 6;

    /**
     * Where {@link #retailClAskFlag5()} starts, from the message's start.
     */
    public static final int RETAIL_CL_ASK_FLAG_5_OFFSET = 165;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopOfBook5LevelsMessage() {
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
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClBidFlag1Raw()}
     */
    public RetailClBidFlag retailClBidFlag1() {
        return RetailClBidFlag.get(retailClBidFlag1Raw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClBidFlag1Raw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_BID_FLAG_1_OFFSET) & 0xFF);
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
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClAskFlag1Raw()}
     */
    public RetailClAskFlag retailClAskFlag1() {
        return RetailClAskFlag.get(retailClAskFlag1Raw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClAskFlag1Raw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_ASK_FLAG_1_OFFSET) & 0xFF);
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
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClBidFlag2Raw()}
     */
    public RetailClBidFlag2 retailClBidFlag2() {
        return RetailClBidFlag2.get(retailClBidFlag2Raw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClBidFlag2Raw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_BID_FLAG_2_OFFSET) & 0xFF);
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
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClAskFlag2Raw()}
     */
    public RetailClAskFlag2 retailClAskFlag2() {
        return RetailClAskFlag2.get(retailClAskFlag2Raw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClAskFlag2Raw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_ASK_FLAG_2_OFFSET) & 0xFF);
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
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClBidFlag3Raw()}
     */
    public RetailClBidFlag3 retailClBidFlag3() {
        return RetailClBidFlag3.get(retailClBidFlag3Raw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClBidFlag3Raw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_BID_FLAG_3_OFFSET) & 0xFF);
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
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClAskFlag3Raw()}
     */
    public RetailClAskFlag3 retailClAskFlag3() {
        return RetailClAskFlag3.get(retailClAskFlag3Raw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClAskFlag3Raw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_ASK_FLAG_3_OFFSET) & 0xFF);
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
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClBidFlag4Raw()}
     */
    public RetailClBidFlag4 retailClBidFlag4() {
        return RetailClBidFlag4.get(retailClBidFlag4Raw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClBidFlag4Raw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_BID_FLAG_4_OFFSET) & 0xFF);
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
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClAskFlag4Raw()}
     */
    public RetailClAskFlag4 retailClAskFlag4() {
        return RetailClAskFlag4.get(retailClAskFlag4Raw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClAskFlag4Raw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_ASK_FLAG_4_OFFSET) & 0xFF);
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
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClBidFlag5Raw()}
     */
    public RetailClBidFlag5 retailClBidFlag5() {
        return RetailClBidFlag5.get(retailClBidFlag5Raw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClBidFlag5Raw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_BID_FLAG_5_OFFSET) & 0xFF);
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

    /**
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClAskFlag5Raw()}
     */
    public RetailClAskFlag5 retailClAskFlag5() {
        return RetailClAskFlag5.get(retailClAskFlag5Raw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClAskFlag5Raw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_ASK_FLAG_5_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", bidOrders1=").append(bidOrders1());
        builder.append(", bidSize1=").append(bidSize1());
        builder.append(", bidPx1=").append(bidPx1());
        RetailClBidFlag retailClBidFlag1 = retailClBidFlag1();
        if (retailClBidFlag1 == null) {
            builder.append(", retailClBidFlag1=").append(retailClBidFlag1Raw());
        }
        else {
            builder.append(", retailClBidFlag1=").append(retailClBidFlag1.name());
        }
        builder.append(", askOrders1=").append(askOrders1());
        builder.append(", askSize1=").append(askSize1());
        builder.append(", askPx1=").append(askPx1());
        RetailClAskFlag retailClAskFlag1 = retailClAskFlag1();
        if (retailClAskFlag1 == null) {
            builder.append(", retailClAskFlag1=").append(retailClAskFlag1Raw());
        }
        else {
            builder.append(", retailClAskFlag1=").append(retailClAskFlag1.name());
        }
        builder.append(", bidOrders2=").append(bidOrders2());
        builder.append(", bidSize2=").append(bidSize2());
        builder.append(", bidPx2=").append(bidPx2());
        RetailClBidFlag2 retailClBidFlag2 = retailClBidFlag2();
        if (retailClBidFlag2 == null) {
            builder.append(", retailClBidFlag2=").append(retailClBidFlag2Raw());
        }
        else {
            builder.append(", retailClBidFlag2=").append(retailClBidFlag2.name());
        }
        builder.append(", askOrders2=").append(askOrders2());
        builder.append(", askSize2=").append(askSize2());
        builder.append(", askPx2=").append(askPx2());
        RetailClAskFlag2 retailClAskFlag2 = retailClAskFlag2();
        if (retailClAskFlag2 == null) {
            builder.append(", retailClAskFlag2=").append(retailClAskFlag2Raw());
        }
        else {
            builder.append(", retailClAskFlag2=").append(retailClAskFlag2.name());
        }
        builder.append(", bidOrders3=").append(bidOrders3());
        builder.append(", bidSize3=").append(bidSize3());
        builder.append(", bidPx3=").append(bidPx3());
        RetailClBidFlag3 retailClBidFlag3 = retailClBidFlag3();
        if (retailClBidFlag3 == null) {
            builder.append(", retailClBidFlag3=").append(retailClBidFlag3Raw());
        }
        else {
            builder.append(", retailClBidFlag3=").append(retailClBidFlag3.name());
        }
        builder.append(", askOrders3=").append(askOrders3());
        builder.append(", askSize3=").append(askSize3());
        builder.append(", askPx3=").append(askPx3());
        RetailClAskFlag3 retailClAskFlag3 = retailClAskFlag3();
        if (retailClAskFlag3 == null) {
            builder.append(", retailClAskFlag3=").append(retailClAskFlag3Raw());
        }
        else {
            builder.append(", retailClAskFlag3=").append(retailClAskFlag3.name());
        }
        builder.append(", bidOrders4=").append(bidOrders4());
        builder.append(", bidSize4=").append(bidSize4());
        builder.append(", bidPx4=").append(bidPx4());
        RetailClBidFlag4 retailClBidFlag4 = retailClBidFlag4();
        if (retailClBidFlag4 == null) {
            builder.append(", retailClBidFlag4=").append(retailClBidFlag4Raw());
        }
        else {
            builder.append(", retailClBidFlag4=").append(retailClBidFlag4.name());
        }
        builder.append(", askOrders4=").append(askOrders4());
        builder.append(", askSize4=").append(askSize4());
        builder.append(", askPx4=").append(askPx4());
        RetailClAskFlag4 retailClAskFlag4 = retailClAskFlag4();
        if (retailClAskFlag4 == null) {
            builder.append(", retailClAskFlag4=").append(retailClAskFlag4Raw());
        }
        else {
            builder.append(", retailClAskFlag4=").append(retailClAskFlag4.name());
        }
        builder.append(", bidOrders5=").append(bidOrders5());
        builder.append(", bidSize5=").append(bidSize5());
        builder.append(", bidPx5=").append(bidPx5());
        RetailClBidFlag5 retailClBidFlag5 = retailClBidFlag5();
        if (retailClBidFlag5 == null) {
            builder.append(", retailClBidFlag5=").append(retailClBidFlag5Raw());
        }
        else {
            builder.append(", retailClBidFlag5=").append(retailClBidFlag5.name());
        }
        builder.append(", askOrders5=").append(askOrders5());
        builder.append(", askSize5=").append(askSize5());
        builder.append(", askPx5=").append(askPx5());
        RetailClAskFlag5 retailClAskFlag5 = retailClAskFlag5();
        if (retailClAskFlag5 == null) {
            builder.append(", retailClAskFlag5=").append(retailClAskFlag5Raw());
        }
        else {
            builder.append(", retailClAskFlag5=").append(retailClAskFlag5.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
