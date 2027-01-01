package omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.BoardLotQuantityField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.BookClosureEndDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.BookClosureStartDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.CallAuction1FlagField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.CreditRatingField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.DeleteFlagField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.EligiblityIndicatorsField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.ExpiryDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.ExpulsionDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.FaceValueField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.FreezePercentField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.InstrumentTypeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.InterestPaymentDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.IsinNumberField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.IssueMaturityDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.IssueStartDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.IssuedCapitalField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.ListingDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.LocalUpdateDateTimeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.MktMakerMinQtyField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.MktMakerSpreadField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.NameField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.NoDeliveryEndDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.NoDeliveryStartDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.PermittedToTradeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.PurposeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.ReAdmissionDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.RecordDateField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.RemarkField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.SettlementTypeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.SurvIndField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.TickSizeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.TokenField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.groups.SecurityEligibilityPerMarketEntry;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.groups.SecurityEligibilityPerMarketList;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.structs.SecInfo;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Field;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Message;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.PrintOptions;

/**
 * Represents the SecurityMasterChangeMessage message from the Broadcast protocol.
 *
 * <p>Sent whenever a parameter of any security is changed</p>
 */
public final class SecurityMasterChangeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 220;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Security Master Change Message";

    /**
     * The number of entries that SecurityEligibilityPerMarket carries on the wire.
     */
    public static final int SECURITY_ELIGIBILITY_PER_MARKET_COUNT = 6;

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 51, 1, 53, 1, 57, 1, 61, 1, 65, 1, 69, 1, 73, 1, 123, 1 };

    /**
     * Token number of the security being updated.
     */
    private final TokenField token = new TokenField();

    /**
     * Instrument type of the security.
     */
    private final InstrumentTypeField instrumentType = new InstrumentTypeField();

    /**
     * Whether the security is permitted to trade.
     */
    private final PermittedToTradeField permittedToTrade = new PermittedToTradeField();

    /**
     * Issue size of the security.
     */
    private final IssuedCapitalField issuedCapital = new IssuedCapitalField();

    /**
     * Settlement type.
     */
    private final SettlementTypeField settlementType = new SettlementTypeField();

    /**
     * Volume freeze percent with respect to issued capital, interpreted as freeze percent divided by 10000.
     */
    private final FreezePercentField freezePercent = new FreezePercentField();

    /**
     * Daily price range of the security.
     */
    private final CreditRatingField creditRating = new CreditRatingField();

    /**
     * Indicator for a security in Surveillance Measure.
     */
    private final SurvIndField survInd = new SurvIndField();

    /**
     * Date of issue of the security.
     */
    private final IssueStartDateField issueStartDate = new IssueStartDateField();

    /**
     * Interest payment date of the issue.
     */
    private final InterestPaymentDateField interestPaymentDate = new InterestPaymentDateField();

    /**
     * Maturity date.
     */
    private final IssueMaturityDateField issueMaturityDate = new IssueMaturityDateField();

    /**
     * Regular lot size.
     */
    private final BoardLotQuantityField boardLotQuantity = new BoardLotQuantityField();

    /**
     * Tick size or minimum spread size.
     */
    private final TickSizeField tickSize = new TickSizeField();

    /**
     * Security name.
     */
    private final NameField nameField = new NameField();

    /**
     * Date of listing.
     */
    private final ListingDateField listingDate = new ListingDateField();

    /**
     * Date of expulsion.
     */
    private final ExpulsionDateField expulsionDate = new ExpulsionDateField();

    /**
     * Date of readmission.
     */
    private final ReAdmissionDateField reAdmissionDate = new ReAdmissionDateField();

    /**
     * Date of record changed.
     */
    private final RecordDateField recordDate = new RecordDateField();

    /**
     * Last date of trading before any corporate action.
     */
    private final ExpiryDateField expiryDate = new ExpiryDateField();

    /**
     * Date from when physical delivery of share certificates is stopped for book closure.
     */
    private final NoDeliveryStartDateField noDeliveryStartDate = new NoDeliveryStartDateField();

    /**
     * Date from when physical delivery of share certificates starts after book closure.
     */
    private final NoDeliveryEndDateField noDeliveryEndDate = new NoDeliveryEndDateField();

    /**
     * Order attributes allowed on this security
     */
    private final EligiblityIndicatorsField eligiblityIndicators = new EligiblityIndicatorsField();

    /**
     * Date when the record books in the company for shareholder names starts.
     */
    private final BookClosureStartDateField bookClosureStartDate = new BookClosureStartDateField();

    /**
     * Date when the record books in the company for shareholder names ends.
     */
    private final BookClosureEndDateField bookClosureEndDate = new BookClosureEndDateField();

    /**
     * Corporate action the security update carries
     */
    private final PurposeField purpose = new PurposeField();

    /**
     * Local database update date and time.
     */
    private final LocalUpdateDateTimeField localUpdateDateTime = new LocalUpdateDateTimeField();

    /**
     * Whether the security is deleted.
     */
    private final DeleteFlagField deleteFlag = new DeleteFlagField();

    /**
     * Remarks.
     */
    private final RemarkField remark = new RemarkField();

    /**
     * Face value of the security.
     */
    private final FaceValueField faceValue = new FaceValueField();

    /**
     * ISIN number of the security.
     */
    private final IsinNumberField isinNumber = new IsinNumberField();

    /**
     * Spread value of the security, used by a market maker to place two way quotes.
     */
    private final MktMakerSpreadField mktMakerSpread = new MktMakerSpreadField();

    /**
     * Minimum quantity for the security, used by a market maker for a market maker order.
     */
    private final MktMakerMinQtyField mktMakerMinQty = new MktMakerMinQtyField();

    /**
     * Whether the security participates in Call Auction 1.
     */
    private final CallAuction1FlagField callAuction1Flag = new CallAuction1FlagField();

    /**
     * SECURITY ELIGIBILITY PER MARKET
     */
    private final SecurityEligibilityPerMarketList securityEligibilityPerMarket = new SecurityEligibilityPerMarketList(SECURITY_ELIGIBILITY_PER_MARKET_COUNT);

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(token), secInfo.fields(), List.<Field>of(instrumentType), List.<Field>of(permittedToTrade), List.<Field>of(issuedCapital), List.<Field>of(settlementType), List.<Field>of(freezePercent), List.<Field>of(creditRating), List.<Field>of(survInd), List.<Field>of(issueStartDate), List.<Field>of(interestPaymentDate), List.<Field>of(issueMaturityDate), List.<Field>of(boardLotQuantity), List.<Field>of(tickSize), List.<Field>of(nameField), List.<Field>of(listingDate), List.<Field>of(expulsionDate), List.<Field>of(reAdmissionDate), List.<Field>of(recordDate), List.<Field>of(expiryDate), List.<Field>of(noDeliveryStartDate), List.<Field>of(noDeliveryEndDate), List.<Field>of(eligiblityIndicators), List.<Field>of(bookClosureStartDate), List.<Field>of(bookClosureEndDate), List.<Field>of(purpose), List.<Field>of(localUpdateDateTime), List.<Field>of(deleteFlag), List.<Field>of(remark), List.<Field>of(faceValue), List.<Field>of(isinNumber), List.<Field>of(mktMakerSpread), List.<Field>of(mktMakerMinQty), List.<Field>of(callAuction1Flag)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the security being updated.
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Instrument type of the security.
     *
     * @return the InstrumentType field
     */
    public InstrumentTypeField instrumentType() {
        return instrumentType;
    }

    /**
     * Whether the security is permitted to trade.
     *
     * @return the PermittedToTrade field
     */
    public PermittedToTradeField permittedToTrade() {
        return permittedToTrade;
    }

    /**
     * Issue size of the security.
     *
     * @return the IssuedCapital field
     */
    public IssuedCapitalField issuedCapital() {
        return issuedCapital;
    }

    /**
     * Settlement type.
     *
     * @return the SettlementType field
     */
    public SettlementTypeField settlementType() {
        return settlementType;
    }

    /**
     * Volume freeze percent with respect to issued capital, interpreted as freeze percent divided by 10000.
     *
     * @return the FreezePercent field
     */
    public FreezePercentField freezePercent() {
        return freezePercent;
    }

    /**
     * Daily price range of the security.
     *
     * @return the CreditRating field
     */
    public CreditRatingField creditRating() {
        return creditRating;
    }

    /**
     * Indicator for a security in Surveillance Measure.
     *
     * @return the SurvInd field
     */
    public SurvIndField survInd() {
        return survInd;
    }

    /**
     * Date of issue of the security.
     *
     * @return the IssueStartDate field
     */
    public IssueStartDateField issueStartDate() {
        return issueStartDate;
    }

    /**
     * Interest payment date of the issue.
     *
     * @return the InterestPaymentDate field
     */
    public InterestPaymentDateField interestPaymentDate() {
        return interestPaymentDate;
    }

    /**
     * Maturity date.
     *
     * @return the IssueMaturityDate field
     */
    public IssueMaturityDateField issueMaturityDate() {
        return issueMaturityDate;
    }

    /**
     * Regular lot size.
     *
     * @return the BoardLotQuantity field
     */
    public BoardLotQuantityField boardLotQuantity() {
        return boardLotQuantity;
    }

    /**
     * Tick size or minimum spread size.
     *
     * @return the TickSize field
     */
    public TickSizeField tickSize() {
        return tickSize;
    }

    /**
     * Security name.
     *
     * @return the Name field
     */
    public NameField nameField() {
        return nameField;
    }

    /**
     * Date of listing.
     *
     * @return the ListingDate field
     */
    public ListingDateField listingDate() {
        return listingDate;
    }

    /**
     * Date of expulsion.
     *
     * @return the ExpulsionDate field
     */
    public ExpulsionDateField expulsionDate() {
        return expulsionDate;
    }

    /**
     * Date of readmission.
     *
     * @return the ReAdmissionDate field
     */
    public ReAdmissionDateField reAdmissionDate() {
        return reAdmissionDate;
    }

    /**
     * Date of record changed.
     *
     * @return the RecordDate field
     */
    public RecordDateField recordDate() {
        return recordDate;
    }

    /**
     * Last date of trading before any corporate action.
     *
     * @return the ExpiryDate field
     */
    public ExpiryDateField expiryDate() {
        return expiryDate;
    }

    /**
     * Date from when physical delivery of share certificates is stopped for book closure.
     *
     * @return the NoDeliveryStartDate field
     */
    public NoDeliveryStartDateField noDeliveryStartDate() {
        return noDeliveryStartDate;
    }

    /**
     * Date from when physical delivery of share certificates starts after book closure.
     *
     * @return the NoDeliveryEndDate field
     */
    public NoDeliveryEndDateField noDeliveryEndDate() {
        return noDeliveryEndDate;
    }

    /**
     * Order attributes allowed on this security
     *
     * @return the EligiblityIndicators field
     */
    public EligiblityIndicatorsField eligiblityIndicators() {
        return eligiblityIndicators;
    }

    /**
     * Date when the record books in the company for shareholder names starts.
     *
     * @return the BookClosureStartDate field
     */
    public BookClosureStartDateField bookClosureStartDate() {
        return bookClosureStartDate;
    }

    /**
     * Date when the record books in the company for shareholder names ends.
     *
     * @return the BookClosureEndDate field
     */
    public BookClosureEndDateField bookClosureEndDate() {
        return bookClosureEndDate;
    }

    /**
     * Corporate action the security update carries
     *
     * @return the Purpose field
     */
    public PurposeField purpose() {
        return purpose;
    }

    /**
     * Local database update date and time.
     *
     * @return the LocalUpdateDateTime field
     */
    public LocalUpdateDateTimeField localUpdateDateTime() {
        return localUpdateDateTime;
    }

    /**
     * Whether the security is deleted.
     *
     * @return the DeleteFlag field
     */
    public DeleteFlagField deleteFlag() {
        return deleteFlag;
    }

    /**
     * Remarks.
     *
     * @return the Remark field
     */
    public RemarkField remark() {
        return remark;
    }

    /**
     * Face value of the security.
     *
     * @return the FaceValue field
     */
    public FaceValueField faceValue() {
        return faceValue;
    }

    /**
     * ISIN number of the security.
     *
     * @return the IsinNumber field
     */
    public IsinNumberField isinNumber() {
        return isinNumber;
    }

    /**
     * Spread value of the security, used by a market maker to place two way quotes.
     *
     * @return the MktMakerSpread field
     */
    public MktMakerSpreadField mktMakerSpread() {
        return mktMakerSpread;
    }

    /**
     * Minimum quantity for the security, used by a market maker for a market maker order.
     *
     * @return the MktMakerMinQty field
     */
    public MktMakerMinQtyField mktMakerMinQty() {
        return mktMakerMinQty;
    }

    /**
     * Whether the security participates in Call Auction 1.
     *
     * @return the CallAuction1Flag field
     */
    public CallAuction1FlagField callAuction1Flag() {
        return callAuction1Flag;
    }

    /**
     * SECURITY ELIGIBILITY PER MARKET
     *
     * <p>This list always holds 6 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the SecurityEligibilityPerMarket entries
     */
    public SecurityEligibilityPerMarketList securityEligibilityPerMarket() {
        return securityEligibilityPerMarket;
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
        if (!secInfo.parseFrom(data, cursor, end - 204)) {
            return false;
        }
        cursor += secInfo.byteLength();
        if (!instrumentType.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentTypeField.BYTE_LENGTH;
        if (!permittedToTrade.parse(data, cursor)) {
            return false;
        }
        cursor += PermittedToTradeField.BYTE_LENGTH;
        if (!issuedCapital.parse(data, cursor)) {
            return false;
        }
        cursor += IssuedCapitalField.BYTE_LENGTH;
        if (!settlementType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementTypeField.BYTE_LENGTH;
        if (!freezePercent.parse(data, cursor)) {
            return false;
        }
        cursor += FreezePercentField.BYTE_LENGTH;
        if (!creditRating.parse(data, cursor)) {
            return false;
        }
        cursor += CreditRatingField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!securityEligibilityPerMarket.parse(data, cursor, end - 144, SECURITY_ELIGIBILITY_PER_MARKET_COUNT)) {
            return false;
        }
        cursor += securityEligibilityPerMarket.byteLength();
        if (!survInd.parse(data, cursor)) {
            return false;
        }
        cursor += SurvIndField.BYTE_LENGTH;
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
        if (!boardLotQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BoardLotQuantityField.BYTE_LENGTH;
        if (!tickSize.parse(data, cursor)) {
            return false;
        }
        cursor += TickSizeField.BYTE_LENGTH;
        if (!nameField.parse(data, cursor)) {
            return false;
        }
        cursor += NameField.BYTE_LENGTH;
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
        if (!eligiblityIndicators.parse(data, cursor)) {
            return false;
        }
        cursor += EligiblityIndicatorsField.BYTE_LENGTH;
        if (!bookClosureStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += BookClosureStartDateField.BYTE_LENGTH;
        if (!bookClosureEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += BookClosureEndDateField.BYTE_LENGTH;
        if (!purpose.parse(data, cursor)) {
            return false;
        }
        cursor += PurposeField.BYTE_LENGTH;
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
        if (!faceValue.parse(data, cursor)) {
            return false;
        }
        cursor += FaceValueField.BYTE_LENGTH;
        if (!isinNumber.parse(data, cursor)) {
            return false;
        }
        cursor += IsinNumberField.BYTE_LENGTH;
        if (!mktMakerSpread.parse(data, cursor)) {
            return false;
        }
        cursor += MktMakerSpreadField.BYTE_LENGTH;
        if (!mktMakerMinQty.parse(data, cursor)) {
            return false;
        }
        cursor += MktMakerMinQtyField.BYTE_LENGTH;
        return callAuction1Flag.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = secInfo.encode(data, cursor);
        cursor = instrumentType.encode(data, cursor);
        cursor = permittedToTrade.encode(data, cursor);
        cursor = issuedCapital.encode(data, cursor);
        cursor = settlementType.encode(data, cursor);
        cursor = freezePercent.encode(data, cursor);
        cursor = creditRating.encode(data, cursor);
        if (buffer != null && buffer.length >= 52) {
            System.arraycopy(buffer, 51, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = securityEligibilityPerMarket.encode(data, cursor);
        cursor = survInd.encode(data, cursor);
        cursor = issueStartDate.encode(data, cursor);
        cursor = interestPaymentDate.encode(data, cursor);
        cursor = issueMaturityDate.encode(data, cursor);
        cursor = boardLotQuantity.encode(data, cursor);
        cursor = tickSize.encode(data, cursor);
        cursor = nameField.encode(data, cursor);
        if (buffer != null && buffer.length >= 124) {
            System.arraycopy(buffer, 123, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = listingDate.encode(data, cursor);
        cursor = expulsionDate.encode(data, cursor);
        cursor = reAdmissionDate.encode(data, cursor);
        cursor = recordDate.encode(data, cursor);
        cursor = expiryDate.encode(data, cursor);
        cursor = noDeliveryStartDate.encode(data, cursor);
        cursor = noDeliveryEndDate.encode(data, cursor);
        cursor = eligiblityIndicators.encode(data, cursor);
        cursor = bookClosureStartDate.encode(data, cursor);
        cursor = bookClosureEndDate.encode(data, cursor);
        cursor = purpose.encode(data, cursor);
        cursor = localUpdateDateTime.encode(data, cursor);
        cursor = deleteFlag.encode(data, cursor);
        cursor = remark.encode(data, cursor);
        cursor = faceValue.encode(data, cursor);
        cursor = isinNumber.encode(data, cursor);
        cursor = mktMakerSpread.encode(data, cursor);
        cursor = mktMakerMinQty.encode(data, cursor);
        cursor = callAuction1Flag.encode(data, cursor);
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
        securityEligibilityPerMarket.clear();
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
        return securityEligibilityPerMarket.isRecognized();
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
        if (!securityEligibilityPerMarket.isValid()) {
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
        if (!instrumentType.isDecoded()) {
            return Optional.of(instrumentType);
        }
        if (!permittedToTrade.isDecoded()) {
            return Optional.of(permittedToTrade);
        }
        if (!issuedCapital.isDecoded()) {
            return Optional.of(issuedCapital);
        }
        if (!settlementType.isDecoded()) {
            return Optional.of(settlementType);
        }
        if (!freezePercent.isDecoded()) {
            return Optional.of(freezePercent);
        }
        if (!creditRating.isDecoded()) {
            return Optional.of(creditRating);
        }
        if (!securityEligibilityPerMarket.isDecoded()) {
            return securityEligibilityPerMarket.failedEntry().flatMap(SecurityEligibilityPerMarketEntry::failedAt);
        }
        if (!survInd.isDecoded()) {
            return Optional.of(survInd);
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
        if (!boardLotQuantity.isDecoded()) {
            return Optional.of(boardLotQuantity);
        }
        if (!tickSize.isDecoded()) {
            return Optional.of(tickSize);
        }
        if (!nameField.isDecoded()) {
            return Optional.of(nameField);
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
        if (!expiryDate.isDecoded()) {
            return Optional.of(expiryDate);
        }
        if (!noDeliveryStartDate.isDecoded()) {
            return Optional.of(noDeliveryStartDate);
        }
        if (!noDeliveryEndDate.isDecoded()) {
            return Optional.of(noDeliveryEndDate);
        }
        if (!eligiblityIndicators.isDecoded()) {
            return Optional.of(eligiblityIndicators);
        }
        if (!bookClosureStartDate.isDecoded()) {
            return Optional.of(bookClosureStartDate);
        }
        if (!bookClosureEndDate.isDecoded()) {
            return Optional.of(bookClosureEndDate);
        }
        if (!purpose.isDecoded()) {
            return Optional.of(purpose);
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
        if (!faceValue.isDecoded()) {
            return Optional.of(faceValue);
        }
        if (!isinNumber.isDecoded()) {
            return Optional.of(isinNumber);
        }
        if (!mktMakerSpread.isDecoded()) {
            return Optional.of(mktMakerSpread);
        }
        if (!mktMakerMinQty.isDecoded()) {
            return Optional.of(mktMakerMinQty);
        }
        if (!callAuction1Flag.isDecoded()) {
            return Optional.of(callAuction1Flag);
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
            case "InstrumentType" -> Optional.of(instrumentType);
            case "PermittedToTrade" -> Optional.of(permittedToTrade);
            case "IssuedCapital" -> Optional.of(issuedCapital);
            case "SettlementType" -> Optional.of(settlementType);
            case "FreezePercent" -> Optional.of(freezePercent);
            case "CreditRating" -> Optional.of(creditRating);
            case "SurvInd" -> Optional.of(survInd);
            case "IssueStartDate" -> Optional.of(issueStartDate);
            case "InterestPaymentDate" -> Optional.of(interestPaymentDate);
            case "IssueMaturityDate" -> Optional.of(issueMaturityDate);
            case "BoardLotQuantity" -> Optional.of(boardLotQuantity);
            case "TickSize" -> Optional.of(tickSize);
            case "Name" -> Optional.of(nameField);
            case "ListingDate" -> Optional.of(listingDate);
            case "ExpulsionDate" -> Optional.of(expulsionDate);
            case "ReAdmissionDate" -> Optional.of(reAdmissionDate);
            case "RecordDate" -> Optional.of(recordDate);
            case "ExpiryDate" -> Optional.of(expiryDate);
            case "NoDeliveryStartDate" -> Optional.of(noDeliveryStartDate);
            case "NoDeliveryEndDate" -> Optional.of(noDeliveryEndDate);
            case "EligiblityIndicators" -> Optional.of(eligiblityIndicators);
            case "BookClosureStartDate" -> Optional.of(bookClosureStartDate);
            case "BookClosureEndDate" -> Optional.of(bookClosureEndDate);
            case "Purpose" -> Optional.of(purpose);
            case "LocalUpdateDateTime" -> Optional.of(localUpdateDateTime);
            case "DeleteFlag" -> Optional.of(deleteFlag);
            case "Remark" -> Optional.of(remark);
            case "FaceValue" -> Optional.of(faceValue);
            case "IsinNumber" -> Optional.of(isinNumber);
            case "MktMakerSpread" -> Optional.of(mktMakerSpread);
            case "MktMakerMinQty" -> Optional.of(mktMakerMinQty);
            case "CallAuction1Flag" -> Optional.of(callAuction1Flag);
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
        changed.addAll(securityEligibilityPerMarket.diffFields(message.securityEligibilityPerMarket));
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
            securityEligibilityPerMarket.toFormattedString(builder, options);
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
        securityEligibilityPerMarket.toFormattedString(builder, nested);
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
        return fields.equals(message.fields) && securityEligibilityPerMarket.equals(message.securityEligibilityPerMarket);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, securityEligibilityPerMarket);
    }
}
