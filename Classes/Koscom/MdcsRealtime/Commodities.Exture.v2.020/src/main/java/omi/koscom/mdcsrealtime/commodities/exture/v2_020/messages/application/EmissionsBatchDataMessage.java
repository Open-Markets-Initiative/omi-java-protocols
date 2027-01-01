package omi.koscom.mdcsrealtime.commodities.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ARepresentativeIssueToCalculateBasePriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AbbreviatedIssueCodeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AbbreviatedIssueNameField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AbbreviatedIssueNameInEnField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AllowanceOffsetTypeCodeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AppraisalRatioOfSubstitutePriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BasePriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BusinessDateField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.DelistingDateField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.EnglishIssueNameField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.IssueNameField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ListingDateField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LowerLimitPriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.MarketIdField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.MarketOperationProductIdField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.RandomEndTriggerCodeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.SecurityGroupIdField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.SubstitutePriceOfSecuritiesField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.TotalNumberOfInstrumentsOfTheContractField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.TradingHaltField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.UnitOfVolumeInMainBoardField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.UpperLimitPriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.YesterdaysClosingPriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.YesterdaysClosingPriceTypeCodeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.PrintOptions;

/**
 * Represents the EmissionsBatchDataMessage message from the Commodities protocol.
 *
 * <p>Emissions Batch Data. Per-issue reference data dumped at start-of-day.</p>
 */
