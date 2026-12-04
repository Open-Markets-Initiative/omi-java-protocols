package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.Status;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;

/**
 * Represents the OptionOpeningPriceMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * This message is used to disseminate the Opening Price on an Option instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionOpeningPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Option Opening Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 4;

    /**
     * Where {@link #openingPriceBitField()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_BIT_FIELD_OFFSET = 5;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #openingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bidSizeLong()} starts, from the message's start.
     */
    public static final int BID_SIZE_LONG_OFFSET = 16;

    /**
     * Where {@link #publicCustomerBidSize()} starts, from the message's start.
     */
    public static final int PUBLIC_CUSTOMER_BID_SIZE_OFFSET = 20;

    /**
     * Where {@link #marketOnOpeningBidSize()} starts, from the message's start.
     */
    public static final int MARKET_ON_OPENING_BID_SIZE_OFFSET = 24;

    /**
     * Where {@link #totalNumberOfBidOrders()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_BID_ORDERS_OFFSET = 28;

    /**
     * Where {@link #askSizeLong()} starts, from the message's start.
     */
    public static final int ASK_SIZE_LONG_OFFSET = 32;

    /**
     * Where {@link #publicCustomerAskSize()} starts, from the message's start.
     */
    public static final int PUBLIC_CUSTOMER_ASK_SIZE_OFFSET = 36;

    /**
     * Where {@link #marketOnOpeningAskSize()} starts, from the message's start.
     */
    public static final int MARKET_ON_OPENING_ASK_SIZE_OFFSET = 40;

    /**
     * Where {@link #totalNumberOfAskOrders()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_ASK_ORDERS_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionOpeningPriceMessage() {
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
     * System-wide unique identifier for the instrument
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return (short) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    /**
     * Opening Price Bit field (58), Bit 0 first
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte openingPriceBitField() {
        return buffer.getByte(offset + OPENING_PRICE_BIT_FIELD_OFFSET);
    }

    /**
     * 1: MOO orders on Bid Side
     *
     * @return bit 0 of {@link #openingPriceBitField()}
     */
    public boolean openingPriceBitFieldMooOrdersOnBidSide() {
        return (openingPriceBitField() & 1L) != 0L;
    }

    /**
     * 1: MOO orders on Ask Side
     *
     * @return bit 1 of {@link #openingPriceBitField()}
     */
    public boolean openingPriceBitFieldMooOrdersOnAskSide() {
        return ((openingPriceBitField() >>> 1) & 1L) != 0L;
    }

    /**
     * 1: Public Customer on Bid Side
     *
     * @return bit 2 of {@link #openingPriceBitField()}
     */
    public boolean openingPriceBitFieldPublicCustomerOnBidSide() {
        return ((openingPriceBitField() >>> 2) & 1L) != 0L;
    }

    /**
     * 1: Public Customer on Ask Side
     *
     * @return bit 3 of {@link #openingPriceBitField()}
     */
    public boolean openingPriceBitFieldPublicCustomerOnAskSide() {
        return ((openingPriceBitField() >>> 3) & 1L) != 0L;
    }

    /**
     * Bit 4-7 Reserved for future use
     *
     * @return bits 4 through 7 of {@link #openingPriceBitField()}
     */
    public int openingPriceBitFieldReserved() {
        return (int) ((openingPriceBitField() >>> 4) & 0xFL);
    }

    /**
     * Opening Price for the above Option Instrument
     *
     * @return the raw integer, the value times ten to the power of OPENING_PRICE_DECIMALS
     */
    public long openingPrice() {
        return Codec.getLongLE(buffer, offset + OPENING_PRICE_OFFSET);
    }

    /**
     * Total Bid Size eligible to trade at the Opening Price
     *
     * @return the value
     */
    public long bidSizeLong() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total Public Customer Bid Size eligible to trade at the Opening Price
     *
     * @return the value
     */
    public long publicCustomerBidSize() {
        return Codec.getIntLE(buffer, offset + PUBLIC_CUSTOMER_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total MOO (Market on Opening) Bid Size eligible to trade at the Opening Price
     *
     * @return the value
     */
    public long marketOnOpeningBidSize() {
        return Codec.getIntLE(buffer, offset + MARKET_ON_OPENING_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total Number of orders on the Bid side eligible to trade at the Opening Price
     *
     * @return the value
     */
    public long totalNumberOfBidOrders() {
        return Codec.getIntLE(buffer, offset + TOTAL_NUMBER_OF_BID_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total Ask Size eligible to trade at the Opening Price
     *
     * @return the value
     */
    public long askSizeLong() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total Public Customer Ask Size eligible to trade at the Opening Price
     *
     * @return the value
     */
    public long publicCustomerAskSize() {
        return Codec.getIntLE(buffer, offset + PUBLIC_CUSTOMER_ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total MOO (Market on Opening) Ask Size eligible to trade at the Opening Price
     *
     * @return the value
     */
    public long marketOnOpeningAskSize() {
        return Codec.getIntLE(buffer, offset + MARKET_ON_OPENING_ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total Number of orders on the Ask side eligible to trade at the Opening Price
     *
     * @return the value
     */
    public long totalNumberOfAskOrders() {
        return Codec.getIntLE(buffer, offset + TOTAL_NUMBER_OF_ASK_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("productId=").append(productId());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        builder.append(", openingPriceBitField=").append(openingPriceBitField());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", bidSizeLong=").append(bidSizeLong());
        builder.append(", publicCustomerBidSize=").append(publicCustomerBidSize());
        builder.append(", marketOnOpeningBidSize=").append(marketOnOpeningBidSize());
        builder.append(", totalNumberOfBidOrders=").append(totalNumberOfBidOrders());
        builder.append(", askSizeLong=").append(askSizeLong());
        builder.append(", publicCustomerAskSize=").append(publicCustomerAskSize());
        builder.append(", marketOnOpeningAskSize=").append(marketOnOpeningAskSize());
        builder.append(", totalNumberOfAskOrders=").append(totalNumberOfAskOrders());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
