package omi.nasdaq.index.gids.itch.v1_0_i.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.AssetTypeField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.BaseDateField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.BaseValueField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.BrandField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.CurrencyField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.DisseminationFlagField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.FinancialProductTypeField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.FrequencyField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.GeographyField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.IndexCalculationMethodField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.IndexSettlementTypeField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.IndexUsageField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.InstrumentIdField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.MarketCapSizeField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NameLengthField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NanosecondsField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NumberOfIssueParticipationMessagesField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.ScheduleField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.SeriesField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.StateField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.StrategyField;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Field;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.nasdaq.index.gids.itch.v1_0_i.types.PrintOptions;
import omi.nasdaq.index.gids.itch.v1_0_i.types.SizedField;

/**
 * Represents the IndexDirectoryMessage message from the Gids protocol.
 *
 * <p>Relays instrument level or reference data for Nasdaq and third party indexes.</p>
 */
public final class IndexDirectoryMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'R';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 73;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Index Directory Message";

    /**
     * Reflects nanosecond portion of timestamp.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * The instrument identifier for the Index.
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Flag to indicate if the index detail messages will be disseminated via GIDS 2.0 for the Instrument ID during the current system date.
     */
    private final DisseminationFlagField disseminationFlag = new DisseminationFlagField();

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     */
    private final FinancialProductTypeField financialProductType = new FinancialProductTypeField();

    /**
     * The Index brand name for the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final BrandField brand = new BrandField();

    /**
     * The Index series identifier for the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final SeriesField series = new SeriesField();

    /**
     * The Index strategy for the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final StrategyField strategy = new StrategyField();

    /**
     * The primary asset class for the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final AssetTypeField assetType = new AssetTypeField();

    /**
     * The Index market capitalization size for the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final MarketCapSizeField marketCapSize = new MarketCapSizeField();

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * Denotes the Index Geography code associated with the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final GeographyField geography = new GeographyField();

    /**
     * Denotes the Index Settlement Type. Populated for Index Settlement Symbols only.
     */
    private final IndexSettlementTypeField indexSettlementType = new IndexSettlementTypeField();

    /**
     * Denotes the Index Calculation Method code associated with the Instrument ID.
     */
    private final IndexCalculationMethodField indexCalculationMethod = new IndexCalculationMethodField();

    /**
     * Denotes the current Index state associated with the Instrument ID.
     */
    private final StateField state = new StateField();

    /**
     * Denotes the current Index usage code associated with the Instrument ID.
     */
    private final IndexUsageField indexUsage = new IndexUsageField();

    /**
     * Populated only for session-related event messages, otherwise space filled. Refer to Appendix A.
     */
    private final ScheduleField schedule = new ScheduleField();

    /**
     * Denotes the Index frequency code associated with the Instrument ID.
     */
    private final FrequencyField frequency = new FrequencyField();

    /**
     * Reflects the number of Issue Participation messages associated with the given Index Instrument ID; zero if not supported.
     */
    private final NumberOfIssueParticipationMessagesField numberOfIssueParticipationMessages = new NumberOfIssueParticipationMessagesField();

    /**
     * Index value at inception.
     */
    private final BaseValueField baseValue = new BaseValueField();

    /**
     * Inception date of the index.
     */
    private final BaseDateField baseDate = new BaseDateField();

    /**
     * The number of bytes for the Instrument Name field to follow.
     */
    private final NameLengthField nameLength = new NameLengthField();

    /**
     * The Instrument Name or Index Name.
     */
    private final SizedField instrumentName = new SizedField("InstrumentName", true);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, instrumentId, disseminationFlag, financialProductType, brand, series, strategy, assetType, marketCapSize, currency, geography, indexSettlementType, indexCalculationMethod, state, indexUsage, schedule, frequency, numberOfIssueParticipationMessages, baseValue, baseDate, nameLength, instrumentName);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Reflects nanosecond portion of timestamp.
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * The instrument identifier for the Index.
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Flag to indicate if the index detail messages will be disseminated via GIDS 2.0 for the Instrument ID during the current system date.
     *
     * @return the DisseminationFlag field
     */
    public DisseminationFlagField disseminationFlag() {
        return disseminationFlag;
    }

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the FinancialProductType field
     */
    public FinancialProductTypeField financialProductType() {
        return financialProductType;
    }

    /**
     * The Index brand name for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the Brand field
     */
    public BrandField brand() {
        return brand;
    }

    /**
     * The Index series identifier for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the Series field
     */
    public SeriesField series() {
        return series;
    }

    /**
     * The Index strategy for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the Strategy field
     */
    public StrategyField strategy() {
        return strategy;
    }

    /**
     * The primary asset class for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the AssetType field
     */
    public AssetTypeField assetType() {
        return assetType;
    }

    /**
     * The Index market capitalization size for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the MarketCapSize field
     */
    public MarketCapSizeField marketCapSize() {
        return marketCapSize;
    }

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
    }

    /**
     * Denotes the Index Geography code associated with the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the Geography field
     */
    public GeographyField geography() {
        return geography;
    }

    /**
     * Denotes the Index Settlement Type. Populated for Index Settlement Symbols only.
     *
     * @return the IndexSettlementType field
     */
    public IndexSettlementTypeField indexSettlementType() {
        return indexSettlementType;
    }

    /**
     * Denotes the Index Calculation Method code associated with the Instrument ID.
     *
     * @return the IndexCalculationMethod field
     */
    public IndexCalculationMethodField indexCalculationMethod() {
        return indexCalculationMethod;
    }

    /**
     * Denotes the current Index state associated with the Instrument ID.
     *
     * @return the State field
     */
    public StateField state() {
        return state;
    }

    /**
     * Denotes the current Index usage code associated with the Instrument ID.
     *
     * @return the IndexUsage field
     */
    public IndexUsageField indexUsage() {
        return indexUsage;
    }

    /**
     * Populated only for session-related event messages, otherwise space filled. Refer to Appendix A.
     *
     * @return the Schedule field
     */
    public ScheduleField schedule() {
        return schedule;
    }

    /**
     * Denotes the Index frequency code associated with the Instrument ID.
     *
     * @return the Frequency field
     */
    public FrequencyField frequency() {
        return frequency;
    }

    /**
     * Reflects the number of Issue Participation messages associated with the given Index Instrument ID; zero if not supported.
     *
     * @return the NumberOfIssueParticipationMessages field
     */
    public NumberOfIssueParticipationMessagesField numberOfIssueParticipationMessages() {
        return numberOfIssueParticipationMessages;
    }

    /**
     * Index value at inception.
     *
     * @return the BaseValue field
     */
    public BaseValueField baseValue() {
        return baseValue;
    }

    /**
     * Inception date of the index.
     *
     * @return the BaseDate field
     */
    public BaseDateField baseDate() {
        return baseDate;
    }

    /**
     * The number of bytes for the Instrument Name field to follow.
     *
     * @return the NameLength field
     */
    public NameLengthField nameLength() {
        return nameLength;
    }

    /**
     * The Instrument Name or Index Name.
     *
     * @return the InstrumentName field
     */
    public SizedField instrumentName() {
        return instrumentName;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + instrumentName.byteLength();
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
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!disseminationFlag.parse(data, cursor)) {
            return false;
        }
        cursor += DisseminationFlagField.BYTE_LENGTH;
        if (!financialProductType.parse(data, cursor)) {
            return false;
        }
        cursor += FinancialProductTypeField.BYTE_LENGTH;
        if (!brand.parse(data, cursor)) {
            return false;
        }
        cursor += BrandField.BYTE_LENGTH;
        if (!series.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesField.BYTE_LENGTH;
        if (!strategy.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyField.BYTE_LENGTH;
        if (!assetType.parse(data, cursor)) {
            return false;
        }
        cursor += AssetTypeField.BYTE_LENGTH;
        if (!marketCapSize.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCapSizeField.BYTE_LENGTH;
        if (!currency.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyField.BYTE_LENGTH;
        if (!geography.parse(data, cursor)) {
            return false;
        }
        cursor += GeographyField.BYTE_LENGTH;
        if (!indexSettlementType.parse(data, cursor)) {
            return false;
        }
        cursor += IndexSettlementTypeField.BYTE_LENGTH;
        if (!indexCalculationMethod.parse(data, cursor)) {
            return false;
        }
        cursor += IndexCalculationMethodField.BYTE_LENGTH;
        if (!state.parse(data, cursor)) {
            return false;
        }
        cursor += StateField.BYTE_LENGTH;
        if (!indexUsage.parse(data, cursor)) {
            return false;
        }
        cursor += IndexUsageField.BYTE_LENGTH;
        if (!schedule.parse(data, cursor)) {
            return false;
        }
        cursor += ScheduleField.BYTE_LENGTH;
        if (!frequency.parse(data, cursor)) {
            return false;
        }
        cursor += FrequencyField.BYTE_LENGTH;
        if (!numberOfIssueParticipationMessages.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssueParticipationMessagesField.BYTE_LENGTH;
        if (!baseValue.parse(data, cursor)) {
            return false;
        }
        cursor += BaseValueField.BYTE_LENGTH;
        if (!baseDate.parse(data, cursor)) {
            return false;
        }
        cursor += BaseDateField.BYTE_LENGTH;
        if (!nameLength.parse(data, cursor)) {
            return false;
        }
        cursor += NameLengthField.BYTE_LENGTH;
        if (!instrumentName.parse(data, cursor, nameLength.value(), end)) {
            return false;
        }
        cursor += instrumentName.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (instrumentName.byteLength() > 32767) {
            throw new IllegalStateException("instrumentName holds " + instrumentName.byteLength() + " bytes, more than its length field can state");
        }
        nameLength.value((short) (instrumentName.byteLength()));
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = disseminationFlag.encode(data, cursor);
        cursor = financialProductType.encode(data, cursor);
        cursor = brand.encode(data, cursor);
        cursor = series.encode(data, cursor);
        cursor = strategy.encode(data, cursor);
        cursor = assetType.encode(data, cursor);
        cursor = marketCapSize.encode(data, cursor);
        cursor = currency.encode(data, cursor);
        cursor = geography.encode(data, cursor);
        cursor = indexSettlementType.encode(data, cursor);
        cursor = indexCalculationMethod.encode(data, cursor);
        cursor = state.encode(data, cursor);
        cursor = indexUsage.encode(data, cursor);
        cursor = schedule.encode(data, cursor);
        cursor = frequency.encode(data, cursor);
        cursor = numberOfIssueParticipationMessages.encode(data, cursor);
        cursor = baseValue.encode(data, cursor);
        cursor = baseDate.encode(data, cursor);
        cursor = nameLength.encode(data, cursor);
        cursor = instrumentName.encode(data, cursor);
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
            if (field != nameLength && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != nameLength && !field.isValid()) {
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
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "DisseminationFlag" -> Optional.of(disseminationFlag);
            case "FinancialProductType" -> Optional.of(financialProductType);
            case "Brand" -> Optional.of(brand);
            case "Series" -> Optional.of(series);
            case "Strategy" -> Optional.of(strategy);
            case "AssetType" -> Optional.of(assetType);
            case "MarketCapSize" -> Optional.of(marketCapSize);
            case "Currency" -> Optional.of(currency);
            case "Geography" -> Optional.of(geography);
            case "IndexSettlementType" -> Optional.of(indexSettlementType);
            case "IndexCalculationMethod" -> Optional.of(indexCalculationMethod);
            case "State" -> Optional.of(state);
            case "IndexUsage" -> Optional.of(indexUsage);
            case "Schedule" -> Optional.of(schedule);
            case "Frequency" -> Optional.of(frequency);
            case "NumberOfIssueParticipationMessages" -> Optional.of(numberOfIssueParticipationMessages);
            case "BaseValue" -> Optional.of(baseValue);
            case "BaseDate" -> Optional.of(baseDate);
            case "NameLength" -> Optional.of(nameLength);
            case "InstrumentName" -> Optional.of(instrumentName);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IndexDirectoryMessage message)) {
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
        if (!(other instanceof IndexDirectoryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
