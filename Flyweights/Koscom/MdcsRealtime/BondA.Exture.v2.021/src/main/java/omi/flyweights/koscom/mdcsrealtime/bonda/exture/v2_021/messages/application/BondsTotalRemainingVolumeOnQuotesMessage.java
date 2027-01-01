package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.TextView;

/**
 * Represents the BondsTotalRemainingVolumeOnQuotesMessage message from the BondA protocol.
 *
 * <p>
 * General Bonds / Baby Bonds Total Remaining Volume on Quotes (IFMSRPD0026) — Bonds A BND (Regular Bonds).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondsTotalRemainingVolumeOnQuotesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bonds Total Remaining Volume On Quotes Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 101;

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
     * Where {@link #processingTimeOfTradingSystem()} starts, from the message's start.
     */
    public static final int PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET = 28;

    /**
     * Where {@link #askTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_TOTAL_REMAINING_QUANTITY_OFFSET = 40;

    /**
     * Where {@link #bidTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_TOTAL_REMAINING_QUANTITY_OFFSET = 55;

    /**
     * Where {@link #askPerTypeTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET = 70;

    /**
     * Where {@link #bidPerTypeTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET = 85;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 100;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondsTotalRemainingVolumeOnQuotesMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardId() {
        return boardIdView.wrap(buffer, offset + BOARD_ID_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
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
     * ISIN Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * HHMMSSuuuuuu
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long processingTimeOfTradingSystem() {
        return Codec.getClock(buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12, "hhiissffffff");
    }

    /**
     * Ask total remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid total remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask per Type_Total Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askPerTypeTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid per Type_Total Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidPerTypeTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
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
        builder.append(", processingTimeOfTradingSystem=");
        Codec.appendText(builder, buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12);
        builder.append(", askTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askPerTypeTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidPerTypeTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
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
