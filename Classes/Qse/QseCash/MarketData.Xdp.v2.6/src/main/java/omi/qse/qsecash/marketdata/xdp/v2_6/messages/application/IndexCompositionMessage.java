package omi.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.IndexFrequencyField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.InstrumentFactorField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.InstrumentIdOfComponentField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.InstrumentWeightField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LevelScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.MnemoField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.NumberOfConponentsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PreviousCloseField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PriceScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeMicroSecsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SymbolIndexField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SystemIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.PrintOptions;

/**
 * Represents the IndexCompositionMessage message from the MarketData protocol.
 *
 * <p>An Index Composition message transmits one instrument making up an index, its weight and its adjustment coefficient.</p>
 */
public final class IndexCompositionMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Index Composition Message";

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * Instrument's weight (in %) in previous day's reference capitalization of the index (To be calculated with the PriceScaleCode)
     */
    private final InstrumentWeightField instrumentWeight = new InstrumentWeightField();

    /**
     * Capitalization adjustment coefficient of an instrument in the index (To be calculated with the PriceScaleCode)
     */
    private final InstrumentFactorField instrumentFactor = new InstrumentFactorField();

    /**
     * Previous day's reference closing level for the index (To be calculated with the LevelScaleCode)
     */
    private final PreviousCloseField previousClose = new PreviousCloseField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Total number of instruments in the index
     */
    private final NumberOfConponentsField numberOfConponents = new NumberOfConponentsField();

    /**
     * Trading code (if any, else ISIN code) ID of index component
     */
    private final InstrumentIdOfComponentField instrumentIdOfComponent = new InstrumentIdOfComponentField();

    /**
     * Mnemonic code of the instrument
     */
    private final MnemoField mnemo = new MnemoField();

    /**
     * Frequency of index calculation: ‘C’ - Continuous calculation ‘D’ - Discontinuous calculation
     */
    private final IndexFrequencyField indexFrequency = new IndexFrequencyField();

    /**
     * To be combined with IMPrice
     */
    private final PriceScaleCodeField priceScaleCode = new PriceScaleCodeField();

    /**
     * To be combined with IndexLevel, ForerunnerLevel, SessionHigh, SessionLow
     */
    private final LevelScaleCodeField levelScaleCode = new LevelScaleCodeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, instrumentWeight, instrumentFactor, previousClose, systemId, sourceTimeMicroSecs, numberOfConponents, instrumentIdOfComponent, mnemo, indexFrequency, priceScaleCode, levelScaleCode);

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
     * Instrument's weight (in %) in previous day's reference capitalization of the index (To be calculated with the PriceScaleCode)
     *
     * @return the InstrumentWeight field
     */
    public InstrumentWeightField instrumentWeight() {
        return instrumentWeight;
    }

    /**
     * Capitalization adjustment coefficient of an instrument in the index (To be calculated with the PriceScaleCode)
     *
     * @return the InstrumentFactor field
     */
    public InstrumentFactorField instrumentFactor() {
        return instrumentFactor;
    }

    /**
     * Previous day's reference closing level for the index (To be calculated with the LevelScaleCode)
     *
     * @return the PreviousClose field
     */
    public PreviousCloseField previousClose() {
        return previousClose;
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
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * Total number of instruments in the index
     *
     * @return the NumberOfConponents field
     */
    public NumberOfConponentsField numberOfConponents() {
        return numberOfConponents;
    }

    /**
     * Trading code (if any, else ISIN code) ID of index component
     *
     * @return the InstrumentIdOfComponent field
     */
    public InstrumentIdOfComponentField instrumentIdOfComponent() {
        return instrumentIdOfComponent;
    }

    /**
     * Mnemonic code of the instrument
     *
     * @return the Mnemo field
     */
    public MnemoField mnemo() {
        return mnemo;
    }

    /**
     * Frequency of index calculation: ‘C’ - Continuous calculation ‘D’ - Discontinuous calculation
     *
     * @return the IndexFrequency field
     */
    public IndexFrequencyField indexFrequency() {
        return indexFrequency;
    }

    /**
     * To be combined with IMPrice
     *
     * @return the PriceScaleCode field
     */
    public PriceScaleCodeField priceScaleCode() {
        return priceScaleCode;
    }

    /**
     * To be combined with IndexLevel, ForerunnerLevel, SessionHigh, SessionLow
     *
     * @return the LevelScaleCode field
     */
    public LevelScaleCodeField levelScaleCode() {
        return levelScaleCode;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!instrumentWeight.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentWeightField.BYTE_LENGTH;
        if (!instrumentFactor.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentFactorField.BYTE_LENGTH;
        if (!previousClose.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousCloseField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!numberOfConponents.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfConponentsField.BYTE_LENGTH;
        if (!instrumentIdOfComponent.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdOfComponentField.BYTE_LENGTH;
        if (!mnemo.parse(data, cursor)) {
            return false;
        }
        cursor += MnemoField.BYTE_LENGTH;
        if (!indexFrequency.parse(data, cursor)) {
            return false;
        }
        cursor += IndexFrequencyField.BYTE_LENGTH;
        if (!priceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PriceScaleCodeField.BYTE_LENGTH;
        return levelScaleCode.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = instrumentWeight.encode(data, cursor);
        cursor = instrumentFactor.encode(data, cursor);
        cursor = previousClose.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = numberOfConponents.encode(data, cursor);
        cursor = instrumentIdOfComponent.encode(data, cursor);
        cursor = mnemo.encode(data, cursor);
        cursor = indexFrequency.encode(data, cursor);
        cursor = priceScaleCode.encode(data, cursor);
        cursor = levelScaleCode.encode(data, cursor);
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceTime" -> Optional.of(sourceTime);
            case "InstrumentWeight" -> Optional.of(instrumentWeight);
            case "InstrumentFactor" -> Optional.of(instrumentFactor);
            case "PreviousClose" -> Optional.of(previousClose);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "NumberOfConponents" -> Optional.of(numberOfConponents);
            case "InstrumentIdOfComponent" -> Optional.of(instrumentIdOfComponent);
            case "Mnemo" -> Optional.of(mnemo);
            case "IndexFrequency" -> Optional.of(indexFrequency);
            case "PriceScaleCode" -> Optional.of(priceScaleCode);
            case "LevelScaleCode" -> Optional.of(levelScaleCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IndexCompositionMessage message)) {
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
        if (!(other instanceof IndexCompositionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