public final class EmissionsBatchDataMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 410;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Emissions Batch Data Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * - Total number of instruments per each Information Category.
     */
    private final TotalNumberOfInstrumentsOfTheContractField totalNumberOfInstrumentsOfTheContract = new TotalNumberOfInstrumentsOfTheContractField();

    /**
     * Business Date.
     */
    private final BusinessDateField businessDate = new BusinessDateField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * Abbreviated Issue Code.
     */
    private final AbbreviatedIssueCodeField abbreviatedIssueCode = new AbbreviatedIssueCodeField();

    /**
     * Issue Name.
     */
    private final IssueNameField issueName = new IssueNameField();

    /**
     * Abbreviated issue Name.
     */
    private final AbbreviatedIssueNameField abbreviatedIssueName = new AbbreviatedIssueNameField();

    /**
     * English Issue Name.
     */
    private final EnglishIssueNameField englishIssueName = new EnglishIssueNameField();

    /**
     * Abbreviated issue Name in EN.
     */
    private final AbbreviatedIssueNameInEnField abbreviatedIssueNameInEn = new AbbreviatedIssueNameInEnField();

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     */
    private final MarketOperationProductIdField marketOperationProductId = new MarketOperationProductIdField();

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     */
    private final SecurityGroupIdField securityGroupId = new SecurityGroupIdField();

    /**
     * Listing Date of derivatives(CLASS) or issues.
     */
    private final ListingDateField listingDate = new ListingDateField();

    /**
     * Delisting date for Issues (Spot: the next of a last trading date, Derv: the last payment date).
     */
    private final DelistingDateField delistingDate = new DelistingDateField();

    /**
     * Market ID (KOSPI, KOSDAQ, Index Derivatives, Equities Derivatives, Bonds Derivatives etc.).
     */
    private final MarketIdField marketId = new MarketIdField();

    /**
     * A price adding up the price limit to the base price.
     */
    private final UpperLimitPriceField upperLimitPrice = new UpperLimitPriceField();

    /**
     * A price subtracting the price limit from the base price.
     */
    private final LowerLimitPriceField lowerLimitPrice = new LowerLimitPriceField();

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     */
    private final BasePriceField basePrice = new BasePriceField();

    /**
     * 1: Trigger of Random End in the opening single price session 2: Removal of Random End in the opening single price session 3: Trigger of Random End in the closing single price session 4: Removal of Ran.
     */
    private final RandomEndTriggerCodeField randomEndTriggerCode = new RandomEndTriggerCodeField();

    /**
     * Y/N to Trading Halt.
     */
    private final TradingHaltField tradingHalt = new TradingHaltField();

    /**
     * Unit of Volume in Main Board.
     */
    private final UnitOfVolumeInMainBoardField unitOfVolumeInMainBoard = new UnitOfVolumeInMainBoardField();

    /**
     * Yesterday's Closing Price.
     */
    private final YesterdaysClosingPriceField yesterdaysClosingPrice = new YesterdaysClosingPriceField();

    /**
     * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     */
    private final YesterdaysClosingPriceTypeCodeField yesterdaysClosingPriceTypeCode = new YesterdaysClosingPriceTypeCodeField();

    /**
     * Substitute price of securities as a consignment guarantee money.
     */
    private final SubstitutePriceOfSecuritiesField substitutePriceOfSecurities = new SubstitutePriceOfSecuritiesField();

    /**
     * Appraisal ratio of substitute price.
     */
    private final AppraisalRatioOfSubstitutePriceField appraisalRatioOfSubstitutePrice = new AppraisalRatioOfSubstitutePriceField();

    /**
     * A Representative Issue to Calculate Base Price.
     */
    private final ARepresentativeIssueToCalculateBasePriceField aRepresentativeIssueToCalculateBasePrice = new ARepresentativeIssueToCalculateBasePriceField();

    /**
     * Allowance Offset Type Code.
     */
    private final AllowanceOffsetTypeCodeField allowanceOffsetTypeCode = new AllowanceOffsetTypeCodeField();

    /**
     * Y/N to an Issue of which base price is settled with a today's single price.
     */
    private final AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice = new AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, totalNumberOfInstrumentsOfTheContract, businessDate, isinCode, aDesignatedNumberForAnIssue, abbreviatedIssueCode, issueName, abbreviatedIssueName, englishIssueName, abbreviatedIssueNameInEn, marketOperationProductId, securityGroupId, listingDate, delistingDate, marketId, upperLimitPrice, lowerLimitPrice, basePrice, randomEndTriggerCode, tradingHalt, unitOfVolumeInMainBoard, yesterdaysClosingPrice, yesterdaysClosingPriceTypeCode, substitutePriceOfSecurities, appraisalRatioOfSubstitutePrice, aRepresentativeIssueToCalculateBasePrice, allowanceOffsetTypeCode, anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * - Total number of instruments per each Information Category.
     *
     * @return the TotalNumberOfInstrumentsOfTheContract field
     */
    public TotalNumberOfInstrumentsOfTheContractField totalNumberOfInstrumentsOfTheContract() {
        return totalNumberOfInstrumentsOfTheContract;
    }

    /**
     * Business Date.
     *
     * @return the BusinessDate field
     */
    public BusinessDateField businessDate() {
        return businessDate;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * Abbreviated Issue Code.
     *
     * @return the AbbreviatedIssueCode field
     */
    public AbbreviatedIssueCodeField abbreviatedIssueCode() {
        return abbreviatedIssueCode;
    }

    /**
     * Issue Name.
     *
     * @return the IssueName field
     */
    public IssueNameField issueName() {
        return issueName;
    }

    /**
     * Abbreviated issue Name.
     *
     * @return the AbbreviatedIssueName field
     */
    public AbbreviatedIssueNameField abbreviatedIssueName() {
        return abbreviatedIssueName;
    }

    /**
     * English Issue Name.
     *
     * @return the EnglishIssueName field
     */
    public EnglishIssueNameField englishIssueName() {
        return englishIssueName;
    }

    /**
     * Abbreviated issue Name in EN.
     *
     * @return the AbbreviatedIssueNameInEn field
     */
    public AbbreviatedIssueNameInEnField abbreviatedIssueNameInEn() {
        return abbreviatedIssueNameInEn;
    }

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * @return the MarketOperationProductId field
     */
    public MarketOperationProductIdField marketOperationProductId() {
        return marketOperationProductId;
    }

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * @return the SecurityGroupId field
     */
    public SecurityGroupIdField securityGroupId() {
        return securityGroupId;
    }

    /**
     * Listing Date of derivatives(CLASS) or issues.
     *
     * @return the ListingDate field
     */
    public ListingDateField listingDate() {
        return listingDate;
    }

    /**
     * Delisting date for Issues (Spot: the next of a last trading date, Derv: the last payment date).
     *
     * @return the DelistingDate field
     */
    public DelistingDateField delistingDate() {
        return delistingDate;
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Index Derivatives, Equities Derivatives, Bonds Derivatives etc.).
     *
     * @return the MarketId field
     */
    public MarketIdField marketId() {
        return marketId;
    }

    /**
     * A price adding up the price limit to the base price.
     *
     * @return the UpperLimitPrice field
     */
    public UpperLimitPriceField upperLimitPrice() {
        return upperLimitPrice;
    }

    /**
     * A price subtracting the price limit from the base price.
     *
     * @return the LowerLimitPrice field
     */
    public LowerLimitPriceField lowerLimitPrice() {
        return lowerLimitPrice;
    }

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     *
     * @return the BasePrice field
     */
    public BasePriceField basePrice() {
        return basePrice;
    }

    /**
     * 1: Trigger of Random End in the opening single price session 2: Removal of Random End in the opening single price session 3: Trigger of Random End in the closing single price session 4: Removal of Ran.
     *
     * @return the RandomEndTriggerCode field
     */
    public RandomEndTriggerCodeField randomEndTriggerCode() {
        return randomEndTriggerCode;
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the TradingHalt field
     */
    public TradingHaltField tradingHalt() {
        return tradingHalt;
    }

    /**
     * Unit of Volume in Main Board.
     *
     * @return the UnitOfVolumeInMainBoard field
     */
    public UnitOfVolumeInMainBoardField unitOfVolumeInMainBoard() {
        return unitOfVolumeInMainBoard;
    }

    /**
     * Yesterday's Closing Price.
     *
     * @return the YesterdaysClosingPrice field
     */
    public YesterdaysClosingPriceField yesterdaysClosingPrice() {
        return yesterdaysClosingPrice;
    }

    /**
     * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the YesterdaysClosingPriceTypeCode field
     */
    public YesterdaysClosingPriceTypeCodeField yesterdaysClosingPriceTypeCode() {
        return yesterdaysClosingPriceTypeCode;
    }

    /**
     * Substitute price of securities as a consignment guarantee money.
     *
     * @return the SubstitutePriceOfSecurities field
     */
    public SubstitutePriceOfSecuritiesField substitutePriceOfSecurities() {
        return substitutePriceOfSecurities;
    }

    /**
     * Appraisal ratio of substitute price.
     *
     * @return the AppraisalRatioOfSubstitutePrice field
     */
    public AppraisalRatioOfSubstitutePriceField appraisalRatioOfSubstitutePrice() {
        return appraisalRatioOfSubstitutePrice;
    }

    /**
     * A Representative Issue to Calculate Base Price.
     *
     * @return the ARepresentativeIssueToCalculateBasePrice field
     */
    public ARepresentativeIssueToCalculateBasePriceField aRepresentativeIssueToCalculateBasePrice() {
        return aRepresentativeIssueToCalculateBasePrice;
    }

    /**
     * Allowance Offset Type Code.
     *
     * @return the AllowanceOffsetTypeCode field
     */
    public AllowanceOffsetTypeCodeField allowanceOffsetTypeCode() {
        return allowanceOffsetTypeCode;
    }

    /**
     * Y/N to an Issue of which base price is settled with a today's single price.
     *
     * @return the AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice field
     */
    public AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice() {
        return anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!totalNumberOfInstrumentsOfTheContract.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfInstrumentsOfTheContractField.BYTE_LENGTH;
        if (!businessDate.parse(data, cursor)) {
            return false;
        }
        cursor += BusinessDateField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!abbreviatedIssueCode.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueCodeField.BYTE_LENGTH;
        if (!issueName.parse(data, cursor)) {
            return false;
        }
        cursor += IssueNameField.BYTE_LENGTH;
        if (!abbreviatedIssueName.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameField.BYTE_LENGTH;
        if (!englishIssueName.parse(data, cursor)) {
            return false;
        }
        cursor += EnglishIssueNameField.BYTE_LENGTH;
        if (!abbreviatedIssueNameInEn.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameInEnField.BYTE_LENGTH;
        if (!marketOperationProductId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOperationProductIdField.BYTE_LENGTH;
        if (!securityGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityGroupIdField.BYTE_LENGTH;
        if (!listingDate.parse(data, cursor)) {
            return false;
        }
        cursor += ListingDateField.BYTE_LENGTH;
        if (!delistingDate.parse(data, cursor)) {
            return false;
        }
        cursor += DelistingDateField.BYTE_LENGTH;
        if (!marketId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketIdField.BYTE_LENGTH;
        if (!upperLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += UpperLimitPriceField.BYTE_LENGTH;
        if (!lowerLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowerLimitPriceField.BYTE_LENGTH;
        if (!basePrice.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceField.BYTE_LENGTH;
        if (!randomEndTriggerCode.parse(data, cursor)) {
            return false;
        }
        cursor += RandomEndTriggerCodeField.BYTE_LENGTH;
        if (!tradingHalt.parse(data, cursor)) {
            return false;
        }
        cursor += TradingHaltField.BYTE_LENGTH;
        if (!unitOfVolumeInMainBoard.parse(data, cursor)) {
            return false;
        }
        cursor += UnitOfVolumeInMainBoardField.BYTE_LENGTH;
        if (!yesterdaysClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += YesterdaysClosingPriceField.BYTE_LENGTH;
        if (!yesterdaysClosingPriceTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += YesterdaysClosingPriceTypeCodeField.BYTE_LENGTH;
        if (!substitutePriceOfSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += SubstitutePriceOfSecuritiesField.BYTE_LENGTH;
        if (!appraisalRatioOfSubstitutePrice.parse(data, cursor)) {
            return false;
        }
        cursor += AppraisalRatioOfSubstitutePriceField.BYTE_LENGTH;
        if (!aRepresentativeIssueToCalculateBasePrice.parse(data, cursor)) {
            return false;
        }
        cursor += ARepresentativeIssueToCalculateBasePriceField.BYTE_LENGTH;
        if (!allowanceOffsetTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += AllowanceOffsetTypeCodeField.BYTE_LENGTH;
        if (!anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.parse(data, cursor)) {
            return false;
        }
        cursor += AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = totalNumberOfInstrumentsOfTheContract.encode(data, cursor);
        cursor = businessDate.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = abbreviatedIssueCode.encode(data, cursor);
        cursor = issueName.encode(data, cursor);
        cursor = abbreviatedIssueName.encode(data, cursor);
        cursor = englishIssueName.encode(data, cursor);
        cursor = abbreviatedIssueNameInEn.encode(data, cursor);
        cursor = marketOperationProductId.encode(data, cursor);
        cursor = securityGroupId.encode(data, cursor);
        cursor = listingDate.encode(data, cursor);
        cursor = delistingDate.encode(data, cursor);
        cursor = marketId.encode(data, cursor);
        cursor = upperLimitPrice.encode(data, cursor);
        cursor = lowerLimitPrice.encode(data, cursor);
        cursor = basePrice.encode(data, cursor);
        cursor = randomEndTriggerCode.encode(data, cursor);
        cursor = tradingHalt.encode(data, cursor);
        cursor = unitOfVolumeInMainBoard.encode(data, cursor);
        cursor = yesterdaysClosingPrice.encode(data, cursor);
        cursor = yesterdaysClosingPriceTypeCode.encode(data, cursor);
        cursor = substitutePriceOfSecurities.encode(data, cursor);
        cursor = appraisalRatioOfSubstitutePrice.encode(data, cursor);
        cursor = aRepresentativeIssueToCalculateBasePrice.encode(data, cursor);
        cursor = allowanceOffsetTypeCode.encode(data, cursor);
        cursor = anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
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
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "TotalNumberOfInstrumentsOfTheContract" -> Optional.of(totalNumberOfInstrumentsOfTheContract);
            case "BusinessDate" -> Optional.of(businessDate);
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "AbbreviatedIssueCode" -> Optional.of(abbreviatedIssueCode);
            case "IssueName" -> Optional.of(issueName);
            case "AbbreviatedIssueName" -> Optional.of(abbreviatedIssueName);
            case "EnglishIssueName" -> Optional.of(englishIssueName);
            case "AbbreviatedIssueNameInEn" -> Optional.of(abbreviatedIssueNameInEn);
            case "MarketOperationProductId" -> Optional.of(marketOperationProductId);
            case "SecurityGroupId" -> Optional.of(securityGroupId);
            case "ListingDate" -> Optional.of(listingDate);
            case "DelistingDate" -> Optional.of(delistingDate);
            case "MarketId" -> Optional.of(marketId);
            case "UpperLimitPrice" -> Optional.of(upperLimitPrice);
            case "LowerLimitPrice" -> Optional.of(lowerLimitPrice);
            case "BasePrice" -> Optional.of(basePrice);
            case "RandomEndTriggerCode" -> Optional.of(randomEndTriggerCode);
            case "TradingHalt" -> Optional.of(tradingHalt);
            case "UnitOfVolumeInMainBoard" -> Optional.of(unitOfVolumeInMainBoard);
            case "YesterdaysClosingPrice" -> Optional.of(yesterdaysClosingPrice);
            case "YesterdaysClosingPriceTypeCode" -> Optional.of(yesterdaysClosingPriceTypeCode);
            case "SubstitutePriceOfSecurities" -> Optional.of(substitutePriceOfSecurities);
            case "AppraisalRatioOfSubstitutePrice" -> Optional.of(appraisalRatioOfSubstitutePrice);
            case "ARepresentativeIssueToCalculateBasePrice" -> Optional.of(aRepresentativeIssueToCalculateBasePrice);
            case "AllowanceOffsetTypeCode" -> Optional.of(allowanceOffsetTypeCode);
            case "AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice" -> Optional.of(anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EmissionsBatchDataMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof EmissionsBatchDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
