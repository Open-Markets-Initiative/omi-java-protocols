package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.AssetInstrumentField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.AssetNameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.AssetTokenField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BasePriceField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BoardLotQuantityField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BookClosureEndDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BookClosureStartDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.CreditRatingField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.DeleteFlagField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ExerciseEndDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ExerciseStartDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ExpiryDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ExpulsionDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ExtrinsicValueField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.FreezeQuantityField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.HighPriceRangeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.InterestPaymentDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.IntrinsicValueField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.IssueMaturityDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.IssueRateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.IssueStartDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.IssuedCapitalField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ListingDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LocalUpdateDateTimeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LowPriceRangeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.MarginPercentageField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.MinimumLotQuantityField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.NoDeliveryEndDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.NoDeliveryStartDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.OldTokenField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.PermittedToTradeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ReAdmissionDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.RecordDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.RemarkField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.SecurityNameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.StEligibilityIndicatorsField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.StPurposeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.TickSizeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.TokenField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.WarningQuantityField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.groups.StSecEligibilityPerMktEntry;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.groups.StSecEligibilityPerMktList;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.structs.SecInfo;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.PrintOptions;

/**
 * Represents the SecurityMasterChangeMessage message from the OrderEntry protocol.
 *
 * <p>Broadcasts a change to the security master, and periodically the securities changed during the day</p>
 */
