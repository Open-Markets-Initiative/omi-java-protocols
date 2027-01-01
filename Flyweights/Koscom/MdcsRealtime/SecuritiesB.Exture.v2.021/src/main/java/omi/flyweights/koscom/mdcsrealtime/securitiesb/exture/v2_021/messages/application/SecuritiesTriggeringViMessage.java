package omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums.ViStatusCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums.ViTypeCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesTriggeringViMessage message from the SecuritiesB protocol.
 *
 * <p>
 * Triggering/Removing VI (Volatility Interruption). Per-issue VI trigger or release event.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesTriggeringViMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Triggering Vi Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 111;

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
     * Where {@link #theTimeEndingVi()} starts, from the message's start.
     */
    public static final int THE_TIME_ENDING_VI_OFFSET = 40;

    /**
     * Where {@link #viStatusCode()} starts, from the message's start.
     */
    public static final int VI_STATUS_CODE_OFFSET = 49;

    /**
     * Where {@link #viTypeCode()} starts, from the message's start.
     */
    public static final int VI_TYPE_CODE_OFFSET = 50;

    /**
     * Where {@link #aBasePriceToTriggerStaticVi()} starts, from the message's start.
     */
    public static final int A_BASE_PRICE_TO_TRIGGER_STATIC_VI_OFFSET = 51;

    /**
     * Where {@link #aBasePriceToTriggerDynamicVi()} starts, from the message's start.
     */
    public static final int A_BASE_PRICE_TO_TRIGGER_DYNAMIC_VI_OFFSET = 62;

    /**
     * Where {@link #viTriggeringPrice()} starts, from the message's start.
     */
    public static final int VI_TRIGGERING_PRICE_OFFSET = 73;

    /**
     * Where {@link #disparateRatioToTriggerStaticVi()} starts, from the message's start.
     */
    public static final int DISPARATE_RATIO_TO_TRIGGER_STATIC_VI_OFFSET = 84;

    /**
     * The decimal places of {@link #disparateRatioToTriggerStaticVi()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DISPARATE_RATIO_TO_TRIGGER_STATIC_VI_DECIMALS = 6;

    /**
     * Where {@link #disparateRatioToTriggerDynamicVi()} starts, from the message's start.
     */
    public static final int DISPARATE_RATIO_TO_TRIGGER_DYNAMIC_VI_OFFSET = 97;

    /**
     * The decimal places of {@link #disparateRatioToTriggerDynamicVi()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DISPARATE_RATIO_TO_TRIGGER_DYNAMIC_VI_DECIMALS = 6;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 110;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView aBasePriceToTriggerStaticViView = new TextView(11, (byte) '0', true, false);

    private final TextView aBasePriceToTriggerDynamicViView = new TextView(11, (byte) '0', true, false);

    private final TextView viTriggeringPriceView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesTriggeringViMessage() {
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
     * HHMMSSuuuuuu
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long processingTimeOfTradingSystem() {
        return Codec.getClock(buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12, "hhiissffffff");
    }

    /**
     * The time ending VI.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long theTimeEndingVi() {
        return Codec.getClock(buffer, offset + THE_TIME_ENDING_VI_OFFSET, 9, "hhiissfff");
    }

    /**
     * A code to show triggering or removal of VI 1: VI triggered 2: VI removed.
     *
     * @return the value, or null when the protocol declares none for {@link #viStatusCodeRaw()}
     */
    public ViStatusCode viStatusCode() {
        return ViStatusCode.get(viStatusCodeRaw());
    }

    /**
     * A code to show triggering or removal of VI 1: VI triggered 2: VI removed.
     *
     * @return the value as it was sent
     */
    public char viStatusCodeRaw() {
        return (char) (buffer.getByte(offset + VI_STATUS_CODE_OFFSET) & 0xFF);
    }

    /**
     * A code to distinguish static VI or dynamic VI 1: Static VI 2: Dynamic VI 3: Static/Dynamic VI.
     *
     * @return the value, or null when the protocol declares none for {@link #viTypeCodeRaw()}
     */
    public ViTypeCode viTypeCode() {
        return ViTypeCode.get(viTypeCodeRaw());
    }

    /**
     * A code to distinguish static VI or dynamic VI 1: Static VI 2: Dynamic VI 3: Static/Dynamic VI.
     *
     * @return the value as it was sent
     */
    public char viTypeCodeRaw() {
        return (char) (buffer.getByte(offset + VI_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A Base Price to trigger Static VI.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aBasePriceToTriggerStaticVi() {
        return aBasePriceToTriggerStaticViView.wrap(buffer, offset + A_BASE_PRICE_TO_TRIGGER_STATIC_VI_OFFSET);
    }

    /**
     * A Base Price to trigger dynamic VI.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aBasePriceToTriggerDynamicVi() {
        return aBasePriceToTriggerDynamicViView.wrap(buffer, offset + A_BASE_PRICE_TO_TRIGGER_DYNAMIC_VI_OFFSET);
    }

    /**
     * A price to tigger VI.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView viTriggeringPrice() {
        return viTriggeringPriceView.wrap(buffer, offset + VI_TRIGGERING_PRICE_OFFSET);
    }

    /**
     * A disparate ratio of a base price to an expected price to trigger static VI.
     *
     * @return the raw integer, the value times ten to the power of DISPARATE_RATIO_TO_TRIGGER_STATIC_VI_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long disparateRatioToTriggerStaticVi() {
        return Codec.getTextDecimal(buffer, offset + DISPARATE_RATIO_TO_TRIGGER_STATIC_VI_OFFSET, 13, 6, true);
    }

    /**
     * A disparate ratio of a previously traded price to an expected price to trigger dynamic VI.
     *
     * @return the raw integer, the value times ten to the power of DISPARATE_RATIO_TO_TRIGGER_DYNAMIC_VI_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long disparateRatioToTriggerDynamicVi() {
        return Codec.getTextDecimal(buffer, offset + DISPARATE_RATIO_TO_TRIGGER_DYNAMIC_VI_OFFSET, 13, 6, true);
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
        builder.append(", theTimeEndingVi=");
        Codec.appendText(builder, buffer, offset + THE_TIME_ENDING_VI_OFFSET, 9);
        ViStatusCode viStatusCode = viStatusCode();
        if (viStatusCode == null) {
            builder.append(", viStatusCode=").append(viStatusCodeRaw());
        }
        else {
            builder.append(", viStatusCode=").append(viStatusCode.name());
        }
        ViTypeCode viTypeCode = viTypeCode();
        if (viTypeCode == null) {
            builder.append(", viTypeCode=").append(viTypeCodeRaw());
        }
        else {
            builder.append(", viTypeCode=").append(viTypeCode.name());
        }
        builder.append(", aBasePriceToTriggerStaticVi=").append(aBasePriceToTriggerStaticVi());
        builder.append(", aBasePriceToTriggerDynamicVi=").append(aBasePriceToTriggerDynamicVi());
        builder.append(", viTriggeringPrice=").append(viTriggeringPrice());
        builder.append(", disparateRatioToTriggerStaticVi=");
        Codec.appendText(builder, buffer, offset + DISPARATE_RATIO_TO_TRIGGER_STATIC_VI_OFFSET, 13);
        builder.append(", disparateRatioToTriggerDynamicVi=");
        Codec.appendText(builder, buffer, offset + DISPARATE_RATIO_TO_TRIGGER_DYNAMIC_VI_OFFSET, 13);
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
