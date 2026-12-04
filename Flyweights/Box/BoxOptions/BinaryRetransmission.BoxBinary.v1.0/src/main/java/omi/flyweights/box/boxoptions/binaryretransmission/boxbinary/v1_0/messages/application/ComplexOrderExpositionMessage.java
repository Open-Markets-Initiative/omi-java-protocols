package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.AuctionStatus;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.CustomerIndicator;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.Side;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.Type;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;

/**
 * Represents the ComplexOrderExpositionMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * Complex Order Exposition
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderExpositionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Exposition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #auctionIdOrOrderId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OR_ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #type()} starts, from the message's start.
     */
    public static final int TYPE_OFFSET = 8;

    /**
     * Where {@link #auctionStatus()} starts, from the message's start.
     */
    public static final int AUCTION_STATUS_OFFSET = 9;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 15;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 16;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #sizeLong()} starts, from the message's start.
     */
    public static final int SIZE_LONG_OFFSET = 24;

    /**
     * Where {@link #customerIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_INDICATOR_OFFSET = 28;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 38;

    /**
     * Where {@link #endTime()} starts, from the message's start.
     */
    public static final int END_TIME_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderExpositionMessage() {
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
     * Auction ID: Auction unique sequential number unique per ProductID and per trading day. Order ID: Exposed order unique sequential number unique per ProductID and per trading day.
     *
     * @return the value
     */
    public long auctionIdOrOrderId() {
        return Codec.getIntLE(buffer, offset + AUCTION_ID_OR_ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defined the type of auction or exposition.
     *
     * @return the value, or null when the protocol declares none for {@link #typeRaw()}
     */
    public Type type() {
        return Type.get(typeRaw());
    }

    /**
     * Defined the type of auction or exposition.
     *
     * @return the value as it was sent
     */
    public short typeRaw() {
        return (short) (buffer.getByte(offset + TYPE_OFFSET) & 0xFF);
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the value, or null when the protocol declares none for {@link #auctionStatusRaw()}
     */
    public AuctionStatus auctionStatus() {
        return AuctionStatus.get(auctionStatusRaw());
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the value as it was sent
     */
    public short auctionStatusRaw() {
        return (short) (buffer.getByte(offset + AUCTION_STATUS_OFFSET) & 0xFF);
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
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Best Price of the option or complex order instrument – including Implied or Legging.
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * Number of option (or complex order instrument) contracts represented at that Price.
     *
     * @return the value
     */
    public long sizeLong() {
        return Codec.getIntLE(buffer, offset + SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies if Trade is a Public Customer
     *
     * @return the value, or null when the protocol declares none for {@link #customerIndicatorRaw()}
     */
    public CustomerIndicator customerIndicator() {
        return CustomerIndicator.get(customerIndicatorRaw());
    }

    /**
     * Identifies if Trade is a Public Customer
     *
     * @return the value as it was sent
     */
    public short customerIndicatorRaw() {
        return (short) (buffer.getByte(offset + CUSTOMER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * May optionally contains the Identification of the Firm whose order is being exposed; zero-filled for Messages (100 and 105)
     *
     * @return the value
     */
    public int firmId() {
        return Codec.getShortLE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Auction or Exposition End time in nanoseconds. Contains the number of nanoseconds from Epoch 1/1/1970, 00:00:00 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long endTime() {
        return Codec.getLongLE(buffer, offset + END_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("productId=").append(productId());
        builder.append(", auctionIdOrOrderId=").append(auctionIdOrOrderId());
        Type type = type();
        if (type == null) {
            builder.append(", type=").append(typeRaw());
        }
        else {
            builder.append(", type=").append(type.name());
        }
        AuctionStatus auctionStatus = auctionStatus();
        if (auctionStatus == null) {
            builder.append(", auctionStatus=").append(auctionStatusRaw());
        }
        else {
            builder.append(", auctionStatus=").append(auctionStatus.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", priceLong=").append(priceLong());
        builder.append(", sizeLong=").append(sizeLong());
        CustomerIndicator customerIndicator = customerIndicator();
        if (customerIndicator == null) {
            builder.append(", customerIndicator=").append(customerIndicatorRaw());
        }
        else {
            builder.append(", customerIndicator=").append(customerIndicator.name());
        }
        builder.append(", firmId=").append(firmId());
        builder.append(", endTime=").append(endTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
