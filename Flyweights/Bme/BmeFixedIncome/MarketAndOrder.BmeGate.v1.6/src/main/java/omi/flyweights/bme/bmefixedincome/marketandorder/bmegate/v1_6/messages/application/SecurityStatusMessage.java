package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.NonAvailabilityReason;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.SecurityTradingStatus;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.StaticRangeType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the SecurityStatusMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the server to inform on the status of one security
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 59;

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
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 24;

    /**
     * Where {@link #nonAvailabilityReason()} starts, from the message's start.
     */
    public static final int NON_AVAILABILITY_REASON_OFFSET = 25;

    /**
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 6;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 6;

    /**
     * Where {@link #staticRangeType()} starts, from the message's start.
     */
    public static final int STATIC_RANGE_TYPE_OFFSET = 42;

    /**
     * Where {@link #orderStaticRange()} starts, from the message's start.
     */
    public static final int ORDER_STATIC_RANGE_OFFSET = 43;

    /**
     * The decimal places of {@link #orderStaticRange()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_STATIC_RANGE_DECIMALS = 6;

    /**
     * Where {@link #blockStaticRange()} starts, from the message's start.
     */
    public static final int BLOCK_STATIC_RANGE_OFFSET = 51;

    /**
     * The decimal places of {@link #blockStaticRange()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_STATIC_RANGE_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityStatusMessage() {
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
     * Reference price
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Security Trading Status
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * Security Trading Status
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reason security halted
     *
     * @return the value, or null when the protocol declares none for {@link #nonAvailabilityReasonRaw()}
     */
    public NonAvailabilityReason nonAvailabilityReason() {
        return NonAvailabilityReason.get(nonAvailabilityReasonRaw());
    }

    /**
     * Reason security halted
     *
     * @return the value as it was sent
     */
    public short nonAvailabilityReasonRaw() {
        return (short) (buffer.getByte(offset + NON_AVAILABILITY_REASON_OFFSET) & 0xFF);
    }

    /**
     * High limit price
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_DECIMALS
     */
    public long highLimitPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_OFFSET);
    }

    /**
     * Low limit price
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_DECIMALS
     */
    public long lowLimitPrice() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PRICE_OFFSET);
    }

    /**
     * Static range type
     *
     * @return the value, or null when the protocol declares none for {@link #staticRangeTypeRaw()}
     */
    public StaticRangeType staticRangeType() {
        return StaticRangeType.get(staticRangeTypeRaw());
    }

    /**
     * Static range type
     *
     * @return the value as it was sent
     */
    public char staticRangeTypeRaw() {
        return (char) (buffer.getByte(offset + STATIC_RANGE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Percentage of static range
     *
     * @return the raw integer, the value times ten to the power of ORDER_STATIC_RANGE_DECIMALS
     */
    public long orderStaticRange() {
        return Codec.getLongLE(buffer, offset + ORDER_STATIC_RANGE_OFFSET);
    }

    /**
     * Static range for parametrised blocks
     *
     * @return the raw integer, the value times ten to the power of BLOCK_STATIC_RANGE_DECIMALS
     */
    public long blockStaticRange() {
        return Codec.getLongLE(buffer, offset + BLOCK_STATIC_RANGE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", referencePrice=").append(referencePrice());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        NonAvailabilityReason nonAvailabilityReason = nonAvailabilityReason();
        if (nonAvailabilityReason == null) {
            builder.append(", nonAvailabilityReason=").append(nonAvailabilityReasonRaw());
        }
        else {
            builder.append(", nonAvailabilityReason=").append(nonAvailabilityReason.name());
        }
        builder.append(", highLimitPrice=").append(highLimitPrice());
        builder.append(", lowLimitPrice=").append(lowLimitPrice());
        StaticRangeType staticRangeType = staticRangeType();
        if (staticRangeType == null) {
            builder.append(", staticRangeType=").append(staticRangeTypeRaw());
        }
        else {
            builder.append(", staticRangeType=").append(staticRangeType.name());
        }
        builder.append(", orderStaticRange=").append(orderStaticRange());
        builder.append(", blockStaticRange=").append(blockStaticRange());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
