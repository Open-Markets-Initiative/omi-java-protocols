package omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application;

import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.enums.InsideAction;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.Codec;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.Flyweight;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.Message;

/**
 * Represents the InsideMessage message from the QuoteInsideGlobalOtc protocol.
 *
 * <p>
 * This message is sent on the Quote Inside Channel and the Quote Inside with Global OTC data channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InsideMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Inside Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #channelSeqNum()} starts, from the message's start.
     */
    public static final int CHANNEL_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #insideId()} starts, from the message's start.
     */
    public static final int INSIDE_ID_OFFSET = 4;

    /**
     * Where {@link #insideAction()} starts, from the message's start.
     */
    public static final int INSIDE_ACTION_OFFSET = 8;

    /**
     * Where {@link #quoteFlags()} starts, from the message's start.
     */
    public static final int QUOTE_FLAGS_OFFSET = 9;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 10;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 6;

    /**
     * Where {@link #askSizeUnsignedInteger()} starts, from the message's start.
     */
    public static final int ASK_SIZE_UNSIGNED_INTEGER_OFFSET = 22;

    /**
     * Where {@link #askTimeMilli()} starts, from the message's start.
     */
    public static final int ASK_TIME_MILLI_OFFSET = 26;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #bidSizeUnsignedInteger()} starts, from the message's start.
     */
    public static final int BID_SIZE_UNSIGNED_INTEGER_OFFSET = 42;

    /**
     * Where {@link #bidTimeMilli()} starts, from the message's start.
     */
    public static final int BID_TIME_MILLI_OFFSET = 46;

    /**
     * Where {@link #askNumPricedMp()} starts, from the message's start.
     */
    public static final int ASK_NUM_PRICED_MP_OFFSET = 54;

    /**
     * Where {@link #bidNumPricedMp()} starts, from the message's start.
     */
    public static final int BID_NUM_PRICED_MP_OFFSET = 55;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InsideMessage() {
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
     * Inside action indicator (Add, Delete, Spin).
     *
     * @return the value, or null when the protocol declares none for {@link #insideActionRaw()}
     */
    public InsideAction insideAction() {
        return InsideAction.get(insideActionRaw());
    }

    /**
     * Inside action indicator (Add, Delete, Spin).
     *
     * @return the value as it was sent
     */
    public short insideActionRaw() {
        return (short) (buffer.getByte(offset + INSIDE_ACTION_OFFSET) & 0xFF);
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
     * Unique security ID issued by OTC Markets.
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask price with 6 decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public long askPrice() {
        return Codec.getLongBE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Number of shares at the ask.
     *
     * @return the value
     */
    public long askSizeUnsignedInteger() {
        return Codec.getIntBE(buffer, offset + ASK_SIZE_UNSIGNED_INTEGER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask timestamp in milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long askTimeMilli() {
        return Codec.getLongBE(buffer, offset + ASK_TIME_MILLI_OFFSET);
    }

    /**
     * Bid price with 6 decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Number of shares at the bid.
     *
     * @return the value
     */
    public long bidSizeUnsignedInteger() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_UNSIGNED_INTEGER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bid timestamp in milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidTimeMilli() {
        return Codec.getLongBE(buffer, offset + BID_TIME_MILLI_OFFSET);
    }

    /**
     * Number of market participants at the ask inside price level.
     *
     * @return the value
     */
    public short askNumPricedMp() {
        return (short) (buffer.getByte(offset + ASK_NUM_PRICED_MP_OFFSET) & 0xFF);
    }

    /**
     * Number of market participants at the bid inside price level.
     *
     * @return the value
     */
    public short bidNumPricedMp() {
        return (short) (buffer.getByte(offset + BID_NUM_PRICED_MP_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelSeqNum=").append(channelSeqNum());
        builder.append(", insideId=").append(insideId());
        InsideAction insideAction = insideAction();
        if (insideAction == null) {
            builder.append(", insideAction=").append(insideActionRaw());
        }
        else {
            builder.append(", insideAction=").append(insideAction.name());
        }
        builder.append(", quoteFlags=").append(quoteFlags());
        builder.append(", securityId=").append(securityId());
        builder.append(", askPrice=").append(Long.toUnsignedString(askPrice()));
        builder.append(", askSizeUnsignedInteger=").append(askSizeUnsignedInteger());
        builder.append(", askTimeMilli=").append(Long.toUnsignedString(askTimeMilli()));
        builder.append(", bidPrice=").append(Long.toUnsignedString(bidPrice()));
        builder.append(", bidSizeUnsignedInteger=").append(bidSizeUnsignedInteger());
        builder.append(", bidTimeMilli=").append(Long.toUnsignedString(bidTimeMilli()));
        builder.append(", askNumPricedMp=").append(askNumPricedMp());
        builder.append(", bidNumPricedMp=").append(bidNumPricedMp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
