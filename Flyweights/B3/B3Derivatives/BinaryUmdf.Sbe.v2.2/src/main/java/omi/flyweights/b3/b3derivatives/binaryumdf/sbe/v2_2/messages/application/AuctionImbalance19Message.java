package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_2.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_2.enums.MdUpdateAction;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_2.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_2.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_2.types.Message;

/**
 * Represents the AuctionImbalance19Message message from the BinaryUmdf protocol.
 *
 * <p>
 * AuctionImbalance_19Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionImbalance19Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Imbalance 19 Message";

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
     * Where {@link #mdUpdateAction()} starts, from the message's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 9;

    /**
     * Where {@link #imbalanceCondition()} starts, from the message's start.
     */
    public static final int IMBALANCE_CONDITION_OFFSET = 10;

    /**
     * Where {@link #mdEntrySizeOptional()} starts, from the message's start.
     */
    public static final int MD_ENTRY_SIZE_OPTIONAL_OFFSET = 12;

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
    public AuctionImbalance19Message() {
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
     * ImbalanceCondition bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short imbalanceCondition() {
        return Codec.getShortLE(buffer, offset + IMBALANCE_CONDITION_OFFSET);
    }

    /**
     * 8 unused bits
     *
     * @return bits 0 through 7 of {@link #imbalanceCondition()}
     */
    public int imbalanceConditionUnusedBits1To() {
        return (int) (imbalanceCondition() & 0xFFL);
    }

    /**
     * ImbalanceMoreBuyers
     *
     * @return bit 8 of {@link #imbalanceCondition()}
     */
    public boolean imbalanceConditionImbalanceMoreBuyers() {
        return ((imbalanceCondition() >>> 8) & 1L) != 0L;
    }

    /**
     * ImbalanceMoreSellers
     *
     * @return bit 9 of {@link #imbalanceCondition()}
     */
    public boolean imbalanceConditionImbalanceMoreSellers() {
        return ((imbalanceCondition() >>> 9) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 10 through 15 of {@link #imbalanceCondition()}
     */
    public int imbalanceConditionReserved11To() {
        return (int) ((imbalanceCondition() >>> 10) & 0x3FL);
    }

    /**
     * mDEntrySize
     *
     * @return the value
     */
    public long mdEntrySizeOptional() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OPTIONAL_OFFSET);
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
        MdUpdateAction mdUpdateAction = mdUpdateAction();
        if (mdUpdateAction == null) {
            builder.append(", mdUpdateAction=").append(mdUpdateActionRaw());
        }
        else {
            builder.append(", mdUpdateAction=").append(mdUpdateAction.name());
        }
        builder.append(", imbalanceCondition=").append(imbalanceCondition());
        builder.append(", mdEntrySizeOptional=").append(mdEntrySizeOptional());
        builder.append(", mdEntryTimestamp=").append(mdEntryTimestamp());
        builder.append(", rptSeq=").append(rptSeq());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
