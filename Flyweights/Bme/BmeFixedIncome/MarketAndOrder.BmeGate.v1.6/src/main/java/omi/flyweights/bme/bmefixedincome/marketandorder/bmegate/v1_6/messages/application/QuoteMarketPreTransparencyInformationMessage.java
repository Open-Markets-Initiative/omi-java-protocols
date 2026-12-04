package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the QuoteMarketPreTransparencyInformationMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Used by the Server to communicate information about active quotes. In a session, a Quote is univoquely identified by its two orders: SecurityCode and SecondaryOrderID (buy order) and SecondaryOrderID2 (sell order)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteMarketPreTransparencyInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Market Pre Transparency Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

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
     * Where {@link #priority()} starts, from the message's start.
     */
    public static final int PRIORITY_OFFSET = 24;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 36;

    /**
     * Where {@link #altPrice()} starts, from the message's start.
     */
    public static final int ALT_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #altPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ALT_PRICE_DECIMALS = 6;

    /**
     * Where {@link #priority2()} starts, from the message's start.
     */
    public static final int PRIORITY_2_OFFSET = 48;

    /**
     * Where {@link #price2()} starts, from the message's start.
     */
    public static final int PRICE_2_OFFSET = 52;

    /**
     * The decimal places of {@link #price2()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_2_DECIMALS = 6;

    /**
     * Where {@link #displayQty2()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_2_OFFSET = 60;

    /**
     * Where {@link #altPrice2()} starts, from the message's start.
     */
    public static final int ALT_PRICE_2_OFFSET = 64;

    /**
     * The decimal places of {@link #altPrice2()}: its raw integer is the value times ten to this power.
     */
    public static final int ALT_PRICE_2_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteMarketPreTransparencyInformationMessage() {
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
     * Priority
     *
     * @return the value
     */
    public long priority() {
        return Codec.getIntLE(buffer, offset + PRIORITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Visible pending volume
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Yield or percent of par
     *
     * @return the raw integer, the value times ten to the power of ALT_PRICE_DECIMALS
     */
    public long altPrice() {
        return Codec.getLongLE(buffer, offset + ALT_PRICE_OFFSET);
    }

    /**
     * Priority
     *
     * @return the value
     */
    public long priority2() {
        return Codec.getIntLE(buffer, offset + PRIORITY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_2_DECIMALS
     */
    public long price2() {
        return Codec.getLongLE(buffer, offset + PRICE_2_OFFSET);
    }

    /**
     * Visible pending volume
     *
     * @return the value
     */
    public long displayQty2() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Yield or percent of par
     *
     * @return the raw integer, the value times ten to the power of ALT_PRICE_2_DECIMALS
     */
    public long altPrice2() {
        return Codec.getLongLE(buffer, offset + ALT_PRICE_2_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", secondaryOrderId=").append(secondaryOrderId());
        builder.append(", secondaryOrderId2=").append(secondaryOrderId2());
        builder.append(", priority=").append(priority());
        builder.append(", price=").append(price());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", altPrice=").append(altPrice());
        builder.append(", priority2=").append(priority2());
        builder.append(", price2=").append(price2());
        builder.append(", displayQty2=").append(displayQty2());
        builder.append(", altPrice2=").append(altPrice2());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
