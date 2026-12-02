package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.types.Message;

/**
 * Represents the OpenInterest29Message message from the BinaryUmdf protocol.
 *
 * <p>
 * OpenInterest_29Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenInterest29Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open Interest 29 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 10;

    /**
     * Where {@link #mdEntrySize()} starts, from the message's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 12;

    /**
     * Where {@link #mdEntryTimestamp()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TIMESTAMP_OFFSET = 20;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenInterest29Message() {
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
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * MatchEventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte matchEventIndicator() {
        return buffer.getByte(offset + MATCH_EVENT_INDICATOR_OFFSET);
    }

    /**
     * 4 unused bits
     *
     * @return bits 0 through 3 of {@link #matchEventIndicator()}
     */
    public int matchEventIndicatorUnusedBits1To() {
        return (int) (matchEventIndicator() & 0xFL);
    }

    /**
     * Implied
     *
     * @return bit 4 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorImplied() {
        return ((matchEventIndicator() >>> 4) & 1L) != 0L;
    }

    /**
     * RecoveryMsg
     *
     * @return bit 5 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorRecoveryMsg() {
        return ((matchEventIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 6 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorUnusedBit() {
        return ((matchEventIndicator() >>> 6) & 1L) != 0L;
    }

    /**
     * EndOfEvent
     *
     * @return bit 7 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorEndOfEvent() {
        return ((matchEventIndicator() >>> 7) & 1L) != 0L;
    }

    /**
     * tradeDate
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * mDEntrySize
     *
     * @return the value
     */
    public long mdEntrySize() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OFFSET);
    }

    /**
     * mDEntryTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mdEntryTimestamp() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_TIMESTAMP_OFFSET);
    }

    /**
     * rptSeq
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", mdEntrySize=").append(mdEntrySize());
        builder.append(", mdEntryTimestamp=").append(mdEntryTimestamp());
        builder.append(", rptSeq=").append(rptSeq());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
