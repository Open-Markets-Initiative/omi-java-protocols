package omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application;

import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Codec;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Flyweight;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Message;

/**
 * Represents the SpreadContractInformationMessage message from the MtbtNdal protocol.
 *
 * <p>
 * Information about the spread contracts valid in the NSE IX market, sent on Stream Id no. 99.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpreadContractInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spread Contract Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #contractStreamId()} starts, from the message's start.
     */
    public static final int CONTRACT_STREAM_ID_OFFSET = 8;

    /**
     * Where {@link #token1()} starts, from the message's start.
     */
    public static final int TOKEN_1_OFFSET = 10;

    /**
     * Where {@link #token2()} starts, from the message's start.
     */
    public static final int TOKEN_2_OFFSET = 14;

    /**
     * Where {@link #dayLowPriceDiffRange()} starts, from the message's start.
     */
    public static final int DAY_LOW_PRICE_DIFF_RANGE_OFFSET = 18;

    /**
     * The decimal places of {@link #dayLowPriceDiffRange()}: its raw integer is the value times ten to this power.
     */
    public static final int DAY_LOW_PRICE_DIFF_RANGE_DECIMALS = 4;

    /**
     * Where {@link #dayHighPriceDiffRange()} starts, from the message's start.
     */
    public static final int DAY_HIGH_PRICE_DIFF_RANGE_OFFSET = 22;

    /**
     * The decimal places of {@link #dayHighPriceDiffRange()}: its raw integer is the value times ten to this power.
     */
    public static final int DAY_HIGH_PRICE_DIFF_RANGE_DECIMALS = 4;

    /**
     * Where {@link #operatingRangeLowPriceDiffRange()} starts, from the message's start.
     */
    public static final int OPERATING_RANGE_LOW_PRICE_DIFF_RANGE_OFFSET = 26;

    /**
     * The decimal places of {@link #operatingRangeLowPriceDiffRange()}: its raw integer is the value times ten to this power.
     */
    public static final int OPERATING_RANGE_LOW_PRICE_DIFF_RANGE_DECIMALS = 4;

    /**
     * Where {@link #operatingRangeHighPriceDiffRange()} starts, from the message's start.
     */
    public static final int OPERATING_RANGE_HIGH_PRICE_DIFF_RANGE_OFFSET = 30;

    /**
     * The decimal places of {@link #operatingRangeHighPriceDiffRange()}: its raw integer is the value times ten to this power.
     */
    public static final int OPERATING_RANGE_HIGH_PRICE_DIFF_RANGE_DECIMALS = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpreadContractInformationMessage() {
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
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Availability of this contract on a particular stream
     *
     * @return the value
     */
    public short contractStreamId() {
        return Codec.getShortLE(buffer, offset + CONTRACT_STREAM_ID_OFFSET);
    }

    /**
     * Token No. of First Spread Contract
     *
     * @return the value
     */
    public int token1() {
        return Codec.getIntLE(buffer, offset + TOKEN_1_OFFSET);
    }

    /**
     * Token No. of Second Spread Contract
     *
     * @return the value
     */
    public int token2() {
        return Codec.getIntLE(buffer, offset + TOKEN_2_OFFSET);
    }

    /**
     * Day low price difference range for the combination, which may be changed intraday; divided by 10000 to get the actual price
     *
     * @return the raw integer, the value times ten to the power of DAY_LOW_PRICE_DIFF_RANGE_DECIMALS
     */
    public int dayLowPriceDiffRange() {
        return Codec.getIntLE(buffer, offset + DAY_LOW_PRICE_DIFF_RANGE_OFFSET);
    }

    /**
     * Day high price difference range for the combination, which may be changed intraday; divided by 10000 to get the actual price
     *
     * @return the raw integer, the value times ten to the power of DAY_HIGH_PRICE_DIFF_RANGE_DECIMALS
     */
    public int dayHighPriceDiffRange() {
        return Codec.getIntLE(buffer, offset + DAY_HIGH_PRICE_DIFF_RANGE_OFFSET);
    }

    /**
     * Minimum price difference at which the spread order could be placed without being rejected by the system, which may be changed intraday and flexed; divided by 10000 to get the actual price
     *
     * @return the raw integer, the value times ten to the power of OPERATING_RANGE_LOW_PRICE_DIFF_RANGE_DECIMALS
     */
    public int operatingRangeLowPriceDiffRange() {
        return Codec.getIntLE(buffer, offset + OPERATING_RANGE_LOW_PRICE_DIFF_RANGE_OFFSET);
    }

    /**
     * Maximum price difference at which the spread order could be placed without being rejected by the system, which may be changed intraday and flexed; divided by 10000 to get the actual price
     *
     * @return the raw integer, the value times ten to the power of OPERATING_RANGE_HIGH_PRICE_DIFF_RANGE_DECIMALS
     */
    public int operatingRangeHighPriceDiffRange() {
        return Codec.getIntLE(buffer, offset + OPERATING_RANGE_HIGH_PRICE_DIFF_RANGE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", contractStreamId=").append(contractStreamId());
        builder.append(", token1=").append(token1());
        builder.append(", token2=").append(token2());
        builder.append(", dayLowPriceDiffRange=").append(dayLowPriceDiffRange());
        builder.append(", dayHighPriceDiffRange=").append(dayHighPriceDiffRange());
        builder.append(", operatingRangeLowPriceDiffRange=").append(operatingRangeLowPriceDiffRange());
        builder.append(", operatingRangeHighPriceDiffRange=").append(operatingRangeHighPriceDiffRange());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
