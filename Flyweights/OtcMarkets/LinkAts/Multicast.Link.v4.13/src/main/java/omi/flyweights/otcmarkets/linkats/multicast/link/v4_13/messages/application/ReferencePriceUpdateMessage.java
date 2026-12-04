package omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.messages.application;

import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.Codec;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.Flyweight;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.Message;

/**
 * Represents the ReferencePriceUpdateMessage message from the Multicast protocol.
 *
 * <p>
 * Quote update information for the Reference Price channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReferencePriceUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reference Price Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #channelSeqNum()} starts, from the message's start.
     */
    public static final int CHANNEL_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #referencePriceId()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_ID_OFFSET = 4;

    /**
     * Where {@link #quoteFlags()} starts, from the message's start.
     */
    public static final int QUOTE_FLAGS_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 9;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #sizeUnsignedInteger()} starts, from the message's start.
     */
    public static final int SIZE_UNSIGNED_INTEGER_OFFSET = 17;

    /**
     * Where {@link #timeMilli()} starts, from the message's start.
     */
    public static final int TIME_MILLI_OFFSET = 21;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReferencePriceUpdateMessage() {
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
     * Unique reference price identifier.
     *
     * @return the value
     */
    public long referencePriceId() {
        return Codec.getIntBE(buffer, offset + REFERENCE_PRICE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote Information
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
     * Ask Unsolicited
     *
     * @return bit 2 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsAskUnsolicited() {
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
     * Ask Bid Wanted
     *
     * @return bit 4 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsAskBidWanted() {
        return ((quoteFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Bid Unsolicited
     *
     * @return bit 5 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsBidUnsolicited() {
        return ((quoteFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Bid Priced
     *
     * @return bit 6 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsBidPriced() {
        return ((quoteFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Bid Ask Wanted
     *
     * @return bit 7 of {@link #quoteFlags()}
     */
    public boolean quoteFlagsBidAskWanted() {
        return ((quoteFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Price with 6 decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of shares.
     *
     * @return the value
     */
    public long sizeUnsignedInteger() {
        return Codec.getIntBE(buffer, offset + SIZE_UNSIGNED_INTEGER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Timestamp in milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timeMilli() {
        return Codec.getLongBE(buffer, offset + TIME_MILLI_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelSeqNum=").append(channelSeqNum());
        builder.append(", referencePriceId=").append(referencePriceId());
        builder.append(", quoteFlags=").append(quoteFlags());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", sizeUnsignedInteger=").append(sizeUnsignedInteger());
        builder.append(", timeMilli=").append(Long.toUnsignedString(timeMilli()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
