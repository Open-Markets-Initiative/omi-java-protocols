package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.TextView;

/**
 * Represents the BondPrimeIndexMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>
 * Bond Prime Index intraday calculation. Reports clean and total-earnings index values plus their weighted variants and average duration / convexity / yield for one Group Code and Maturity Code pair.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondPrimeIndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bond Prime Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 177;

    /**
     * Where {@link #calculatingDate()} starts, from the message's start.
     */
    public static final int CALCULATING_DATE_OFFSET = 0;

    /**
     * Where {@link #calculatingTime()} starts, from the message's start.
     */
    public static final int CALCULATING_TIME_OFFSET = 8;

    /**
     * Where {@link #groupCode()} starts, from the message's start.
     */
    public static final int GROUP_CODE_OFFSET = 16;

    /**
     * Where {@link #maturityCode()} starts, from the message's start.
     */
    public static final int MATURITY_CODE_OFFSET = 21;

    /**
     * Where {@link #cleanPriceIndexKrx()} starts, from the message's start.
     */
    public static final int CLEAN_PRICE_INDEX_KRX_OFFSET = 24;

    /**
     * The decimal places of {@link #cleanPriceIndexKrx()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CLEAN_PRICE_INDEX_KRX_DECIMALS = 6;

    /**
     * Where {@link #totalEarningsIndex()} starts, from the message's start.
     */
    public static final int TOTAL_EARNINGS_INDEX_OFFSET = 40;

    /**
     * The decimal places of {@link #totalEarningsIndex()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_EARNINGS_INDEX_DECIMALS = 6;

    /**
     * Where {@link #cleanPriceIndexWeight()} starts, from the message's start.
     */
    public static final int CLEAN_PRICE_INDEX_WEIGHT_OFFSET = 56;

    /**
     * The decimal places of {@link #cleanPriceIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CLEAN_PRICE_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #totalEarningsIndexWeight()} starts, from the message's start.
     */
    public static final int TOTAL_EARNINGS_INDEX_WEIGHT_OFFSET = 72;

    /**
     * The decimal places of {@link #totalEarningsIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_EARNINGS_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #weightOfCleanIndexValueForIntegrityIndexWeight()} starts, from the message's start.
     */
    public static final int WEIGHT_OF_CLEAN_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET = 88;

    /**
     * The decimal places of {@link #weightOfCleanIndexValueForIntegrityIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int WEIGHT_OF_CLEAN_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #weightOfSumIndexValueForIntegrityIndexWeight()} starts, from the message's start.
     */
    public static final int WEIGHT_OF_SUM_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET = 104;

    /**
     * The decimal places of {@link #weightOfSumIndexValueForIntegrityIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int WEIGHT_OF_SUM_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #averageDuration()} starts, from the message's start.
     */
    public static final int AVERAGE_DURATION_OFFSET = 120;

    /**
     * The decimal places of {@link #averageDuration()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_DURATION_DECIMALS = 6;

    /**
     * Where {@link #averageConvexity()} starts, from the message's start.
     */
    public static final int AVERAGE_CONVEXITY_OFFSET = 136;

    /**
     * The decimal places of {@link #averageConvexity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_CONVEXITY_DECIMALS = 6;

    /**
     * Where {@link #averageYld()} starts, from the message's start.
     */
    public static final int AVERAGE_YLD_OFFSET = 152;

    /**
     * The decimal places of {@link #averageYld()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_YLD_DECIMALS = 6;

    /**
     * Where {@link #transmissionTime()} starts, from the message's start.
     */
    public static final int TRANSMISSION_TIME_OFFSET = 168;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 176;

    private final TextView groupCodeView = new TextView(5, (byte) ' ', false, true);

    private final TextView maturityCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondPrimeIndexMessage() {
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
     * Calculation date in YYYYMMDD format.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long calculatingDate() {
        return Codec.getClock(buffer, offset + CALCULATING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Calculation time in HHMMSS plus two trailing spaces.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long calculatingTime() {
        return Codec.getClock(buffer, offset + CALCULATING_TIME_OFFSET, 8, "hhiiss");
    }

    /**
     * Bond Prime Index Group Code. JA000 group identifier; check the TR-CODE for the specific group.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView groupCode() {
        return groupCodeView.wrap(buffer, offset + GROUP_CODE_OFFSET);
    }

    /**
     * Bond Prime Index Group Code. JA000 group identifier; check the TR-CODE for the specific group.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + GROUP_CODE_OFFSET);
    }

    /**
     * Bond Prime Index Maturity Code. JA000 maturity identifier; check the TR-CODE for the specific maturity bucket.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturityCode() {
        return maturityCodeView.wrap(buffer, offset + MATURITY_CODE_OFFSET);
    }

    /**
     * Bond Prime Index Maturity Code. JA000 maturity identifier; check the TR-CODE for the specific maturity bucket.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long maturityCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MATURITY_CODE_OFFSET);
    }

    /**
     * Clean price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CLEAN_PRICE_INDEX_KRX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long cleanPriceIndexKrx() {
        return Codec.getTextDecimal(buffer, offset + CLEAN_PRICE_INDEX_KRX_OFFSET, 16, 6, true);
    }

    /**
     * Total earnings index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of TOTAL_EARNINGS_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalEarningsIndex() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_EARNINGS_INDEX_OFFSET, 16, 6, true);
    }

    /**
     * Weighted clean price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CLEAN_PRICE_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long cleanPriceIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + CLEAN_PRICE_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Weighted total earnings index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of TOTAL_EARNINGS_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalEarningsIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_EARNINGS_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Integrity-index weight for the clean index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of WEIGHT_OF_CLEAN_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long weightOfCleanIndexValueForIntegrityIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + WEIGHT_OF_CLEAN_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Integrity-index weight for the sum index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of WEIGHT_OF_SUM_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long weightOfSumIndexValueForIntegrityIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + WEIGHT_OF_SUM_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Average duration across the index constituents (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_DURATION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageDuration() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_DURATION_OFFSET, 16, 6, true);
    }

    /**
     * Average convexity across the index constituents (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_CONVEXITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageConvexity() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_CONVEXITY_OFFSET, 16, 6, true);
    }

    /**
     * Average yield across the index constituents (16 ASCII digits with 6 implied decimal places). Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_YLD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageYld() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_YLD_OFFSET, 16, 6, true);
    }

    /**
     * Transmission time in HHMMSSMM format (8 ASCII digits).
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long transmissionTime() {
        return Codec.getClock(buffer, offset + TRANSMISSION_TIME_OFFSET, 8, "hhiissff");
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
        builder.append("calculatingDate=");
        Codec.appendText(builder, buffer, offset + CALCULATING_DATE_OFFSET, 8);
        builder.append(", calculatingTime=");
        Codec.appendText(builder, buffer, offset + CALCULATING_TIME_OFFSET, 8);
        builder.append(", groupCode=").append(groupCode());
        builder.append(", maturityCode=").append(maturityCode());
        builder.append(", cleanPriceIndexKrx=");
        Codec.appendText(builder, buffer, offset + CLEAN_PRICE_INDEX_KRX_OFFSET, 16);
        builder.append(", totalEarningsIndex=");
        Codec.appendText(builder, buffer, offset + TOTAL_EARNINGS_INDEX_OFFSET, 16);
        builder.append(", cleanPriceIndexWeight=");
        Codec.appendText(builder, buffer, offset + CLEAN_PRICE_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", totalEarningsIndexWeight=");
        Codec.appendText(builder, buffer, offset + TOTAL_EARNINGS_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", weightOfCleanIndexValueForIntegrityIndexWeight=");
        Codec.appendText(builder, buffer, offset + WEIGHT_OF_CLEAN_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", weightOfSumIndexValueForIntegrityIndexWeight=");
        Codec.appendText(builder, buffer, offset + WEIGHT_OF_SUM_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", averageDuration=");
        Codec.appendText(builder, buffer, offset + AVERAGE_DURATION_OFFSET, 16);
        builder.append(", averageConvexity=");
        Codec.appendText(builder, buffer, offset + AVERAGE_CONVEXITY_OFFSET, 16);
        builder.append(", averageYld=");
        Codec.appendText(builder, buffer, offset + AVERAGE_YLD_OFFSET, 16);
        builder.append(", transmissionTime=");
        Codec.appendText(builder, buffer, offset + TRANSMISSION_TIME_OFFSET, 8);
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
