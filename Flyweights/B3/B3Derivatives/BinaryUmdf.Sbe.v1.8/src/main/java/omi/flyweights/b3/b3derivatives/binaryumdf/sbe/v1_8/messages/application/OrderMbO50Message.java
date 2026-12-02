package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.MdEntryType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.MdUpdateAction;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Message;

/**
 * Represents the OrderMbO50Message message from the BinaryUmdf protocol.
 *
 * <p>
 * Order_MBO_50Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMbO50Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mb O 50 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #mdUpdateAction()} starts, from the message's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 9;

    /**
     * Where {@link #mdEntryType()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 10;

    /**
     * Where {@link #mdCorporateOffsetPriceOptional()} starts, from the message's start.
     */
    public static final int MD_CORPORATE_OFFSET_PRICE_OPTIONAL_OFFSET = 12;

    /**
     * The decimal places of {@link #mdCorporateOffsetPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_CORPORATE_OFFSET_PRICE_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #mdEntrySize()} starts, from the message's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 20;

    /**
     * Where {@link #mdEntryPositionNo()} starts, from the message's start.
     */
    public static final int MD_ENTRY_POSITION_NO_OFFSET = 28;

    /**
     * Where {@link #enteringFirm()} starts, from the message's start.
     */
    public static final int ENTERING_FIRM_OFFSET = 32;

    /**
     * Where {@link #mdInsertTimestamp()} starts, from the message's start.
     */
    public static final int MD_INSERT_TIMESTAMP_OFFSET = 36;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 44;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 52;

    /**
     * Where {@link #mdEntryTimestamp()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TIMESTAMP_OFFSET = 56;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMbO50Message() {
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
     * LastTradeMsg
     *
     * @return bit 0 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastTradeMsg() {
        return (matchEventIndicator() & 1L) != 0L;
    }

    /**
     * LastVolumeMsg
     *
     * @return bit 1 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastVolumeMsg() {
        return ((matchEventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * LastQuoteMsg
     *
     * @return bit 2 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastQuoteMsg() {
        return ((matchEventIndicator() >>> 2) & 1L) != 0L;
    }

    /**
     * LastStatsMsg
     *
     * @return bit 3 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastStatsMsg() {
        return ((matchEventIndicator() >>> 3) & 1L) != 0L;
    }

    /**
     * LastImpliedMsg
     *
     * @return bit 4 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastImpliedMsg() {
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
     * 1 reserved bit
     *
     * @return bit 6 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorReserved() {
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
     * mDUpdateAction
     *
     * @return the value, or null when the protocol declares none for {@link #mdUpdateActionRaw()}
     */
    public MdUpdateAction mdUpdateAction() {
        return MdUpdateAction.get(mdUpdateActionRaw());
    }

    /**
     * mDUpdateAction
     *
     * @return the value as it was sent
     */
    public short mdUpdateActionRaw() {
        return (short) (buffer.getByte(offset + MD_UPDATE_ACTION_OFFSET) & 0xFF);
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
     * mDEntryPx
     *
     * @return the raw integer, the value times ten to the power of MD_CORPORATE_OFFSET_PRICE_OPTIONAL_DECIMALS
     */
    public long mdCorporateOffsetPriceOptional() {
        return Codec.getLongLE(buffer, offset + MD_CORPORATE_OFFSET_PRICE_OPTIONAL_OFFSET);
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
     * mDEntryPositionNo
     *
     * @return the value
     */
    public long mdEntryPositionNo() {
        return Codec.getIntLE(buffer, offset + MD_ENTRY_POSITION_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * enteringFirm
     *
     * @return the value
     */
    public long enteringFirm() {
        return Codec.getIntLE(buffer, offset + ENTERING_FIRM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mDInsertTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mdInsertTimestamp() {
        return Codec.getLongLE(buffer, offset + MD_INSERT_TIMESTAMP_OFFSET);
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
     * rptSeq
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mDEntryTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mdEntryTimestamp() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        MdUpdateAction mdUpdateAction = mdUpdateAction();
        if (mdUpdateAction == null) {
            builder.append(", mdUpdateAction=").append(mdUpdateActionRaw());
        }
        else {
            builder.append(", mdUpdateAction=").append(mdUpdateAction.name());
        }
        MdEntryType mdEntryType = mdEntryType();
        if (mdEntryType == null) {
            builder.append(", mdEntryType=").append(mdEntryTypeRaw());
        }
        else {
            builder.append(", mdEntryType=").append(mdEntryType.name());
        }
        builder.append(", mdCorporateOffsetPriceOptional=").append(mdCorporateOffsetPriceOptional());
        builder.append(", mdEntrySize=").append(mdEntrySize());
        builder.append(", mdEntryPositionNo=").append(mdEntryPositionNo());
        builder.append(", enteringFirm=").append(enteringFirm());
        builder.append(", mdInsertTimestamp=").append(mdInsertTimestamp());
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", mdEntryTimestamp=").append(mdEntryTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
