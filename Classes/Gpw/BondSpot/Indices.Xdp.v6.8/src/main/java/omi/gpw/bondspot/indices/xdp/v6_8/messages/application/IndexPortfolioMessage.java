package omi.gpw.bondspot.indices.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.CashPortfolioScaleCodeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.DateValidityField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexAdjustmentCoefficientField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexAdjustmentScaleCodeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexCurrencyField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexPresSeqField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexStatusIndicatorField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.LevelCashPortfolioField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.LevelScaleCodeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MessageContinuationField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.ModeIndexDisseminationField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.NumberOfComponentsField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.OpeningCalcFormulaField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.ProductClassificationField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SpreadDisseminationField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SystemIdField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.ToiDisseminationField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.TradingValuePublicationField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.ValueLastClosingIndexField;
import omi.gpw.bondspot.indices.xdp.v6_8.groups.IndexPortfolioComponentEntry;
import omi.gpw.bondspot.indices.xdp.v6_8.groups.IndexPortfolioComponentList;
import omi.gpw.bondspot.indices.xdp.v6_8.types.Field;
import omi.gpw.bondspot.indices.xdp.v6_8.types.Message;
import omi.gpw.bondspot.indices.xdp.v6_8.types.PrintOptions;

/**
 * Represents the IndexPortfolioMessage message from the Indices protocol.
 *
 * <p>Index portfolio</p>
 */
