package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.RetailClAskFlag;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.RetailClBidFlag;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the TopOfBookMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Used by the UDP Servers to communicate Top-of-book price information during auctions. When there is an indicative match price, the fields BidPx1 and AskPx1 will have the same value
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopOfBookMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Of Book Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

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
     * Where {@link #bidOrders()} starts, from the message's start.
     */
    public static final int BID_ORDERS_OFFSET = 16;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 18;

    /**
     * Where {@link #bidPx()} starts, from the message's start.
     */
    public static final int BID_PX_OFFSET = 22;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 6;

    /**
     * Where {@link #retailClBidFlag()} starts, from the message's start.
     */
    public static final int RETAIL_CL_BID_FLAG_OFFSET = 30;

    /**
     * Where {@link #askOrders()} starts, from the message's start.
     */
    public static final int ASK_ORDERS_OFFSET = 31;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 33;

    /**
     * Where {@link #askPx()} starts, from the message's start.
     */
    public static final int ASK_PX_OFFSET = 37;

    /**
     * The decimal places of {@link #askPx()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PX_DECIMALS = 6;

    /**
     * Where {@link #retailClAskFlag()} starts, from the message's start.
     */
    public static final int RETAIL_CL_ASK_FLAG_OFFSET = 45;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopOfBookMessage() {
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
    public int bidOrders() {
        return Codec.getShortLE(buffer, offset + BID_ORDERS_OFFSET) & 0xFFFF;
    }

    /**
     * Buy volume
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy price
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClBidFlagRaw()}
     */
    public RetailClBidFlag retailClBidFlag() {
        return RetailClBidFlag.get(retailClBidFlagRaw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClBidFlagRaw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_BID_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Sell number of orders
     *
     * @return the value
     */
    public int askOrders() {
        return Codec.getShortLE(buffer, offset + ASK_ORDERS_OFFSET) & 0xFFFF;
    }

    /**
     * Sell volume
     *
     * @return the value
     */
    public long askSize() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sell price
     *
     * @return the raw integer, the value times ten to the power of ASK_PX_DECIMALS
     */
    public long askPx() {
        return Codec.getLongLE(buffer, offset + ASK_PX_OFFSET);
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value, or null when the protocol declares none for {@link #retailClAskFlagRaw()}
     */
    public RetailClAskFlag retailClAskFlag() {
        return RetailClAskFlag.get(retailClAskFlagRaw());
    }

    /**
     * The price is retail or has part of retail
     *
     * @return the value as it was sent
     */
    public short retailClAskFlagRaw() {
        return (short) (buffer.getByte(offset + RETAIL_CL_ASK_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", bidOrders=").append(bidOrders());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", bidPx=").append(bidPx());
        RetailClBidFlag retailClBidFlag = retailClBidFlag();
        if (retailClBidFlag == null) {
            builder.append(", retailClBidFlag=").append(retailClBidFlagRaw());
        }
        else {
            builder.append(", retailClBidFlag=").append(retailClBidFlag.name());
        }
        builder.append(", askOrders=").append(askOrders());
        builder.append(", askSize=").append(askSize());
        builder.append(", askPx=").append(askPx());
        RetailClAskFlag retailClAskFlag = retailClAskFlag();
        if (retailClAskFlag == null) {
            builder.append(", retailClAskFlag=").append(retailClAskFlagRaw());
        }
        else {
            builder.append(", retailClAskFlag=").append(retailClAskFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
