package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.AllocationTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.StartEndOfAllocation;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.TextView;

/**
 * Represents the DerivativesQuantityAllocationMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Derivatives Quantity Allocation. Reports the quantity allocated to each price level at a single price trade match.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DerivativesQuantityAllocationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Derivatives Quantity Allocation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 8;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 10;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 22;

    /**
     * Where {@link #startEndOfAllocation()} starts, from the message's start.
     */
    public static final int START_END_OF_ALLOCATION_OFFSET = 28;

    /**
     * Where {@link #allocationTypeCode()} starts, from the message's start.
     */
    public static final int ALLOCATION_TYPE_CODE_OFFSET = 29;

    /**
     * Where {@link #timeWhenAllocationEnded()} starts, from the message's start.
     */
    public static final int TIME_WHEN_ALLOCATION_ENDED_OFFSET = 30;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 39;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DerivativesQuantityAllocationMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardId() {
        return boardIdView.wrap(buffer, offset + BOARD_ID_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardIdRaw() {
        return (Codec.getShortBE(buffer, offset + BOARD_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * 1: Start of Allocation 2: End of Allocation.
     *
     * @return the value, or null when the protocol declares none for {@link #startEndOfAllocationRaw()}
     */
    public StartEndOfAllocation startEndOfAllocation() {
        return StartEndOfAllocation.get(startEndOfAllocationRaw());
    }

    /**
     * 1: Start of Allocation 2: End of Allocation.
     *
     * @return the value as it was sent
     */
    public char startEndOfAllocationRaw() {
        return (char) (buffer.getByte(offset + START_END_OF_ALLOCATION_OFFSET) & 0xFF);
    }

    /**
     * 1: Bid_Upper Limit 2: Bid_Lower Limit 3: Ask_Upper Limit 4: Ask_Lower Limit.
     *
     * @return the value, or null when the protocol declares none for {@link #allocationTypeCodeRaw()}
     */
    public AllocationTypeCode allocationTypeCode() {
        return AllocationTypeCode.get(allocationTypeCodeRaw());
    }

    /**
     * 1: Bid_Upper Limit 2: Bid_Lower Limit 3: Ask_Upper Limit 4: Ask_Lower Limit.
     *
     * @return the value as it was sent
     */
    public char allocationTypeCodeRaw() {
        return (char) (buffer.getByte(offset + ALLOCATION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Time when Allocation ended.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeWhenAllocationEnded() {
        return Codec.getClock(buffer, offset + TIME_WHEN_ALLOCATION_ENDED_OFFSET, 9, "hhiissfff");
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", boardId=").append(boardId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        StartEndOfAllocation startEndOfAllocation = startEndOfAllocation();
        if (startEndOfAllocation == null) {
            builder.append(", startEndOfAllocation=").append(startEndOfAllocationRaw());
        }
        else {
            builder.append(", startEndOfAllocation=").append(startEndOfAllocation.name());
        }
        AllocationTypeCode allocationTypeCode = allocationTypeCode();
        if (allocationTypeCode == null) {
            builder.append(", allocationTypeCode=").append(allocationTypeCodeRaw());
        }
        else {
            builder.append(", allocationTypeCode=").append(allocationTypeCode.name());
        }
        builder.append(", timeWhenAllocationEnded=");
        Codec.appendText(builder, buffer, offset + TIME_WHEN_ALLOCATION_ENDED_OFFSET, 9);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