public final class IndexPortfolioMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 700;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Index Portfolio Message";

    /**
     * The number of entries that IndexPortfolioComponent carries on the wire.
     */
    public static final int INDEX_PORTFOLIO_COMPONENT_COUNT = 20;

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 693, 1, 698, 2 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Index adjustment coefficient K(t) for the closing index (To be combined with IndexAdjustmentScaleCode)
     */
    private final IndexAdjustmentCoefficientField indexAdjustmentCoefficient = new IndexAdjustmentCoefficientField();

    /**
     * Level in cash in portfolio For strategy indices (in 548 message the field ProductClassification filled in with value "S" or "L") the field is filled in with value of interbank reference rate adopted in the index calculation algorithm
     */
    private final LevelCashPortfolioField levelCashPortfolio = new LevelCashPortfolioField();

    /**
     * Value of the last closing index / NAV value number of ETF units (To be combined with LevelScaleCode)
     */
    private final ValueLastClosingIndexField valueLastClosingIndex = new ValueLastClosingIndexField();

    /**
     * Total number of instruments in the index / given product For strategy indices (in 548 message the field ProductClassification filled in with value "S" or "L") the field is filled in with number of days between current and previous session
     */
    private final NumberOfComponentsField numberOfComponents = new NumberOfComponentsField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * To be combined with IndexAdjustmentCoefficient
     */
    private final IndexAdjustmentScaleCodeField indexAdjustmentScaleCode = new IndexAdjustmentScaleCodeField();

    /**
     * To be combined with LevelCashPortfolio
     */
    private final CashPortfolioScaleCodeField cashPortfolioScaleCode = new CashPortfolioScaleCodeField();

    /**
     * To be combined with values of the following fields : IndexLevel SessionHigh, SessionLow, IndIndexOpeningPortfolio, PercentChangeTOI, PctChangeIndexValPrevSession, PctChangeIndexValPrevYear, TOI, PointChange, ValueTrading, IndexValueBid, IndexValueAsk, MidSpreadIndex, DifferenceCentralSpread
     */
    private final LevelScaleCodeField levelScaleCode = new LevelScaleCodeField();

    /**
     * Date of validity of index portfolio / information product (YYYYMMDD)
     */
    private final DateValidityField dateValidity = new DateValidityField();

    /**
     * Index currency / information product currency
     */
    private final IndexCurrencyField indexCurrency = new IndexCurrencyField();

    /**
     * Two letter marker informing about the index status at the time of publishing the message
     */
    private final IndexStatusIndicatorField indexStatusIndicator = new IndexStatusIndicatorField();

    /**
     * Index presentation sequence marker For other information product the field :filler
     */
    private final IndexPresSeqField indexPresSeq = new IndexPresSeqField();

    /**
     * Mode of index dissemination
     */
    private final ModeIndexDisseminationField modeIndexDissemination = new ModeIndexDisseminationField();

    /**
     * Information product classification
     */
    private final ProductClassificationField productClassification = new ProductClassificationField();

    /**
     * Opening index calculation formula
     */
    private final OpeningCalcFormulaField openingCalcFormula = new OpeningCalcFormulaField();

    /**
     * TOI dissemination marker during TO index status
     */
    private final ToiDisseminationField toiDissemination = new ToiDisseminationField();

    /**
     * Spread dissemination marker
     */
    private final SpreadDisseminationField spreadDissemination = new SpreadDisseminationField();

    /**
     * Trading value publication marker
     */
    private final TradingValuePublicationField tradingValuePublication = new TradingValuePublicationField();

    /**
     * Message Continuation Marker
     */
    private final MessageContinuationField messageContinuation = new MessageContinuationField();

    /**
     * Characteristics of index portfolio / information product; block is repeated 20 times
     */
    private final IndexPortfolioComponentList indexPortfolioComponent = new IndexPortfolioComponentList(INDEX_PORTFOLIO_COMPONENT_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, sourceSeqNum, systemId, indexAdjustmentCoefficient, levelCashPortfolio, valueLastClosingIndex, numberOfComponents, sourceTimeMicroSecs, indexAdjustmentScaleCode, cashPortfolioScaleCode, levelScaleCode, dateValidity, indexCurrency, indexStatusIndicator, indexPresSeq, modeIndexDissemination, productClassification, openingCalcFormula, toiDissemination, spreadDissemination, tradingValuePublication, messageContinuation);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Index adjustment coefficient K(t) for the closing index (To be combined with IndexAdjustmentScaleCode)
     *
     * @return the IndexAdjustmentCoefficient field
     */
    public IndexAdjustmentCoefficientField indexAdjustmentCoefficient() {
        return indexAdjustmentCoefficient;
    }

    /**
     * Level in cash in portfolio For strategy indices (in 548 message the field ProductClassification filled in with value "S" or "L") the field is filled in with value of interbank reference rate adopted in the index calculation algorithm
     *
     * @return the LevelCashPortfolio field
     */
    public LevelCashPortfolioField levelCashPortfolio() {
        return levelCashPortfolio;
    }

    /**
     * Value of the last closing index / NAV value number of ETF units (To be combined with LevelScaleCode)
     *
     * @return the ValueLastClosingIndex field
     */
    public ValueLastClosingIndexField valueLastClosingIndex() {
        return valueLastClosingIndex;
    }

    /**
     * Total number of instruments in the index / given product For strategy indices (in 548 message the field ProductClassification filled in with value "S" or "L") the field is filled in with number of days between current and previous session
     *
     * @return the NumberOfComponents field
     */
    public NumberOfComponentsField numberOfComponents() {
        return numberOfComponents;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * To be combined with IndexAdjustmentCoefficient
     *
     * @return the IndexAdjustmentScaleCode field
     */
    public IndexAdjustmentScaleCodeField indexAdjustmentScaleCode() {
        return indexAdjustmentScaleCode;
    }

    /**
     * To be combined with LevelCashPortfolio
     *
     * @return the CashPortfolioScaleCode field
     */
    public CashPortfolioScaleCodeField cashPortfolioScaleCode() {
        return cashPortfolioScaleCode;
    }

    /**
     * To be combined with values of the following fields : IndexLevel SessionHigh, SessionLow, IndIndexOpeningPortfolio, PercentChangeTOI, PctChangeIndexValPrevSession, PctChangeIndexValPrevYear, TOI, PointChange, ValueTrading, IndexValueBid, IndexValueAsk, MidSpreadIndex, DifferenceCentralSpread
     *
     * @return the LevelScaleCode field
     */
    public LevelScaleCodeField levelScaleCode() {
        return levelScaleCode;
    }

    /**
     * Date of validity of index portfolio / information product (YYYYMMDD)
     *
     * @return the DateValidity field
     */
    public DateValidityField dateValidity() {
        return dateValidity;
    }

    /**
     * Index currency / information product currency
     *
     * @return the IndexCurrency field
     */
    public IndexCurrencyField indexCurrency() {
        return indexCurrency;
    }

    /**
     * Two letter marker informing about the index status at the time of publishing the message
     *
     * @return the IndexStatusIndicator field
     */
    public IndexStatusIndicatorField indexStatusIndicator() {
        return indexStatusIndicator;
    }

    /**
     * Index presentation sequence marker For other information product the field :filler
     *
     * @return the IndexPresSeq field
     */
    public IndexPresSeqField indexPresSeq() {
        return indexPresSeq;
    }

    /**
     * Mode of index dissemination
     *
     * @return the ModeIndexDissemination field
     */
    public ModeIndexDisseminationField modeIndexDissemination() {
        return modeIndexDissemination;
    }

    /**
     * Information product classification
     *
     * @return the ProductClassification field
     */
    public ProductClassificationField productClassification() {
        return productClassification;
    }

    /**
     * Opening index calculation formula
     *
     * @return the OpeningCalcFormula field
     */
    public OpeningCalcFormulaField openingCalcFormula() {
        return openingCalcFormula;
    }

    /**
     * TOI dissemination marker during TO index status
     *
     * @return the ToiDissemination field
     */
    public ToiDisseminationField toiDissemination() {
        return toiDissemination;
    }

    /**
     * Spread dissemination marker
     *
     * @return the SpreadDissemination field
     */
    public SpreadDisseminationField spreadDissemination() {
        return spreadDissemination;
    }

    /**
     * Trading value publication marker
     *
     * @return the TradingValuePublication field
     */
    public TradingValuePublicationField tradingValuePublication() {
        return tradingValuePublication;
    }

    /**
     * Message Continuation Marker
     *
     * @return the MessageContinuation field
     */
    public MessageContinuationField messageContinuation() {
        return messageContinuation;
    }

    /**
     * Characteristics of index portfolio / information product; block is repeated 20 times
     *
     * <p>This list always holds 20 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the IndexPortfolioComponent entries
     */
    public IndexPortfolioComponentList indexPortfolioComponent() {
        return indexPortfolioComponent;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!indexAdjustmentCoefficient.parse(data, cursor)) {
            return false;
        }
        cursor += IndexAdjustmentCoefficientField.BYTE_LENGTH;
        if (!levelCashPortfolio.parse(data, cursor)) {
            return false;
        }
        cursor += LevelCashPortfolioField.BYTE_LENGTH;
        if (!valueLastClosingIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ValueLastClosingIndexField.BYTE_LENGTH;
        if (!numberOfComponents.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfComponentsField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!indexAdjustmentScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += IndexAdjustmentScaleCodeField.BYTE_LENGTH;
        if (!cashPortfolioScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += CashPortfolioScaleCodeField.BYTE_LENGTH;
        if (!levelScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += LevelScaleCodeField.BYTE_LENGTH;
        if (!indexPortfolioComponent.parse(data, cursor, end - 25, INDEX_PORTFOLIO_COMPONENT_COUNT)) {
            return false;
        }
        cursor += indexPortfolioComponent.byteLength();
        if (!dateValidity.parse(data, cursor)) {
            return false;
        }
        cursor += DateValidityField.BYTE_LENGTH;
        if (!indexCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += IndexCurrencyField.BYTE_LENGTH;
        if (!indexStatusIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += IndexStatusIndicatorField.BYTE_LENGTH;
        if (!indexPresSeq.parse(data, cursor)) {
            return false;
        }
        cursor += IndexPresSeqField.BYTE_LENGTH;
        if (!modeIndexDissemination.parse(data, cursor)) {
            return false;
        }
        cursor += ModeIndexDisseminationField.BYTE_LENGTH;
        if (!productClassification.parse(data, cursor)) {
            return false;
        }
        cursor += ProductClassificationField.BYTE_LENGTH;
        if (!openingCalcFormula.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningCalcFormulaField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!toiDissemination.parse(data, cursor)) {
            return false;
        }
        cursor += ToiDisseminationField.BYTE_LENGTH;
        if (!spreadDissemination.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadDisseminationField.BYTE_LENGTH;
        if (!tradingValuePublication.parse(data, cursor)) {
            return false;
        }
        cursor += TradingValuePublicationField.BYTE_LENGTH;
        if (!messageContinuation.parse(data, cursor)) {
            return false;
        }
        cursor += MessageContinuationField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = indexAdjustmentCoefficient.encode(data, cursor);
        cursor = levelCashPortfolio.encode(data, cursor);
        cursor = valueLastClosingIndex.encode(data, cursor);
        cursor = numberOfComponents.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = indexAdjustmentScaleCode.encode(data, cursor);
        cursor = cashPortfolioScaleCode.encode(data, cursor);
        cursor = levelScaleCode.encode(data, cursor);
        cursor = indexPortfolioComponent.encode(data, cursor);
        cursor = dateValidity.encode(data, cursor);
        cursor = indexCurrency.encode(data, cursor);
        cursor = indexStatusIndicator.encode(data, cursor);
        cursor = indexPresSeq.encode(data, cursor);
        cursor = modeIndexDissemination.encode(data, cursor);
        cursor = productClassification.encode(data, cursor);
        cursor = openingCalcFormula.encode(data, cursor);
        if (buffer != null && buffer.length >= 694) {
            System.arraycopy(buffer, 693, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = toiDissemination.encode(data, cursor);
        cursor = spreadDissemination.encode(data, cursor);
        cursor = tradingValuePublication.encode(data, cursor);
        cursor = messageContinuation.encode(data, cursor);
        if (buffer != null && buffer.length >= 700) {
            System.arraycopy(buffer, 698, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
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
        indexPortfolioComponent.clear();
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
        return indexPortfolioComponent.isRecognized();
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
        if (!indexPortfolioComponent.isValid()) {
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
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!sourceTime.isDecoded()) {
            return Optional.of(sourceTime);
        }
        if (!sourceSeqNum.isDecoded()) {
            return Optional.of(sourceSeqNum);
        }
        if (!systemId.isDecoded()) {
            return Optional.of(systemId);
        }
        if (!indexAdjustmentCoefficient.isDecoded()) {
            return Optional.of(indexAdjustmentCoefficient);
        }
        if (!levelCashPortfolio.isDecoded()) {
            return Optional.of(levelCashPortfolio);
        }
        if (!valueLastClosingIndex.isDecoded()) {
            return Optional.of(valueLastClosingIndex);
        }
        if (!numberOfComponents.isDecoded()) {
            return Optional.of(numberOfComponents);
        }
        if (!sourceTimeMicroSecs.isDecoded()) {
            return Optional.of(sourceTimeMicroSecs);
        }
        if (!indexAdjustmentScaleCode.isDecoded()) {
            return Optional.of(indexAdjustmentScaleCode);
        }
        if (!cashPortfolioScaleCode.isDecoded()) {
            return Optional.of(cashPortfolioScaleCode);
        }
        if (!levelScaleCode.isDecoded()) {
            return Optional.of(levelScaleCode);
        }
        if (!indexPortfolioComponent.isDecoded()) {
            return indexPortfolioComponent.failedEntry().flatMap(IndexPortfolioComponentEntry::failedAt);
        }
        if (!dateValidity.isDecoded()) {
            return Optional.of(dateValidity);
        }
        if (!indexCurrency.isDecoded()) {
            return Optional.of(indexCurrency);
        }
        if (!indexStatusIndicator.isDecoded()) {
            return Optional.of(indexStatusIndicator);
        }
        if (!indexPresSeq.isDecoded()) {
            return Optional.of(indexPresSeq);
        }
        if (!modeIndexDissemination.isDecoded()) {
            return Optional.of(modeIndexDissemination);
        }
        if (!productClassification.isDecoded()) {
            return Optional.of(productClassification);
        }
        if (!openingCalcFormula.isDecoded()) {
            return Optional.of(openingCalcFormula);
        }
        if (!toiDissemination.isDecoded()) {
            return Optional.of(toiDissemination);
        }
        if (!spreadDissemination.isDecoded()) {
            return Optional.of(spreadDissemination);
        }
        if (!tradingValuePublication.isDecoded()) {
            return Optional.of(tradingValuePublication);
        }
        if (!messageContinuation.isDecoded()) {
            return Optional.of(messageContinuation);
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceTime" -> Optional.of(sourceTime);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SystemId" -> Optional.of(systemId);
            case "IndexAdjustmentCoefficient" -> Optional.of(indexAdjustmentCoefficient);
            case "LevelCashPortfolio" -> Optional.of(levelCashPortfolio);
            case "ValueLastClosingIndex" -> Optional.of(valueLastClosingIndex);
            case "NumberOfComponents" -> Optional.of(numberOfComponents);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "IndexAdjustmentScaleCode" -> Optional.of(indexAdjustmentScaleCode);
            case "CashPortfolioScaleCode" -> Optional.of(cashPortfolioScaleCode);
            case "LevelScaleCode" -> Optional.of(levelScaleCode);
            case "DateValidity" -> Optional.of(dateValidity);
            case "IndexCurrency" -> Optional.of(indexCurrency);
            case "IndexStatusIndicator" -> Optional.of(indexStatusIndicator);
            case "IndexPresSeq" -> Optional.of(indexPresSeq);
            case "ModeIndexDissemination" -> Optional.of(modeIndexDissemination);
            case "ProductClassification" -> Optional.of(productClassification);
            case "OpeningCalcFormula" -> Optional.of(openingCalcFormula);
            case "ToiDissemination" -> Optional.of(toiDissemination);
            case "SpreadDissemination" -> Optional.of(spreadDissemination);
            case "TradingValuePublication" -> Optional.of(tradingValuePublication);
            case "MessageContinuation" -> Optional.of(messageContinuation);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IndexPortfolioMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(indexPortfolioComponent.diffFields(message.indexPortfolioComponent));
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
            indexPortfolioComponent.toFormattedString(builder, options);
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
        indexPortfolioComponent.toFormattedString(builder, nested);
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
        if (!(other instanceof IndexPortfolioMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && indexPortfolioComponent.equals(message.indexPortfolioComponent);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, indexPortfolioComponent);
    }
}
