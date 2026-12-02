package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.RetailFlag;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the QuoteCancellationMarketMemberMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Used by the Server to communicate information about quote cancellation. The same message is used in Full-Depth data feeds (for quote cancellations of any user), in the Order Entry Server (for cancellations of user quotes) and in the Market &amp; Order Server (for quote cancellations of any user)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteCancellationMarketMemberMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Cancellation Market Member Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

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
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #secondaryOrderId2()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_2_OFFSET = 20;

    /**
     * Where {@link #retailFlag()} starts, from the message's start.
     */
    public static final int RETAIL_FLAG_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteCancellationMarketMemberMessage() {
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
     * System Order Number
     *
     * @return the value
     */
    public long secondaryOrderId() {
        return Codec.getIntLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * System Order Number
     *
     * @return the value
     */
    public long secondaryOrderId2() {
        return Codec.getIntLE(buffer, offset + SECONDARY_ORDER_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order/Quote only for retailers
     *
     * @return the value, or null when the protocol declares none for {@link #retailFlagRaw()}
     */
    public RetailFlag retailFlag() {
        return RetailFlag.get(retailFlagRaw());
    }

    /**
     * Order/Quote only for retailers
     *
     * @return the value as it was sent
     */
    public short retailFlagRaw() {
        return (short) (buffer.getByte(offset + RETAIL_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", secondaryOrderId=").append(secondaryOrderId());
        builder.append(", secondaryOrderId2=").append(secondaryOrderId2());
        RetailFlag retailFlag = retailFlag();
        if (retailFlag == null) {
            builder.append(", retailFlag=").append(retailFlagRaw());
        }
        else {
            builder.append(", retailFlag=").append(retailFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
