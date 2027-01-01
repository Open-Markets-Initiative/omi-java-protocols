package omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums.EarlyRedemptionCriteriaCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesEtnEarlyRedemptionMessage message from the SecuritiesB protocol.
 *
 * <p>
 * ETN Early Redemption Criteria reference.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesEtnEarlyRedemptionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Etn Early Redemption Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 83;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #etnEarlyRedemptionPeriod()} starts, from the message's start.
     */
    public static final int ETN_EARLY_REDEMPTION_PERIOD_OFFSET = 20;

    /**
     * Where {@link #earlyRedemptionAppraisalDate()} starts, from the message's start.
     */
    public static final int EARLY_REDEMPTION_APPRAISAL_DATE_OFFSET = 22;

    /**
     * Where {@link #earlyRedemptionCriteriaCode()} starts, from the message's start.
     */
    public static final int EARLY_REDEMPTION_CRITERIA_CODE_OFFSET = 30;

    /**
     * Where {@link #earlyRedemptionBaseIndex1()} starts, from the message's start.
     */
    public static final int EARLY_REDEMPTION_BASE_INDEX_1_OFFSET = 31;

    /**
     * The decimal places of {@link #earlyRedemptionBaseIndex1()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EARLY_REDEMPTION_BASE_INDEX_1_DECIMALS = 2;

    /**
     * Where {@link #earlyRedemptionBaseIndex2()} starts, from the message's start.
     */
    public static final int EARLY_REDEMPTION_BASE_INDEX_2_OFFSET = 41;

    /**
     * The decimal places of {@link #earlyRedemptionBaseIndex2()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EARLY_REDEMPTION_BASE_INDEX_2_DECIMALS = 2;

    /**
     * Where {@link #earlyRedemptionPrice()} starts, from the message's start.
     */
    public static final int EARLY_REDEMPTION_PRICE_OFFSET = 51;

    /**
     * The decimal places of {@link #earlyRedemptionPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EARLY_REDEMPTION_PRICE_DECIMALS = 2;

    /**
     * Where {@link #earlyRepemptionPaymentDate()} starts, from the message's start.
     */
    public static final int EARLY_REPEMPTION_PAYMENT_DATE_OFFSET = 74;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 82;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView etnEarlyRedemptionPeriodView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesEtnEarlyRedemptionMessage() {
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
     * To identify the period of early redemption for loss protection ETN Available to choose only if ETN Early Redemption Possibility is [Y] ▦▦Code Values▦▦ 01: Permanent(everyday) 02: Every three months 03.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView etnEarlyRedemptionPeriod() {
        return etnEarlyRedemptionPeriodView.wrap(buffer, offset + ETN_EARLY_REDEMPTION_PERIOD_OFFSET);
    }

    /**
     * To identify the period of early redemption for loss protection ETN Available to choose only if ETN Early Redemption Possibility is [Y] ▦▦Code Values▦▦ 01: Permanent(everyday) 02: Every three months 03.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long etnEarlyRedemptionPeriodRaw() {
        return (Codec.getShortBE(buffer, offset + ETN_EARLY_REDEMPTION_PERIOD_OFFSET) & 0xFFFFL);
    }

    /**
     * Early Redemption Appraisal Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long earlyRedemptionAppraisalDate() {
        return Codec.getClock(buffer, offset + EARLY_REDEMPTION_APPRAISAL_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Criteria-Relation Code between Early Redemption Base Index 1 and Early Redemption Base Index 2 In case of multiple criteria, the constraint is Base Index 1 &lt; Base Index 2 ▦▦Code Values▦▦ 1:Single Crit.
     *
     * @return the value, or null when the protocol declares none for {@link #earlyRedemptionCriteriaCodeRaw()}
     */
    public EarlyRedemptionCriteriaCode earlyRedemptionCriteriaCode() {
        return EarlyRedemptionCriteriaCode.get(earlyRedemptionCriteriaCodeRaw());
    }

    /**
     * Criteria-Relation Code between Early Redemption Base Index 1 and Early Redemption Base Index 2 In case of multiple criteria, the constraint is Base Index 1 &lt; Base Index 2 ▦▦Code Values▦▦ 1:Single Crit.
     *
     * @return the value as it was sent
     */
    public char earlyRedemptionCriteriaCodeRaw() {
        return (char) (buffer.getByte(offset + EARLY_REDEMPTION_CRITERIA_CODE_OFFSET) & 0xFF);
    }

    /**
     * Early Redemption_Base Index 1.
     *
     * @return the raw integer, the value times ten to the power of EARLY_REDEMPTION_BASE_INDEX_1_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long earlyRedemptionBaseIndex1() {
        return Codec.getTextDecimal(buffer, offset + EARLY_REDEMPTION_BASE_INDEX_1_OFFSET, 10, 2, true);
    }

    /**
     * Early Redemption_Base Index 2.
     *
     * @return the raw integer, the value times ten to the power of EARLY_REDEMPTION_BASE_INDEX_2_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long earlyRedemptionBaseIndex2() {
        return Codec.getTextDecimal(buffer, offset + EARLY_REDEMPTION_BASE_INDEX_2_OFFSET, 10, 2, true);
    }

    /**
     * Early Redemption Price.
     *
     * @return the raw integer, the value times ten to the power of EARLY_REDEMPTION_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long earlyRedemptionPrice() {
        return Codec.getTextDecimal(buffer, offset + EARLY_REDEMPTION_PRICE_OFFSET, 23, 2, true);
    }

    /**
     * Early Repemption Payment Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long earlyRepemptionPaymentDate() {
        return Codec.getClock(buffer, offset + EARLY_REPEMPTION_PAYMENT_DATE_OFFSET, 8, "yyyyoodd");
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
        builder.append(", isinCode=").append(isinCode());
        builder.append(", etnEarlyRedemptionPeriod=").append(etnEarlyRedemptionPeriod());
        builder.append(", earlyRedemptionAppraisalDate=");
        Codec.appendText(builder, buffer, offset + EARLY_REDEMPTION_APPRAISAL_DATE_OFFSET, 8);
        EarlyRedemptionCriteriaCode earlyRedemptionCriteriaCode = earlyRedemptionCriteriaCode();
        if (earlyRedemptionCriteriaCode == null) {
            builder.append(", earlyRedemptionCriteriaCode=").append(earlyRedemptionCriteriaCodeRaw());
        }
        else {
            builder.append(", earlyRedemptionCriteriaCode=").append(earlyRedemptionCriteriaCode.name());
        }
        builder.append(", earlyRedemptionBaseIndex1=");
        Codec.appendText(builder, buffer, offset + EARLY_REDEMPTION_BASE_INDEX_1_OFFSET, 10);
        builder.append(", earlyRedemptionBaseIndex2=");
        Codec.appendText(builder, buffer, offset + EARLY_REDEMPTION_BASE_INDEX_2_OFFSET, 10);
        builder.append(", earlyRedemptionPrice=");
        Codec.appendText(builder, buffer, offset + EARLY_REDEMPTION_PRICE_OFFSET, 23);
        builder.append(", earlyRepemptionPaymentDate=");
        Codec.appendText(builder, buffer, offset + EARLY_REPEMPTION_PAYMENT_DATE_OFFSET, 8);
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
