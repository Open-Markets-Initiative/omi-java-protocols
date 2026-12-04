package omi.euronext.optiq.marketdatagateway.sbe.v5_30.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.AmountDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.CfiOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.ClosingPriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.CouponField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.CurrencyOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.DateOfInitialListingField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.DividendCurrencyField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.DividendPaymentDateField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.DividendRateField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.DividendRecordDateField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.ExDividendDateField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.GrossDividendInEurosField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.GrossDividendPayablePerUnitField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.GrossOfCdscIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.InstrumentCategoryField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.IsinCodeOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.IssueDateField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.IssuingCountryField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.LastNavPriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.LongInstrumentNameField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.LongIssuerNameField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.MaturityDateOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.MdSeqNumOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.MicOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.MifidPriceNotationField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.MinimumAmountField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.NextMeetingField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.OpenedClosedFundField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.OptiqSegmentField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.PaymentFrequencyField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.PriceIndexLevelDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.QuantityDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.RatioMultiplierDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.SecurityConditionField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.SedolCodeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.ShareAmountInIssueField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.SymbolIndexField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.fields.TaxDescriptionAttachingToADividendField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.structs.InterestPaymentDateRepGroups;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.types.Field;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.types.Message;
import omi.euronext.optiq.marketdatagateway.sbe.v5_30.types.PrintOptions;

/**
 * Represents the BfInstrumentReferenceMessage message from the MarketDataGateway protocol.
 *
 * <p>BFInstrumentReferenceMessage</p>
 */
