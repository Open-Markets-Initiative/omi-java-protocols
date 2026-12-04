package omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application;

import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.Codec;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.Flyweight;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.Message;

/**
 * Represents the FractionalInsideUpdateMessage message from the QuoteInsideGlobalOtc protocol.
 *
 * <p>
 * Quote update information for the Quote Inside channel and the Quote Inside with Global OTC data channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalInsideUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Inside Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #channelSeqNum()} starts, from the message's start.
     */
    public static final int CHANNEL_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #insideId()} starts, from the message's start.
     */
    public static final int INSIDE_ID_OFFSET = 4;

    /**
     * Where {@link #quoteFlags()} starts, from the message's start.
     */
    public static final int QUOTE_FLAGS_OFFSET = 8;

    /**
     * Where {@link #fractionalPrice()} starts, from the message's start.
     */
    public static final int FRACTIONAL_PRICE_OFFSET = 9;

    /**
     * The decimal places of {@link #fractionalPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FRACTIONAL_PRICE_DECIMALS = 8;

    /**
     * Where {@link #sizeUnsignedInteger()} starts, from the message's start.
     */
    public static final int SIZE_UNSIGNED_INTEGER_OFFSET = 17;

    /**
     * The decimal places of {@link #sizeUnsignedInteger()}: its raw integer is the value times ten to this power.
     */
    public static final int SIZE_UNSIGNED_INTEGER_DECIMALS = 8;

    /**
     * Where {@link #insideTimeMilli()} starts, from the message's start.
     */
    public static final int INSIDE_TIME_MILLI_OFFSET = 25;

    /**
     * Where {@link #numPricedMp()} starts, from the message's start.
     */
    public static final int NUM_PRICED_MP_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalInsideUpdateMessage() {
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
     * Monotonically increasing message sequence number at the channel level.
     *
     * @return the value
     */
    public long channelSeqNum() {
        return Codec.getIntBE(buffer, offset + CHANNEL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique inside quote identifier.
     *
     * @return the value
     */
    public long insideId() {
        return Codec.getIntBE(buffer, offset + INSIDE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Inside Quote Information
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte quoteFlags() {
        return buffer.getByte(offset + QUOTE_FLAGS_OFFSET);
    }

    /**
     * Ask or Bid
     *
     * @return bit 0 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsUpdateSide() {
        return (quoteFlags() & 1L) != 0L;
    }

    /**
     * Open or Closed
     *
     * @return bit 1 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsState() {
        return ((quoteFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 2 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsReserved() {
        return ((quoteFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Ask Priced
     *
     * @return bit 3 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsAskPriced() {
        return ((quoteFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Ask aggregated size exceeds 2B
     *
     * @return bit 4 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsAskSizeOverflow() {
        return ((quoteFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 5 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsSecondReserved() {
        return ((quoteFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Bid Priced Actual
     *
     * @return bit 6 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsBidPriced() {
        return ((quoteFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Bid aggregated size exceeds 2B
     *
     * @return bit 7 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsBidSizeOverflow() {
        return ((quoteFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Price with 6 decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of FRACTIONAL_PRICE_DECIMALS
     */
    public long fractionalPrice() {
        return Codec.getLongBE(buffer, offset + FRACTIONAL_PRICE_OFFSET);
    }

    /**
     * Number of shares, 8 decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of SIZE_UNSIGNED_INTEGER_DECIMALS
     */
    public long sizeUnsignedInteger() {
        return Codec.getLongBE(buffer, offset + SIZE_UNSIGNED_INTEGER_OFFSET);
    }

    /**
     * Timestamp in milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long insideTimeMilli() {
        return Codec.getLongBE(buffer, offset + INSIDE_TIME_MILLI_OFFSET);
    }

    /**
     * Number of market participants at the inside price level.
     *
     * @return the value
     */
    public short numPricedMp() {
        return (short) (buffer.getByte(offset + NUM_PRICED_MP_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelSeqNum=").append(channelSeqNum());
        builder.append(", insideId=").append(insideId());
        builder.append(", quoteFlags=").append(quoteFlags());
        builder.append(", fractionalPrice=").append(Long.toUnsignedString(fractionalPrice()));
        builder.append(", sizeUnsignedInteger=").append(Long.toUnsignedString(sizeUnsignedInteger()));
        builder.append(", insideTimeMilli=").append(Long.toUnsignedString(insideTimeMilli()));
        builder.append(", numPricedMp=").append(numPricedMp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
