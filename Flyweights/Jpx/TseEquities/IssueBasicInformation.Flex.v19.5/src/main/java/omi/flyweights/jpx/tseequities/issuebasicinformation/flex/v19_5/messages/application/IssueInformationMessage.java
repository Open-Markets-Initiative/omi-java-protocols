package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.AllOrdersProhibition;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Arbitrary1;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Arbitrary11;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Arbitrary16;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Arbitrary2;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Arbitrary3;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Arbitrary4;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Arbitrary5;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Arbitrary6;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Arbitrary7;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.IsinFlag;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.LoanMarginFlag;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.MarketLimitOrders;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.NewListingFlag;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.ProprietaryBrokerage;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.SecuritiesToBeDelistedUnderSupervisionClassification;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.ShortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Side;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.WhenIssuedTransactionFlag;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.TextView;

/**
 * Represents the IssueInformationMessage message from the IssueBasicInformation protocol.
 *
 * <p>
 * In this tag, the new security code, etc., of each issue will be set. This tag appears as part of an issue basic message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IssueInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Issue Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 123;

    /**
     * Where {@link #reserved2()} starts, from the message's start.
     */
    public static final int RESERVED_2_OFFSET = 0;

    /**
     * Where {@link #serialNo()} starts, from the message's start.
     */
    public static final int SERIAL_NO_OFFSET = 2;

    /**
     * Where {@link #applicableBusinessDay()} starts, from the message's start.
     */
    public static final int APPLICABLE_BUSINESS_DAY_OFFSET = 8;

    /**
     * Where {@link #reserved1()} starts, from the message's start.
     */
    public static final int RESERVED_1_OFFSET = 16;

    /**
     * Where {@link #issueName()} starts, from the message's start.
     */
    public static final int ISSUE_NAME_OFFSET = 17;

    /**
     * Where {@link #securityTypeEtcIdentificationCode()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_ETC_IDENTIFICATION_CODE_OFFSET = 37;

    /**
     * Where {@link #isinFlag()} starts, from the message's start.
     */
    public static final int ISIN_FLAG_OFFSET = 39;

    /**
     * Where {@link #newSecurityCode()} starts, from the message's start.
     */
    public static final int NEW_SECURITY_CODE_OFFSET = 40;

    /**
     * Where {@link #industryCode()} starts, from the message's start.
     */
    public static final int INDUSTRY_CODE_OFFSET = 52;

    /**
     * Where {@link #newListingFlag()} starts, from the message's start.
     */
    public static final int NEW_LISTING_FLAG_OFFSET = 56;

    /**
     * Where {@link #whenIssuedTransactionFlag()} starts, from the message's start.
     */
    public static final int WHEN_ISSUED_TRANSACTION_FLAG_OFFSET = 57;

    /**
     * Where {@link #shortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution()} starts, from the message's start.
     */
    public static final int SHORT_SELLING_PRICE_RESTRICTION_APPLIED_FLAG_AT_THE_REGULAR_DISTRIBUTION_OFFSET = 58;

    /**
     * Where {@link #loanMarginFlag()} starts, from the message's start.
     */
    public static final int LOAN_MARGIN_FLAG_OFFSET = 59;

    /**
     * Where {@link #exDividendExRightFlag()} starts, from the message's start.
     */
    public static final int EX_DIVIDEND_EX_RIGHT_FLAG_OFFSET = 60;

    /**
     * Where {@link #securitiesToBeDelistedUnderSupervisionClassification()} starts, from the message's start.
     */
    public static final int SECURITIES_TO_BE_DELISTED_UNDER_SUPERVISION_CLASSIFICATION_OFFSET = 62;

    /**
     * Where {@link #reserved5()} starts, from the message's start.
     */
    public static final int RESERVED_5_OFFSET = 63;

    /**
     * Where {@link #unitOfTrading()} starts, from the message's start.
     */
    public static final int UNIT_OF_TRADING_OFFSET = 68;

    /**
     * Where {@link #arbitrary1()} starts, from the message's start.
     */
    public static final int ARBITRARY_1_OFFSET = 82;

    /**
     * Where {@link #arbitrary2()} starts, from the message's start.
     */
    public static final int ARBITRARY_2_OFFSET = 83;

    /**
     * Where {@link #arbitrary3()} starts, from the message's start.
     */
    public static final int ARBITRARY_3_OFFSET = 84;

    /**
     * Where {@link #arbitrary4()} starts, from the message's start.
     */
    public static final int ARBITRARY_4_OFFSET = 85;

    /**
     * Where {@link #arbitrary5()} starts, from the message's start.
     */
    public static final int ARBITRARY_5_OFFSET = 86;

    /**
     * Where {@link #arbitrary6()} starts, from the message's start.
     */
    public static final int ARBITRARY_6_OFFSET = 87;

    /**
     * Where {@link #arbitrary7()} starts, from the message's start.
     */
    public static final int ARBITRARY_7_OFFSET = 88;

    /**
     * Where {@link #arbitrary8To()} starts, from the message's start.
     */
    public static final int ARBITRARY_8_TO_OFFSET = 89;

    /**
     * Where {@link #arbitrary11()} starts, from the message's start.
     */
    public static final int ARBITRARY_11_OFFSET = 92;

    /**
     * Where {@link #arbitrary12To()} starts, from the message's start.
     */
    public static final int ARBITRARY_12_TO_OFFSET = 93;

    /**
     * Where {@link #arbitrary16()} starts, from the message's start.
     */
    public static final int ARBITRARY_16_OFFSET = 97;

    /**
     * Where {@link #arbitrary17To()} starts, from the message's start.
     */
    public static final int ARBITRARY_17_TO_OFFSET = 98;

    /**
     * Where {@link #arbitrary20()} starts, from the message's start.
     */
    public static final int ARBITRARY_20_OFFSET = 101;

    /**
     * Where {@link #marketLimitOrders()} starts, from the message's start.
     */
    public static final int MARKET_LIMIT_ORDERS_OFFSET = 102;

    /**
     * Where {@link #newOrdersProhibitionSide()} starts, from the message's start.
     */
    public static final int NEW_ORDERS_PROHIBITION_SIDE_OFFSET = 103;

    /**
     * Where {@link #newOrdersProhibitionProprietaryBrokerage()} starts, from the message's start.
     */
    public static final int NEW_ORDERS_PROHIBITION_PROPRIETARY_BROKERAGE_OFFSET = 104;

    /**
     * Where {@link #newOrdersProhibitionReserved()} starts, from the message's start.
     */
    public static final int NEW_ORDERS_PROHIBITION_RESERVED_OFFSET = 105;

    /**
     * Where {@link #marginTransactionsProhibitionSide()} starts, from the message's start.
     */
    public static final int MARGIN_TRANSACTIONS_PROHIBITION_SIDE_OFFSET = 106;

    /**
     * Where {@link #marginTransactionsProhibitionProprietaryBrokerage()} starts, from the message's start.
     */
    public static final int MARGIN_TRANSACTIONS_PROHIBITION_PROPRIETARY_BROKERAGE_OFFSET = 107;

    /**
     * Where {@link #marginTransactionsProhibitionReserved()} starts, from the message's start.
     */
    public static final int MARGIN_TRANSACTIONS_PROHIBITION_RESERVED_OFFSET = 108;

    /**
     * Where {@link #shortSellingProhibitionProprietaryBrokerage()} starts, from the message's start.
     */
    public static final int SHORT_SELLING_PROHIBITION_PROPRIETARY_BROKERAGE_OFFSET = 109;

    /**
     * Where {@link #shortSellingProhibitionReserved()} starts, from the message's start.
     */
    public static final int SHORT_SELLING_PROHIBITION_RESERVED_OFFSET = 110;

    /**
     * Where {@link #allOrdersProhibition()} starts, from the message's start.
     */
    public static final int ALL_ORDERS_PROHIBITION_OFFSET = 111;

    /**
     * Where {@link #reserved11()} starts, from the message's start.
     */
    public static final int RESERVED_11_OFFSET = 112;

    private final TextView reserved2View = new TextView(2, (byte) ' ', true, true);

    private final TextView serialNoView = new TextView(6, (byte) ' ', true, true);

    private final TextView issueNameView = new TextView(20, (byte) ' ', true, true);

    private final TextView securityTypeEtcIdentificationCodeView = new TextView(2, (byte) ' ', true, true);

    private final TextView newSecurityCodeView = new TextView(12, (byte) ' ', true, true);

    private final TextView industryCodeView = new TextView(4, (byte) ' ', true, true);

    private final TextView exDividendExRightFlagView = new TextView(2, (byte) ' ', true, true);

    private final TextView reserved5View = new TextView(5, (byte) ' ', true, true);

    private final TextView unitOfTradingView = new TextView(14, (byte) ' ', true, true);

    private final TextView arbitrary8ToView = new TextView(3, (byte) ' ', true, true);

    private final TextView arbitrary12ToView = new TextView(4, (byte) ' ', true, true);

    private final TextView arbitrary17ToView = new TextView(3, (byte) ' ', true, true);

    private final TextView reserved11View = new TextView(11, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IssueInformationMessage() {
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
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved2() {
        return reserved2View.wrap(buffer, offset + RESERVED_2_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reserved2Raw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_2_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the applicable serial number, which will be allocated in sequence from the first to the last issues.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView serialNo() {
        return serialNoView.wrap(buffer, offset + SERIAL_NO_OFFSET);
    }

    /**
     * Indicates the applicable serial number, which will be allocated in sequence from the first to the last issues.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long serialNoRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SERIAL_NO_OFFSET);
    }

    /**
     * Indicates the business day which the issue information applies.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long applicableBusinessDay() {
        return Codec.getClock(buffer, offset + APPLICABLE_BUSINESS_DAY_OFFSET, 8, "yyyyoodd");
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char reserved1() {
        return (char) (buffer.getByte(offset + RESERVED_1_OFFSET) & 0xFF);
    }

    /**
     * Indicates the issue name. (Chinese characters) The S-JIS code will be used.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueName() {
        return issueNameView.wrap(buffer, offset + ISSUE_NAME_OFFSET);
    }

    /**
     * Indicates the security type, etc., code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityTypeEtcIdentificationCode() {
        return securityTypeEtcIdentificationCodeView.wrap(buffer, offset + SECURITY_TYPE_ETC_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * Indicates the security type, etc., code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeEtcIdentificationCodeRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_TYPE_ETC_IDENTIFICATION_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the ISIN flag.
     *
     * @return the value, or null when the protocol declares none for {@link #isinFlagRaw()}
     */
    public IsinFlag isinFlag() {
        return IsinFlag.get(isinFlagRaw());
    }

    /**
     * Indicates the ISIN flag.
     *
     * @return the value as it was sent
     */
    public char isinFlagRaw() {
        return (char) (buffer.getByte(offset + ISIN_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the New security code that is defined by the Securities Identification code committee.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newSecurityCode() {
        return newSecurityCodeView.wrap(buffer, offset + NEW_SECURITY_CODE_OFFSET);
    }

    /**
     * Indicates the Industry code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView industryCode() {
        return industryCodeView.wrap(buffer, offset + INDUSTRY_CODE_OFFSET);
    }

    /**
     * Indicates the Industry code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long industryCodeRaw() {
        return (Codec.getIntBE(buffer, offset + INDUSTRY_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates the New listing flag.
     *
     * @return the value, or null when the protocol declares none for {@link #newListingFlagRaw()}
     */
    public NewListingFlag newListingFlag() {
        return NewListingFlag.get(newListingFlagRaw());
    }

    /**
     * Indicates the New listing flag.
     *
     * @return the value as it was sent
     */
    public char newListingFlagRaw() {
        return (char) (buffer.getByte(offset + NEW_LISTING_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the When-issued transaction issue.
     *
     * @return the value, or null when the protocol declares none for {@link #whenIssuedTransactionFlagRaw()}
     */
    public WhenIssuedTransactionFlag whenIssuedTransactionFlag() {
        return WhenIssuedTransactionFlag.get(whenIssuedTransactionFlagRaw());
    }

    /**
     * Indicates the When-issued transaction issue.
     *
     * @return the value as it was sent
     */
    public char whenIssuedTransactionFlagRaw() {
        return (char) (buffer.getByte(offset + WHEN_ISSUED_TRANSACTION_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the issue that applied the Short Selling Price Restriction at the regular distribution on the applicable business day.
     *
     * @return the value, or null when the protocol declares none for {@link #shortSellingPriceRestrictionAppliedFlagAtTheRegularDistributionRaw()}
     */
    public ShortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution shortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution() {
        return ShortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution.get(shortSellingPriceRestrictionAppliedFlagAtTheRegularDistributionRaw());
    }

    /**
     * Indicates the issue that applied the Short Selling Price Restriction at the regular distribution on the applicable business day.
     *
     * @return the value as it was sent
     */
    public char shortSellingPriceRestrictionAppliedFlagAtTheRegularDistributionRaw() {
        return (char) (buffer.getByte(offset + SHORT_SELLING_PRICE_RESTRICTION_APPLIED_FLAG_AT_THE_REGULAR_DISTRIBUTION_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Loan・margin flag.
     *
     * @return the value, or null when the protocol declares none for {@link #loanMarginFlagRaw()}
     */
    public LoanMarginFlag loanMarginFlag() {
        return LoanMarginFlag.get(loanMarginFlagRaw());
    }

    /**
     * Indicates the Loan・margin flag.
     *
     * @return the value as it was sent
     */
    public char loanMarginFlagRaw() {
        return (char) (buffer.getByte(offset + LOAN_MARGIN_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Ex-dividend / Ex-right flag.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exDividendExRightFlag() {
        return exDividendExRightFlagView.wrap(buffer, offset + EX_DIVIDEND_EX_RIGHT_FLAG_OFFSET);
    }

    /**
     * Indicates the Ex-dividend / Ex-right flag.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exDividendExRightFlagRaw() {
        return (Codec.getShortBE(buffer, offset + EX_DIVIDEND_EX_RIGHT_FLAG_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the Securities to be delisted / under supervision classification.
     *
     * @return the value, or null when the protocol declares none for {@link #securitiesToBeDelistedUnderSupervisionClassificationRaw()}
     */
    public SecuritiesToBeDelistedUnderSupervisionClassification securitiesToBeDelistedUnderSupervisionClassification() {
        return SecuritiesToBeDelistedUnderSupervisionClassification.get(securitiesToBeDelistedUnderSupervisionClassificationRaw());
    }

    /**
     * Indicates the Securities to be delisted / under supervision classification.
     *
     * @return the value as it was sent
     */
    public char securitiesToBeDelistedUnderSupervisionClassificationRaw() {
        return (char) (buffer.getByte(offset + SECURITIES_TO_BE_DELISTED_UNDER_SUPERVISION_CLASSIFICATION_OFFSET) & 0xFF);
    }

    /**
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved5() {
        return reserved5View.wrap(buffer, offset + RESERVED_5_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reserved5Raw() {
        return Codec.getUnsigned5BE(buffer, offset + RESERVED_5_OFFSET);
    }

    /**
     * Indicates unit of trading.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView unitOfTrading() {
        return unitOfTradingView.wrap(buffer, offset + UNIT_OF_TRADING_OFFSET);
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX Core30.
     *
     * @return the value, or null when the protocol declares none for {@link #arbitrary1Raw()}
     */
    public Arbitrary1 arbitrary1() {
        return Arbitrary1.get(arbitrary1Raw());
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX Core30.
     *
     * @return the value as it was sent
     */
    public char arbitrary1Raw() {
        return (char) (buffer.getByte(offset + ARBITRARY_1_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX Large70.
     *
     * @return the value, or null when the protocol declares none for {@link #arbitrary2Raw()}
     */
    public Arbitrary2 arbitrary2() {
        return Arbitrary2.get(arbitrary2Raw());
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX Large70.
     *
     * @return the value as it was sent
     */
    public char arbitrary2Raw() {
        return (char) (buffer.getByte(offset + ARBITRARY_2_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX 100.
     *
     * @return the value, or null when the protocol declares none for {@link #arbitrary3Raw()}
     */
    public Arbitrary3 arbitrary3() {
        return Arbitrary3.get(arbitrary3Raw());
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX 100.
     *
     * @return the value as it was sent
     */
    public char arbitrary3Raw() {
        return (char) (buffer.getByte(offset + ARBITRARY_3_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether this is a constituent issue of Mid400.
     *
     * @return the value, or null when the protocol declares none for {@link #arbitrary4Raw()}
     */
    public Arbitrary4 arbitrary4() {
        return Arbitrary4.get(arbitrary4Raw());
    }

    /**
     * Indicates whether this is a constituent issue of Mid400.
     *
     * @return the value as it was sent
     */
    public char arbitrary4Raw() {
        return (char) (buffer.getByte(offset + ARBITRARY_4_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX 500.
     *
     * @return the value, or null when the protocol declares none for {@link #arbitrary5Raw()}
     */
    public Arbitrary5 arbitrary5() {
        return Arbitrary5.get(arbitrary5Raw());
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX 500.
     *
     * @return the value as it was sent
     */
    public char arbitrary5Raw() {
        return (char) (buffer.getByte(offset + ARBITRARY_5_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX Small.
     *
     * @return the value, or null when the protocol declares none for {@link #arbitrary6Raw()}
     */
    public Arbitrary6 arbitrary6() {
        return Arbitrary6.get(arbitrary6Raw());
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX Small.
     *
     * @return the value as it was sent
     */
    public char arbitrary6Raw() {
        return (char) (buffer.getByte(offset + ARBITRARY_6_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX 1000.
     *
     * @return the value, or null when the protocol declares none for {@link #arbitrary7Raw()}
     */
    public Arbitrary7 arbitrary7() {
        return Arbitrary7.get(arbitrary7Raw());
    }

    /**
     * Indicates whether this is a constituent issue of TOPIX 1000.
     *
     * @return the value as it was sent
     */
    public char arbitrary7Raw() {
        return (char) (buffer.getByte(offset + ARBITRARY_7_OFFSET) & 0xFF);
    }

    /**
     * Unused. Space is set.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView arbitrary8To() {
        return arbitrary8ToView.wrap(buffer, offset + ARBITRARY_8_TO_OFFSET);
    }

    /**
     * Unused. Space is set.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long arbitrary8ToRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ARBITRARY_8_TO_OFFSET);
    }

    /**
     * Indicates whether this is a constituent issue of TSE Growth Market 250 Index.
     *
     * @return the value, or null when the protocol declares none for {@link #arbitrary11Raw()}
     */
    public Arbitrary11 arbitrary11() {
        return Arbitrary11.get(arbitrary11Raw());
    }

    /**
     * Indicates whether this is a constituent issue of TSE Growth Market 250 Index.
     *
     * @return the value as it was sent
     */
    public char arbitrary11Raw() {
        return (char) (buffer.getByte(offset + ARBITRARY_11_OFFSET) & 0xFF);
    }

    /**
     * Unused. Space is set.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView arbitrary12To() {
        return arbitrary12ToView.wrap(buffer, offset + ARBITRARY_12_TO_OFFSET);
    }

    /**
     * Unused. Space is set.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long arbitrary12ToRaw() {
        return (Codec.getIntBE(buffer, offset + ARBITRARY_12_TO_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates whether this is a constituent issue of REIT, general.
     *
     * @return the value, or null when the protocol declares none for {@link #arbitrary16Raw()}
     */
    public Arbitrary16 arbitrary16() {
        return Arbitrary16.get(arbitrary16Raw());
    }

    /**
     * Indicates whether this is a constituent issue of REIT, general.
     *
     * @return the value as it was sent
     */
    public char arbitrary16Raw() {
        return (char) (buffer.getByte(offset + ARBITRARY_16_OFFSET) & 0xFF);
    }

    /**
     * Unused. Space is set.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView arbitrary17To() {
        return arbitrary17ToView.wrap(buffer, offset + ARBITRARY_17_TO_OFFSET);
    }

    /**
     * Unused. Space is set.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long arbitrary17ToRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ARBITRARY_17_TO_OFFSET);
    }

    /**
     * Unused. Space is set.
     *
     * @return the character
     */
    public char arbitrary20() {
        return (char) (buffer.getByte(offset + ARBITRARY_20_OFFSET) & 0xFF);
    }

    /**
     * Indicates the prohibited ordering for the order price of a new order.
     *
     * @return the value, or null when the protocol declares none for {@link #marketLimitOrdersRaw()}
     */
    public MarketLimitOrders marketLimitOrders() {
        return MarketLimitOrders.get(marketLimitOrdersRaw());
    }

    /**
     * Indicates the prohibited ordering for the order price of a new order.
     *
     * @return the value as it was sent
     */
    public char marketLimitOrdersRaw() {
        return (char) (buffer.getByte(offset + MARKET_LIMIT_ORDERS_OFFSET) & 0xFF);
    }

    /**
     * Indicates the prohibited ordering for the side of a new order.
     *
     * @return the value, or null when the protocol declares none for {@link #newOrdersProhibitionSideRaw()}
     */
    public Side newOrdersProhibitionSide() {
        return Side.get(newOrdersProhibitionSideRaw());
    }

    /**
     * Indicates the prohibited ordering for the side of a new order.
     *
     * @return the value as it was sent
     */
    public char newOrdersProhibitionSideRaw() {
        return (char) (buffer.getByte(offset + NEW_ORDERS_PROHIBITION_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the prohibited ordering for the proprietary / brokerage classification of a new order.
     *
     * @return the value, or null when the protocol declares none for {@link #newOrdersProhibitionProprietaryBrokerageRaw()}
     */
    public ProprietaryBrokerage newOrdersProhibitionProprietaryBrokerage() {
        return ProprietaryBrokerage.get(newOrdersProhibitionProprietaryBrokerageRaw());
    }

    /**
     * Indicates the prohibited ordering for the proprietary / brokerage classification of a new order.
     *
     * @return the value as it was sent
     */
    public char newOrdersProhibitionProprietaryBrokerageRaw() {
        return (char) (buffer.getByte(offset + NEW_ORDERS_PROHIBITION_PROPRIETARY_BROKERAGE_OFFSET) & 0xFF);
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char newOrdersProhibitionReserved() {
        return (char) (buffer.getByte(offset + NEW_ORDERS_PROHIBITION_RESERVED_OFFSET) & 0xFF);
    }

    /**
     * Indicates the prohibited ordering for the side of a new order.
     *
     * @return the value, or null when the protocol declares none for {@link #marginTransactionsProhibitionSideRaw()}
     */
    public Side marginTransactionsProhibitionSide() {
        return Side.get(marginTransactionsProhibitionSideRaw());
    }

    /**
     * Indicates the prohibited ordering for the side of a new order.
     *
     * @return the value as it was sent
     */
    public char marginTransactionsProhibitionSideRaw() {
        return (char) (buffer.getByte(offset + MARGIN_TRANSACTIONS_PROHIBITION_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the prohibited ordering for the proprietary / brokerage classification of a new order.
     *
     * @return the value, or null when the protocol declares none for {@link #marginTransactionsProhibitionProprietaryBrokerageRaw()}
     */
    public ProprietaryBrokerage marginTransactionsProhibitionProprietaryBrokerage() {
        return ProprietaryBrokerage.get(marginTransactionsProhibitionProprietaryBrokerageRaw());
    }

    /**
     * Indicates the prohibited ordering for the proprietary / brokerage classification of a new order.
     *
     * @return the value as it was sent
     */
    public char marginTransactionsProhibitionProprietaryBrokerageRaw() {
        return (char) (buffer.getByte(offset + MARGIN_TRANSACTIONS_PROHIBITION_PROPRIETARY_BROKERAGE_OFFSET) & 0xFF);
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char marginTransactionsProhibitionReserved() {
        return (char) (buffer.getByte(offset + MARGIN_TRANSACTIONS_PROHIBITION_RESERVED_OFFSET) & 0xFF);
    }

    /**
     * Indicates the prohibited ordering for the proprietary / brokerage classification of a new order.
     *
     * @return the value, or null when the protocol declares none for {@link #shortSellingProhibitionProprietaryBrokerageRaw()}
     */
    public ProprietaryBrokerage shortSellingProhibitionProprietaryBrokerage() {
        return ProprietaryBrokerage.get(shortSellingProhibitionProprietaryBrokerageRaw());
    }

    /**
     * Indicates the prohibited ordering for the proprietary / brokerage classification of a new order.
     *
     * @return the value as it was sent
     */
    public char shortSellingProhibitionProprietaryBrokerageRaw() {
        return (char) (buffer.getByte(offset + SHORT_SELLING_PROHIBITION_PROPRIETARY_BROKERAGE_OFFSET) & 0xFF);
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char shortSellingProhibitionReserved() {
        return (char) (buffer.getByte(offset + SHORT_SELLING_PROHIBITION_RESERVED_OFFSET) & 0xFF);
    }

    /**
     * Indicates the prohibition status for all orders including modification and cancel orders.
     *
     * @return the value, or null when the protocol declares none for {@link #allOrdersProhibitionRaw()}
     */
    public AllOrdersProhibition allOrdersProhibition() {
        return AllOrdersProhibition.get(allOrdersProhibitionRaw());
    }

    /**
     * Indicates the prohibition status for all orders including modification and cancel orders.
     *
     * @return the value as it was sent
     */
    public char allOrdersProhibitionRaw() {
        return (char) (buffer.getByte(offset + ALL_ORDERS_PROHIBITION_OFFSET) & 0xFF);
    }

    /**
     * This item will be reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved11() {
        return reserved11View.wrap(buffer, offset + RESERVED_11_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved2=").append(reserved2());
        builder.append(", serialNo=").append(serialNo());
        builder.append(", applicableBusinessDay=");
        Codec.appendText(builder, buffer, offset + APPLICABLE_BUSINESS_DAY_OFFSET, 8);
        builder.append(", reserved1=").append(reserved1());
        builder.append(", issueName=").append(issueName());
        builder.append(", securityTypeEtcIdentificationCode=").append(securityTypeEtcIdentificationCode());
        IsinFlag isinFlag = isinFlag();
        if (isinFlag == null) {
            builder.append(", isinFlag=").append(isinFlagRaw());
        }
        else {
            builder.append(", isinFlag=").append(isinFlag.name());
        }
        builder.append(", newSecurityCode=").append(newSecurityCode());
        builder.append(", industryCode=").append(industryCode());
        NewListingFlag newListingFlag = newListingFlag();
        if (newListingFlag == null) {
            builder.append(", newListingFlag=").append(newListingFlagRaw());
        }
        else {
            builder.append(", newListingFlag=").append(newListingFlag.name());
        }
        WhenIssuedTransactionFlag whenIssuedTransactionFlag = whenIssuedTransactionFlag();
        if (whenIssuedTransactionFlag == null) {
            builder.append(", whenIssuedTransactionFlag=").append(whenIssuedTransactionFlagRaw());
        }
        else {
            builder.append(", whenIssuedTransactionFlag=").append(whenIssuedTransactionFlag.name());
        }
        ShortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution shortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution = shortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution();
        if (shortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution == null) {
            builder.append(", shortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution=").append(shortSellingPriceRestrictionAppliedFlagAtTheRegularDistributionRaw());
        }
        else {
            builder.append(", shortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution=").append(shortSellingPriceRestrictionAppliedFlagAtTheRegularDistribution.name());
        }
        LoanMarginFlag loanMarginFlag = loanMarginFlag();
        if (loanMarginFlag == null) {
            builder.append(", loanMarginFlag=").append(loanMarginFlagRaw());
        }
        else {
            builder.append(", loanMarginFlag=").append(loanMarginFlag.name());
        }
        builder.append(", exDividendExRightFlag=").append(exDividendExRightFlag());
        SecuritiesToBeDelistedUnderSupervisionClassification securitiesToBeDelistedUnderSupervisionClassification = securitiesToBeDelistedUnderSupervisionClassification();
        if (securitiesToBeDelistedUnderSupervisionClassification == null) {
            builder.append(", securitiesToBeDelistedUnderSupervisionClassification=").append(securitiesToBeDelistedUnderSupervisionClassificationRaw());
        }
        else {
            builder.append(", securitiesToBeDelistedUnderSupervisionClassification=").append(securitiesToBeDelistedUnderSupervisionClassification.name());
        }
        builder.append(", reserved5=").append(reserved5());
        builder.append(", unitOfTrading=").append(unitOfTrading());
        Arbitrary1 arbitrary1 = arbitrary1();
        if (arbitrary1 == null) {
            builder.append(", arbitrary1=").append(arbitrary1Raw());
        }
        else {
            builder.append(", arbitrary1=").append(arbitrary1.name());
        }
        Arbitrary2 arbitrary2 = arbitrary2();
        if (arbitrary2 == null) {
            builder.append(", arbitrary2=").append(arbitrary2Raw());
        }
        else {
            builder.append(", arbitrary2=").append(arbitrary2.name());
        }
        Arbitrary3 arbitrary3 = arbitrary3();
        if (arbitrary3 == null) {
            builder.append(", arbitrary3=").append(arbitrary3Raw());
        }
        else {
            builder.append(", arbitrary3=").append(arbitrary3.name());
        }
        Arbitrary4 arbitrary4 = arbitrary4();
        if (arbitrary4 == null) {
            builder.append(", arbitrary4=").append(arbitrary4Raw());
        }
        else {
            builder.append(", arbitrary4=").append(arbitrary4.name());
        }
        Arbitrary5 arbitrary5 = arbitrary5();
        if (arbitrary5 == null) {
            builder.append(", arbitrary5=").append(arbitrary5Raw());
        }
        else {
            builder.append(", arbitrary5=").append(arbitrary5.name());
        }
        Arbitrary6 arbitrary6 = arbitrary6();
        if (arbitrary6 == null) {
            builder.append(", arbitrary6=").append(arbitrary6Raw());
        }
        else {
            builder.append(", arbitrary6=").append(arbitrary6.name());
        }
        Arbitrary7 arbitrary7 = arbitrary7();
        if (arbitrary7 == null) {
            builder.append(", arbitrary7=").append(arbitrary7Raw());
        }
        else {
            builder.append(", arbitrary7=").append(arbitrary7.name());
        }
        builder.append(", arbitrary8To=").append(arbitrary8To());
        Arbitrary11 arbitrary11 = arbitrary11();
        if (arbitrary11 == null) {
            builder.append(", arbitrary11=").append(arbitrary11Raw());
        }
        else {
            builder.append(", arbitrary11=").append(arbitrary11.name());
        }
        builder.append(", arbitrary12To=").append(arbitrary12To());
        Arbitrary16 arbitrary16 = arbitrary16();
        if (arbitrary16 == null) {
            builder.append(", arbitrary16=").append(arbitrary16Raw());
        }
        else {
            builder.append(", arbitrary16=").append(arbitrary16.name());
        }
        builder.append(", arbitrary17To=").append(arbitrary17To());
        builder.append(", arbitrary20=").append(arbitrary20());
        MarketLimitOrders marketLimitOrders = marketLimitOrders();
        if (marketLimitOrders == null) {
            builder.append(", marketLimitOrders=").append(marketLimitOrdersRaw());
        }
        else {
            builder.append(", marketLimitOrders=").append(marketLimitOrders.name());
        }
        Side newOrdersProhibitionSide = newOrdersProhibitionSide();
        if (newOrdersProhibitionSide == null) {
            builder.append(", newOrdersProhibitionSide=").append(newOrdersProhibitionSideRaw());
        }
        else {
            builder.append(", newOrdersProhibitionSide=").append(newOrdersProhibitionSide.name());
        }
        ProprietaryBrokerage newOrdersProhibitionProprietaryBrokerage = newOrdersProhibitionProprietaryBrokerage();
        if (newOrdersProhibitionProprietaryBrokerage == null) {
            builder.append(", newOrdersProhibitionProprietaryBrokerage=").append(newOrdersProhibitionProprietaryBrokerageRaw());
        }
        else {
            builder.append(", newOrdersProhibitionProprietaryBrokerage=").append(newOrdersProhibitionProprietaryBrokerage.name());
        }
        builder.append(", newOrdersProhibitionReserved=").append(newOrdersProhibitionReserved());
        Side marginTransactionsProhibitionSide = marginTransactionsProhibitionSide();
        if (marginTransactionsProhibitionSide == null) {
            builder.append(", marginTransactionsProhibitionSide=").append(marginTransactionsProhibitionSideRaw());
        }
        else {
            builder.append(", marginTransactionsProhibitionSide=").append(marginTransactionsProhibitionSide.name());
        }
        ProprietaryBrokerage marginTransactionsProhibitionProprietaryBrokerage = marginTransactionsProhibitionProprietaryBrokerage();
        if (marginTransactionsProhibitionProprietaryBrokerage == null) {
            builder.append(", marginTransactionsProhibitionProprietaryBrokerage=").append(marginTransactionsProhibitionProprietaryBrokerageRaw());
        }
        else {
            builder.append(", marginTransactionsProhibitionProprietaryBrokerage=").append(marginTransactionsProhibitionProprietaryBrokerage.name());
        }
        builder.append(", marginTransactionsProhibitionReserved=").append(marginTransactionsProhibitionReserved());
        ProprietaryBrokerage shortSellingProhibitionProprietaryBrokerage = shortSellingProhibitionProprietaryBrokerage();
        if (shortSellingProhibitionProprietaryBrokerage == null) {
            builder.append(", shortSellingProhibitionProprietaryBrokerage=").append(shortSellingProhibitionProprietaryBrokerageRaw());
        }
        else {
            builder.append(", shortSellingProhibitionProprietaryBrokerage=").append(shortSellingProhibitionProprietaryBrokerage.name());
        }
        builder.append(", shortSellingProhibitionReserved=").append(shortSellingProhibitionReserved());
        AllOrdersProhibition allOrdersProhibition = allOrdersProhibition();
        if (allOrdersProhibition == null) {
            builder.append(", allOrdersProhibition=").append(allOrdersProhibitionRaw());
        }
        else {
            builder.append(", allOrdersProhibition=").append(allOrdersProhibition.name());
        }
        builder.append(", reserved11=").append(reserved11());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