public final class BfInstrumentReferenceMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 658;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bf Instrument Reference Message";

    /**
     * mDSeqNum
     */
    private final MdSeqNumOptionalField mdSeqNumOptional = new MdSeqNumOptionalField();

    /**
     * rebroadcastIndicator
     */
    private final RebroadcastIndicatorField rebroadcastIndicator = new RebroadcastIndicatorField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * optiqSegment
     */
    private final OptiqSegmentField optiqSegment = new OptiqSegmentField();

    /**
     * iSINCode
     */
    private final IsinCodeOptionalField isinCodeOptional = new IsinCodeOptionalField();

    /**
     * sEDOLCode
     */
    private final SedolCodeField sedolCode = new SedolCodeField();

    /**
     * longIssuerName
     */
    private final LongIssuerNameField longIssuerName = new LongIssuerNameField();

    /**
     * longInstrumentName
     */
    private final LongInstrumentNameField longInstrumentName = new LongInstrumentNameField();

    /**
     * currency
     */
    private final CurrencyOptionalField currencyOptional = new CurrencyOptionalField();

    /**
     * dateOfInitialListing
     */
    private final DateOfInitialListingField dateOfInitialListing = new DateOfInitialListingField();

    /**
     * shareAmountInIssue
     */
    private final ShareAmountInIssueField shareAmountInIssue = new ShareAmountInIssueField();

    /**
     * openedClosedFund
     */
    private final OpenedClosedFundField openedClosedFund = new OpenedClosedFundField();

    /**
     * lastNAVPrice
     */
    private final LastNavPriceField lastNavPrice = new LastNavPriceField();

    /**
     * grossOfCDSCIndicator
     */
    private final GrossOfCdscIndicatorField grossOfCdscIndicator = new GrossOfCdscIndicatorField();

    /**
     * coupon
     */
    private final CouponField coupon = new CouponField();

    /**
     * maturityDate
     */
    private final MaturityDateOptionalField maturityDateOptional = new MaturityDateOptionalField();

    /**
     * closingPrice
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * mIC
     */
    private final MicOptionalField micOptional = new MicOptionalField();

    /**
     * grossDividendPayablePerUnit
     */
    private final GrossDividendPayablePerUnitField grossDividendPayablePerUnit = new GrossDividendPayablePerUnitField();

    /**
     * dividendCurrency
     */
    private final DividendCurrencyField dividendCurrency = new DividendCurrencyField();

    /**
     * dividendRecordDate
     */
    private final DividendRecordDateField dividendRecordDate = new DividendRecordDateField();

    /**
     * dividendRate
     */
    private final DividendRateField dividendRate = new DividendRateField();

    /**
     * exDividendDate
     */
    private final ExDividendDateField exDividendDate = new ExDividendDateField();

    /**
     * dividendPaymentDate
     */
    private final DividendPaymentDateField dividendPaymentDate = new DividendPaymentDateField();

    /**
     * taxDescriptionAttachingToADividend
     */
    private final TaxDescriptionAttachingToADividendField taxDescriptionAttachingToADividend = new TaxDescriptionAttachingToADividendField();

    /**
     * nextMeeting
     */
    private final NextMeetingField nextMeeting = new NextMeetingField();

    /**
     * grossDividendInEuros
     */
    private final GrossDividendInEurosField grossDividendInEuros = new GrossDividendInEurosField();

    /**
     * issueDate
     */
    private final IssueDateField issueDate = new IssueDateField();

    /**
     * issuingCountry
     */
    private final IssuingCountryField issuingCountry = new IssuingCountryField();

    /**
     * cFI
     */
    private final CfiOptionalField cfiOptional = new CfiOptionalField();

    /**
     * paymentFrequency
     */
    private final PaymentFrequencyField paymentFrequency = new PaymentFrequencyField();

    /**
     * minimumAmount
     */
    private final MinimumAmountField minimumAmount = new MinimumAmountField();

    /**
     * instrumentCategory
     */
    private final InstrumentCategoryField instrumentCategory = new InstrumentCategoryField();

    /**
     * securityCondition
     */
    private final SecurityConditionField securityCondition = new SecurityConditionField();

    /**
     * mifidPriceNotation
     */
    private final MifidPriceNotationField mifidPriceNotation = new MifidPriceNotationField();

    /**
     * priceIndexLevelDecimals
     */
    private final PriceIndexLevelDecimalsField priceIndexLevelDecimals = new PriceIndexLevelDecimalsField();

    /**
     * quantityDecimals
     */
    private final QuantityDecimalsField quantityDecimals = new QuantityDecimalsField();

    /**
     * amountDecimals
     */
    private final AmountDecimalsField amountDecimals = new AmountDecimalsField();

    /**
     * ratioMultiplierDecimals
     */
    private final RatioMultiplierDecimalsField ratioMultiplierDecimals = new RatioMultiplierDecimalsField();

    /**
     * InterestPaymentDateRep Block
     */
    private final InterestPaymentDateRepGroups interestPaymentDateRepGroups = new InterestPaymentDateRepGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNumOptional, rebroadcastIndicator, symbolIndex, optiqSegment, isinCodeOptional, sedolCode, longIssuerName, longInstrumentName, currencyOptional, dateOfInitialListing, shareAmountInIssue, openedClosedFund, lastNavPrice, grossOfCdscIndicator, coupon, maturityDateOptional, closingPrice, micOptional, grossDividendPayablePerUnit, dividendCurrency, dividendRecordDate, dividendRate, exDividendDate, dividendPaymentDate, taxDescriptionAttachingToADividend, nextMeeting, grossDividendInEuros, issueDate, issuingCountry, cfiOptional, paymentFrequency, minimumAmount, instrumentCategory, securityCondition, mifidPriceNotation, priceIndexLevelDecimals, quantityDecimals, amountDecimals, ratioMultiplierDecimals);

    private byte[] buffer;

    private boolean decoded;

    /**
     * mDSeqNum
     *
     * @return the MdSeqNumOptional field
     */
    public MdSeqNumOptionalField mdSeqNumOptional() {
        return mdSeqNumOptional;
    }

    /**
     * rebroadcastIndicator
     *
     * @return the RebroadcastIndicator field
     */
    public RebroadcastIndicatorField rebroadcastIndicator() {
        return rebroadcastIndicator;
    }

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * optiqSegment
     *
     * @return the OptiqSegment field
     */
    public OptiqSegmentField optiqSegment() {
        return optiqSegment;
    }

    /**
     * iSINCode
     *
     * @return the IsinCodeOptional field
     */
    public IsinCodeOptionalField isinCodeOptional() {
        return isinCodeOptional;
    }

    /**
     * sEDOLCode
     *
     * @return the SedolCode field
     */
    public SedolCodeField sedolCode() {
        return sedolCode;
    }

    /**
     * longIssuerName
     *
     * @return the LongIssuerName field
     */
    public LongIssuerNameField longIssuerName() {
        return longIssuerName;
    }

    /**
     * longInstrumentName
     *
     * @return the LongInstrumentName field
     */
    public LongInstrumentNameField longInstrumentName() {
        return longInstrumentName;
    }

    /**
     * currency
     *
     * @return the CurrencyOptional field
     */
    public CurrencyOptionalField currencyOptional() {
        return currencyOptional;
    }

    /**
     * dateOfInitialListing
     *
     * @return the DateOfInitialListing field
     */
    public DateOfInitialListingField dateOfInitialListing() {
        return dateOfInitialListing;
    }

    /**
     * shareAmountInIssue
     *
     * @return the ShareAmountInIssue field
     */
    public ShareAmountInIssueField shareAmountInIssue() {
        return shareAmountInIssue;
    }

    /**
     * openedClosedFund
     *
     * @return the OpenedClosedFund field
     */
    public OpenedClosedFundField openedClosedFund() {
        return openedClosedFund;
    }

    /**
     * lastNAVPrice
     *
     * @return the LastNavPrice field
     */
    public LastNavPriceField lastNavPrice() {
        return lastNavPrice;
    }

    /**
     * grossOfCDSCIndicator
     *
     * @return the GrossOfCdscIndicator field
     */
    public GrossOfCdscIndicatorField grossOfCdscIndicator() {
        return grossOfCdscIndicator;
    }

    /**
     * coupon
     *
     * @return the Coupon field
     */
    public CouponField coupon() {
        return coupon;
    }

    /**
     * maturityDate
     *
     * @return the MaturityDateOptional field
     */
    public MaturityDateOptionalField maturityDateOptional() {
        return maturityDateOptional;
    }

    /**
     * closingPrice
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * mIC
     *
     * @return the MicOptional field
     */
    public MicOptionalField micOptional() {
        return micOptional;
    }

    /**
     * grossDividendPayablePerUnit
     *
     * @return the GrossDividendPayablePerUnit field
     */
    public GrossDividendPayablePerUnitField grossDividendPayablePerUnit() {
        return grossDividendPayablePerUnit;
    }

    /**
     * dividendCurrency
     *
     * @return the DividendCurrency field
     */
    public DividendCurrencyField dividendCurrency() {
        return dividendCurrency;
    }

    /**
     * dividendRecordDate
     *
     * @return the DividendRecordDate field
     */
    public DividendRecordDateField dividendRecordDate() {
        return dividendRecordDate;
    }

    /**
     * dividendRate
     *
     * @return the DividendRate field
     */
    public DividendRateField dividendRate() {
        return dividendRate;
    }

    /**
     * exDividendDate
     *
     * @return the ExDividendDate field
     */
    public ExDividendDateField exDividendDate() {
        return exDividendDate;
    }

    /**
     * dividendPaymentDate
     *
     * @return the DividendPaymentDate field
     */
    public DividendPaymentDateField dividendPaymentDate() {
        return dividendPaymentDate;
    }

    /**
     * taxDescriptionAttachingToADividend
     *
     * @return the TaxDescriptionAttachingToADividend field
     */
    public TaxDescriptionAttachingToADividendField taxDescriptionAttachingToADividend() {
        return taxDescriptionAttachingToADividend;
    }

    /**
     * nextMeeting
     *
     * @return the NextMeeting field
     */
    public NextMeetingField nextMeeting() {
        return nextMeeting;
    }

    /**
     * grossDividendInEuros
     *
     * @return the GrossDividendInEuros field
     */
    public GrossDividendInEurosField grossDividendInEuros() {
        return grossDividendInEuros;
    }

    /**
     * issueDate
     *
     * @return the IssueDate field
     */
    public IssueDateField issueDate() {
        return issueDate;
    }

    /**
     * issuingCountry
     *
     * @return the IssuingCountry field
     */
    public IssuingCountryField issuingCountry() {
        return issuingCountry;
    }

    /**
     * cFI
     *
     * @return the CfiOptional field
     */
    public CfiOptionalField cfiOptional() {
        return cfiOptional;
    }

    /**
     * paymentFrequency
     *
     * @return the PaymentFrequency field
     */
    public PaymentFrequencyField paymentFrequency() {
        return paymentFrequency;
    }

    /**
     * minimumAmount
     *
     * @return the MinimumAmount field
     */
    public MinimumAmountField minimumAmount() {
        return minimumAmount;
    }

    /**
     * instrumentCategory
     *
     * @return the InstrumentCategory field
     */
    public InstrumentCategoryField instrumentCategory() {
        return instrumentCategory;
    }

    /**
     * securityCondition
     *
     * @return the SecurityCondition field
     */
    public SecurityConditionField securityCondition() {
        return securityCondition;
    }

    /**
     * mifidPriceNotation
     *
     * @return the MifidPriceNotation field
     */
    public MifidPriceNotationField mifidPriceNotation() {
        return mifidPriceNotation;
    }

    /**
     * priceIndexLevelDecimals
     *
     * @return the PriceIndexLevelDecimals field
     */
    public PriceIndexLevelDecimalsField priceIndexLevelDecimals() {
        return priceIndexLevelDecimals;
    }

    /**
     * quantityDecimals
     *
     * @return the QuantityDecimals field
     */
    public QuantityDecimalsField quantityDecimals() {
        return quantityDecimals;
    }

    /**
     * amountDecimals
     *
     * @return the AmountDecimals field
     */
    public AmountDecimalsField amountDecimals() {
        return amountDecimals;
    }

    /**
     * ratioMultiplierDecimals
     *
     * @return the RatioMultiplierDecimals field
     */
    public RatioMultiplierDecimalsField ratioMultiplierDecimals() {
        return ratioMultiplierDecimals;
    }

    /**
     * InterestPaymentDateRep Block
     *
     * @return the InterestPaymentDateRepGroups record
     */
    public InterestPaymentDateRepGroups interestPaymentDateRepGroups() {
        return interestPaymentDateRepGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + interestPaymentDateRepGroups.byteLength() - InterestPaymentDateRepGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!mdSeqNumOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MdSeqNumOptionalField.BYTE_LENGTH;
        if (!rebroadcastIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RebroadcastIndicatorField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!optiqSegment.parse(data, cursor)) {
            return false;
        }
        cursor += OptiqSegmentField.BYTE_LENGTH;
        if (!isinCodeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeOptionalField.BYTE_LENGTH;
        if (!sedolCode.parse(data, cursor)) {
            return false;
        }
        cursor += SedolCodeField.BYTE_LENGTH;
        if (!longIssuerName.parse(data, cursor)) {
            return false;
        }
        cursor += LongIssuerNameField.BYTE_LENGTH;
        if (!longInstrumentName.parse(data, cursor)) {
            return false;
        }
        cursor += LongInstrumentNameField.BYTE_LENGTH;
        if (!currencyOptional.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyOptionalField.BYTE_LENGTH;
        if (!dateOfInitialListing.parse(data, cursor)) {
            return false;
        }
        cursor += DateOfInitialListingField.BYTE_LENGTH;
        if (!shareAmountInIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ShareAmountInIssueField.BYTE_LENGTH;
        if (!openedClosedFund.parse(data, cursor)) {
            return false;
        }
        cursor += OpenedClosedFundField.BYTE_LENGTH;
        if (!lastNavPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastNavPriceField.BYTE_LENGTH;
        if (!grossOfCdscIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += GrossOfCdscIndicatorField.BYTE_LENGTH;
        if (!coupon.parse(data, cursor)) {
            return false;
        }
        cursor += CouponField.BYTE_LENGTH;
        if (!maturityDateOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateOptionalField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!micOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MicOptionalField.BYTE_LENGTH;
        if (!grossDividendPayablePerUnit.parse(data, cursor)) {
            return false;
        }
        cursor += GrossDividendPayablePerUnitField.BYTE_LENGTH;
        if (!dividendCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += DividendCurrencyField.BYTE_LENGTH;
        if (!dividendRecordDate.parse(data, cursor)) {
            return false;
        }
        cursor += DividendRecordDateField.BYTE_LENGTH;
        if (!dividendRate.parse(data, cursor)) {
            return false;
        }
        cursor += DividendRateField.BYTE_LENGTH;
        if (!exDividendDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExDividendDateField.BYTE_LENGTH;
        if (!dividendPaymentDate.parse(data, cursor)) {
            return false;
        }
        cursor += DividendPaymentDateField.BYTE_LENGTH;
        if (!taxDescriptionAttachingToADividend.parse(data, cursor)) {
            return false;
        }
        cursor += TaxDescriptionAttachingToADividendField.BYTE_LENGTH;
        if (!nextMeeting.parse(data, cursor)) {
            return false;
        }
        cursor += NextMeetingField.BYTE_LENGTH;
        if (!grossDividendInEuros.parse(data, cursor)) {
            return false;
        }
        cursor += GrossDividendInEurosField.BYTE_LENGTH;
        if (!issueDate.parse(data, cursor)) {
            return false;
        }
        cursor += IssueDateField.BYTE_LENGTH;
        if (!issuingCountry.parse(data, cursor)) {
            return false;
        }
        cursor += IssuingCountryField.BYTE_LENGTH;
        if (!cfiOptional.parse(data, cursor)) {
            return false;
        }
        cursor += CfiOptionalField.BYTE_LENGTH;
        if (!paymentFrequency.parse(data, cursor)) {
            return false;
        }
        cursor += PaymentFrequencyField.BYTE_LENGTH;
        if (!minimumAmount.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumAmountField.BYTE_LENGTH;
        if (!instrumentCategory.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentCategoryField.BYTE_LENGTH;
        if (!securityCondition.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityConditionField.BYTE_LENGTH;
        if (!mifidPriceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += MifidPriceNotationField.BYTE_LENGTH;
        if (!priceIndexLevelDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += PriceIndexLevelDecimalsField.BYTE_LENGTH;
        if (!quantityDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityDecimalsField.BYTE_LENGTH;
        if (!amountDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += AmountDecimalsField.BYTE_LENGTH;
        if (!ratioMultiplierDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += RatioMultiplierDecimalsField.BYTE_LENGTH;
        if (!interestPaymentDateRepGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += interestPaymentDateRepGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = mdSeqNumOptional.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = optiqSegment.encode(data, cursor);
        cursor = isinCodeOptional.encode(data, cursor);
        cursor = sedolCode.encode(data, cursor);
        cursor = longIssuerName.encode(data, cursor);
        cursor = longInstrumentName.encode(data, cursor);
        cursor = currencyOptional.encode(data, cursor);
        cursor = dateOfInitialListing.encode(data, cursor);
        cursor = shareAmountInIssue.encode(data, cursor);
        cursor = openedClosedFund.encode(data, cursor);
        cursor = lastNavPrice.encode(data, cursor);
        cursor = grossOfCdscIndicator.encode(data, cursor);
        cursor = coupon.encode(data, cursor);
        cursor = maturityDateOptional.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = micOptional.encode(data, cursor);
        cursor = grossDividendPayablePerUnit.encode(data, cursor);
        cursor = dividendCurrency.encode(data, cursor);
        cursor = dividendRecordDate.encode(data, cursor);
        cursor = dividendRate.encode(data, cursor);
        cursor = exDividendDate.encode(data, cursor);
        cursor = dividendPaymentDate.encode(data, cursor);
        cursor = taxDescriptionAttachingToADividend.encode(data, cursor);
        cursor = nextMeeting.encode(data, cursor);
        cursor = grossDividendInEuros.encode(data, cursor);
        cursor = issueDate.encode(data, cursor);
        cursor = issuingCountry.encode(data, cursor);
        cursor = cfiOptional.encode(data, cursor);
        cursor = paymentFrequency.encode(data, cursor);
        cursor = minimumAmount.encode(data, cursor);
        cursor = instrumentCategory.encode(data, cursor);
        cursor = securityCondition.encode(data, cursor);
        cursor = mifidPriceNotation.encode(data, cursor);
        cursor = priceIndexLevelDecimals.encode(data, cursor);
        cursor = quantityDecimals.encode(data, cursor);
        cursor = amountDecimals.encode(data, cursor);
        cursor = ratioMultiplierDecimals.encode(data, cursor);
        cursor = interestPaymentDateRepGroups.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        interestPaymentDateRepGroups.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return interestPaymentDateRepGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!interestPaymentDateRepGroups.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        if (!mdSeqNumOptional.isDecoded()) {
            return Optional.of(mdSeqNumOptional);
        }
        if (!rebroadcastIndicator.isDecoded()) {
            return Optional.of(rebroadcastIndicator);
        }
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!optiqSegment.isDecoded()) {
            return Optional.of(optiqSegment);
        }
        if (!isinCodeOptional.isDecoded()) {
            return Optional.of(isinCodeOptional);
        }
        if (!sedolCode.isDecoded()) {
            return Optional.of(sedolCode);
        }
        if (!longIssuerName.isDecoded()) {
            return Optional.of(longIssuerName);
        }
        if (!longInstrumentName.isDecoded()) {
            return Optional.of(longInstrumentName);
        }
        if (!currencyOptional.isDecoded()) {
            return Optional.of(currencyOptional);
        }
        if (!dateOfInitialListing.isDecoded()) {
            return Optional.of(dateOfInitialListing);
        }
        if (!shareAmountInIssue.isDecoded()) {
            return Optional.of(shareAmountInIssue);
        }
        if (!openedClosedFund.isDecoded()) {
            return Optional.of(openedClosedFund);
        }
        if (!lastNavPrice.isDecoded()) {
            return Optional.of(lastNavPrice);
        }
        if (!grossOfCdscIndicator.isDecoded()) {
            return Optional.of(grossOfCdscIndicator);
        }
        if (!coupon.isDecoded()) {
            return Optional.of(coupon);
        }
        if (!maturityDateOptional.isDecoded()) {
            return Optional.of(maturityDateOptional);
        }
        if (!closingPrice.isDecoded()) {
            return Optional.of(closingPrice);
        }
        if (!micOptional.isDecoded()) {
            return Optional.of(micOptional);
        }
        if (!grossDividendPayablePerUnit.isDecoded()) {
            return Optional.of(grossDividendPayablePerUnit);
        }
        if (!dividendCurrency.isDecoded()) {
            return Optional.of(dividendCurrency);
        }
        if (!dividendRecordDate.isDecoded()) {
            return Optional.of(dividendRecordDate);
        }
        if (!dividendRate.isDecoded()) {
            return Optional.of(dividendRate);
        }
        if (!exDividendDate.isDecoded()) {
            return Optional.of(exDividendDate);
        }
        if (!dividendPaymentDate.isDecoded()) {
            return Optional.of(dividendPaymentDate);
        }
        if (!taxDescriptionAttachingToADividend.isDecoded()) {
            return Optional.of(taxDescriptionAttachingToADividend);
        }
        if (!nextMeeting.isDecoded()) {
            return Optional.of(nextMeeting);
        }
        if (!grossDividendInEuros.isDecoded()) {
            return Optional.of(grossDividendInEuros);
        }
        if (!issueDate.isDecoded()) {
            return Optional.of(issueDate);
        }
        if (!issuingCountry.isDecoded()) {
            return Optional.of(issuingCountry);
        }
        if (!cfiOptional.isDecoded()) {
            return Optional.of(cfiOptional);
        }
        if (!paymentFrequency.isDecoded()) {
            return Optional.of(paymentFrequency);
        }
        if (!minimumAmount.isDecoded()) {
            return Optional.of(minimumAmount);
        }
        if (!instrumentCategory.isDecoded()) {
            return Optional.of(instrumentCategory);
        }
        if (!securityCondition.isDecoded()) {
            return Optional.of(securityCondition);
        }
        if (!mifidPriceNotation.isDecoded()) {
            return Optional.of(mifidPriceNotation);
        }
        if (!priceIndexLevelDecimals.isDecoded()) {
            return Optional.of(priceIndexLevelDecimals);
        }
        if (!quantityDecimals.isDecoded()) {
            return Optional.of(quantityDecimals);
        }
        if (!amountDecimals.isDecoded()) {
            return Optional.of(amountDecimals);
        }
        if (!ratioMultiplierDecimals.isDecoded()) {
            return Optional.of(ratioMultiplierDecimals);
        }
        if (!interestPaymentDateRepGroups.isDecoded()) {
            return interestPaymentDateRepGroups.failedAt();
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "MdSeqNumOptional" -> Optional.of(mdSeqNumOptional);
            case "RebroadcastIndicator" -> Optional.of(rebroadcastIndicator);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "OptiqSegment" -> Optional.of(optiqSegment);
            case "IsinCodeOptional" -> Optional.of(isinCodeOptional);
            case "SedolCode" -> Optional.of(sedolCode);
            case "LongIssuerName" -> Optional.of(longIssuerName);
            case "LongInstrumentName" -> Optional.of(longInstrumentName);
            case "CurrencyOptional" -> Optional.of(currencyOptional);
            case "DateOfInitialListing" -> Optional.of(dateOfInitialListing);
            case "ShareAmountInIssue" -> Optional.of(shareAmountInIssue);
            case "OpenedClosedFund" -> Optional.of(openedClosedFund);
            case "LastNavPrice" -> Optional.of(lastNavPrice);
            case "GrossOfCdscIndicator" -> Optional.of(grossOfCdscIndicator);
            case "Coupon" -> Optional.of(coupon);
            case "MaturityDateOptional" -> Optional.of(maturityDateOptional);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "MicOptional" -> Optional.of(micOptional);
            case "GrossDividendPayablePerUnit" -> Optional.of(grossDividendPayablePerUnit);
            case "DividendCurrency" -> Optional.of(dividendCurrency);
            case "DividendRecordDate" -> Optional.of(dividendRecordDate);
            case "DividendRate" -> Optional.of(dividendRate);
            case "ExDividendDate" -> Optional.of(exDividendDate);
            case "DividendPaymentDate" -> Optional.of(dividendPaymentDate);
            case "TaxDescriptionAttachingToADividend" -> Optional.of(taxDescriptionAttachingToADividend);
            case "NextMeeting" -> Optional.of(nextMeeting);
            case "GrossDividendInEuros" -> Optional.of(grossDividendInEuros);
            case "IssueDate" -> Optional.of(issueDate);
            case "IssuingCountry" -> Optional.of(issuingCountry);
            case "CfiOptional" -> Optional.of(cfiOptional);
            case "PaymentFrequency" -> Optional.of(paymentFrequency);
            case "MinimumAmount" -> Optional.of(minimumAmount);
            case "InstrumentCategory" -> Optional.of(instrumentCategory);
            case "SecurityCondition" -> Optional.of(securityCondition);
            case "MifidPriceNotation" -> Optional.of(mifidPriceNotation);
            case "PriceIndexLevelDecimals" -> Optional.of(priceIndexLevelDecimals);
            case "QuantityDecimals" -> Optional.of(quantityDecimals);
            case "AmountDecimals" -> Optional.of(amountDecimals);
            case "RatioMultiplierDecimals" -> Optional.of(ratioMultiplierDecimals);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BfInstrumentReferenceMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(interestPaymentDateRepGroups.diffFields(message.interestPaymentDateRepGroups));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            interestPaymentDateRepGroups.toFormattedString(builder, options);
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        interestPaymentDateRepGroups.toFormattedString(builder, nested);
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BfInstrumentReferenceMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && interestPaymentDateRepGroups.equals(message.interestPaymentDateRepGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, interestPaymentDateRepGroups);
    }
}
