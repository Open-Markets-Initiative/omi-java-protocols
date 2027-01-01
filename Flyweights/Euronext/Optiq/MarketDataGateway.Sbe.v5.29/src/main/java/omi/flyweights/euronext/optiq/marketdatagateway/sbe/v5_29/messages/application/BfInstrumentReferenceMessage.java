package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.GrossOfCdscIndicator;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.InstrumentCategory;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.OpenedClosedFund;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.OptiqSegment;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.PaymentFrequency;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.SecurityCondition;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.TaxDescriptionAttachingToADividend;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.groups.InterestPaymentDateRepGroupEntry;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.groups.InterestPaymentDateRepGroupList;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.types.DecodeException;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.types.Message;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.types.TextView;

/**
 * Represents the BfInstrumentReferenceMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * BFInstrumentReferenceMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BfInstrumentReferenceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bf Instrument Reference Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 658;

    /**
     * Where {@link #mdSeqNumOptional()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 9;

    /**
     * Where {@link #optiqSegment()} starts, from the message's start.
     */
    public static final int OPTIQ_SEGMENT_OFFSET = 13;

    /**
     * Where {@link #isinCodeOptional()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OPTIONAL_OFFSET = 14;

    /**
     * Where {@link #sedolCode()} starts, from the message's start.
     */
    public static final int SEDOL_CODE_OFFSET = 26;

    /**
     * Where {@link #longIssuerName()} starts, from the message's start.
     */
    public static final int LONG_ISSUER_NAME_OFFSET = 33;

    /**
     * Where {@link #longInstrumentName()} starts, from the message's start.
     */
    public static final int LONG_INSTRUMENT_NAME_OFFSET = 283;

    /**
     * Where {@link #currencyOptional()} starts, from the message's start.
     */
    public static final int CURRENCY_OPTIONAL_OFFSET = 533;

    /**
     * Where {@link #dateOfInitialListing()} starts, from the message's start.
     */
    public static final int DATE_OF_INITIAL_LISTING_OFFSET = 536;

    /**
     * Where {@link #shareAmountInIssue()} starts, from the message's start.
     */
    public static final int SHARE_AMOUNT_IN_ISSUE_OFFSET = 538;

    /**
     * Where {@link #openedClosedFund()} starts, from the message's start.
     */
    public static final int OPENED_CLOSED_FUND_OFFSET = 546;

    /**
     * Where {@link #lastNavPrice()} starts, from the message's start.
     */
    public static final int LAST_NAV_PRICE_OFFSET = 547;

    /**
     * Where {@link #grossOfCdscIndicator()} starts, from the message's start.
     */
    public static final int GROSS_OF_CDSC_INDICATOR_OFFSET = 555;

    /**
     * Where {@link #coupon()} starts, from the message's start.
     */
    public static final int COUPON_OFFSET = 556;

    /**
     * Where {@link #maturityDateOptional()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OPTIONAL_OFFSET = 564;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 572;

    /**
     * Where {@link #micOptional()} starts, from the message's start.
     */
    public static final int MIC_OPTIONAL_OFFSET = 580;

    /**
     * Where {@link #grossDividendPayablePerUnit()} starts, from the message's start.
     */
    public static final int GROSS_DIVIDEND_PAYABLE_PER_UNIT_OFFSET = 584;

    /**
     * Where {@link #dividendCurrency()} starts, from the message's start.
     */
    public static final int DIVIDEND_CURRENCY_OFFSET = 592;

    /**
     * Where {@link #dividendRecordDate()} starts, from the message's start.
     */
    public static final int DIVIDEND_RECORD_DATE_OFFSET = 595;

    /**
     * Where {@link #dividendRate()} starts, from the message's start.
     */
    public static final int DIVIDEND_RATE_OFFSET = 597;

    /**
     * Where {@link #exDividendDate()} starts, from the message's start.
     */
    public static final int EX_DIVIDEND_DATE_OFFSET = 605;

    /**
     * Where {@link #dividendPaymentDate()} starts, from the message's start.
     */
    public static final int DIVIDEND_PAYMENT_DATE_OFFSET = 607;

    /**
     * Where {@link #taxDescriptionAttachingToADividend()} starts, from the message's start.
     */
    public static final int TAX_DESCRIPTION_ATTACHING_TO_A_DIVIDEND_OFFSET = 609;

    /**
     * Where {@link #nextMeeting()} starts, from the message's start.
     */
    public static final int NEXT_MEETING_OFFSET = 610;

    /**
     * Where {@link #grossDividendInEuros()} starts, from the message's start.
     */
    public static final int GROSS_DIVIDEND_IN_EUROS_OFFSET = 618;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 626;

    /**
     * Where {@link #issuingCountry()} starts, from the message's start.
     */
    public static final int ISSUING_COUNTRY_OFFSET = 628;

    /**
     * Where {@link #cfiOptional()} starts, from the message's start.
     */
    public static final int CFI_OPTIONAL_OFFSET = 631;

    /**
     * Where {@link #paymentFrequency()} starts, from the message's start.
     */
    public static final int PAYMENT_FREQUENCY_OFFSET = 637;

    /**
     * Where {@link #minimumAmount()} starts, from the message's start.
     */
    public static final int MINIMUM_AMOUNT_OFFSET = 638;

    /**
     * Where {@link #instrumentCategory()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CATEGORY_OFFSET = 646;

    /**
     * Where {@link #securityCondition()} starts, from the message's start.
     */
    public static final int SECURITY_CONDITION_OFFSET = 647;

    /**
     * Where {@link #mifidPriceNotation()} starts, from the message's start.
     */
    public static final int MIFID_PRICE_NOTATION_OFFSET = 648;

    /**
     * Where {@link #priceIndexLevelDecimals()} starts, from the message's start.
     */
    public static final int PRICE_INDEX_LEVEL_DECIMALS_OFFSET = 652;

    /**
     * Where {@link #quantityDecimals()} starts, from the message's start.
     */
    public static final int QUANTITY_DECIMALS_OFFSET = 653;

    /**
     * Where {@link #amountDecimals()} starts, from the message's start.
     */
    public static final int AMOUNT_DECIMALS_OFFSET = 654;

    /**
     * Where {@link #ratioMultiplierDecimals()} starts, from the message's start.
     */
    public static final int RATIO_MULTIPLIER_DECIMALS_OFFSET = 655;

    /**
     * Where {@link #interestPaymentDateRepGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int INTEREST_PAYMENT_DATE_REP_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 656;

    /**
     * Where {@link #interestPaymentDateRepGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INTEREST_PAYMENT_DATE_REP_GROUPS_NUM_IN_GROUP_OFFSET = 657;

    /**
     * Where {@link #interestPaymentDateRepGroup()} starts, from the message's start.
     */
    public static final int INTEREST_PAYMENT_DATE_REP_GROUP_OFFSET = 658;

    private final TextView isinCodeOptionalView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView sedolCodeView = new TextView(7, (byte) '\u0000', false, true);

    private final TextView longIssuerNameView = new TextView(250, (byte) '\u0000', false, true);

    private final TextView longInstrumentNameView = new TextView(250, (byte) '\u0000', false, true);

    private final TextView currencyOptionalView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView micOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView dividendCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView nextMeetingView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView issuingCountryView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView cfiOptionalView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView mifidPriceNotationView = new TextView(4, (byte) '\u0000', false, true);

    private final InterestPaymentDateRepGroupList interestPaymentDateRepGroupList = new InterestPaymentDateRepGroupList();

    private int interestPaymentDateRepGroupStart;

    private int interestPaymentDateRepGroupCount;

    private int interestPaymentDateRepGroupStride;

    private int interestPaymentDateRepGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BfInstrumentReferenceMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = INTEREST_PAYMENT_DATE_REP_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = interestPaymentDateRepGroupsNumInGroup();
        stride = interestPaymentDateRepGroupsBlockLengthShort();
        if (stride < InterestPaymentDateRepGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Bf Instrument Reference Message states its Interest Payment Date Rep Group entries are " + stride + " bytes, fewer than the " + InterestPaymentDateRepGroupEntry.BYTE_LENGTH + " this library reads");
        }
        interestPaymentDateRepGroupStart = (int) at;
        interestPaymentDateRepGroupCount = (int) count;
        interestPaymentDateRepGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        interestPaymentDateRepGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNumOptional() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OPTIONAL_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * optiqSegment
     *
     * @return the value, or null when the protocol declares none for {@link #optiqSegmentRaw()}
     */
    public OptiqSegment optiqSegment() {
        return OptiqSegment.get(optiqSegmentRaw());
    }

    /**
     * optiqSegment
     *
     * @return the value as it was sent
     */
    public short optiqSegmentRaw() {
        return (short) (buffer.getByte(offset + OPTIQ_SEGMENT_OFFSET) & 0xFF);
    }

    /**
     * iSINCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCodeOptional() {
        return isinCodeOptionalView.wrap(buffer, offset + ISIN_CODE_OPTIONAL_OFFSET);
    }

    /**
     * sEDOLCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sedolCode() {
        return sedolCodeView.wrap(buffer, offset + SEDOL_CODE_OFFSET);
    }

    /**
     * sEDOLCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sedolCodeRaw() {
        return Codec.getUnsigned7BE(buffer, offset + SEDOL_CODE_OFFSET);
    }

    /**
     * longIssuerName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longIssuerName() {
        return longIssuerNameView.wrap(buffer, offset + LONG_ISSUER_NAME_OFFSET);
    }

    /**
     * longInstrumentName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longInstrumentName() {
        return longInstrumentNameView.wrap(buffer, offset + LONG_INSTRUMENT_NAME_OFFSET);
    }

    /**
     * currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currencyOptional() {
        return currencyOptionalView.wrap(buffer, offset + CURRENCY_OPTIONAL_OFFSET);
    }

    /**
     * currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyOptionalRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OPTIONAL_OFFSET);
    }

    /**
     * dateOfInitialListing
     *
     * @return the value
     */
    public int dateOfInitialListing() {
        return Codec.getShortLE(buffer, offset + DATE_OF_INITIAL_LISTING_OFFSET) & 0xFFFF;
    }

    /**
     * shareAmountInIssue
     *
     * @return the value
     */
    public long shareAmountInIssue() {
        return Codec.getLongLE(buffer, offset + SHARE_AMOUNT_IN_ISSUE_OFFSET);
    }

    /**
     * openedClosedFund
     *
     * @return the value, or null when the protocol declares none for {@link #openedClosedFundRaw()}
     */
    public OpenedClosedFund openedClosedFund() {
        return OpenedClosedFund.get(openedClosedFundRaw());
    }

    /**
     * openedClosedFund
     *
     * @return the value as it was sent
     */
    public char openedClosedFundRaw() {
        return (char) (buffer.getByte(offset + OPENED_CLOSED_FUND_OFFSET) & 0xFF);
    }

    /**
     * lastNAVPrice
     *
     * @return the value
     */
    public long lastNavPrice() {
        return Codec.getLongLE(buffer, offset + LAST_NAV_PRICE_OFFSET);
    }

    /**
     * grossOfCDSCIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #grossOfCdscIndicatorRaw()}
     */
    public GrossOfCdscIndicator grossOfCdscIndicator() {
        return GrossOfCdscIndicator.get(grossOfCdscIndicatorRaw());
    }

    /**
     * grossOfCDSCIndicator
     *
     * @return the value as it was sent
     */
    public char grossOfCdscIndicatorRaw() {
        return (char) (buffer.getByte(offset + GROSS_OF_CDSC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * coupon
     *
     * @return the value
     */
    public long coupon() {
        return Codec.getLongLE(buffer, offset + COUPON_OFFSET);
    }

    /**
     * maturityDate
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long maturityDateOptional() {
        return Codec.getClock(buffer, offset + MATURITY_DATE_OPTIONAL_OFFSET, 8, "yyyyoodd");
    }

    /**
     * closingPrice
     *
     * @return the value
     */
    public long closingPrice() {
        return Codec.getLongLE(buffer, offset + CLOSING_PRICE_OFFSET);
    }

    /**
     * mIC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView micOptional() {
        return micOptionalView.wrap(buffer, offset + MIC_OPTIONAL_OFFSET);
    }

    /**
     * mIC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * grossDividendPayablePerUnit
     *
     * @return the value
     */
    public long grossDividendPayablePerUnit() {
        return Codec.getLongLE(buffer, offset + GROSS_DIVIDEND_PAYABLE_PER_UNIT_OFFSET);
    }

    /**
     * dividendCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView dividendCurrency() {
        return dividendCurrencyView.wrap(buffer, offset + DIVIDEND_CURRENCY_OFFSET);
    }

    /**
     * dividendCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long dividendCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + DIVIDEND_CURRENCY_OFFSET);
    }

    /**
     * dividendRecordDate
     *
     * @return the value
     */
    public int dividendRecordDate() {
        return Codec.getShortLE(buffer, offset + DIVIDEND_RECORD_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * dividendRate
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long dividendRate() {
        return Codec.getLongLE(buffer, offset + DIVIDEND_RATE_OFFSET);
    }

    /**
     * exDividendDate
     *
     * @return the value
     */
    public int exDividendDate() {
        return Codec.getShortLE(buffer, offset + EX_DIVIDEND_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * dividendPaymentDate
     *
     * @return the value
     */
    public int dividendPaymentDate() {
        return Codec.getShortLE(buffer, offset + DIVIDEND_PAYMENT_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * taxDescriptionAttachingToADividend
     *
     * @return the value, or null when the protocol declares none for {@link #taxDescriptionAttachingToADividendRaw()}
     */
    public TaxDescriptionAttachingToADividend taxDescriptionAttachingToADividend() {
        return TaxDescriptionAttachingToADividend.get(taxDescriptionAttachingToADividendRaw());
    }

    /**
     * taxDescriptionAttachingToADividend
     *
     * @return the value as it was sent
     */
    public char taxDescriptionAttachingToADividendRaw() {
        return (char) (buffer.getByte(offset + TAX_DESCRIPTION_ATTACHING_TO_A_DIVIDEND_OFFSET) & 0xFF);
    }

    /**
     * nextMeeting
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nextMeeting() {
        return nextMeetingView.wrap(buffer, offset + NEXT_MEETING_OFFSET);
    }

    /**
     * nextMeeting
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long nextMeetingRaw() {
        return Codec.getLongBE(buffer, offset + NEXT_MEETING_OFFSET);
    }

    /**
     * grossDividendInEuros
     *
     * @return the value
     */
    public long grossDividendInEuros() {
        return Codec.getLongLE(buffer, offset + GROSS_DIVIDEND_IN_EUROS_OFFSET);
    }

    /**
     * issueDate
     *
     * @return the value
     */
    public int issueDate() {
        return Codec.getShortLE(buffer, offset + ISSUE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * issuingCountry
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuingCountry() {
        return issuingCountryView.wrap(buffer, offset + ISSUING_COUNTRY_OFFSET);
    }

    /**
     * issuingCountry
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issuingCountryRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ISSUING_COUNTRY_OFFSET);
    }

    /**
     * cFI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiOptional() {
        return cfiOptionalView.wrap(buffer, offset + CFI_OPTIONAL_OFFSET);
    }

    /**
     * cFI
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiOptionalRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_OPTIONAL_OFFSET);
    }

    /**
     * paymentFrequency
     *
     * @return the value, or null when the protocol declares none for {@link #paymentFrequencyRaw()}
     */
    public PaymentFrequency paymentFrequency() {
        return PaymentFrequency.get(paymentFrequencyRaw());
    }

    /**
     * paymentFrequency
     *
     * @return the value as it was sent
     */
    public short paymentFrequencyRaw() {
        return (short) (buffer.getByte(offset + PAYMENT_FREQUENCY_OFFSET) & 0xFF);
    }

    /**
     * minimumAmount
     *
     * @return the value
     */
    public long minimumAmount() {
        return Codec.getLongLE(buffer, offset + MINIMUM_AMOUNT_OFFSET);
    }

    /**
     * instrumentCategory
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentCategoryRaw()}
     */
    public InstrumentCategory instrumentCategory() {
        return InstrumentCategory.get(instrumentCategoryRaw());
    }

    /**
     * instrumentCategory
     *
     * @return the value as it was sent
     */
    public short instrumentCategoryRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * securityCondition
     *
     * @return the value, or null when the protocol declares none for {@link #securityConditionRaw()}
     */
    public SecurityCondition securityCondition() {
        return SecurityCondition.get(securityConditionRaw());
    }

    /**
     * securityCondition
     *
     * @return the value as it was sent
     */
    public char securityConditionRaw() {
        return (char) (buffer.getByte(offset + SECURITY_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * mifidPriceNotation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidPriceNotation() {
        return mifidPriceNotationView.wrap(buffer, offset + MIFID_PRICE_NOTATION_OFFSET);
    }

    /**
     * mifidPriceNotation
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mifidPriceNotationRaw() {
        return (Codec.getIntBE(buffer, offset + MIFID_PRICE_NOTATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * priceIndexLevelDecimals
     *
     * @return the value
     */
    public short priceIndexLevelDecimals() {
        return (short) (buffer.getByte(offset + PRICE_INDEX_LEVEL_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * quantityDecimals
     *
     * @return the value
     */
    public short quantityDecimals() {
        return (short) (buffer.getByte(offset + QUANTITY_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * amountDecimals
     *
     * @return the value
     */
    public short amountDecimals() {
        return (short) (buffer.getByte(offset + AMOUNT_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * ratioMultiplierDecimals
     *
     * @return the value
     */
    public short ratioMultiplierDecimals() {
        return (short) (buffer.getByte(offset + RATIO_MULTIPLIER_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short interestPaymentDateRepGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + INTEREST_PAYMENT_DATE_REP_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short interestPaymentDateRepGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + INTEREST_PAYMENT_DATE_REP_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * InterestPaymentDateRep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #interestPaymentDateRepGroupsNumInGroup()} counts
     */
    public InterestPaymentDateRepGroupList interestPaymentDateRepGroup() {
        return interestPaymentDateRepGroupList.wrap(buffer, offset + interestPaymentDateRepGroupStart, interestPaymentDateRepGroupCount, interestPaymentDateRepGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNumOptional=").append(Long.toUnsignedString(mdSeqNumOptional()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", symbolIndex=").append(symbolIndex());
        OptiqSegment optiqSegment = optiqSegment();
        if (optiqSegment == null) {
            builder.append(", optiqSegment=").append(optiqSegmentRaw());
        }
        else {
            builder.append(", optiqSegment=").append(optiqSegment.name());
        }
        builder.append(", isinCodeOptional=").append(isinCodeOptional());
        builder.append(", sedolCode=").append(sedolCode());
        builder.append(", longIssuerName=").append(longIssuerName());
        builder.append(", longInstrumentName=").append(longInstrumentName());
        builder.append(", currencyOptional=").append(currencyOptional());
        builder.append(", dateOfInitialListing=").append(dateOfInitialListing());
        builder.append(", shareAmountInIssue=").append(shareAmountInIssue());
        OpenedClosedFund openedClosedFund = openedClosedFund();
        if (openedClosedFund == null) {
            builder.append(", openedClosedFund=").append(openedClosedFundRaw());
        }
        else {
            builder.append(", openedClosedFund=").append(openedClosedFund.name());
        }
        builder.append(", lastNavPrice=").append(lastNavPrice());
        GrossOfCdscIndicator grossOfCdscIndicator = grossOfCdscIndicator();
        if (grossOfCdscIndicator == null) {
            builder.append(", grossOfCdscIndicator=").append(grossOfCdscIndicatorRaw());
        }
        else {
            builder.append(", grossOfCdscIndicator=").append(grossOfCdscIndicator.name());
        }
        builder.append(", coupon=").append(coupon());
        builder.append(", maturityDateOptional=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OPTIONAL_OFFSET, 8);
        builder.append(", closingPrice=").append(closingPrice());
        builder.append(", micOptional=").append(micOptional());
        builder.append(", grossDividendPayablePerUnit=").append(grossDividendPayablePerUnit());
        builder.append(", dividendCurrency=").append(dividendCurrency());
        builder.append(", dividendRecordDate=").append(dividendRecordDate());
        builder.append(", dividendRate=").append(Long.toUnsignedString(dividendRate()));
        builder.append(", exDividendDate=").append(exDividendDate());
        builder.append(", dividendPaymentDate=").append(dividendPaymentDate());
        TaxDescriptionAttachingToADividend taxDescriptionAttachingToADividend = taxDescriptionAttachingToADividend();
        if (taxDescriptionAttachingToADividend == null) {
            builder.append(", taxDescriptionAttachingToADividend=").append(taxDescriptionAttachingToADividendRaw());
        }
        else {
            builder.append(", taxDescriptionAttachingToADividend=").append(taxDescriptionAttachingToADividend.name());
        }
        builder.append(", nextMeeting=").append(nextMeeting());
        builder.append(", grossDividendInEuros=").append(grossDividendInEuros());
        builder.append(", issueDate=").append(issueDate());
        builder.append(", issuingCountry=").append(issuingCountry());
        builder.append(", cfiOptional=").append(cfiOptional());
        PaymentFrequency paymentFrequency = paymentFrequency();
        if (paymentFrequency == null) {
            builder.append(", paymentFrequency=").append(paymentFrequencyRaw());
        }
        else {
            builder.append(", paymentFrequency=").append(paymentFrequency.name());
        }
        builder.append(", minimumAmount=").append(minimumAmount());
        InstrumentCategory instrumentCategory = instrumentCategory();
        if (instrumentCategory == null) {
            builder.append(", instrumentCategory=").append(instrumentCategoryRaw());
        }
        else {
            builder.append(", instrumentCategory=").append(instrumentCategory.name());
        }
        SecurityCondition securityCondition = securityCondition();
        if (securityCondition == null) {
            builder.append(", securityCondition=").append(securityConditionRaw());
        }
        else {
            builder.append(", securityCondition=").append(securityCondition.name());
        }
        builder.append(", mifidPriceNotation=").append(mifidPriceNotation());
        builder.append(", priceIndexLevelDecimals=").append(priceIndexLevelDecimals());
        builder.append(", quantityDecimals=").append(quantityDecimals());
        builder.append(", amountDecimals=").append(amountDecimals());
        builder.append(", ratioMultiplierDecimals=").append(ratioMultiplierDecimals());
        builder.append(", interestPaymentDateRepGroupsBlockLengthShort=").append(interestPaymentDateRepGroupsBlockLengthShort());
        builder.append(", interestPaymentDateRepGroupsNumInGroup=").append(interestPaymentDateRepGroupsNumInGroup());
        builder.append(", interestPaymentDateRepGroup=[");
        InterestPaymentDateRepGroupList entries = interestPaymentDateRepGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
