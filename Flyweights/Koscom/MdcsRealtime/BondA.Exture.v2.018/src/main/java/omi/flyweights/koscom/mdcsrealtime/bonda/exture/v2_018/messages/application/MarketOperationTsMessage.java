package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.TextView;

/**
 * Represents the MarketOperationTsMessage message from the BondA protocol.
 *
 * <p>
 * Market Operation TS. Reports per-issue when a Market Operation event occurs (halts, resumes, expirations). Information Category byte 3 selects market (K=KTB, B=Bonds, M=Baby Bonds, R=REPO, S=KOSPI, Q=KOSDAQ, X=KONEX, G=Gold, E=Emissions, F=Derivatives).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketOperationTsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Operation Ts Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 8;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 10;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 12;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 24;

    /**
     * Where {@link #processingTimeOfTradingSystem()} starts, from the message's start.
     */
    public static final int PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET = 30;

    /**
     * Where {@link #boardEventId()} starts, from the message's start.
     */
    public static final int BOARD_EVENT_ID_OFFSET = 42;

    /**
     * Where {@link #startTimeOfABoardEvent()} starts, from the message's start.
     */
    public static final int START_TIME_OF_A_BOARD_EVENT_OFFSET = 45;

    /**
     * Where {@link #boardEventGroupCode()} starts, from the message's start.
     */
    public static final int BOARD_EVENT_GROUP_CODE_OFFSET = 54;

    /**
     * Where {@link #tradingHaltReasonCode()} starts, from the message's start.
     */
    public static final int TRADING_HALT_REASON_CODE_OFFSET = 59;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 62;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView boardEventIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView startTimeOfABoardEventView = new TextView(9, (byte) ' ', false, true);

    private final TextView tradingHaltReasonCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketOperationTsMessage() {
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
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionId() {
        return sessionIdView.wrap(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionIdRaw() {
        return (Codec.getShortBE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFL);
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
     * The time when a Board Event occurs.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView startTimeOfABoardEvent() {
        return startTimeOfABoardEventView.wrap(buffer, offset + START_TIME_OF_A_BOARD_EVENT_OFFSET);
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
     * Trading Halt Reason Code 1XX~301: KOSPI 6XX: KOSDAQ + KONEX 7XX: KONEX BXX: Bond RXX: REPO.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingHaltReasonCode() {
        return tradingHaltReasonCodeView.wrap(buffer, offset + TRADING_HALT_REASON_CODE_OFFSET);
    }

    /**
     * Trading Halt Reason Code 1XX~301: KOSPI 6XX: KOSDAQ + KONEX 7XX: KONEX BXX: Bond RXX: REPO.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingHaltReasonCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_HALT_REASON_CODE_OFFSET);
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
        builder.append(", sessionId=").append(sessionId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", processingTimeOfTradingSystem=");
        Codec.appendText(builder, buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12);
        builder.append(", boardEventId=").append(boardEventId());
        builder.append(", startTimeOfABoardEvent=").append(startTimeOfABoardEvent());
        builder.append(", boardEventGroupCode=");
        Codec.appendText(builder, buffer, offset + BOARD_EVENT_GROUP_CODE_OFFSET, 5);
        builder.append(", tradingHaltReasonCode=").append(tradingHaltReasonCode());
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
