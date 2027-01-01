package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the EtpPdfMessage message from the Koscom protocol.
 *
 * <p>
 * ETP Portfolio Deposit File. One record per composition issue: unit share, market type, issue name, par value, appraised value, profit distribution basis date.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EtpPdfMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Etp Pdf Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 155;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #dataSeqNumber()} starts, from the message's start.
     */
    public static final int DATA_SEQ_NUMBER_OFFSET = 12;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 20;

    /**
     * Where {@link #officeConsignmentCompanysRegistrationNumber()} starts, from the message's start.
     */
    public static final int OFFICE_CONSIGNMENT_COMPANYS_REGISTRATION_NUMBER_OFFSET = 28;

    /**
     * Where {@link #compositionIssueNumber()} starts, from the message's start.
     */
    public static final int COMPOSITION_ISSUE_NUMBER_OFFSET = 31;

    /**
     * Where {@link #compositionIssueCode()} starts, from the message's start.
     */
    public static final int COMPOSITION_ISSUE_CODE_OFFSET = 35;

    /**
     * Where {@link #cuUnitSharenumberOfContractkrwCashusdCashconvertedAmountkrw()} starts, from the message's start.
     */
    public static final int CU_UNIT_SHARENUMBER_OF_CONTRACTKRW_CASHUSD_CASHCONVERTED_AMOUNTKRW_OFFSET = 47;

    /**
     * The decimal places of {@link #cuUnitSharenumberOfContractkrwCashusdCashconvertedAmountkrw()}: its raw integer is the value times ten to this power.
     */
    public static final int CU_UNIT_SHARENUMBER_OF_CONTRACTKRW_CASHUSD_CASHCONVERTED_AMOUNTKRW_DECIMALS = 4;

    /**
     * Where {@link #compositionIssueMarketType()} starts, from the message's start.
     */
    public static final int COMPOSITION_ISSUE_MARKET_TYPE_OFFSET = 65;

    /**
     * Where {@link #compositionIssueName()} starts, from the message's start.
     */
    public static final int COMPOSITION_ISSUE_NAME_OFFSET = 66;

    /**
     * Where {@link #parValueAmountCashAmountConvertedAmountKrw()} starts, from the message's start.
     */
    public static final int PAR_VALUE_AMOUNT_CASH_AMOUNT_CONVERTED_AMOUNT_KRW_OFFSET = 106;

    /**
     * Where {@link #profitDistributionBasisDate()} starts, from the message's start.
     */
    public static final int PROFIT_DISTRIBUTION_BASIS_DATE_OFFSET = 124;

    /**
     * Where {@link #appraisedValue()} starts, from the message's start.
     */
    public static final int APPRAISED_VALUE_OFFSET = 132;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 154;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView officeConsignmentCompanysRegistrationNumberView = new TextView(3, (byte) ' ', false, true);

    private final TextView compositionIssueCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView compositionIssueNameView = new TextView(40, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EtpPdfMessage() {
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
     * Standard Code(ISIN) ISIN ← ETN Symbol Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Transmission seq. number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long dataSeqNumber() {
        return Codec.getDigits(buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
    }

    /**
     * YYYMMDD:Last business day.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long date() {
        return Codec.getClock(buffer, offset + DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 049: Korea Fund Partners ← Mirae Asset Fund Services 905: Shinhan Fund Partners ← Shinhanaitas 906: WOORI FUND SERVICES 2023.04.10 new 907: HANA FUND SERVICES 2024.09.09 new 909: KB FUND PARTNERS 2024.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView officeConsignmentCompanysRegistrationNumber() {
        return officeConsignmentCompanysRegistrationNumberView.wrap(buffer, offset + OFFICE_CONSIGNMENT_COMPANYS_REGISTRATION_NUMBER_OFFSET);
    }

    /**
     * 049: Korea Fund Partners ← Mirae Asset Fund Services 905: Shinhan Fund Partners ← Shinhanaitas 906: WOORI FUND SERVICES 2023.04.10 new 907: HANA FUND SERVICES 2024.09.09 new 909: KB FUND PARTNERS 2024.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long officeConsignmentCompanysRegistrationNumberRaw() {
        return Codec.getUnsigned3BE(buffer, offset + OFFICE_CONSIGNMENT_COMPANYS_REGISTRATION_NUMBER_OFFSET);
    }

    /**
     * Unit: issue (including cash).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long compositionIssueNumber() {
        return Codec.getDigits(buffer, offset + COMPOSITION_ISSUE_NUMBER_OFFSET, 4);
    }

    /**
     * KRD010010001:KRW CASH listed futures: isin code, in case of non-listed, separated definition: futures in case of non-listed, separate definition CP added : KRZ + 9 digits FXFWD0000USD : FX Forward(USD.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView compositionIssueCode() {
        return compositionIssueCodeView.wrap(buffer, offset + COMPOSITION_ISSUE_CODE_OFFSET);
    }

    /**
     * Value of the constituent in 1 CU, 99999999999999V9999, "-" as its first character when negative. Its unit follows the composition issue code: shares for a stock (negative for a short sale), KRW for KRW cash, swap and FX forward, contracts for futures, USD for USD cash, kg for warehouse warrants.
     *
     * @return the raw integer, the value times ten to the power of CU_UNIT_SHARENUMBER_OF_CONTRACTKRW_CASHUSD_CASHCONVERTED_AMOUNTKRW_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long cuUnitSharenumberOfContractkrwCashusdCashconvertedAmountkrw() {
        return Codec.getTextDecimal(buffer, offset + CU_UNIT_SHARENUMBER_OF_CONTRACTKRW_CASHUSD_CASHCONVERTED_AMOUNTKRW_OFFSET, 18, 4, false);
    }

    /**
     * 0: KOSPI(Including cash,KSP200T00001,FKSP200T0001) 1:KOSDAQ 2: Others 3:Bond 4: Futures 2010.04.09 5: spot.
     *
     * @return the character
     */
    public char compositionIssueMarketType() {
        return (char) (buffer.getByte(offset + COMPOSITION_ISSUE_MARKET_TYPE_OFFSET) & 0xFF);
    }

    /**
     * In case of foreign issue is issue name. For others, '0' or SPACE.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView compositionIssueName() {
        return compositionIssueNameView.wrap(buffer, offset + COMPOSITION_ISSUE_NAME_OFFSET);
    }

    /**
     * Par value amount, cash amount or converted amount (KRW), as the composition issue code says; "-" as its first character for a futures bid position.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long parValueAmountCashAmountConvertedAmountKrw() {
        return Codec.getDigits(buffer, offset + PAR_VALUE_AMOUNT_CASH_AMOUNT_CONVERTED_AMOUNT_KRW_OFFSET, 18);
    }

    /**
     * only for bond etf. date when profit distribution occurs for the following etf. same value about the special date's duplicate etf code default : space or "0", yyyymmdd.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long profitDistributionBasisDate() {
        return Codec.getClock(buffer, offset + PROFIT_DISTRIBUTION_BASIS_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Appraised Value.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long appraisedValue() {
        return Codec.getDigits(buffer, offset + APPRAISED_VALUE_OFFSET, 18);
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("isin=").append(isin());
        builder.append(", dataSeqNumber=");
        Codec.appendText(builder, buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
        builder.append(", date=");
        Codec.appendText(builder, buffer, offset + DATE_OFFSET, 8);
        builder.append(", officeConsignmentCompanysRegistrationNumber=").append(officeConsignmentCompanysRegistrationNumber());
        builder.append(", compositionIssueNumber=");
        Codec.appendText(builder, buffer, offset + COMPOSITION_ISSUE_NUMBER_OFFSET, 4);
        builder.append(", compositionIssueCode=").append(compositionIssueCode());
        builder.append(", cuUnitSharenumberOfContractkrwCashusdCashconvertedAmountkrw=");
        Codec.appendText(builder, buffer, offset + CU_UNIT_SHARENUMBER_OF_CONTRACTKRW_CASHUSD_CASHCONVERTED_AMOUNTKRW_OFFSET, 18);
        builder.append(", compositionIssueMarketType=").append(compositionIssueMarketType());
        builder.append(", compositionIssueName=").append(compositionIssueName());
        builder.append(", parValueAmountCashAmountConvertedAmountKrw=");
        Codec.appendText(builder, buffer, offset + PAR_VALUE_AMOUNT_CASH_AMOUNT_CONVERTED_AMOUNT_KRW_OFFSET, 18);
        builder.append(", profitDistributionBasisDate=");
        Codec.appendText(builder, buffer, offset + PROFIT_DISTRIBUTION_BASIS_DATE_OFFSET, 8);
        builder.append(", appraisedValue=");
        Codec.appendText(builder, buffer, offset + APPRAISED_VALUE_OFFSET, 18);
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
