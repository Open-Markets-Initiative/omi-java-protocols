package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.PriceLimitRangeExpansionForBaseIssueTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.TradingHaltTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.TextView;

/**
 * Represents the DerivativesMarketOperationScheduleMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Derivatives Market Operation Schedule. Session-level schedule and configuration changes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DerivativesMarketOperationScheduleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Derivatives Market Operation Schedule Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 78;

    /**
     * Where {@link #marketOperationProductId()} starts, from the message's start.
     */
    public static final int MARKET_OPERATION_PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 3;

    /**
     * Where {@link #boardEventId()} starts, from the message's start.
     */
    public static final int BOARD_EVENT_ID_OFFSET = 5;

    /**
     * Where {@link #startTimeOfABoardEvent()} starts, from the message's start.
     */
    public static final int START_TIME_OF_A_BOARD_EVENT_OFFSET = 8;

    /**
     * Where {@link #boardEventGroupCode()} starts, from the message's start.
     */
    public static final int BOARD_EVENT_GROUP_CODE_OFFSET = 17;

    /**
     * Where {@link #sessionStartEndCode()} starts, from the message's start.
     */
    public static final int SESSION_START_END_CODE_OFFSET = 22;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 24;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 26;

    /**
     * Where {@link #isinCodeOfACommonStock()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OF_A_COMMON_STOCK_OFFSET = 38;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 50;

    /**
     * Where {@link #tradingHaltReasonCode()} starts, from the message's start.
     */
    public static final int TRADING_HALT_REASON_CODE_OFFSET = 61;

    /**
     * Where {@link #tradingHaltTypeCode()} starts, from the message's start.
     */
    public static final int TRADING_HALT_TYPE_CODE_OFFSET = 64;

    /**
     * Where {@link #stepApplied()} starts, from the message's start.
     */
    public static final int STEP_APPLIED_OFFSET = 65;

    /**
     * Where {@link #priceLimitRangeExpansionForBaseIssueTypeCode()} starts, from the message's start.
     */
    public static final int PRICE_LIMIT_RANGE_EXPANSION_FOR_BASE_ISSUE_TYPE_CODE_OFFSET = 67;

    /**
     * Where {@link #expectedTimeOfExpandingPriceLimitRange()} starts, from the message's start.
     */
    public static final int EXPECTED_TIME_OF_EXPANDING_PRICE_LIMIT_RANGE_OFFSET = 68;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 77;

    private final TextView marketOperationProductIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView boardEventIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView sessionStartEndCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView isinCodeOfACommonStockView = new TextView(12, (byte) ' ', false, true);

    private final TextView productIdView = new TextView(11, (byte) ' ', false, true);

    private final TextView tradingHaltReasonCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DerivativesMarketOperationScheduleMessage() {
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
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketOperationProductId() {
        return marketOperationProductIdView.wrap(buffer, offset + MARKET_OPERATION_PRODUCT_ID_OFFSET);
    }

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketOperationProductIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_OPERATION_PRODUCT_ID_OFFSET);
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
     * The time when a Board Event occurs.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long startTimeOfABoardEvent() {
        return Codec.getClock(buffer, offset + START_TIME_OF_A_BOARD_EVENT_OFFSET, 9, "hhiissfff");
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
     * A code refers to the start/end of session. Board will end when the last session ends. BS: Board Start BE: Board End SS: Session Start SE: Session End SH: Session Halt SR: Session Resumption.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionStartEndCode() {
        return sessionStartEndCodeView.wrap(buffer, offset + SESSION_START_END_CODE_OFFSET);
    }

    /**
     * A code refers to the start/end of session. Board will end when the last session ends. BS: Board Start BE: Board End SS: Session Start SE: Session End SH: Session Halt SR: Session Resumption.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionStartEndCodeRaw() {
        return (Codec.getShortBE(buffer, offset + SESSION_START_END_CODE_OFFSET) & 0xFFFFL);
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
     * ISIN code of a Common Stock.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCodeOfACommonStock() {
        return isinCodeOfACommonStockView.wrap(buffer, offset + ISIN_CODE_OF_A_COMMON_STOCK_OFFSET);
    }

    /**
     * Product ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productId() {
        return productIdView.wrap(buffer, offset + PRODUCT_ID_OFFSET);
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
     * 1: Treasury Stock 2: Warrant 3: Right 4: Underlying Asset ELW 5: Issue ELW 6: Listed Company 7: Underlying Asset Applied Market 8: Index(not using) 9: Issue ETN D: Issue (New securities).
     *
     * @return the value, or null when the protocol declares none for {@link #tradingHaltTypeCodeRaw()}
     */
    public TradingHaltTypeCode tradingHaltTypeCode() {
        return TradingHaltTypeCode.get(tradingHaltTypeCodeRaw());
    }

    /**
     * 1: Treasury Stock 2: Warrant 3: Right 4: Underlying Asset ELW 5: Issue ELW 6: Listed Company 7: Underlying Asset Applied Market 8: Index(not using) 9: Issue ETN D: Issue (New securities).
     *
     * @return the value as it was sent
     */
    public char tradingHaltTypeCodeRaw() {
        return (char) (buffer.getByte(offset + TRADING_HALT_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Managing steps to be applied.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long stepApplied() {
        return Codec.getDigits(buffer, offset + STEP_APPLIED_OFFSET, 2);
    }

    /**
     * A code to expand price limit range for Base Issue D: descending U: Up X: N/A.
     *
     * @return the value, or null when the protocol declares none for {@link #priceLimitRangeExpansionForBaseIssueTypeCodeRaw()}
     */
    public PriceLimitRangeExpansionForBaseIssueTypeCode priceLimitRangeExpansionForBaseIssueTypeCode() {
        return PriceLimitRangeExpansionForBaseIssueTypeCode.get(priceLimitRangeExpansionForBaseIssueTypeCodeRaw());
    }

    /**
     * A code to expand price limit range for Base Issue D: descending U: Up X: N/A.
     *
     * @return the value as it was sent
     */
    public char priceLimitRangeExpansionForBaseIssueTypeCodeRaw() {
        return (char) (buffer.getByte(offset + PRICE_LIMIT_RANGE_EXPANSION_FOR_BASE_ISSUE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Expected Time of Expanding Price Limit Range.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long expectedTimeOfExpandingPriceLimitRange() {
        return Codec.getClock(buffer, offset + EXPECTED_TIME_OF_EXPANDING_PRICE_LIMIT_RANGE_OFFSET, 9, "hhiissfff");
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
        builder.append("marketOperationProductId=").append(marketOperationProductId());
        builder.append(", boardId=").append(boardId());
        builder.append(", boardEventId=").append(boardEventId());
        builder.append(", startTimeOfABoardEvent=");
        Codec.appendText(builder, buffer, offset + START_TIME_OF_A_BOARD_EVENT_OFFSET, 9);
        builder.append(", boardEventGroupCode=");
        Codec.appendText(builder, buffer, offset + BOARD_EVENT_GROUP_CODE_OFFSET, 5);
        builder.append(", sessionStartEndCode=").append(sessionStartEndCode());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", isinCodeOfACommonStock=").append(isinCodeOfACommonStock());
        builder.append(", productId=").append(productId());
        builder.append(", tradingHaltReasonCode=").append(tradingHaltReasonCode());
        TradingHaltTypeCode tradingHaltTypeCode = tradingHaltTypeCode();
        if (tradingHaltTypeCode == null) {
            builder.append(", tradingHaltTypeCode=").append(tradingHaltTypeCodeRaw());
        }
        else {
            builder.append(", tradingHaltTypeCode=").append(tradingHaltTypeCode.name());
        }
        builder.append(", stepApplied=");
        Codec.appendText(builder, buffer, offset + STEP_APPLIED_OFFSET, 2);
        PriceLimitRangeExpansionForBaseIssueTypeCode priceLimitRangeExpansionForBaseIssueTypeCode = priceLimitRangeExpansionForBaseIssueTypeCode();
        if (priceLimitRangeExpansionForBaseIssueTypeCode == null) {
            builder.append(", priceLimitRangeExpansionForBaseIssueTypeCode=").append(priceLimitRangeExpansionForBaseIssueTypeCodeRaw());
        }
        else {
            builder.append(", priceLimitRangeExpansionForBaseIssueTypeCode=").append(priceLimitRangeExpansionForBaseIssueTypeCode.name());
        }
        builder.append(", expectedTimeOfExpandingPriceLimitRange=");
        Codec.appendText(builder, buffer, offset + EXPECTED_TIME_OF_EXPANDING_PRICE_LIMIT_RANGE_OFFSET, 9);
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
