package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.LastFragment;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.QuoteEntryAckGrpCompEntry;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.QuoteEntryAckGrpCompList;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;

/**
 * Represents the MassQuoteResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Response";

    /**
     * The least length of the message in bytes, with no Quote Entry Ack Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 82;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #requestOut()} starts, from the message's start.
     */
    public static final int REQUEST_OUT_OFFSET = 10;

    /**
     * Where {@link #trdRegTsTimeIn()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_IN_OFFSET = 18;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 26;

    /**
     * Where {@link #responseIn()} starts, from the message's start.
     */
    public static final int RESPONSE_IN_OFFSET = 34;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 42;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 50;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 54;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 58;

    /**
     * Where {@link #quoteResponseId()} starts, from the message's start.
     */
    public static final int QUOTE_RESPONSE_ID_OFFSET = 66;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 74;

    /**
     * Where {@link #noQuoteEntries()} starts, from the message's start.
     */
    public static final int NO_QUOTE_ENTRIES_OFFSET = 78;

    /**
     * Where {@link #quoteEntryAckGrpComp()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRY_ACK_GRP_COMP_OFFSET = 82;

    private final QuoteEntryAckGrpCompList quoteEntryAckGrpCompList = new QuoteEntryAckGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Entry Ack Grp Comp entries as {@link #noQuoteEntries()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_ENTRY_ACK_GRP_COMP_OFFSET + (long) noQuoteEntries() * QuoteEntryAckGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Request Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestOut() {
        return Codec.getLongLE(buffer, offset + REQUEST_OUT_OFFSET);
    }

    /**
     * Trd Reg Ts Time In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeIn() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_IN_OFFSET);
    }

    /**
     * Trd Reg Ts Time Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeOut() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_OUT_OFFSET);
    }

    /**
     * Response In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long responseIn() {
        return Codec.getLongLE(buffer, offset + RESPONSE_IN_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Quote Response Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long quoteResponseId() {
        return Codec.getLongLE(buffer, offset + QUOTE_RESPONSE_ID_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * No Quote Entries
     *
     * @return the value
     */
    public short noQuoteEntries() {
        return (short) (buffer.getByte(offset + NO_QUOTE_ENTRIES_OFFSET) & 0xFF);
    }

    /**
     * Quote Entry Ack Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noQuoteEntries()} counts
     */
    public QuoteEntryAckGrpCompList quoteEntryAckGrpComp() {
        return quoteEntryAckGrpCompList.wrap(buffer, offset + QUOTE_ENTRY_ACK_GRP_COMP_OFFSET, (int) noQuoteEntries());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", requestOut=").append(requestOut());
        builder.append(", trdRegTsTimeIn=").append(trdRegTsTimeIn());
        builder.append(", trdRegTsTimeOut=").append(trdRegTsTimeOut());
        builder.append(", responseIn=").append(responseIn());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", quoteResponseId=").append(quoteResponseId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", noQuoteEntries=").append(noQuoteEntries());
        builder.append(", quoteEntryAckGrpComp=[");
        QuoteEntryAckGrpCompList entries = quoteEntryAckGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
