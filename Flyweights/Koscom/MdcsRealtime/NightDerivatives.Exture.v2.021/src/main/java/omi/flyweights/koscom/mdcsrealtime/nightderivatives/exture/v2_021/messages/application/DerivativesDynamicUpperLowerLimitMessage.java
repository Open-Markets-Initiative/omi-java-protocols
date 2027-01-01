package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.DynamicPriceLimitTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.TextView;

/**
 * Represents the DerivativesDynamicUpperLowerLimitMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Derivatives Applying/Removing Dynamic Upper/Lower Limit. Per-issue dynamic price-limit application or removal.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DerivativesDynamicUpperLowerLimitMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Derivatives Dynamic Upper Lower Limit Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 60;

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
     * Where {@link #dynamicPriceLimitTypeCode()} starts, from the message's start.
     */
    public static final int DYNAMIC_PRICE_LIMIT_TYPE_CODE_OFFSET = 40;

    /**
     * Where {@link #upperLimitOfDynamicPriceRange()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_OF_DYNAMIC_PRICE_RANGE_OFFSET = 41;

    /**
     * Where {@link #lowerLimitOfDynamicPriceRange()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_OF_DYNAMIC_PRICE_RANGE_OFFSET = 50;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 59;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView upperLimitOfDynamicPriceRangeView = new TextView(9, (byte) '0', true, false);

    private final TextView lowerLimitOfDynamicPriceRangeView = new TextView(9, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DerivativesDynamicUpperLowerLimitMessage() {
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
     * HHMMSSuuuuuu.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long processingTimeOfTradingSystem() {
        return Codec.getClock(buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12, "hhiissffffff");
    }

    /**
     * Dynamic Price Limit Type Code 0: Removal 1: Applying 2: Reapplying.
     *
     * @return the value, or null when the protocol declares none for {@link #dynamicPriceLimitTypeCodeRaw()}
     */
    public DynamicPriceLimitTypeCode dynamicPriceLimitTypeCode() {
        return DynamicPriceLimitTypeCode.get(dynamicPriceLimitTypeCodeRaw());
    }

    /**
     * Dynamic Price Limit Type Code 0: Removal 1: Applying 2: Reapplying.
     *
     * @return the value as it was sent
     */
    public char dynamicPriceLimitTypeCodeRaw() {
        return (char) (buffer.getByte(offset + DYNAMIC_PRICE_LIMIT_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Upper Limit of Dynamic Price Range.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upperLimitOfDynamicPriceRange() {
        return upperLimitOfDynamicPriceRangeView.wrap(buffer, offset + UPPER_LIMIT_OF_DYNAMIC_PRICE_RANGE_OFFSET);
    }

    /**
     * Lower Limit of Dynamic Price Range.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowerLimitOfDynamicPriceRange() {
        return lowerLimitOfDynamicPriceRangeView.wrap(buffer, offset + LOWER_LIMIT_OF_DYNAMIC_PRICE_RANGE_OFFSET);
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
        builder.append(", processingTimeOfTradingSystem=");
        Codec.appendText(builder, buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12);
        DynamicPriceLimitTypeCode dynamicPriceLimitTypeCode = dynamicPriceLimitTypeCode();
        if (dynamicPriceLimitTypeCode == null) {
            builder.append(", dynamicPriceLimitTypeCode=").append(dynamicPriceLimitTypeCodeRaw());
        }
        else {
            builder.append(", dynamicPriceLimitTypeCode=").append(dynamicPriceLimitTypeCode.name());
        }
        builder.append(", upperLimitOfDynamicPriceRange=").append(upperLimitOfDynamicPriceRange());
        builder.append(", lowerLimitOfDynamicPriceRange=").append(lowerLimitOfDynamicPriceRange());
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
