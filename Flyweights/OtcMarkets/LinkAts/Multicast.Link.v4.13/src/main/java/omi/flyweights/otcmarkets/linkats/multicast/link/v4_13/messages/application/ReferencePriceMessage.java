package omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.messages.application;

import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.enums.ReferencePriceAction;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.Codec;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.Flyweight;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.Message;

/**
 * Represents the ReferencePriceMessage message from the Multicast protocol.
 *
 * <p>
 * This message is sent on the Reference Prices Channel. Size fields will always be set to 1.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReferencePriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reference Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #channelSeqNum()} starts, from the message's start.
     */
    public static final int CHANNEL_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #referencePriceId()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_ID_OFFSET = 4;

    /**
     * Where {@link #referencePriceAction()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_ACTION_OFFSET = 8;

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
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReferencePriceMessage() {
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
     * Action applied to the reference price. See ReferencePriceAction definition.
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceActionRaw()}
     */
    public ReferencePriceAction referencePriceAction() {
        return ReferencePriceAction.get(referencePriceActionRaw());
    }

    /**
     * Action applied to the reference price. See ReferencePriceAction definition.
     *
     * @return the value as it was sent
     */
    public short referencePriceActionRaw() {
        return (short) (buffer.getByte(offset + REFERENCE_PRICE_ACTION_OFFSET) & 0xFF);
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
     * Unique security ID issued by OTC Markets.
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask price, 6 decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public long askPrice() {
        return Codec.getLongBE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Number of shares on the ask.
     *
     * @return the value
     */
    public long askSizeUnsignedInteger() {
        return Codec.getIntBE(buffer, offset + ASK_SIZE_UNSIGNED_INTEGER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long askTimeMilli() {
        return Codec.getLongBE(buffer, offset + ASK_TIME_MILLI_OFFSET);
    }

    /**
     * Bid price, 6 decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Number of shares on the bid.
     *
     * @return the value
     */
    public long bidSizeUnsignedInteger() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_UNSIGNED_INTEGER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidTimeMilli() {
        return Codec.getLongBE(buffer, offset + BID_TIME_MILLI_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelSeqNum=").append(channelSeqNum());
        builder.append(", referencePriceId=").append(referencePriceId());
        ReferencePriceAction referencePriceAction = referencePriceAction();
        if (referencePriceAction == null) {
            builder.append(", referencePriceAction=").append(referencePriceActionRaw());
        }
        else {
            builder.append(", referencePriceAction=").append(referencePriceAction.name());
        }
        builder.append(", quoteFlags=").append(quoteFlags());
        builder.append(", securityId=").append(securityId());
        builder.append(", askPrice=").append(Long.toUnsignedString(askPrice()));
        builder.append(", askSizeUnsignedInteger=").append(askSizeUnsignedInteger());
        builder.append(", askTimeMilli=").append(Long.toUnsignedString(askTimeMilli()));
        builder.append(", bidPrice=").append(Long.toUnsignedString(bidPrice()));
        builder.append(", bidSizeUnsignedInteger=").append(bidSizeUnsignedInteger());
        builder.append(", bidTimeMilli=").append(Long.toUnsignedString(bidTimeMilli()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
