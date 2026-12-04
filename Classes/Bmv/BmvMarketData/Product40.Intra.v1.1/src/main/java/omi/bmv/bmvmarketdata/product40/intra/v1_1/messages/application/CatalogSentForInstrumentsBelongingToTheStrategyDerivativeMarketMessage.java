package omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.BidField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ClassField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.FrequencyField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.LastDateOperationField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.LongLegInstrumentsIdField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.MaturityDateField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.MaturityField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.NumberOfMaturitiesField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ShortLegInstrumentIdentifierField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.TypeOfStrategyField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ValueTypeField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.PrintOptions;

/**
 * Represents the CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage message from the Product40 protocol.
 *
 * <p>Catalog sent for instruments belonging to the strategy derivative market</p>
 */
public final class CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Catalog Sent For Instruments Belonging To The Strategy Derivative Market Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 54, 20 };

    /**
     * Unique code during instruments life
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * Value type code
     */
    private final ValueTypeField valueType = new ValueTypeField();

    /**
     * Class name
     */
    private final ClassField classValue = new ClassField();

    /**
     * Maturity code. Blank space for swaps.
     */
    private final MaturityField maturity = new MaturityField();

    /**
     * R-Rollover E-Engrapado(Chain of forwards) F-Forward(Foreign currency strategy)
     */
    private final TypeOfStrategyField typeOfStrategy = new TypeOfStrategyField();

    /**
     * Multiple bid price
     */
    private final BidField bid = new BidField();

    /**
     * Last operation date
     */
    private final LastDateOperationField lastDateOperation = new LastDateOperationField();

    /**
     * Maturity date
     */
    private final MaturityDateField maturityDate = new MaturityDateField();

    /**
     * Applicable only in rollovers and forwards
     */
    private final ShortLegInstrumentIdentifierField shortLegInstrumentIdentifier = new ShortLegInstrumentIdentifierField();

    /**
     * Applicable only in rollovers and forwards
     */
    private final LongLegInstrumentsIdField longLegInstrumentsId = new LongLegInstrumentsIdField();

    /**
     * Applicable only for forward chains
     */
    private final FrequencyField frequency = new FrequencyField();

    /**
     * Applicable only for forward chains
     */
    private final NumberOfMaturitiesField numberOfMaturities = new NumberOfMaturitiesField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, valueType, classValue, maturity, typeOfStrategy, bid, lastDateOperation, maturityDate, shortLegInstrumentIdentifier, longLegInstrumentsId, frequency, numberOfMaturities);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique code during instruments life
     *
     * @return the InstrumentNumber field
     */
    public InstrumentNumberField instrumentNumber() {
        return instrumentNumber;
    }

    /**
     * Value type code
     *
     * @return the ValueType field
     */
    public ValueTypeField valueType() {
        return valueType;
    }

    /**
     * Class name
     *
     * @return the Class field
     */
    public ClassField classValue() {
        return classValue;
    }

    /**
     * Maturity code. Blank space for swaps.
     *
     * @return the Maturity field
     */
    public MaturityField maturity() {
        return maturity;
    }

    /**
     * R-Rollover E-Engrapado(Chain of forwards) F-Forward(Foreign currency strategy)
     *
     * @return the TypeOfStrategy field
     */
    public TypeOfStrategyField typeOfStrategy() {
        return typeOfStrategy;
    }

    /**
     * Multiple bid price
     *
     * @return the Bid field
     */
    public BidField bid() {
        return bid;
    }

    /**
     * Last operation date
     *
     * @return the LastDateOperation field
     */
    public LastDateOperationField lastDateOperation() {
        return lastDateOperation;
    }

    /**
     * Maturity date
     *
     * @return the MaturityDate field
     */
    public MaturityDateField maturityDate() {
        return maturityDate;
    }

    /**
     * Applicable only in rollovers and forwards
     *
     * @return the ShortLegInstrumentIdentifier field
     */
    public ShortLegInstrumentIdentifierField shortLegInstrumentIdentifier() {
        return shortLegInstrumentIdentifier;
    }

    /**
     * Applicable only in rollovers and forwards
     *
     * @return the LongLegInstrumentsId field
     */
    public LongLegInstrumentsIdField longLegInstrumentsId() {
        return longLegInstrumentsId;
    }

    /**
     * Applicable only for forward chains
     *
     * @return the Frequency field
     */
    public FrequencyField frequency() {
        return frequency;
    }

    /**
     * Applicable only for forward chains
     *
     * @return the NumberOfMaturities field
     */
    public NumberOfMaturitiesField numberOfMaturities() {
        return numberOfMaturities;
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
        if (!instrumentNumber.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNumberField.BYTE_LENGTH;
        if (!valueType.parse(data, cursor)) {
            return false;
        }
        cursor += ValueTypeField.BYTE_LENGTH;
        if (!classValue.parse(data, cursor)) {
            return false;
        }
        cursor += ClassField.BYTE_LENGTH;
        if (!maturity.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityField.BYTE_LENGTH;
        if (!typeOfStrategy.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfStrategyField.BYTE_LENGTH;
        if (!bid.parse(data, cursor)) {
            return false;
        }
        cursor += BidField.BYTE_LENGTH;
        if (!lastDateOperation.parse(data, cursor)) {
            return false;
        }
        cursor += LastDateOperationField.BYTE_LENGTH;
        if (!maturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateField.BYTE_LENGTH;
        if (!shortLegInstrumentIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += ShortLegInstrumentIdentifierField.BYTE_LENGTH;
        if (!longLegInstrumentsId.parse(data, cursor)) {
            return false;
        }
        cursor += LongLegInstrumentsIdField.BYTE_LENGTH;
        if (!frequency.parse(data, cursor)) {
            return false;
        }
        cursor += FrequencyField.BYTE_LENGTH;
        if (!numberOfMaturities.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfMaturitiesField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = valueType.encode(data, cursor);
        cursor = classValue.encode(data, cursor);
        cursor = maturity.encode(data, cursor);
        cursor = typeOfStrategy.encode(data, cursor);
        cursor = bid.encode(data, cursor);
        cursor = lastDateOperation.encode(data, cursor);
        cursor = maturityDate.encode(data, cursor);
        cursor = shortLegInstrumentIdentifier.encode(data, cursor);
        cursor = longLegInstrumentsId.encode(data, cursor);
        cursor = frequency.encode(data, cursor);
        cursor = numberOfMaturities.encode(data, cursor);
        if (buffer != null && buffer.length >= 74) {
            System.arraycopy(buffer, 54, data, cursor, 20); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 20, (byte) 0); // padding
        }
        cursor += 20;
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
            case "InstrumentNumber" -> Optional.of(instrumentNumber);
            case "ValueType" -> Optional.of(valueType);
            case "Class" -> Optional.of(classValue);
            case "Maturity" -> Optional.of(maturity);
            case "TypeOfStrategy" -> Optional.of(typeOfStrategy);
            case "Bid" -> Optional.of(bid);
            case "LastDateOperation" -> Optional.of(lastDateOperation);
            case "MaturityDate" -> Optional.of(maturityDate);
            case "ShortLegInstrumentIdentifier" -> Optional.of(shortLegInstrumentIdentifier);
            case "LongLegInstrumentsId" -> Optional.of(longLegInstrumentsId);
            case "Frequency" -> Optional.of(frequency);
            case "NumberOfMaturities" -> Optional.of(numberOfMaturities);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage message)) {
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
        if (!(other instanceof CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
