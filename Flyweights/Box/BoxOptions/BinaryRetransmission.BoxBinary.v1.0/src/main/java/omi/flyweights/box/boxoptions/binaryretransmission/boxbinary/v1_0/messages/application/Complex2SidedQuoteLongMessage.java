package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.Status;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;

/**
 * Represents the Complex2SidedQuoteLongMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * Complex 2-Sided Quote - Long
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Complex2SidedQuoteLongMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex 2 Sided Quote Long Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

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
     * Where {@link #bidPriceLong()} starts, from the message's start.
     */
    public static final int BID_PRICE_LONG_OFFSET = 8;

    /**
     * The decimal places of {@link #bidPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #bidSizeLong()} starts, from the message's start.
     */
    public static final int BID_SIZE_LONG_OFFSET = 16;

    /**
     * Where {@link #bidPublicCustomerSizeLong()} starts, from the message's start.
     */
    public static final int BID_PUBLIC_CUSTOMER_SIZE_LONG_OFFSET = 20;

    /**
     * Where {@link #numberOfBidOrdersLong()} starts, from the message's start.
     */
    public static final int NUMBER_OF_BID_ORDERS_LONG_OFFSET = 24;

    /**
     * Where {@link #askPriceLong()} starts, from the message's start.
     */
    public static final int ASK_PRICE_LONG_OFFSET = 32;

    /**
     * The decimal places of {@link #askPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #askSizeLong()} starts, from the message's start.
     */
    public static final int ASK_SIZE_LONG_OFFSET = 40;

    /**
     * Where {@link #askPublicCustomerSizeLong()} starts, from the message's start.
     */
    public static final int ASK_PUBLIC_CUSTOMER_SIZE_LONG_OFFSET = 44;

    /**
     * Where {@link #numberOfAskOrdersLong()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ASK_ORDERS_LONG_OFFSET = 48;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Complex2SidedQuoteLongMessage() {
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
     * Bid price for option (or complex order instrument) – represents the Top of Book Price
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_LONG_DECIMALS
     */
    public long bidPriceLong() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_LONG_OFFSET);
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
     * Aggregate size of Public Customer contracts at this Bid Price
     *
     * @return the value
     */
    public long bidPublicCustomerSizeLong() {
        return Codec.getIntLE(buffer, offset + BID_PUBLIC_CUSTOMER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of Bid orders at this Bid Price
     *
     * @return the value
     */
    public long numberOfBidOrdersLong() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_BID_ORDERS_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask price for option (or complex order instrument) – represents the Top of Book Price
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_LONG_DECIMALS
     */
    public long askPriceLong() {
        return Codec.getLongLE(buffer, offset + ASK_PRICE_LONG_OFFSET);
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
     * Aggregate size of Public Customer contracts at this Ask Price
     *
     * @return the value
     */
    public long askPublicCustomerSizeLong() {
        return Codec.getIntLE(buffer, offset + ASK_PUBLIC_CUSTOMER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of Ask orders at this Ask Price
     *
     * @return the value
     */
    public long numberOfAskOrdersLong() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ASK_ORDERS_LONG_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", bidPriceLong=").append(bidPriceLong());
        builder.append(", bidSizeLong=").append(bidSizeLong());
        builder.append(", bidPublicCustomerSizeLong=").append(bidPublicCustomerSizeLong());
        builder.append(", numberOfBidOrdersLong=").append(numberOfBidOrdersLong());
        builder.append(", askPriceLong=").append(askPriceLong());
        builder.append(", askSizeLong=").append(askSizeLong());
        builder.append(", askPublicCustomerSizeLong=").append(askPublicCustomerSizeLong());
        builder.append(", numberOfAskOrdersLong=").append(numberOfAskOrdersLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
