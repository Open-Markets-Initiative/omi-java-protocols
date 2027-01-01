package omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application;

import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.Codec;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.Flyweight;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.Message;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.TextView;

/**
 * Represents the FractionalQuoteMessage message from the QuoteBookGlobalOtc protocol.
 *
 * <p>
 * This message is sent on the Quote Book channel and the Quote Book with Global OTC data channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * Where {@link #channelSeqNum()} starts, from the message's start.
     */
    public static final int CHANNEL_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 4;

    /**
     * Where {@link #quoteAction()} starts, from the message's start.
     */
    public static final int QUOTE_ACTION_OFFSET = 8;

    /**
     * Where {@link #quoteFlags()} starts, from the message's start.
     */
    public static final int QUOTE_FLAGS_OFFSET = 9;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 10;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 14;

    /**
     * Where {@link #fractionalAskPrice()} starts, from the message's start.
     */
    public static final int FRACTIONAL_ASK_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #fractionalAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FRACTIONAL_ASK_PRICE_DECIMALS = 8;

    /**
     * Where {@link #askSizeUnsignedInteger()} starts, from the message's start.
     */
    public static final int ASK_SIZE_UNSIGNED_INTEGER_OFFSET = 26;

    /**
     * The decimal places of {@link #askSizeUnsignedInteger()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_SIZE_UNSIGNED_INTEGER_DECIMALS = 8;

    /**
     * Where {@link #askQap()} starts, from the message's start.
     */
    public static final int ASK_QAP_OFFSET = 34;

    /**
     * Where {@link #askTimeMilli()} starts, from the message's start.
     */
    public static final int ASK_TIME_MILLI_OFFSET = 35;

    /**
     * Where {@link #fractionalBidPrice()} starts, from the message's start.
     */
    public static final int FRACTIONAL_BID_PRICE_OFFSET = 43;

    /**
     * The decimal places of {@link #fractionalBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FRACTIONAL_BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bidSizeUnsignedInteger()} starts, from the message's start.
     */
    public static final int BID_SIZE_UNSIGNED_INTEGER_OFFSET = 51;

    /**
     * The decimal places of {@link #bidSizeUnsignedInteger()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_SIZE_UNSIGNED_INTEGER_DECIMALS = 8;

    /**
     * Where {@link #bidQap()} starts, from the message's start.
     */
    public static final int BID_QAP_OFFSET = 59;

    /**
     * Where {@link #bidTimeMilli()} starts, from the message's start.
     */
    public static final int BID_TIME_MILLI_OFFSET = 60;

    /**
     * Where {@link #quoteReferenceId()} starts, from the message's start.
     */
    public static final int QUOTE_REFERENCE_ID_OFFSET = 68;

    /**
     * Where {@link #extendedQuoteFlags()} starts, from the message's start.
     */
    public static final int EXTENDED_QUOTE_FLAGS_OFFSET = 70;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalQuoteMessage() {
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
     * Unique Quote ID.
     *
     * @return the value
     */
    public long quoteId() {
        return Codec.getIntBE(buffer, offset + QUOTE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote action indicator.
     *
     * @return the value
     */
    public short quoteAction() {
        return (short) (buffer.getByte(offset + QUOTE_ACTION_OFFSET) & 0xFF);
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
     * Market Participant ID owning the quote (always 4 characters).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Market Participant ID owning the quote (always 4 characters).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Ask price, 6 decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of FRACTIONAL_ASK_PRICE_DECIMALS
     */
    public long fractionalAskPrice() {
        return Codec.getLongBE(buffer, offset + FRACTIONAL_ASK_PRICE_OFFSET);
    }

    /**
     * Number of shares, 8 decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of ASK_SIZE_UNSIGNED_INTEGER_DECIMALS
     */
    public long askSizeUnsignedInteger() {
        return Codec.getLongBE(buffer, offset + ASK_SIZE_UNSIGNED_INTEGER_OFFSET);
    }

    /**
     * Specifies the access fee or rebate for the offer. Positive values (1 to 30) indicate a rebate, negative values (-1 to -30) indicate an access fee, and 0 indicates no rebate or access fee.
     *
     * @return the value
     */
    public byte askQap() {
        return buffer.getByte(offset + ASK_QAP_OFFSET);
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
     * @return the raw integer, the value times ten to the power of FRACTIONAL_BID_PRICE_DECIMALS
     */
    public long fractionalBidPrice() {
        return Codec.getLongBE(buffer, offset + FRACTIONAL_BID_PRICE_OFFSET);
    }

    /**
     * Number of shares, 8 decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of BID_SIZE_UNSIGNED_INTEGER_DECIMALS
     */
    public long bidSizeUnsignedInteger() {
        return Codec.getLongBE(buffer, offset + BID_SIZE_UNSIGNED_INTEGER_OFFSET);
    }

    /**
     * Specifies the access fee or rebate for the bid. Positive values (1 to 30) indicate a rebate, negative values (-1 to -30) indicate an access fee, and 0 indicates no rebate or access fee.
     *
     * @return the value
     */
    public byte bidQap() {
        return buffer.getByte(offset + BID_QAP_OFFSET);
    }

    /**
     * Milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidTimeMilli() {
        return Codec.getLongBE(buffer, offset + BID_TIME_MILLI_OFFSET);
    }

    /**
     * Numeric value (0 to 64,999) assigned by the quote owner for correlation purposes (FIX Tag 9670).
     *
     * @return the value
     */
    public int quoteReferenceId() {
        return Codec.getShortBE(buffer, offset + QUOTE_REFERENCE_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Extended Quote Information
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte extendedQuoteFlags() {
        return buffer.getByte(offset + EXTENDED_QUOTE_FLAGS_OFFSET);
    }

    /**
     * Determines whether the quote should be considered for the inside price.
     *
     * @return bit 0 of {@link #extendedQuoteFlags()}
     */
    public boolean extendedQuoteFlagsQuoteSaturated() {
        return (extendedQuoteFlags() & 1L) != 0L;
    }

    /**
     * If the AutoEx flag is set for the bid side, responses to OTC Link trade messages are immediate.
     *
     * @return bit 1 of {@link #extendedQuoteFlags()}
     */
    public boolean extendedQuoteFlagsBidAutoEx() {
        return ((extendedQuoteFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * If the AutoEx flag is set for the offer side, responses to OTC Link trade messages are immediate.
     *
     * @return bit 2 of {@link #extendedQuoteFlags()}
     */
    public boolean extendedQuoteFlagsOfferAutoEx() {
        return ((extendedQuoteFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * The displayed quote size is a round lot at least two times greater than the minimum round lot size and cannot be partially filled.
     *
     * @return bit 3 of {@link #extendedQuoteFlags()}
     */
    public boolean extendedQuoteFlagsNmsConditionalQuote() {
        return ((extendedQuoteFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Indicates whether or not the quoting participant accepts fractional size trade messages.
     *
     * @return bit 4 of {@link #extendedQuoteFlags()}
     */
    public boolean extendedQuoteFlagsAcceptsFractionalTradeMessagesFlag() {
        return ((extendedQuoteFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Reserved Extended Quote Flag Bits
     *
     * @return bits 5 through 7 of {@link #extendedQuoteFlags()}
     */
    public int extendedQuoteFlagsReserved() {
        return (int) ((extendedQuoteFlags() >>> 5) & 0x7L);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelSeqNum=").append(channelSeqNum());
        builder.append(", quoteId=").append(quoteId());
        builder.append(", quoteAction=").append(quoteAction());
        builder.append(", quoteFlags=").append(quoteFlags());
        builder.append(", securityId=").append(securityId());
        builder.append(", mpid=").append(mpid());
        builder.append(", fractionalAskPrice=").append(Long.toUnsignedString(fractionalAskPrice()));
        builder.append(", askSizeUnsignedInteger=").append(Long.toUnsignedString(askSizeUnsignedInteger()));
        builder.append(", askQap=").append(askQap());
        builder.append(", askTimeMilli=").append(Long.toUnsignedString(askTimeMilli()));
        builder.append(", fractionalBidPrice=").append(Long.toUnsignedString(fractionalBidPrice()));
        builder.append(", bidSizeUnsignedInteger=").append(Long.toUnsignedString(bidSizeUnsignedInteger()));
        builder.append(", bidQap=").append(bidQap());
        builder.append(", bidTimeMilli=").append(Long.toUnsignedString(bidTimeMilli()));
        builder.append(", quoteReferenceId=").append(quoteReferenceId());
        builder.append(", extendedQuoteFlags=").append(extendedQuoteFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
