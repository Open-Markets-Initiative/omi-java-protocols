package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.BuyRevisionFlag;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Bid Quote Rep Group.
 *
 * <p>
 * BidQuoterep
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BidQuoteRepGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #bidSize()} starts, from the entry's start.
     */
    public static final int BID_SIZE_OFFSET = 0;

    /**
     * Where {@link #bidPx()} starts, from the entry's start.
     */
    public static final int BID_PX_OFFSET = 8;

    /**
     * Where {@link #bidQuotePriority()} starts, from the entry's start.
     */
    public static final int BID_QUOTE_PRIORITY_OFFSET = 16;

    /**
     * Where {@link #bidOrderId()} starts, from the entry's start.
     */
    public static final int BID_ORDER_ID_OFFSET = 24;

    /**
     * Where {@link #buyRevisionFlag()} starts, from the entry's start.
     */
    public static final int BUY_REVISION_FLAG_OFFSET = 32;

    /**
     * Where {@link #bidErrorCode()} starts, from the entry's start.
     */
    public static final int BID_ERROR_CODE_OFFSET = 33;

    /**
     * Where {@link #bidOeSessionId()} starts, from the entry's start.
     */
    public static final int BID_OE_SESSION_ID_OFFSET = 35;

    /**
     * Where {@link #rfeAnswerOptional()} starts, from the entry's start.
     */
    public static final int RFE_ANSWER_OPTIONAL_OFFSET = 43;

    /**
     * Where {@link #bidLeavesQuantity()} starts, from the entry's start.
     */
    public static final int BID_LEAVES_QUANTITY_OFFSET = 44;

    /**
     * Where {@link #bidPreviousSize()} starts, from the entry's start.
     */
    public static final int BID_PREVIOUS_SIZE_OFFSET = 52;

    /**
     * Where {@link #bidPreviousPx()} starts, from the entry's start.
     */
    public static final int BID_PREVIOUS_PX_OFFSET = 60;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BidQuoteRepGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * bidSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidSize() {
        return Codec.getLongLE(buffer, offset + BID_SIZE_OFFSET);
    }

    /**
     * bidPx
     *
     * @return the value
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * bidQuotePriority
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidQuotePriority() {
        return Codec.getLongLE(buffer, offset + BID_QUOTE_PRIORITY_OFFSET);
    }

    /**
     * bidOrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidOrderId() {
        return Codec.getLongLE(buffer, offset + BID_ORDER_ID_OFFSET);
    }

    /**
     * buyRevisionFlag
     *
     * @return the value, or null when the protocol declares none for {@link #buyRevisionFlagRaw()}
     */
    public BuyRevisionFlag buyRevisionFlag() {
        return BuyRevisionFlag.get(buyRevisionFlagRaw());
    }

    /**
     * buyRevisionFlag
     *
     * @return the value as it was sent
     */
    public short buyRevisionFlagRaw() {
        return (short) (buffer.getByte(offset + BUY_REVISION_FLAG_OFFSET) & 0xFF);
    }

    /**
     * bidErrorCode
     *
     * @return the value
     */
    public int bidErrorCode() {
        return Codec.getShortLE(buffer, offset + BID_ERROR_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * bidOESessionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidOeSessionId() {
        return Codec.getLongLE(buffer, offset + BID_OE_SESSION_ID_OFFSET);
    }

    /**
     * rFEAnswer
     *
     * @return the value
     */
    public short rfeAnswerOptional() {
        return (short) (buffer.getByte(offset + RFE_ANSWER_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * bidLeavesQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidLeavesQuantity() {
        return Codec.getLongLE(buffer, offset + BID_LEAVES_QUANTITY_OFFSET);
    }

    /**
     * bidPreviousSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidPreviousSize() {
        return Codec.getLongLE(buffer, offset + BID_PREVIOUS_SIZE_OFFSET);
    }

    /**
     * bidPreviousPx
     *
     * @return the value
     */
    public long bidPreviousPx() {
        return Codec.getLongLE(buffer, offset + BID_PREVIOUS_PX_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("bidSize=").append(Long.toUnsignedString(bidSize()));
        builder.append(", bidPx=").append(bidPx());
        builder.append(", bidQuotePriority=").append(Long.toUnsignedString(bidQuotePriority()));
        builder.append(", bidOrderId=").append(Long.toUnsignedString(bidOrderId()));
        BuyRevisionFlag buyRevisionFlag = buyRevisionFlag();
        if (buyRevisionFlag == null) {
            builder.append(", buyRevisionFlag=").append(buyRevisionFlagRaw());
        }
        else {
            builder.append(", buyRevisionFlag=").append(buyRevisionFlag.name());
        }
        builder.append(", bidErrorCode=").append(bidErrorCode());
        builder.append(", bidOeSessionId=").append(Long.toUnsignedString(bidOeSessionId()));
        builder.append(", rfeAnswerOptional=").append(rfeAnswerOptional());
        builder.append(", bidLeavesQuantity=").append(Long.toUnsignedString(bidLeavesQuantity()));
        builder.append(", bidPreviousSize=").append(Long.toUnsignedString(bidPreviousSize()));
        builder.append(", bidPreviousPx=").append(bidPreviousPx());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
