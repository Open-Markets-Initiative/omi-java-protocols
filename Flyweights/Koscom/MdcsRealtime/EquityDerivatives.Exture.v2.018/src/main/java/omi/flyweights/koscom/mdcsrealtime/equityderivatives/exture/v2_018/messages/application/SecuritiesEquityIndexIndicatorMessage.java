package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.TextView;

/**
 * Represents the SecuritiesEquityIndexIndicatorMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Equity Index Indicator. Real-time index value indicators for equity-derivatives underlying.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesEquityIndexIndicatorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Equity Index Indicator Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 180;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 20;

    /**
     * Where {@link #securityGroupId()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_ID_OFFSET = 26;

    /**
     * Where {@link #epsCalculation()} starts, from the message's start.
     */
    public static final int EPS_CALCULATION_OFFSET = 28;

    /**
     * Where {@link #eps()} starts, from the message's start.
     */
    public static final int EPS_OFFSET = 29;

    /**
     * The decimal places of {@link #eps()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EPS_DECIMALS = 3;

    /**
     * Where {@link #lossCategory()} starts, from the message's start.
     */
    public static final int LOSS_CATEGORY_OFFSET = 51;

    /**
     * Where {@link #per()} starts, from the message's start.
     */
    public static final int PER_OFFSET = 52;

    /**
     * The decimal places of {@link #per()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PER_DECIMALS = 6;

    /**
     * Where {@link #bpsCalculation()} starts, from the message's start.
     */
    public static final int BPS_CALCULATION_OFFSET = 65;

    /**
     * Where {@link #bps()} starts, from the message's start.
     */
    public static final int BPS_OFFSET = 66;

    /**
     * The decimal places of {@link #bps()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BPS_DECIMALS = 3;

    /**
     * Where {@link #pbr()} starts, from the message's start.
     */
    public static final int PBR_OFFSET = 88;

    /**
     * The decimal places of {@link #pbr()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PBR_DECIMALS = 6;

    /**
     * Where {@link #dpsCalculation()} starts, from the message's start.
     */
    public static final int DPS_CALCULATION_OFFSET = 101;

    /**
     * Where {@link #dps()} starts, from the message's start.
     */
    public static final int DPS_OFFSET = 102;

    /**
     * The decimal places of {@link #dps()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DPS_DECIMALS = 3;

    /**
     * Where {@link #dividendYield()} starts, from the message's start.
     */
    public static final int DIVIDEND_YIELD_OFFSET = 124;

    /**
     * The decimal places of {@link #dividendYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DIVIDEND_YIELD_DECIMALS = 6;

    /**
     * Where {@link #marketCapitalizationTypeCode()} starts, from the message's start.
     */
    public static final int MARKET_CAPITALIZATION_TYPE_CODE_OFFSET = 137;

    /**
     * Where {@link #indexClassificationLevel1()} starts, from the message's start.
     */
    public static final int INDEX_CLASSIFICATION_LEVEL_1_OFFSET = 139;

    /**
     * Where {@link #indexClassificationLevel2()} starts, from the message's start.
     */
    public static final int INDEX_CLASSIFICATION_LEVEL_2_OFFSET = 145;

    /**
     * Where {@link #indexClassificationLevel3()} starts, from the message's start.
     */
    public static final int INDEX_CLASSIFICATION_LEVEL_3_OFFSET = 151;

    /**
     * Where {@link #kospi200SectorCode1()} starts, from the message's start.
     */
    public static final int KOSPI_200_SECTOR_CODE_1_OFFSET = 157;

    /**
     * Where {@link #kospi200SectorCode2()} starts, from the message's start.
     */
    public static final int KOSPI_200_SECTOR_CODE_2_OFFSET = 158;

    /**
     * Where {@link #kospi()} starts, from the message's start.
     */
    public static final int KOSPI_OFFSET = 159;

    /**
     * Where {@link #kosdaq()} starts, from the message's start.
     */
    public static final int KOSDAQ_OFFSET = 160;

    /**
     * Where {@link #kospi100()} starts, from the message's start.
     */
    public static final int KOSPI_100_OFFSET = 161;

    /**
     * Where {@link #kospi50()} starts, from the message's start.
     */
    public static final int KOSPI_50_OFFSET = 162;

    /**
     * Where {@link #kosdaq150()} starts, from the message's start.
     */
    public static final int KOSDAQ_150_OFFSET = 163;

    /**
     * Where {@link #krx100()} starts, from the message's start.
     */
    public static final int KRX_100_OFFSET = 164;

    /**
     * Where {@link #krx300()} starts, from the message's start.
     */
    public static final int KRX_300_OFFSET = 165;

    /**
     * Where {@link #kospi200HighDividendYieldIndex()} starts, from the message's start.
     */
    public static final int KOSPI_200_HIGH_DIVIDEND_YIELD_INDEX_OFFSET = 166;

    /**
     * Where {@link #krxBbigIndex()} starts, from the message's start.
     */
    public static final int KRX_BBIG_INDEX_OFFSET = 167;

    /**
     * Where {@link #krxSecondaryBatteryTop10Index()} starts, from the message's start.
     */
    public static final int KRX_SECONDARY_BATTERY_TOP_10_INDEX_OFFSET = 168;

    /**
     * Where {@link #krxBioTop10Index()} starts, from the message's start.
     */
    public static final int KRX_BIO_TOP_10_INDEX_OFFSET = 169;

    /**
     * Where {@link #koreaValueUpIndex()} starts, from the message's start.
     */
    public static final int KOREA_VALUE_UP_INDEX_OFFSET = 170;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 179;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView securityGroupIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView indexClassificationLevel1View = new TextView(6, (byte) ' ', false, true);

    private final TextView indexClassificationLevel2View = new TextView(6, (byte) ' ', false, true);

    private final TextView indexClassificationLevel3View = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesEquityIndexIndicatorMessage() {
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
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroupId() {
        return securityGroupIdView.wrap(buffer, offset + SECURITY_GROUP_ID_OFFSET);
    }

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupIdRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_GROUP_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Y/N to EPS Calculation.
     *
     * @return the character
     */
    public char epsCalculation() {
        return (char) (buffer.getByte(offset + EPS_CALCULATION_OFFSET) & 0xFF);
    }

    /**
     * EPS.
     *
     * @return the raw integer, the value times ten to the power of EPS_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long eps() {
        return Codec.getTextDecimal(buffer, offset + EPS_OFFSET, 22, 3, true);
    }

    /**
     * Y/N to Loss(whether a value of EPS is positive or negative).
     *
     * @return the character
     */
    public char lossCategory() {
        return (char) (buffer.getByte(offset + LOSS_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * PER.
     *
     * @return the raw integer, the value times ten to the power of PER_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long per() {
        return Codec.getTextDecimal(buffer, offset + PER_OFFSET, 13, 6, true);
    }

    /**
     * BPS Calculation.
     *
     * @return the character
     */
    public char bpsCalculation() {
        return (char) (buffer.getByte(offset + BPS_CALCULATION_OFFSET) & 0xFF);
    }

    /**
     * Book-value Per Share.
     *
     * @return the raw integer, the value times ten to the power of BPS_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bps() {
        return Codec.getTextDecimal(buffer, offset + BPS_OFFSET, 22, 3, true);
    }

    /**
     * Price-to-book Ratio.
     *
     * @return the raw integer, the value times ten to the power of PBR_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long pbr() {
        return Codec.getTextDecimal(buffer, offset + PBR_OFFSET, 13, 6, true);
    }

    /**
     * Y/N to DPS Calculation.
     *
     * @return the character
     */
    public char dpsCalculation() {
        return (char) (buffer.getByte(offset + DPS_CALCULATION_OFFSET) & 0xFF);
    }

    /**
     * Dividend per Share.
     *
     * @return the raw integer, the value times ten to the power of DPS_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long dps() {
        return Codec.getTextDecimal(buffer, offset + DPS_OFFSET, 22, 3, true);
    }

    /**
     * The dividend yield is a ratio that how much dividends an investor would receive relative to the amounts of investment.
     *
     * @return the raw integer, the value times ten to the power of DIVIDEND_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long dividendYield() {
        return Codec.getTextDecimal(buffer, offset + DIVIDEND_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * Market Capitalization Type Code KOSPI(0: N/A, 1: Large, 2: Medium, 3: Small) KOSDAQ(0: N/A, 1: Large, 2: Medium, 3: Small).
     *
     * @return the character
     */
    public char marketCapitalizationTypeCode() {
        return (char) (buffer.getByte(offset + MARKET_CAPITALIZATION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Index Classification_Level 1(Six digits).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexClassificationLevel1() {
        return indexClassificationLevel1View.wrap(buffer, offset + INDEX_CLASSIFICATION_LEVEL_1_OFFSET);
    }

    /**
     * Index Classification_Level 1(Six digits).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexClassificationLevel1Raw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_CLASSIFICATION_LEVEL_1_OFFSET);
    }

    /**
     * Index Classification_Level 2(Six digits).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexClassificationLevel2() {
        return indexClassificationLevel2View.wrap(buffer, offset + INDEX_CLASSIFICATION_LEVEL_2_OFFSET);
    }

    /**
     * Index Classification_Level 2(Six digits).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexClassificationLevel2Raw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_CLASSIFICATION_LEVEL_2_OFFSET);
    }

    /**
     * Index Classification_Level 3(Six digits).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexClassificationLevel3() {
        return indexClassificationLevel3View.wrap(buffer, offset + INDEX_CLASSIFICATION_LEVEL_3_OFFSET);
    }

    /**
     * Index Classification_Level 3(Six digits).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexClassificationLevel3Raw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_CLASSIFICATION_LEVEL_3_OFFSET);
    }

    /**
     * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
     *
     * @return the character
     */
    public char kospi200SectorCode1() {
        return (char) (buffer.getByte(offset + KOSPI_200_SECTOR_CODE_1_OFFSET) & 0xFF);
    }

    /**
     * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
     *
     * @return the character
     */
    public char kospi200SectorCode2() {
        return (char) (buffer.getByte(offset + KOSPI_200_SECTOR_CODE_2_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI).
     *
     * @return the character
     */
    public char kospi() {
        return (char) (buffer.getByte(offset + KOSPI_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSDAQ).
     *
     * @return the character
     */
    public char kosdaq() {
        return (char) (buffer.getByte(offset + KOSDAQ_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI 100).
     *
     * @return the character
     */
    public char kospi100() {
        return (char) (buffer.getByte(offset + KOSPI_100_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI 50).
     *
     * @return the character
     */
    public char kospi50() {
        return (char) (buffer.getByte(offset + KOSPI_50_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSDAQ 150).
     *
     * @return the character
     */
    public char kosdaq150() {
        return (char) (buffer.getByte(offset + KOSDAQ_150_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KRX100).
     *
     * @return the character
     */
    public char krx100() {
        return (char) (buffer.getByte(offset + KRX_100_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KRX 300).
     *
     * @return the character
     */
    public char krx300() {
        return (char) (buffer.getByte(offset + KRX_300_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI200 High Dividend Yield Index).
     *
     * @return the character
     */
    public char kospi200HighDividendYieldIndex() {
        return (char) (buffer.getByte(offset + KOSPI_200_HIGH_DIVIDEND_YIELD_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KRX BBIG Index).
     *
     * @return the character
     */
    public char krxBbigIndex() {
        return (char) (buffer.getByte(offset + KRX_BBIG_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KRX Secondary Battery TOP 10 Index).
     *
     * @return the character
     */
    public char krxSecondaryBatteryTop10Index() {
        return (char) (buffer.getByte(offset + KRX_SECONDARY_BATTERY_TOP_10_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KRX Bio TOP 10 Index).
     *
     * @return the character
     */
    public char krxBioTop10Index() {
        return (char) (buffer.getByte(offset + KRX_BIO_TOP_10_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of Korea Value-up Index).
     *
     * @return the character
     */
    public char koreaValueUpIndex() {
        return (char) (buffer.getByte(offset + KOREA_VALUE_UP_INDEX_OFFSET) & 0xFF);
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
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", securityGroupId=").append(securityGroupId());
        builder.append(", epsCalculation=").append(epsCalculation());
        builder.append(", eps=");
        Codec.appendText(builder, buffer, offset + EPS_OFFSET, 22);
        builder.append(", lossCategory=").append(lossCategory());
        builder.append(", per=");
        Codec.appendText(builder, buffer, offset + PER_OFFSET, 13);
        builder.append(", bpsCalculation=").append(bpsCalculation());
        builder.append(", bps=");
        Codec.appendText(builder, buffer, offset + BPS_OFFSET, 22);
        builder.append(", pbr=");
        Codec.appendText(builder, buffer, offset + PBR_OFFSET, 13);
        builder.append(", dpsCalculation=").append(dpsCalculation());
        builder.append(", dps=");
        Codec.appendText(builder, buffer, offset + DPS_OFFSET, 22);
        builder.append(", dividendYield=");
        Codec.appendText(builder, buffer, offset + DIVIDEND_YIELD_OFFSET, 13);
        builder.append(", marketCapitalizationTypeCode=").append(marketCapitalizationTypeCode());
        builder.append(", indexClassificationLevel1=").append(indexClassificationLevel1());
        builder.append(", indexClassificationLevel2=").append(indexClassificationLevel2());
        builder.append(", indexClassificationLevel3=").append(indexClassificationLevel3());
        builder.append(", kospi200SectorCode1=").append(kospi200SectorCode1());
        builder.append(", kospi200SectorCode2=").append(kospi200SectorCode2());
        builder.append(", kospi=").append(kospi());
        builder.append(", kosdaq=").append(kosdaq());
        builder.append(", kospi100=").append(kospi100());
        builder.append(", kospi50=").append(kospi50());
        builder.append(", kosdaq150=").append(kosdaq150());
        builder.append(", krx100=").append(krx100());
        builder.append(", krx300=").append(krx300());
        builder.append(", kospi200HighDividendYieldIndex=").append(kospi200HighDividendYieldIndex());
        builder.append(", krxBbigIndex=").append(krxBbigIndex());
        builder.append(", krxSecondaryBatteryTop10Index=").append(krxSecondaryBatteryTop10Index());
        builder.append(", krxBioTop10Index=").append(krxBioTop10Index());
        builder.append(", koreaValueUpIndex=").append(koreaValueUpIndex());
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
