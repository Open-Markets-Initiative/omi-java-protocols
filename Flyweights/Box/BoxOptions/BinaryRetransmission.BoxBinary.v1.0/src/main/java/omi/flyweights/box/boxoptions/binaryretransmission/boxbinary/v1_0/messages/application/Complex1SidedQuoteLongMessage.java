package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.Side;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.Status;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;

/**
 * Represents the Complex1SidedQuoteLongMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * Complex 1-Sided Quote Long
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Complex1SidedQuoteLongMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex 1 Sided Quote Long Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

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
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 7;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 8;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #sizeLong()} starts, from the message's start.
     */
    public static final int SIZE_LONG_OFFSET = 16;

    /**
     * Where {@link #customerSizeLong()} starts, from the message's start.
     */
    public static final int CUSTOMER_SIZE_LONG_OFFSET = 20;

    /**
     * Where {@link #numberOfOrdersLong()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ORDERS_LONG_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Complex1SidedQuoteLongMessage() {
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
     * Number of option contracts (or complex order instrument) represented by Public Customer orders on this side and at that Price.
     *
     * @return the value
     */
    public long customerSizeLong() {
        return Codec.getIntLE(buffer, offset + CUSTOMER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of orders present at that Price for the above Side.
     *
     * @return the value
     */
    public long numberOfOrdersLong() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ORDERS_LONG_OFFSET) & 0xFFFFFFFFL;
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
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", priceLong=").append(priceLong());
        builder.append(", sizeLong=").append(sizeLong());
        builder.append(", customerSizeLong=").append(customerSizeLong());
        builder.append(", numberOfOrdersLong=").append(numberOfOrdersLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
