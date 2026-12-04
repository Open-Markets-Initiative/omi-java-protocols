package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.Status;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;

/**
 * Represents the Option2SidedQuoteShortMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * Option 2-Sided Quote - Short
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Option2SidedQuoteShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Option 2 Sided Quote Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 4;

    /**
     * Where {@link #quoteIndicatorBitfield()} starts, from the message's start.
     */
    public static final int QUOTE_INDICATOR_BITFIELD_OFFSET = 5;

    /**
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 8;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidSizeShort()} starts, from the message's start.
     */
    public static final int BID_SIZE_SHORT_OFFSET = 10;

    /**
     * Where {@link #bidPublicCustomerSizeShort()} starts, from the message's start.
     */
    public static final int BID_PUBLIC_CUSTOMER_SIZE_SHORT_OFFSET = 12;

    /**
     * Where {@link #numberOfBidOrdersShort()} starts, from the message's start.
     */
    public static final int NUMBER_OF_BID_ORDERS_SHORT_OFFSET = 14;

    /**
     * Where {@link #askPriceShort()} starts, from the message's start.
     */
    public static final int ASK_PRICE_SHORT_OFFSET = 16;

    /**
     * The decimal places of {@link #askPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #askSizeShort()} starts, from the message's start.
     */
    public static final int ASK_SIZE_SHORT_OFFSET = 18;

    /**
     * Where {@link #askPublicCustomerSizeShort()} starts, from the message's start.
     */
    public static final int ASK_PUBLIC_CUSTOMER_SIZE_SHORT_OFFSET = 20;

    /**
     * Where {@link #numberOfAskOrdersShort()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ASK_ORDERS_SHORT_OFFSET = 22;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Option2SidedQuoteShortMessage() {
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
     * Quote Indicator Bitfield, Bit 0 first
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte quoteIndicatorBitfield() {
        return buffer.getByte(offset + QUOTE_INDICATOR_BITFIELD_OFFSET);
    }

    /**
     * 1: Bid Price has changed
     *
     * @return bit 0 of {@link #quoteIndicatorBitfield()}
     */
    public boolean quoteIndicatorBitfieldBidPriceChanged() {
        return (quoteIndicatorBitfield() & 1L) != 0L;
    }

    /**
     * 1: Bid Size has changed
     *
     * @return bit 1 of {@link #quoteIndicatorBitfield()}
     */
    public boolean quoteIndicatorBitfieldBidSizeChanged() {
        return ((quoteIndicatorBitfield() >>> 1) & 1L) != 0L;
    }

    /**
     * 1: Ask Price has changed
     *
     * @return bit 2 of {@link #quoteIndicatorBitfield()}
     */
    public boolean quoteIndicatorBitfieldAskPriceChanged() {
        return ((quoteIndicatorBitfield() >>> 2) & 1L) != 0L;
    }

    /**
     * 1: Ask Size has changed
     *
     * @return bit 3 of {@link #quoteIndicatorBitfield()}
     */
    public boolean quoteIndicatorBitfieldAskSizeChanged() {
        return ((quoteIndicatorBitfield() >>> 3) & 1L) != 0L;
    }

    /**
     * 1: PC Presence at Bid Price
     *
     * @return bit 4 of {@link #quoteIndicatorBitfield()}
     */
    public boolean quoteIndicatorBitfieldPcPresenceAtBidPrice() {
        return ((quoteIndicatorBitfield() >>> 4) & 1L) != 0L;
    }

    /**
     * 1: PC Presence at Ask Price
     *
     * @return bit 5 of {@link #quoteIndicatorBitfield()}
     */
    public boolean quoteIndicatorBitfieldPcPresenceAtAskPrice() {
        return ((quoteIndicatorBitfield() >>> 5) & 1L) != 0L;
    }

    /**
     * 1: Implied Bid present on Top of Book
     *
     * @return bit 6 of {@link #quoteIndicatorBitfield()}
     */
    public boolean quoteIndicatorBitfieldImpliedBidOnTopOfBook() {
        return ((quoteIndicatorBitfield() >>> 6) & 1L) != 0L;
    }

    /**
     * 1: Implied Ask present on Top of Book
     *
     * @return bit 7 of {@link #quoteIndicatorBitfield()}
     */
    public boolean quoteIndicatorBitfieldImpliedAskOnTopOfBook() {
        return ((quoteIndicatorBitfield() >>> 7) & 1L) != 0L;
    }

    /**
     * Best Bid price for the option instrument (including Legging Price)
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public int bidPriceShort() {
        return Codec.getShortLE(buffer, offset + BID_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of contracts available at this Bid Price
     *
     * @return the value
     */
    public int bidSizeShort() {
        return Codec.getShortLE(buffer, offset + BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of Public Customer contracts at this Bid Price
     *
     * @return the value
     */
    public int bidPublicCustomerSizeShort() {
        return Codec.getShortLE(buffer, offset + BID_PUBLIC_CUSTOMER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of Bid orders at this Bid Price
     *
     * @return the value
     */
    public int numberOfBidOrdersShort() {
        return Codec.getShortLE(buffer, offset + NUMBER_OF_BID_ORDERS_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Best Ask price for the option instrument (including Legging Price)
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_SHORT_DECIMALS
     */
    public int askPriceShort() {
        return Codec.getShortLE(buffer, offset + ASK_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of contracts available at this Ask Price
     *
     * @return the value
     */
    public int askSizeShort() {
        return Codec.getShortLE(buffer, offset + ASK_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of Public Customer contracts at this Ask Price
     *
     * @return the value
     */
    public int askPublicCustomerSizeShort() {
        return Codec.getShortLE(buffer, offset + ASK_PUBLIC_CUSTOMER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of Ask orders at this Ask Price
     *
     * @return the value
     */
    public int numberOfAskOrdersShort() {
        return Codec.getShortLE(buffer, offset + NUMBER_OF_ASK_ORDERS_SHORT_OFFSET) & 0xFFFF;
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
        builder.append(", quoteIndicatorBitfield=").append(quoteIndicatorBitfield());
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidSizeShort=").append(bidSizeShort());
        builder.append(", bidPublicCustomerSizeShort=").append(bidPublicCustomerSizeShort());
        builder.append(", numberOfBidOrdersShort=").append(numberOfBidOrdersShort());
        builder.append(", askPriceShort=").append(askPriceShort());
        builder.append(", askSizeShort=").append(askSizeShort());
        builder.append(", askPublicCustomerSizeShort=").append(askPublicCustomerSizeShort());
        builder.append(", numberOfAskOrdersShort=").append(numberOfAskOrdersShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
