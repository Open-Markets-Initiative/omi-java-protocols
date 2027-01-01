package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.TextView;

/**
 * Represents the BondKtbIndexMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>
 * Bond KTB Index intraday calculation. Reports total profit, clean price, market price, call and zero re-investment indices, futures basis price, duration, convexity, and YTM for one KTB-based Bond Index ID.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondKtbIndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bond Ktb Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 114;

    /**
     * Where {@link #bondIndexId()} starts, from the message's start.
     */
    public static final int BOND_INDEX_ID_OFFSET = 0;

    /**
     * Where {@link #baseDate()} starts, from the message's start.
     */
    public static final int BASE_DATE_OFFSET = 6;

    /**
     * Where {@link #baseTime()} starts, from the message's start.
     */
    public static final int BASE_TIME_OFFSET = 14;

    /**
     * Where {@link #totalProfitIndex()} starts, from the message's start.
     */
    public static final int TOTAL_PROFIT_INDEX_OFFSET = 20;

    /**
     * The decimal places of {@link #totalProfitIndex()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_PROFIT_INDEX_DECIMALS = 4;

    /**
     * Where {@link #cleanPriceIndexKtb()} starts, from the message's start.
     */
    public static final int CLEAN_PRICE_INDEX_KTB_OFFSET = 31;

    /**
     * The decimal places of {@link #cleanPriceIndexKtb()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CLEAN_PRICE_INDEX_KTB_DECIMALS = 4;

    /**
     * Where {@link #marketPriceIndexKtb()} starts, from the message's start.
     */
    public static final int MARKET_PRICE_INDEX_KTB_OFFSET = 42;

    /**
     * The decimal places of {@link #marketPriceIndexKtb()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PRICE_INDEX_KTB_DECIMALS = 4;

    /**
     * Where {@link #callReinvestmentIndexKtb()} starts, from the message's start.
     */
    public static final int CALL_REINVESTMENT_INDEX_KTB_OFFSET = 53;

    /**
     * The decimal places of {@link #callReinvestmentIndexKtb()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CALL_REINVESTMENT_INDEX_KTB_DECIMALS = 4;

    /**
     * Where {@link #zeroReinvestmentIndexKtb()} starts, from the message's start.
     */
    public static final int ZERO_REINVESTMENT_INDEX_KTB_OFFSET = 64;

    /**
     * The decimal places of {@link #zeroReinvestmentIndexKtb()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ZERO_REINVESTMENT_INDEX_KTB_DECIMALS = 4;

    /**
     * Where {@link #futuresBasisPrice()} starts, from the message's start.
     */
    public static final int FUTURES_BASIS_PRICE_OFFSET = 75;

    /**
     * The decimal places of {@link #futuresBasisPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int FUTURES_BASIS_PRICE_DECIMALS = 2;

    /**
     * Where {@link #duration()} starts, from the message's start.
     */
    public static final int DURATION_OFFSET = 85;

    /**
     * The decimal places of {@link #duration()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DURATION_DECIMALS = 3;

    /**
     * Where {@link #convexity()} starts, from the message's start.
     */
    public static final int CONVEXITY_OFFSET = 92;

    /**
     * The decimal places of {@link #convexity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CONVEXITY_DECIMALS = 3;

    /**
     * Where {@link #averageYtm()} starts, from the message's start.
     */
    public static final int AVERAGE_YTM_OFFSET = 99;

    /**
     * The decimal places of {@link #averageYtm()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_YTM_DECIMALS = 3;

    /**
     * Where {@link #averageForwardYtm()} starts, from the message's start.
     */
    public static final int AVERAGE_FORWARD_YTM_OFFSET = 106;

    /**
     * The decimal places of {@link #averageForwardYtm()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_FORWARD_YTM_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 113;

    private final TextView bondIndexIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondKtbIndexMessage() {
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
     * Bond index identifier. Examples: BGG01T (KTB Index), BGG03T (KTB 10Y Index).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondIndexId() {
        return bondIndexIdView.wrap(buffer, offset + BOND_INDEX_ID_OFFSET);
    }

    /**
     * Bond index identifier. Examples: BGG01T (KTB Index), BGG03T (KTB 10Y Index).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bondIndexIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + BOND_INDEX_ID_OFFSET);
    }

    /**
     * Base date for the index calculation in YYYYMMDD format.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long baseDate() {
        return Codec.getClock(buffer, offset + BASE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Base time for the index calculation in HHMMSS format.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long baseTime() {
        return Codec.getClock(buffer, offset + BASE_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Total profit index (11 ASCII digits with 4 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of TOTAL_PROFIT_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalProfitIndex() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_PROFIT_INDEX_OFFSET, 11, 4, true);
    }

    /**
     * Clean price index (11 ASCII digits with 4 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CLEAN_PRICE_INDEX_KTB_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long cleanPriceIndexKtb() {
        return Codec.getTextDecimal(buffer, offset + CLEAN_PRICE_INDEX_KTB_OFFSET, 11, 4, true);
    }

    /**
     * Market price index (11 ASCII digits with 4 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of MARKET_PRICE_INDEX_KTB_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long marketPriceIndexKtb() {
        return Codec.getTextDecimal(buffer, offset + MARKET_PRICE_INDEX_KTB_OFFSET, 11, 4, true);
    }

    /**
     * Call re-investment index (11 ASCII digits with 4 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CALL_REINVESTMENT_INDEX_KTB_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long callReinvestmentIndexKtb() {
        return Codec.getTextDecimal(buffer, offset + CALL_REINVESTMENT_INDEX_KTB_OFFSET, 11, 4, true);
    }

    /**
     * Zero re-investment index (11 ASCII digits with 4 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of ZERO_REINVESTMENT_INDEX_KTB_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long zeroReinvestmentIndexKtb() {
        return Codec.getTextDecimal(buffer, offset + ZERO_REINVESTMENT_INDEX_KTB_OFFSET, 11, 4, true);
    }

    /**
     * Futures basis price (10 ASCII digits with 2 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of FUTURES_BASIS_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long futuresBasisPrice() {
        return Codec.getTextDecimal(buffer, offset + FUTURES_BASIS_PRICE_OFFSET, 10, 2, true);
    }

    /**
     * Bond index average duration (7 ASCII digits with 3 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of DURATION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long duration() {
        return Codec.getTextDecimal(buffer, offset + DURATION_OFFSET, 7, 3, true);
    }

    /**
     * Bond index average convexity (7 ASCII digits with 3 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CONVEXITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long convexity() {
        return Codec.getTextDecimal(buffer, offset + CONVEXITY_OFFSET, 7, 3, true);
    }

    /**
     * Average yield to maturity (7 ASCII digits with 3 implied decimal places). Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_YTM_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageYtm() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_YTM_OFFSET, 7, 3, true);
    }

    /**
     * Average forward yield to maturity (7 ASCII digits with 3 implied decimal places). Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_FORWARD_YTM_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageForwardYtm() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_FORWARD_YTM_OFFSET, 7, 3, true);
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
        builder.append("bondIndexId=").append(bondIndexId());
        builder.append(", baseDate=");
        Codec.appendText(builder, buffer, offset + BASE_DATE_OFFSET, 8);
        builder.append(", baseTime=");
        Codec.appendText(builder, buffer, offset + BASE_TIME_OFFSET, 6);
        builder.append(", totalProfitIndex=");
        Codec.appendText(builder, buffer, offset + TOTAL_PROFIT_INDEX_OFFSET, 11);
        builder.append(", cleanPriceIndexKtb=");
        Codec.appendText(builder, buffer, offset + CLEAN_PRICE_INDEX_KTB_OFFSET, 11);
        builder.append(", marketPriceIndexKtb=");
        Codec.appendText(builder, buffer, offset + MARKET_PRICE_INDEX_KTB_OFFSET, 11);
        builder.append(", callReinvestmentIndexKtb=");
        Codec.appendText(builder, buffer, offset + CALL_REINVESTMENT_INDEX_KTB_OFFSET, 11);
        builder.append(", zeroReinvestmentIndexKtb=");
        Codec.appendText(builder, buffer, offset + ZERO_REINVESTMENT_INDEX_KTB_OFFSET, 11);
        builder.append(", futuresBasisPrice=");
        Codec.appendText(builder, buffer, offset + FUTURES_BASIS_PRICE_OFFSET, 10);
        builder.append(", duration=");
        Codec.appendText(builder, buffer, offset + DURATION_OFFSET, 7);
        builder.append(", convexity=");
        Codec.appendText(builder, buffer, offset + CONVEXITY_OFFSET, 7);
        builder.append(", averageYtm=");
        Codec.appendText(builder, buffer, offset + AVERAGE_YTM_OFFSET, 7);
        builder.append(", averageForwardYtm=");
        Codec.appendText(builder, buffer, offset + AVERAGE_FORWARD_YTM_OFFSET, 7);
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
