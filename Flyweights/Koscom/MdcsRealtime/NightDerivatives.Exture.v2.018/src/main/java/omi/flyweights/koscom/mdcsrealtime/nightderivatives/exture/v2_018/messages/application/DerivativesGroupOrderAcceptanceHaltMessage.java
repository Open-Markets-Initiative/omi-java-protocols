package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.TextView;

/**
 * Represents the DerivativesGroupOrderAcceptanceHaltMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Derivatives Group Order Acceptance Halt/Release. Matching engine group-order halt and release events for futures and options.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DerivativesGroupOrderAcceptanceHaltMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Derivatives Group Order Acceptance Halt Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #meGroupNumber()} starts, from the message's start.
     */
    public static final int ME_GROUP_NUMBER_OFFSET = 3;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 8;

    /**
     * Where {@link #boardEventId()} starts, from the message's start.
     */
    public static final int BOARD_EVENT_ID_OFFSET = 10;

    /**
     * Where {@link #boardEventGroupCode()} starts, from the message's start.
     */
    public static final int BOARD_EVENT_GROUP_CODE_OFFSET = 13;

    /**
     * Where {@link #boardEventProcessingTime()} starts, from the message's start.
     */
    public static final int BOARD_EVENT_PROCESSING_TIME_OFFSET = 18;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 27;

    private final TextView marketIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView meGroupNumberView = new TextView(5, (byte) ' ', false, true);

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView boardEventIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView boardEventProcessingTimeView = new TextView(9, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DerivativesGroupOrderAcceptanceHaltMessage() {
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
     * Market ID (KOSPI, KOSDAQ, Index Derivatives, Equities Derivatives, Bonds Derivatives etc.).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId() {
        return marketIdView.wrap(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Index Derivatives, Equities Derivatives, Bonds Derivatives etc.).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Matching Engine Group Number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView meGroupNumber() {
        return meGroupNumberView.wrap(buffer, offset + ME_GROUP_NUMBER_OFFSET);
    }

    /**
     * Matching Engine Group Number.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long meGroupNumberRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ME_GROUP_NUMBER_OFFSET);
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
     * An ID indicates an event that occurs on a Board in a designated time.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardEventId() {
        return boardEventIdView.wrap(buffer, offset + BOARD_EVENT_ID_OFFSET);
    }

    /**
     * An ID indicates an event that occurs on a Board in a designated time.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardEventIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BOARD_EVENT_ID_OFFSET);
    }

    /**
     * Board Event Group Code (Bitwise operation) ▦▦ Code ▦▦ 1: A regular Issue (Not an issue on the last trading day) 2: An issue on the Last trading day 4: A regular issue (Not a discrete-time traded issue.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long boardEventGroupCode() {
        return Codec.getDigits(buffer, offset + BOARD_EVENT_GROUP_CODE_OFFSET, 5);
    }

    /**
     * Board Event Processing Time.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardEventProcessingTime() {
        return boardEventProcessingTimeView.wrap(buffer, offset + BOARD_EVENT_PROCESSING_TIME_OFFSET);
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
        builder.append("marketId=").append(marketId());
        builder.append(", meGroupNumber=").append(meGroupNumber());
        builder.append(", boardId=").append(boardId());
        builder.append(", boardEventId=").append(boardEventId());
        builder.append(", boardEventGroupCode=");
        Codec.appendText(builder, buffer, offset + BOARD_EVENT_GROUP_CODE_OFFSET, 5);
        builder.append(", boardEventProcessingTime=").append(boardEventProcessingTime());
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
