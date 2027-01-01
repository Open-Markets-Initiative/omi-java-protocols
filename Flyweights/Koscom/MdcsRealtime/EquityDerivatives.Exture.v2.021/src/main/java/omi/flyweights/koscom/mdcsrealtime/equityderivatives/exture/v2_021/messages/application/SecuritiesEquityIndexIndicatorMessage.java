package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.BpsCalculation;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.DpsCalculation;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EpsCalculation;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.KoreaValueUpIndex;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Kosdaq;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Kosdaq150;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Kospi;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Kospi100;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Kospi200HighDividendYieldIndex;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Kospi200SectorCode1;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Kospi200SectorCode2;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Kospi50;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Krx100;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.Krx300;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.KrxBbigIndex;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.KrxBioTop10Index;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.KrxSecondaryBatteryTop10Index;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.LossCategory;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.MarketCapitalizationTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.TextView;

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
     * @return the value, or null when the protocol declares none for {@link #epsCalculationRaw()}
     */
    public EpsCalculation epsCalculation() {
        return EpsCalculation.get(epsCalculationRaw());
    }

    /**
     * Y/N to EPS Calculation.
     *
     * @return the value as it was sent
     */
    public char epsCalculationRaw() {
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
     * @return the value, or null when the protocol declares none for {@link #lossCategoryRaw()}
     */
    public LossCategory lossCategory() {
        return LossCategory.get(lossCategoryRaw());
    }

    /**
     * Y/N to Loss(whether a value of EPS is positive or negative).
     *
     * @return the value as it was sent
     */
    public char lossCategoryRaw() {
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
     * @return the value, or null when the protocol declares none for {@link #bpsCalculationRaw()}
     */
    public BpsCalculation bpsCalculation() {
        return BpsCalculation.get(bpsCalculationRaw());
    }

    /**
     * BPS Calculation.
     *
     * @return the value as it was sent
     */
    public char bpsCalculationRaw() {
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
     * @return the value, or null when the protocol declares none for {@link #dpsCalculationRaw()}
     */
    public DpsCalculation dpsCalculation() {
        return DpsCalculation.get(dpsCalculationRaw());
    }

    /**
     * Y/N to DPS Calculation.
     *
     * @return the value as it was sent
     */
    public char dpsCalculationRaw() {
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
     * @return the value, or null when the protocol declares none for {@link #marketCapitalizationTypeCodeRaw()}
     */
    public MarketCapitalizationTypeCode marketCapitalizationTypeCode() {
        return MarketCapitalizationTypeCode.get(marketCapitalizationTypeCodeRaw());
    }

    /**
     * Market Capitalization Type Code KOSPI(0: N/A, 1: Large, 2: Medium, 3: Small) KOSDAQ(0: N/A, 1: Large, 2: Medium, 3: Small).
     *
     * @return the value as it was sent
     */
    public char marketCapitalizationTypeCodeRaw() {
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
     * @return the value, or null when the protocol declares none for {@link #kospi200SectorCode1Raw()}
     */
    public Kospi200SectorCode1 kospi200SectorCode1() {
        return Kospi200SectorCode1.get(kospi200SectorCode1Raw());
    }

    /**
     * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
     *
     * @return the value as it was sent
     */
    public char kospi200SectorCode1Raw() {
        return (char) (buffer.getByte(offset + KOSPI_200_SECTOR_CODE_1_OFFSET) & 0xFF);
    }

    /**
     * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
     *
     * @return the value, or null when the protocol declares none for {@link #kospi200SectorCode2Raw()}
     */
    public Kospi200SectorCode2 kospi200SectorCode2() {
        return Kospi200SectorCode2.get(kospi200SectorCode2Raw());
    }

    /**
     * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
     *
     * @return the value as it was sent
     */
    public char kospi200SectorCode2Raw() {
        return (char) (buffer.getByte(offset + KOSPI_200_SECTOR_CODE_2_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI).
     *
     * @return the value, or null when the protocol declares none for {@link #kospiRaw()}
     */
    public Kospi kospi() {
        return Kospi.get(kospiRaw());
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI).
     *
     * @return the value as it was sent
     */
    public char kospiRaw() {
        return (char) (buffer.getByte(offset + KOSPI_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSDAQ).
     *
     * @return the value, or null when the protocol declares none for {@link #kosdaqRaw()}
     */
    public Kosdaq kosdaq() {
        return Kosdaq.get(kosdaqRaw());
    }

    /**
     * Y/N (whether an issue is a constituent of KOSDAQ).
     *
     * @return the value as it was sent
     */
    public char kosdaqRaw() {
        return (char) (buffer.getByte(offset + KOSDAQ_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI 100).
     *
     * @return the value, or null when the protocol declares none for {@link #kospi100Raw()}
     */
    public Kospi100 kospi100() {
        return Kospi100.get(kospi100Raw());
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI 100).
     *
     * @return the value as it was sent
     */
    public char kospi100Raw() {
        return (char) (buffer.getByte(offset + KOSPI_100_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI 50).
     *
     * @return the value, or null when the protocol declares none for {@link #kospi50Raw()}
     */
    public Kospi50 kospi50() {
        return Kospi50.get(kospi50Raw());
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI 50).
     *
     * @return the value as it was sent
     */
    public char kospi50Raw() {
        return (char) (buffer.getByte(offset + KOSPI_50_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSDAQ 150).
     *
     * @return the value, or null when the protocol declares none for {@link #kosdaq150Raw()}
     */
    public Kosdaq150 kosdaq150() {
        return Kosdaq150.get(kosdaq150Raw());
    }

    /**
     * Y/N (whether an issue is a constituent of KOSDAQ 150).
     *
     * @return the value as it was sent
     */
    public char kosdaq150Raw() {
        return (char) (buffer.getByte(offset + KOSDAQ_150_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KRX100).
     *
     * @return the value, or null when the protocol declares none for {@link #krx100Raw()}
     */
    public Krx100 krx100() {
        return Krx100.get(krx100Raw());
    }

    /**
     * Y/N (whether an issue is a constituent of KRX100).
     *
     * @return the value as it was sent
     */
    public char krx100Raw() {
        return (char) (buffer.getByte(offset + KRX_100_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KRX 300).
     *
     * @return the value, or null when the protocol declares none for {@link #krx300Raw()}
     */
    public Krx300 krx300() {
        return Krx300.get(krx300Raw());
    }

    /**
     * Y/N (whether an issue is a constituent of KRX 300).
     *
     * @return the value as it was sent
     */
    public char krx300Raw() {
        return (char) (buffer.getByte(offset + KRX_300_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI200 High Dividend Yield Index).
     *
     * @return the value, or null when the protocol declares none for {@link #kospi200HighDividendYieldIndexRaw()}
     */
    public Kospi200HighDividendYieldIndex kospi200HighDividendYieldIndex() {
        return Kospi200HighDividendYieldIndex.get(kospi200HighDividendYieldIndexRaw());
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI200 High Dividend Yield Index).
     *
     * @return the value as it was sent
     */
    public char kospi200HighDividendYieldIndexRaw() {
        return (char) (buffer.getByte(offset + KOSPI_200_HIGH_DIVIDEND_YIELD_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KRX BBIG Index).
     *
     * @return the value, or null when the protocol declares none for {@link #krxBbigIndexRaw()}
     */
    public KrxBbigIndex krxBbigIndex() {
        return KrxBbigIndex.get(krxBbigIndexRaw());
    }

    /**
     * Y/N (whether an issue is a constituent of KRX BBIG Index).
     *
     * @return the value as it was sent
     */
    public char krxBbigIndexRaw() {
        return (char) (buffer.getByte(offset + KRX_BBIG_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KRX Secondary Battery TOP 10 Index).
     *
     * @return the value, or null when the protocol declares none for {@link #krxSecondaryBatteryTop10IndexRaw()}
     */
    public KrxSecondaryBatteryTop10Index krxSecondaryBatteryTop10Index() {
        return KrxSecondaryBatteryTop10Index.get(krxSecondaryBatteryTop10IndexRaw());
    }

    /**
     * Y/N (whether an issue is a constituent of KRX Secondary Battery TOP 10 Index).
     *
     * @return the value as it was sent
     */
    public char krxSecondaryBatteryTop10IndexRaw() {
        return (char) (buffer.getByte(offset + KRX_SECONDARY_BATTERY_TOP_10_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of KRX Bio TOP 10 Index).
     *
     * @return the value, or null when the protocol declares none for {@link #krxBioTop10IndexRaw()}
     */
    public KrxBioTop10Index krxBioTop10Index() {
        return KrxBioTop10Index.get(krxBioTop10IndexRaw());
    }

    /**
     * Y/N (whether an issue is a constituent of KRX Bio TOP 10 Index).
     *
     * @return the value as it was sent
     */
    public char krxBioTop10IndexRaw() {
        return (char) (buffer.getByte(offset + KRX_BIO_TOP_10_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Y/N (whether an issue is a constituent of Korea Value-up Index).
     *
     * @return the value, or null when the protocol declares none for {@link #koreaValueUpIndexRaw()}
     */
    public KoreaValueUpIndex koreaValueUpIndex() {
        return KoreaValueUpIndex.get(koreaValueUpIndexRaw());
    }

    /**
     * Y/N (whether an issue is a constituent of Korea Value-up Index).
     *
     * @return the value as it was sent
     */
    public char koreaValueUpIndexRaw() {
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
        EpsCalculation epsCalculation = epsCalculation();
        if (epsCalculation == null) {
            builder.append(", epsCalculation=").append(epsCalculationRaw());
        }
        else {
            builder.append(", epsCalculation=").append(epsCalculation.name());
        }
        builder.append(", eps=");
        Codec.appendText(builder, buffer, offset + EPS_OFFSET, 22);
        LossCategory lossCategory = lossCategory();
        if (lossCategory == null) {
            builder.append(", lossCategory=").append(lossCategoryRaw());
        }
        else {
            builder.append(", lossCategory=").append(lossCategory.name());
        }
        builder.append(", per=");
        Codec.appendText(builder, buffer, offset + PER_OFFSET, 13);
        BpsCalculation bpsCalculation = bpsCalculation();
        if (bpsCalculation == null) {
            builder.append(", bpsCalculation=").append(bpsCalculationRaw());
        }
        else {
            builder.append(", bpsCalculation=").append(bpsCalculation.name());
        }
        builder.append(", bps=");
        Codec.appendText(builder, buffer, offset + BPS_OFFSET, 22);
        builder.append(", pbr=");
        Codec.appendText(builder, buffer, offset + PBR_OFFSET, 13);
        DpsCalculation dpsCalculation = dpsCalculation();
        if (dpsCalculation == null) {
            builder.append(", dpsCalculation=").append(dpsCalculationRaw());
        }
        else {
            builder.append(", dpsCalculation=").append(dpsCalculation.name());
        }
        builder.append(", dps=");
        Codec.appendText(builder, buffer, offset + DPS_OFFSET, 22);
        builder.append(", dividendYield=");
        Codec.appendText(builder, buffer, offset + DIVIDEND_YIELD_OFFSET, 13);
        MarketCapitalizationTypeCode marketCapitalizationTypeCode = marketCapitalizationTypeCode();
        if (marketCapitalizationTypeCode == null) {
            builder.append(", marketCapitalizationTypeCode=").append(marketCapitalizationTypeCodeRaw());
        }
        else {
            builder.append(", marketCapitalizationTypeCode=").append(marketCapitalizationTypeCode.name());
        }
        builder.append(", indexClassificationLevel1=").append(indexClassificationLevel1());
        builder.append(", indexClassificationLevel2=").append(indexClassificationLevel2());
        builder.append(", indexClassificationLevel3=").append(indexClassificationLevel3());
        Kospi200SectorCode1 kospi200SectorCode1 = kospi200SectorCode1();
        if (kospi200SectorCode1 == null) {
            builder.append(", kospi200SectorCode1=").append(kospi200SectorCode1Raw());
        }
        else {
            builder.append(", kospi200SectorCode1=").append(kospi200SectorCode1.name());
        }
        Kospi200SectorCode2 kospi200SectorCode2 = kospi200SectorCode2();
        if (kospi200SectorCode2 == null) {
            builder.append(", kospi200SectorCode2=").append(kospi200SectorCode2Raw());
        }
        else {
            builder.append(", kospi200SectorCode2=").append(kospi200SectorCode2.name());
        }
        Kospi kospi = kospi();
        if (kospi == null) {
            builder.append(", kospi=").append(kospiRaw());
        }
        else {
            builder.append(", kospi=").append(kospi.name());
        }
        Kosdaq kosdaq = kosdaq();
        if (kosdaq == null) {
            builder.append(", kosdaq=").append(kosdaqRaw());
        }
        else {
            builder.append(", kosdaq=").append(kosdaq.name());
        }
        Kospi100 kospi100 = kospi100();
        if (kospi100 == null) {
            builder.append(", kospi100=").append(kospi100Raw());
        }
        else {
            builder.append(", kospi100=").append(kospi100.name());
        }
        Kospi50 kospi50 = kospi50();
        if (kospi50 == null) {
            builder.append(", kospi50=").append(kospi50Raw());
        }
        else {
            builder.append(", kospi50=").append(kospi50.name());
        }
        Kosdaq150 kosdaq150 = kosdaq150();
        if (kosdaq150 == null) {
            builder.append(", kosdaq150=").append(kosdaq150Raw());
        }
        else {
            builder.append(", kosdaq150=").append(kosdaq150.name());
        }
        Krx100 krx100 = krx100();
        if (krx100 == null) {
            builder.append(", krx100=").append(krx100Raw());
        }
        else {
            builder.append(", krx100=").append(krx100.name());
        }
        Krx300 krx300 = krx300();
        if (krx300 == null) {
            builder.append(", krx300=").append(krx300Raw());
        }
        else {
            builder.append(", krx300=").append(krx300.name());
        }
        Kospi200HighDividendYieldIndex kospi200HighDividendYieldIndex = kospi200HighDividendYieldIndex();
        if (kospi200HighDividendYieldIndex == null) {
            builder.append(", kospi200HighDividendYieldIndex=").append(kospi200HighDividendYieldIndexRaw());
        }
        else {
            builder.append(", kospi200HighDividendYieldIndex=").append(kospi200HighDividendYieldIndex.name());
        }
        KrxBbigIndex krxBbigIndex = krxBbigIndex();
        if (krxBbigIndex == null) {
            builder.append(", krxBbigIndex=").append(krxBbigIndexRaw());
        }
        else {
            builder.append(", krxBbigIndex=").append(krxBbigIndex.name());
        }
        KrxSecondaryBatteryTop10Index krxSecondaryBatteryTop10Index = krxSecondaryBatteryTop10Index();
        if (krxSecondaryBatteryTop10Index == null) {
            builder.append(", krxSecondaryBatteryTop10Index=").append(krxSecondaryBatteryTop10IndexRaw());
        }
        else {
            builder.append(", krxSecondaryBatteryTop10Index=").append(krxSecondaryBatteryTop10Index.name());
        }
        KrxBioTop10Index krxBioTop10Index = krxBioTop10Index();
        if (krxBioTop10Index == null) {
            builder.append(", krxBioTop10Index=").append(krxBioTop10IndexRaw());
        }
        else {
            builder.append(", krxBioTop10Index=").append(krxBioTop10Index.name());
        }
        KoreaValueUpIndex koreaValueUpIndex = koreaValueUpIndex();
        if (koreaValueUpIndex == null) {
            builder.append(", koreaValueUpIndex=").append(koreaValueUpIndexRaw());
        }
        else {
            builder.append(", koreaValueUpIndex=").append(koreaValueUpIndex.name());
        }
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
