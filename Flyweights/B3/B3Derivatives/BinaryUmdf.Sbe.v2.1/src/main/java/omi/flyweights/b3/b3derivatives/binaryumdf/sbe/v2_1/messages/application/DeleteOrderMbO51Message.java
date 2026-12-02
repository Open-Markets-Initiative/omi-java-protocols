package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.enums.MdEntryType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.types.Message;

/**
 * Represents the DeleteOrderMbO51Message message from the BinaryUmdf protocol.
 *
 * <p>
 * DeleteOrder_MBO_51Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeleteOrderMbO51Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete Order Mb O 51 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #mdEntryType()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 10;

    /**
     * Where {@link #mdEntryPositionNo()} starts, from the message's start.
     */
    public static final int MD_ENTRY_POSITION_NO_OFFSET = 12;

    /**
     * Where {@link #mdEntrySize()} starts, from the message's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 16;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 24;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 32;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 40;

    /**
     * Where {@link #mdCorporateOffsetPriceOptional()} starts, from the message's start.
     */
    public static final int MD_CORPORATE_OFFSET_PRICE_OPTIONAL_OFFSET = 44;

    /**
     * The decimal places of {@link #mdCorporateOffsetPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_CORPORATE_OFFSET_PRICE_OPTIONAL_DECIMALS = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeleteOrderMbO51Message() {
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
     * mDEntryType
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeRaw()}
     */
    public MdEntryType mdEntryType() {
        return MdEntryType.get(mdEntryTypeRaw());
    }

    /**
     * mDEntryType
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * mDEntryPositionNo
     *
     * @return the value
     */
    public long mdEntryPositionNo() {
        return Codec.getIntLE(buffer, offset + MD_ENTRY_POSITION_NO_OFFSET) & 0xFFFFFFFFL;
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
     * secondaryOrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * rptSeq
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mDEntryPx
     *
     * @return the raw integer, the value times ten to the power of MD_CORPORATE_OFFSET_PRICE_OPTIONAL_DECIMALS
     */
    public long mdCorporateOffsetPriceOptional() {
        return Codec.getLongLE(buffer, offset + MD_CORPORATE_OFFSET_PRICE_OPTIONAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        MdEntryType mdEntryType = mdEntryType();
        if (mdEntryType == null) {
            builder.append(", mdEntryType=").append(mdEntryTypeRaw());
        }
        else {
            builder.append(", mdEntryType=").append(mdEntryType.name());
        }
        builder.append(", mdEntryPositionNo=").append(mdEntryPositionNo());
        builder.append(", mdEntrySize=").append(mdEntrySize());
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", transactTime=").append(transactTime());
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", mdCorporateOffsetPriceOptional=").append(mdCorporateOffsetPriceOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
