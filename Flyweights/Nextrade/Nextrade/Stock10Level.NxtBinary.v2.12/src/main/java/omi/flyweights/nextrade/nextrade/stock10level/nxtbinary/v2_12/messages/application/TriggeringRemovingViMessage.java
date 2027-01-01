package omi.flyweights.nextrade.nextrade.stock10level.nxtbinary.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.stock10level.nxtbinary.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.stock10level.nxtbinary.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.stock10level.nxtbinary.v2_12.types.Message;
import omi.flyweights.nextrade.nextrade.stock10level.nxtbinary.v2_12.types.TextView;

/**
 * Represents the TriggeringRemovingViMessage message from the Stock10Level protocol.
 *
 * <p>
 * Triggering/removing VI (Volatility Interruption).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TriggeringRemovingViMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Triggering Removing Vi Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 89;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 4;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 6;

    /**
     * Where {@link #aDesignatedNumberForAnIssueFromKrx()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET = 18;

    /**
     * Where {@link #processingTimeOfTradingSystem()} starts, from the message's start.
     */
    public static final int PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET = 22;

    /**
     * Where {@link #theTimeEndingVi()} starts, from the message's start.
     */
    public static final int THE_TIME_ENDING_VI_OFFSET = 34;

    /**
     * Where {@link #viStatusCode()} starts, from the message's start.
     */
    public static final int VI_STATUS_CODE_OFFSET = 43;

    /**
     * Where {@link #viTypeCode()} starts, from the message's start.
     */
    public static final int VI_TYPE_CODE_OFFSET = 44;

    /**
     * Where {@link #aBasePriceToTriggerStaticVi()} starts, from the message's start.
     */
    public static final int A_BASE_PRICE_TO_TRIGGER_STATIC_VI_OFFSET = 45;

    /**
     * Where {@link #aBasePriceToTriggerDynamicVi()} starts, from the message's start.
     */
    public static final int A_BASE_PRICE_TO_TRIGGER_DYNAMIC_VI_OFFSET = 53;

    /**
     * Where {@link #viTriggeringPrice()} starts, from the message's start.
     */
    public static final int VI_TRIGGERING_PRICE_OFFSET = 61;

    /**
     * Where {@link #disparateRatioToTriggerStaticVi()} starts, from the message's start.
     */
    public static final int DISPARATE_RATIO_TO_TRIGGER_STATIC_VI_OFFSET = 69;

    /**
     * Where {@link #disparateRatioToTriggerDynamicVi()} starts, from the message's start.
     */
    public static final int DISPARATE_RATIO_TO_TRIGGER_DYNAMIC_VI_OFFSET = 77;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 85;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView theTimeEndingViView = new TextView(9, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TriggeringRemovingViMessage() {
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
     * @return the value
     */
    public int messageSequenceNumber() {
        return Codec.getIntLE(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET);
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
     * A designated number for each issue on a daily basis from KRX.
     *
     * @return the value
     */
    public int aDesignatedNumberForAnIssueFromKrx() {
        return Codec.getIntLE(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET);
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
     * The time ending VI.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView theTimeEndingVi() {
        return theTimeEndingViView.wrap(buffer, offset + THE_TIME_ENDING_VI_OFFSET);
    }

    /**
     * A code to show triggering or removal of VI 1: VI triggered 2: VI removed.
     *
     * @return the character
     */
    public char viStatusCode() {
        return (char) (buffer.getByte(offset + VI_STATUS_CODE_OFFSET) & 0xFF);
    }

    /**
     * A code to distinguish static VI or dynamic VI 1: Static VI 2: Dynamic VI 3: Static/Dynamic VI 4. Extended VI.
     *
     * @return the character
     */
    public char viTypeCode() {
        return (char) (buffer.getByte(offset + VI_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A Base Price to trigger Static VI - if there is no previous single-price (call auction) execution price, base price is set.
     *
     * @return the value
     */
    public double aBasePriceToTriggerStaticVi() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + A_BASE_PRICE_TO_TRIGGER_STATIC_VI_OFFSET));
    }

    /**
     * A Base Price to trigger dynamic VI.
     *
     * @return the value
     */
    public double aBasePriceToTriggerDynamicVi() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + A_BASE_PRICE_TO_TRIGGER_DYNAMIC_VI_OFFSET));
    }

    /**
     * A price to trigger VI.
     *
     * @return the value
     */
    public double viTriggeringPrice() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + VI_TRIGGERING_PRICE_OFFSET));
    }

    /**
     * A disparate ratio of a base price to an expected price to trigger static VI.
     *
     * @return the value
     */
    public double disparateRatioToTriggerStaticVi() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + DISPARATE_RATIO_TO_TRIGGER_STATIC_VI_OFFSET));
    }

    /**
     * A disparate ratio of a previously traded price to an expected price to trigger dynamic VI.
     *
     * @return the value
     */
    public double disparateRatioToTriggerDynamicVi() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + DISPARATE_RATIO_TO_TRIGGER_DYNAMIC_VI_OFFSET));
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the value
     */
    public int endKeyword() {
        return Codec.getIntLE(buffer, offset + END_KEYWORD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=").append(messageSequenceNumber());
        builder.append(", boardId=").append(boardId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssueFromKrx=").append(aDesignatedNumberForAnIssueFromKrx());
        builder.append(", processingTimeOfTradingSystem=");
        Codec.appendText(builder, buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12);
        builder.append(", theTimeEndingVi=").append(theTimeEndingVi());
        builder.append(", viStatusCode=").append(viStatusCode());
        builder.append(", viTypeCode=").append(viTypeCode());
        builder.append(", aBasePriceToTriggerStaticVi=").append(aBasePriceToTriggerStaticVi());
        builder.append(", aBasePriceToTriggerDynamicVi=").append(aBasePriceToTriggerDynamicVi());
        builder.append(", viTriggeringPrice=").append(viTriggeringPrice());
        builder.append(", disparateRatioToTriggerStaticVi=").append(disparateRatioToTriggerStaticVi());
        builder.append(", disparateRatioToTriggerDynamicVi=").append(disparateRatioToTriggerDynamicVi());
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