public final class SecurityMasterChangeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 258;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Security Master Change Message";

    /**
     * The number of entries that StSecEligibilityPerMkt carries on the wire.
     */
    public static final int ST_SEC_ELIGIBILITY_PER_MKT_COUNT = 4;

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 65, 1, 69, 1, 73, 1, 77, 1, 135, 1 };

    /**
     * Token number of the contract
     */
    private final TokenField token = new TokenField();

    /**
     * Whether the security may be traded
     */
    private final PermittedToTradeField permittedToTrade = new PermittedToTradeField();

    /**
     * Issued capital of the security
     */
    private final IssuedCapitalField issuedCapital = new IssuedCapitalField();

    /**
     * Quantity above which a warning is raised
     */
    private final WarningQuantityField warningQuantity = new WarningQuantityField();

    /**
     * Quantity above which an order freezes
     */
    private final FreezeQuantityField freezeQuantity = new FreezeQuantityField();

    /**
     * Credit rating of the security
     */
    private final CreditRatingField creditRating = new CreditRatingField();

    /**
     * Issue rate
     */
    private final IssueRateField issueRate = new IssueRateField();

    /**
     * Date the issue starts
     */
    private final IssueStartDateField issueStartDate = new IssueStartDateField();

    /**
     * Date interest is paid
     */
    private final InterestPaymentDateField interestPaymentDate = new InterestPaymentDateField();

    /**
     * Date the issue matures
     */
    private final IssueMaturityDateField issueMaturityDate = new IssueMaturityDateField();

    /**
     * Margin percentage
     */
    private final MarginPercentageField marginPercentage = new MarginPercentageField();

    /**
     * Minimum lot quantity
     */
    private final MinimumLotQuantityField minimumLotQuantity = new MinimumLotQuantityField();

    /**
     * Regular lot quantity
     */
    private final BoardLotQuantityField boardLotQuantity = new BoardLotQuantityField();

    /**
     * Tick size
     */
    private final TickSizeField tickSize = new TickSizeField();

    /**
     * Name of the security
     */
    private final SecurityNameField securityName = new SecurityNameField();

    /**
     * Date the security was listed
     */
    private final ListingDateField listingDate = new ListingDateField();

    /**
     * Date the security was expelled
     */
    private final ExpulsionDateField expulsionDate = new ExpulsionDateField();

    /**
     * Date the security was re admitted
     */
    private final ReAdmissionDateField reAdmissionDate = new ReAdmissionDateField();

    /**
     * Record date
     */
    private final RecordDateField recordDate = new RecordDateField();

    /**
     * Lowest price allowed
     */
    private final LowPriceRangeField lowPriceRange = new LowPriceRangeField();

    /**
     * Highest price allowed
     */
    private final HighPriceRangeField highPriceRange = new HighPriceRangeField();

    /**
     * Date the contract expires
     */
    private final ExpiryDateField expiryDate = new ExpiryDateField();

    /**
     * Start of the no delivery period
     */
    private final NoDeliveryStartDateField noDeliveryStartDate = new NoDeliveryStartDateField();

    /**
     * End of the no delivery period
     */
    private final NoDeliveryEndDateField noDeliveryEndDate = new NoDeliveryEndDateField();

    /**
     * Order attributes the security is eligible for
     */
    private final StEligibilityIndicatorsField stEligibilityIndicators = new StEligibilityIndicatorsField();

    /**
     * Start of book closure
     */
    private final BookClosureStartDateField bookClosureStartDate = new BookClosureStartDateField();

    /**
     * End of book closure
     */
    private final BookClosureEndDateField bookClosureEndDate = new BookClosureEndDateField();

    /**
     * Start of the exercise period
     */
    private final ExerciseStartDateField exerciseStartDate = new ExerciseStartDateField();

    /**
     * End of the exercise period
     */
    private final ExerciseEndDateField exerciseEndDate = new ExerciseEndDateField();

    /**
     * Previous token number
     */
    private final OldTokenField oldToken = new OldTokenField();

    /**
     * Instrument of the underlying asset
     */
    private final AssetInstrumentField assetInstrument = new AssetInstrumentField();

    /**
     * Name of the underlying asset
     */
    private final AssetNameField assetName = new AssetNameField();

    /**
     * Token of the underlying asset
     */
    private final AssetTokenField assetToken = new AssetTokenField();

    /**
     * Intrinsic value
     */
    private final IntrinsicValueField intrinsicValue = new IntrinsicValueField();

    /**
     * Extrinsic value
     */
    private final ExtrinsicValueField extrinsicValue = new ExtrinsicValueField();

    /**
     * Purpose flags of the security
     */
    private final StPurposeField stPurpose = new StPurposeField();

    /**
     * Time the record was last updated
     */
    private final LocalUpdateDateTimeField localUpdateDateTime = new LocalUpdateDateTimeField();

    /**
     * Y if the portfolio is deleted, N if not
     */
    private final DeleteFlagField deleteFlag = new DeleteFlagField();

    /**
     * Remark
     */
    private final RemarkField remark = new RemarkField();

    /**
     * Base price of the security
     */
    private final BasePriceField basePrice = new BasePriceField();

    /**
     * ST_SEC_ELIGIBILITY_PER_MKT
     */
    private final StSecEligibilityPerMktList stSecEligibilityPerMkt = new StSecEligibilityPerMktList(ST_SEC_ELIGIBILITY_PER_MKT_COUNT);

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(token), secInfo.fields(), List.<Field>of(permittedToTrade), List.<Field>of(issuedCapital), List.<Field>of(warningQuantity), List.<Field>of(freezeQuantity), List.<Field>of(creditRating), List.<Field>of(issueRate), List.<Field>of(issueStartDate), List.<Field>of(interestPaymentDate), List.<Field>of(issueMaturityDate), List.<Field>of(marginPercentage), List.<Field>of(minimumLotQuantity), List.<Field>of(boardLotQuantity), List.<Field>of(tickSize), List.<Field>of(securityName), List.<Field>of(listingDate), List.<Field>of(expulsionDate), List.<Field>of(reAdmissionDate), List.<Field>of(recordDate), List.<Field>of(lowPriceRange), List.<Field>of(highPriceRange), List.<Field>of(expiryDate), List.<Field>of(noDeliveryStartDate), List.<Field>of(noDeliveryEndDate), List.<Field>of(stEligibilityIndicators), List.<Field>of(bookClosureStartDate), List.<Field>of(bookClosureEndDate), List.<Field>of(exerciseStartDate), List.<Field>of(exerciseEndDate), List.<Field>of(oldToken), List.<Field>of(assetInstrument), List.<Field>of(assetName), List.<Field>of(assetToken), List.<Field>of(intrinsicValue), List.<Field>of(extrinsicValue), List.<Field>of(stPurpose), List.<Field>of(localUpdateDateTime), List.<Field>of(deleteFlag), List.<Field>of(remark), List.<Field>of(basePrice)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the contract
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Whether the security may be traded
     *
     * @return the PermittedToTrade field
     */
    public PermittedToTradeField permittedToTrade() {
        return permittedToTrade;
    }

    /**
     * Issued capital of the security
     *
     * @return the IssuedCapital field
     */
    public IssuedCapitalField issuedCapital() {
        return issuedCapital;
    }

    /**
     * Quantity above which a warning is raised
     *
     * @return the WarningQuantity field
     */
    public WarningQuantityField warningQuantity() {
        return warningQuantity;
    }

    /**
     * Quantity above which an order freezes
     *
     * @return the FreezeQuantity field
     */
    public FreezeQuantityField freezeQuantity() {
        return freezeQuantity;
    }

    /**
     * Credit rating of the security
     *
     * @return the CreditRating field
     */
    public CreditRatingField creditRating() {
        return creditRating;
    }

    /**
     * Issue rate
     *
     * @return the IssueRate field
     */
    public IssueRateField issueRate() {
        return issueRate;
    }

    /**
     * Date the issue starts
     *
     * @return the IssueStartDate field
     */
    public IssueStartDateField issueStartDate() {
        return issueStartDate;
    }

    /**
     * Date interest is paid
     *
     * @return the InterestPaymentDate field
     */
    public InterestPaymentDateField interestPaymentDate() {
        return interestPaymentDate;
    }

    /**
     * Date the issue matures
     *
     * @return the IssueMaturityDate field
     */
    public IssueMaturityDateField issueMaturityDate() {
        return issueMaturityDate;
    }

    /**
     * Margin percentage
     *
     * @return the MarginPercentage field
     */
    public MarginPercentageField marginPercentage() {
        return marginPercentage;
    }

    /**
     * Minimum lot quantity
     *
     * @return the MinimumLotQuantity field
     */
    public MinimumLotQuantityField minimumLotQuantity() {
        return minimumLotQuantity;
    }

    /**
     * Regular lot quantity
     *
     * @return the BoardLotQuantity field
     */
    public BoardLotQuantityField boardLotQuantity() {
        return boardLotQuantity;
    }

    /**
     * Tick size
     *
     * @return the TickSize field
     */
    public TickSizeField tickSize() {
        return tickSize;
    }

    /**
     * Name of the security
     *
     * @return the SecurityName field
     */
    public SecurityNameField securityName() {
        return securityName;
    }

    /**
     * Date the security was listed
     *
     * @return the ListingDate field
     */
    public ListingDateField listingDate() {
        return listingDate;
    }

    /**
     * Date the security was expelled
     *
     * @return the ExpulsionDate field
     */
    public ExpulsionDateField expulsionDate() {
        return expulsionDate;
    }

    /**
     * Date the security was re admitted
     *
     * @return the ReAdmissionDate field
     */
    public ReAdmissionDateField reAdmissionDate() {
        return reAdmissionDate;
    }

    /**
     * Record date
     *
     * @return the RecordDate field
     */
    public RecordDateField recordDate() {
        return recordDate;
    }

    /**
     * Lowest price allowed
     *
     * @return the LowPriceRange field
     */
    public LowPriceRangeField lowPriceRange() {
        return lowPriceRange;
    }

    /**
     * Highest price allowed
     *
     * @return the HighPriceRange field
     */
    public HighPriceRangeField highPriceRange() {
        return highPriceRange;
    }

    /**
     * Date the contract expires
     *
     * @return the ExpiryDate field
     */
    public ExpiryDateField expiryDate() {
        return expiryDate;
    }

    /**
     * Start of the no delivery period
     *
     * @return the NoDeliveryStartDate field
     */
    public NoDeliveryStartDateField noDeliveryStartDate() {
        return noDeliveryStartDate;
    }

    /**
     * End of the no delivery period
     *
     * @return the NoDeliveryEndDate field
     */
    public NoDeliveryEndDateField noDeliveryEndDate() {
        return noDeliveryEndDate;
    }

    /**
     * Order attributes the security is eligible for
     *
     * @return the StEligibilityIndicators field
     */
    public StEligibilityIndicatorsField stEligibilityIndicators() {
        return stEligibilityIndicators;
    }

    /**
     * Start of book closure
     *
     * @return the BookClosureStartDate field
     */
    public BookClosureStartDateField bookClosureStartDate() {
        return bookClosureStartDate;
    }

    /**
     * End of book closure
     *
     * @return the BookClosureEndDate field
     */
    public BookClosureEndDateField bookClosureEndDate() {
        return bookClosureEndDate;
    }

    /**
     * Start of the exercise period
     *
     * @return the ExerciseStartDate field
     */
    public ExerciseStartDateField exerciseStartDate() {
        return exerciseStartDate;
    }

    /**
     * End of the exercise period
     *
     * @return the ExerciseEndDate field
     */
    public ExerciseEndDateField exerciseEndDate() {
        return exerciseEndDate;
    }

    /**
     * Previous token number
     *
     * @return the OldToken field
     */
    public OldTokenField oldToken() {
        return oldToken;
    }

    /**
     * Instrument of the underlying asset
     *
     * @return the AssetInstrument field
     */
    public AssetInstrumentField assetInstrument() {
        return assetInstrument;
    }

    /**
     * Name of the underlying asset
     *
     * @return the AssetName field
     */
    public AssetNameField assetName() {
        return assetName;
    }

    /**
     * Token of the underlying asset
     *
     * @return the AssetToken field
     */
    public AssetTokenField assetToken() {
        return assetToken;
    }

    /**
     * Intrinsic value
     *
     * @return the IntrinsicValue field
     */
    public IntrinsicValueField intrinsicValue() {
        return intrinsicValue;
    }

    /**
     * Extrinsic value
     *
     * @return the ExtrinsicValue field
     */
    public ExtrinsicValueField extrinsicValue() {
        return extrinsicValue;
    }

    /**
     * Purpose flags of the security
     *
     * @return the StPurpose field
     */
    public StPurposeField stPurpose() {
        return stPurpose;
    }

    /**
     * Time the record was last updated
     *
     * @return the LocalUpdateDateTime field
     */
    public LocalUpdateDateTimeField localUpdateDateTime() {
        return localUpdateDateTime;
    }

    /**
     * Y if the portfolio is deleted, N if not
     *
     * @return the DeleteFlag field
     */
    public DeleteFlagField deleteFlag() {
        return deleteFlag;
    }

    /**
     * Remark
     *
     * @return the Remark field
     */
    public RemarkField remark() {
        return remark;
    }

    /**
     * Base price of the security
     *
     * @return the BasePrice field
     */
    public BasePriceField basePrice() {
        return basePrice;
    }

    /**
     * ST_SEC_ELIGIBILITY_PER_MKT
     *
     * <p>This list always holds 4 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the StSecEligibilityPerMkt entries
     */
    public StSecEligibilityPerMktList stSecEligibilityPerMkt() {
        return stSecEligibilityPerMkt;
    }

    /**
     * SEC_INFO
     *
     * @return the SecInfo record
     */
    public SecInfo secInfo() {
        return secInfo;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!secInfo.parseFrom(data, cursor, end - 224)) {
            return false;
        }
        cursor += secInfo.byteLength();
        if (!permittedToTrade.parse(data, cursor)) {
            return false;
        }
        cursor += PermittedToTradeField.BYTE_LENGTH;
        if (!issuedCapital.parse(data, cursor)) {
            return false;
        }
        cursor += IssuedCapitalField.BYTE_LENGTH;
        if (!warningQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += WarningQuantityField.BYTE_LENGTH;
        if (!freezeQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += FreezeQuantityField.BYTE_LENGTH;
        if (!creditRating.parse(data, cursor)) {
            return false;
        }
        cursor += CreditRatingField.BYTE_LENGTH;
        if (!stSecEligibilityPerMkt.parse(data, cursor, end - 178, ST_SEC_ELIGIBILITY_PER_MKT_COUNT)) {
            return false;
        }
        cursor += stSecEligibilityPerMkt.byteLength();
        if (!issueRate.parse(data, cursor)) {
            return false;
        }
        cursor += IssueRateField.BYTE_LENGTH;
        if (!issueStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += IssueStartDateField.BYTE_LENGTH;
        if (!interestPaymentDate.parse(data, cursor)) {
            return false;
        }
        cursor += InterestPaymentDateField.BYTE_LENGTH;
        if (!issueMaturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += IssueMaturityDateField.BYTE_LENGTH;
        if (!marginPercentage.parse(data, cursor)) {
            return false;
        }
        cursor += MarginPercentageField.BYTE_LENGTH;
        if (!minimumLotQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumLotQuantityField.BYTE_LENGTH;
        if (!boardLotQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BoardLotQuantityField.BYTE_LENGTH;
        if (!tickSize.parse(data, cursor)) {
            return false;
        }
        cursor += TickSizeField.BYTE_LENGTH;
        if (!securityName.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityNameField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!listingDate.parse(data, cursor)) {
            return false;
        }
        cursor += ListingDateField.BYTE_LENGTH;
        if (!expulsionDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpulsionDateField.BYTE_LENGTH;
        if (!reAdmissionDate.parse(data, cursor)) {
            return false;
        }
        cursor += ReAdmissionDateField.BYTE_LENGTH;
        if (!recordDate.parse(data, cursor)) {
            return false;
        }
        cursor += RecordDateField.BYTE_LENGTH;
        if (!lowPriceRange.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceRangeField.BYTE_LENGTH;
        if (!highPriceRange.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceRangeField.BYTE_LENGTH;
        if (!expiryDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiryDateField.BYTE_LENGTH;
        if (!noDeliveryStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += NoDeliveryStartDateField.BYTE_LENGTH;
        if (!noDeliveryEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += NoDeliveryEndDateField.BYTE_LENGTH;
        if (!stEligibilityIndicators.parse(data, cursor)) {
            return false;
        }
        cursor += StEligibilityIndicatorsField.BYTE_LENGTH;
        if (!bookClosureStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += BookClosureStartDateField.BYTE_LENGTH;
        if (!bookClosureEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += BookClosureEndDateField.BYTE_LENGTH;
        if (!exerciseStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExerciseStartDateField.BYTE_LENGTH;
        if (!exerciseEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExerciseEndDateField.BYTE_LENGTH;
        if (!oldToken.parse(data, cursor)) {
            return false;
        }
        cursor += OldTokenField.BYTE_LENGTH;
        if (!assetInstrument.parse(data, cursor)) {
            return false;
        }
        cursor += AssetInstrumentField.BYTE_LENGTH;
        if (!assetName.parse(data, cursor)) {
            return false;
        }
        cursor += AssetNameField.BYTE_LENGTH;
        if (!assetToken.parse(data, cursor)) {
            return false;
        }
        cursor += AssetTokenField.BYTE_LENGTH;
        if (!intrinsicValue.parse(data, cursor)) {
            return false;
        }
        cursor += IntrinsicValueField.BYTE_LENGTH;
        if (!extrinsicValue.parse(data, cursor)) {
            return false;
        }
        cursor += ExtrinsicValueField.BYTE_LENGTH;
        if (!stPurpose.parse(data, cursor)) {
            return false;
        }
        cursor += StPurposeField.BYTE_LENGTH;
        if (!localUpdateDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += LocalUpdateDateTimeField.BYTE_LENGTH;
        if (!deleteFlag.parse(data, cursor)) {
            return false;
        }
        cursor += DeleteFlagField.BYTE_LENGTH;
        if (!remark.parse(data, cursor)) {
            return false;
        }
        cursor += RemarkField.BYTE_LENGTH;
        return basePrice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = secInfo.encode(data, cursor);
        cursor = permittedToTrade.encode(data, cursor);
        cursor = issuedCapital.encode(data, cursor);
        cursor = warningQuantity.encode(data, cursor);
        cursor = freezeQuantity.encode(data, cursor);
        cursor = creditRating.encode(data, cursor);
        cursor = stSecEligibilityPerMkt.encode(data, cursor);
        cursor = issueRate.encode(data, cursor);
        cursor = issueStartDate.encode(data, cursor);
        cursor = interestPaymentDate.encode(data, cursor);
        cursor = issueMaturityDate.encode(data, cursor);
        cursor = marginPercentage.encode(data, cursor);
        cursor = minimumLotQuantity.encode(data, cursor);
        cursor = boardLotQuantity.encode(data, cursor);
        cursor = tickSize.encode(data, cursor);
        cursor = securityName.encode(data, cursor);
        if (buffer != null && buffer.length >= 136) {
            System.arraycopy(buffer, 135, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = listingDate.encode(data, cursor);
        cursor = expulsionDate.encode(data, cursor);
        cursor = reAdmissionDate.encode(data, cursor);
        cursor = recordDate.encode(data, cursor);
        cursor = lowPriceRange.encode(data, cursor);
        cursor = highPriceRange.encode(data, cursor);
        cursor = expiryDate.encode(data, cursor);
        cursor = noDeliveryStartDate.encode(data, cursor);
        cursor = noDeliveryEndDate.encode(data, cursor);
        cursor = stEligibilityIndicators.encode(data, cursor);
        cursor = bookClosureStartDate.encode(data, cursor);
        cursor = bookClosureEndDate.encode(data, cursor);
        cursor = exerciseStartDate.encode(data, cursor);
        cursor = exerciseEndDate.encode(data, cursor);
        cursor = oldToken.encode(data, cursor);
        cursor = assetInstrument.encode(data, cursor);
        cursor = assetName.encode(data, cursor);
        cursor = assetToken.encode(data, cursor);
        cursor = intrinsicValue.encode(data, cursor);
        cursor = extrinsicValue.encode(data, cursor);
        cursor = stPurpose.encode(data, cursor);
        cursor = localUpdateDateTime.encode(data, cursor);
        cursor = deleteFlag.encode(data, cursor);
        cursor = remark.encode(data, cursor);
        cursor = basePrice.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        secInfo.clear();
        stSecEligibilityPerMkt.clear();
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
        return stSecEligibilityPerMkt.isRecognized();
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
        if (!stSecEligibilityPerMkt.isValid()) {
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
        if (!token.isDecoded()) {
            return Optional.of(token);
        }
        if (!secInfo.isDecoded()) {
            return secInfo.failedAt();
        }
        if (!permittedToTrade.isDecoded()) {
            return Optional.of(permittedToTrade);
        }
        if (!issuedCapital.isDecoded()) {
            return Optional.of(issuedCapital);
        }
        if (!warningQuantity.isDecoded()) {
            return Optional.of(warningQuantity);
        }
        if (!freezeQuantity.isDecoded()) {
            return Optional.of(freezeQuantity);
        }
        if (!creditRating.isDecoded()) {
            return Optional.of(creditRating);
        }
        if (!stSecEligibilityPerMkt.isDecoded()) {
            return stSecEligibilityPerMkt.failedEntry().flatMap(StSecEligibilityPerMktEntry::failedAt);
        }
        if (!issueRate.isDecoded()) {
            return Optional.of(issueRate);
        }
        if (!issueStartDate.isDecoded()) {
            return Optional.of(issueStartDate);
        }
        if (!interestPaymentDate.isDecoded()) {
            return Optional.of(interestPaymentDate);
        }
        if (!issueMaturityDate.isDecoded()) {
            return Optional.of(issueMaturityDate);
        }
        if (!marginPercentage.isDecoded()) {
            return Optional.of(marginPercentage);
        }
        if (!minimumLotQuantity.isDecoded()) {
            return Optional.of(minimumLotQuantity);
        }
        if (!boardLotQuantity.isDecoded()) {
            return Optional.of(boardLotQuantity);
        }
        if (!tickSize.isDecoded()) {
            return Optional.of(tickSize);
        }
        if (!securityName.isDecoded()) {
            return Optional.of(securityName);
        }
        if (!listingDate.isDecoded()) {
            return Optional.of(listingDate);
        }
        if (!expulsionDate.isDecoded()) {
            return Optional.of(expulsionDate);
        }
        if (!reAdmissionDate.isDecoded()) {
            return Optional.of(reAdmissionDate);
        }
        if (!recordDate.isDecoded()) {
            return Optional.of(recordDate);
        }
        if (!lowPriceRange.isDecoded()) {
            return Optional.of(lowPriceRange);
        }
        if (!highPriceRange.isDecoded()) {
            return Optional.of(highPriceRange);
        }
        if (!expiryDate.isDecoded()) {
            return Optional.of(expiryDate);
        }
        if (!noDeliveryStartDate.isDecoded()) {
            return Optional.of(noDeliveryStartDate);
        }
        if (!noDeliveryEndDate.isDecoded()) {
            return Optional.of(noDeliveryEndDate);
        }
        if (!stEligibilityIndicators.isDecoded()) {
            return Optional.of(stEligibilityIndicators);
        }
        if (!bookClosureStartDate.isDecoded()) {
            return Optional.of(bookClosureStartDate);
        }
        if (!bookClosureEndDate.isDecoded()) {
            return Optional.of(bookClosureEndDate);
        }
        if (!exerciseStartDate.isDecoded()) {
            return Optional.of(exerciseStartDate);
        }
        if (!exerciseEndDate.isDecoded()) {
            return Optional.of(exerciseEndDate);
        }
        if (!oldToken.isDecoded()) {
            return Optional.of(oldToken);
        }
        if (!assetInstrument.isDecoded()) {
            return Optional.of(assetInstrument);
        }
        if (!assetName.isDecoded()) {
            return Optional.of(assetName);
        }
        if (!assetToken.isDecoded()) {
            return Optional.of(assetToken);
        }
        if (!intrinsicValue.isDecoded()) {
            return Optional.of(intrinsicValue);
        }
        if (!extrinsicValue.isDecoded()) {
            return Optional.of(extrinsicValue);
        }
        if (!stPurpose.isDecoded()) {
            return Optional.of(stPurpose);
        }
        if (!localUpdateDateTime.isDecoded()) {
            return Optional.of(localUpdateDateTime);
        }
        if (!deleteFlag.isDecoded()) {
            return Optional.of(deleteFlag);
        }
        if (!remark.isDecoded()) {
            return Optional.of(remark);
        }
        if (!basePrice.isDecoded()) {
            return Optional.of(basePrice);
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
            case "Token" -> Optional.of(token);
            case "PermittedToTrade" -> Optional.of(permittedToTrade);
            case "IssuedCapital" -> Optional.of(issuedCapital);
            case "WarningQuantity" -> Optional.of(warningQuantity);
            case "FreezeQuantity" -> Optional.of(freezeQuantity);
            case "CreditRating" -> Optional.of(creditRating);
            case "IssueRate" -> Optional.of(issueRate);
            case "IssueStartDate" -> Optional.of(issueStartDate);
            case "InterestPaymentDate" -> Optional.of(interestPaymentDate);
            case "IssueMaturityDate" -> Optional.of(issueMaturityDate);
            case "MarginPercentage" -> Optional.of(marginPercentage);
            case "MinimumLotQuantity" -> Optional.of(minimumLotQuantity);
            case "BoardLotQuantity" -> Optional.of(boardLotQuantity);
            case "TickSize" -> Optional.of(tickSize);
            case "SecurityName" -> Optional.of(securityName);
            case "ListingDate" -> Optional.of(listingDate);
            case "ExpulsionDate" -> Optional.of(expulsionDate);
            case "ReAdmissionDate" -> Optional.of(reAdmissionDate);
            case "RecordDate" -> Optional.of(recordDate);
            case "LowPriceRange" -> Optional.of(lowPriceRange);
            case "HighPriceRange" -> Optional.of(highPriceRange);
            case "ExpiryDate" -> Optional.of(expiryDate);
            case "NoDeliveryStartDate" -> Optional.of(noDeliveryStartDate);
            case "NoDeliveryEndDate" -> Optional.of(noDeliveryEndDate);
            case "StEligibilityIndicators" -> Optional.of(stEligibilityIndicators);
            case "BookClosureStartDate" -> Optional.of(bookClosureStartDate);
            case "BookClosureEndDate" -> Optional.of(bookClosureEndDate);
            case "ExerciseStartDate" -> Optional.of(exerciseStartDate);
            case "ExerciseEndDate" -> Optional.of(exerciseEndDate);
            case "OldToken" -> Optional.of(oldToken);
            case "AssetInstrument" -> Optional.of(assetInstrument);
            case "AssetName" -> Optional.of(assetName);
            case "AssetToken" -> Optional.of(assetToken);
            case "IntrinsicValue" -> Optional.of(intrinsicValue);
            case "ExtrinsicValue" -> Optional.of(extrinsicValue);
            case "StPurpose" -> Optional.of(stPurpose);
            case "LocalUpdateDateTime" -> Optional.of(localUpdateDateTime);
            case "DeleteFlag" -> Optional.of(deleteFlag);
            case "Remark" -> Optional.of(remark);
            case "BasePrice" -> Optional.of(basePrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecurityMasterChangeMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(stSecEligibilityPerMkt.diffFields(message.stSecEligibilityPerMkt));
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
            stSecEligibilityPerMkt.toFormattedString(builder, options);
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
        stSecEligibilityPerMkt.toFormattedString(builder, nested);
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
        if (!(other instanceof SecurityMasterChangeMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && stSecEligibilityPerMkt.equals(message.stSecEligibilityPerMkt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, stSecEligibilityPerMkt);
    }
}
