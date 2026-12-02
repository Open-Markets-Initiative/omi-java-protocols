package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.RetailFlag;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.Side;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the OrderMarketPreTransparencyInformationMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Used by the Server to communicate information about all active visible orders. During a session, any order is uniquely identified by the SecondaryOrderID
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMarketPreTransparencyInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Market Pre Transparency Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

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
     * Where {@link #entryDate()} starts, from the message's start.
     */
    public static final int ENTRY_DATE_OFFSET = 20;

    /**
     * Where {@link #retailFlag()} starts, from the message's start.
     */
    public static final int RETAIL_FLAG_OFFSET = 24;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 25;

    /**
     * Where {@link #priority()} starts, from the message's start.
     */
    public static final int PRIORITY_OFFSET = 26;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 38;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMarketPreTransparencyInformationMessage() {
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
     * System order entry date (when System Order Number was assigned)
     *
     * @return the value
     */
    public int entryDate() {
        return Codec.getIntLE(buffer, offset + ENTRY_DATE_OFFSET);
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

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", secondaryOrderId=").append(secondaryOrderId());
        builder.append(", entryDate=").append(entryDate());
        RetailFlag retailFlag = retailFlag();
        if (retailFlag == null) {
            builder.append(", retailFlag=").append(retailFlagRaw());
        }
        else {
            builder.append(", retailFlag=").append(retailFlag.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", priority=").append(priority());
        builder.append(", price=").append(price());
        builder.append(", displayQty=").append(displayQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
