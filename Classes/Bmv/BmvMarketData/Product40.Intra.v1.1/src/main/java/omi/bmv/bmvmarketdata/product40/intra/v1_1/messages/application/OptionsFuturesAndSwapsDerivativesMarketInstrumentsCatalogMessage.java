package omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.BidField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.CfiCodeField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ClassField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ContractSizeField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.DailyMaturityField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ExercisePriceField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.KeyExercisePriceField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.LastDayOfOperationField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.MaturityDateField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.MaturityField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.OpenContractsField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.OptionTypeField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.PriorDaySettlementPriceField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ProductCodeField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ValueTypeField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.PrintOptions;

/**
 * Represents the OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage message from the Product40 protocol.
 *
 * <p>Options, futures and swaps derivatives market instruments catalog</p>
 */
public final class OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 113;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Options Futures And Swaps Derivatives Market Instruments Catalog Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 93, 20 };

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
     * Option type: "C" - Call "P" - Put
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * Warrant exercise price
     */
    private final ExercisePriceField exercisePrice = new ExercisePriceField();

    /**
     * Multiple bid price
     */
    private final BidField bid = new BidField();

    /**
     * Previous settlement price
     */
    private final PriorDaySettlementPriceField priorDaySettlementPrice = new PriorDaySettlementPriceField();

    /**
     * Date of last operation
     */
    private final LastDayOfOperationField lastDayOfOperation = new LastDayOfOperationField();

    /**
     * Maturity date
     */
    private final MaturityDateField maturityDate = new MaturityDateField();

    /**
     * Number of open contracts at prior closing day
     */
    private final OpenContractsField openContracts = new OpenContractsField();

    /**
     * Number of securities covered by an operated contract
     */
    private final ContractSizeField contractSize = new ContractSizeField();

    /**
     * CME Identification (Chicago Mercantile Exchange)
     */
    private final ProductCodeField productCode = new ProductCodeField();

    /**
     * 1-For daily maturity 0 - Not daily maturity
     */
    private final DailyMaturityField dailyMaturity = new DailyMaturityField();

    /**
     * Key Exercise Price
     */
    private final KeyExercisePriceField keyExercisePrice = new KeyExercisePriceField();

    /**
     * CFI Code
     */
    private final CfiCodeField cfiCode = new CfiCodeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, valueType, classValue, maturity, optionType, exercisePrice, bid, priorDaySettlementPrice, lastDayOfOperation, maturityDate, openContracts, contractSize, productCode, dailyMaturity, keyExercisePrice, cfiCode);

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
     * Option type: "C" - Call "P" - Put
     *
     * @return the OptionType field
     */
    public OptionTypeField optionType() {
        return optionType;
    }

    /**
     * Warrant exercise price
     *
     * @return the ExercisePrice field
     */
    public ExercisePriceField exercisePrice() {
        return exercisePrice;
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
     * Previous settlement price
     *
     * @return the PriorDaySettlementPrice field
     */
    public PriorDaySettlementPriceField priorDaySettlementPrice() {
        return priorDaySettlementPrice;
    }

    /**
     * Date of last operation
     *
     * @return the LastDayOfOperation field
     */
    public LastDayOfOperationField lastDayOfOperation() {
        return lastDayOfOperation;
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
     * Number of open contracts at prior closing day
     *
     * @return the OpenContracts field
     */
    public OpenContractsField openContracts() {
        return openContracts;
    }

    /**
     * Number of securities covered by an operated contract
     *
     * @return the ContractSize field
     */
    public ContractSizeField contractSize() {
        return contractSize;
    }

    /**
     * CME Identification (Chicago Mercantile Exchange)
     *
     * @return the ProductCode field
     */
    public ProductCodeField productCode() {
        return productCode;
    }

    /**
     * 1-For daily maturity 0 - Not daily maturity
     *
     * @return the DailyMaturity field
     */
    public DailyMaturityField dailyMaturity() {
        return dailyMaturity;
    }

    /**
     * Key Exercise Price
     *
     * @return the KeyExercisePrice field
     */
    public KeyExercisePriceField keyExercisePrice() {
        return keyExercisePrice;
    }

    /**
     * CFI Code
     *
     * @return the CfiCode field
     */
    public CfiCodeField cfiCode() {
        return cfiCode;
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
        if (!optionType.parse(data, cursor)) {
            return false;
        }
        cursor += OptionTypeField.BYTE_LENGTH;
        if (!exercisePrice.parse(data, cursor)) {
            return false;
        }
        cursor += ExercisePriceField.BYTE_LENGTH;
        if (!bid.parse(data, cursor)) {
            return false;
        }
        cursor += BidField.BYTE_LENGTH;
        if (!priorDaySettlementPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PriorDaySettlementPriceField.BYTE_LENGTH;
        if (!lastDayOfOperation.parse(data, cursor)) {
            return false;
        }
        cursor += LastDayOfOperationField.BYTE_LENGTH;
        if (!maturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateField.BYTE_LENGTH;
        if (!openContracts.parse(data, cursor)) {
            return false;
        }
        cursor += OpenContractsField.BYTE_LENGTH;
        if (!contractSize.parse(data, cursor)) {
            return false;
        }
        cursor += ContractSizeField.BYTE_LENGTH;
        if (!productCode.parse(data, cursor)) {
            return false;
        }
        cursor += ProductCodeField.BYTE_LENGTH;
        if (!dailyMaturity.parse(data, cursor)) {
            return false;
        }
        cursor += DailyMaturityField.BYTE_LENGTH;
        if (!keyExercisePrice.parse(data, cursor)) {
            return false;
        }
        cursor += KeyExercisePriceField.BYTE_LENGTH;
        if (!cfiCode.parse(data, cursor)) {
            return false;
        }
        cursor += CfiCodeField.BYTE_LENGTH;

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
        cursor = optionType.encode(data, cursor);
        cursor = exercisePrice.encode(data, cursor);
        cursor = bid.encode(data, cursor);
        cursor = priorDaySettlementPrice.encode(data, cursor);
        cursor = lastDayOfOperation.encode(data, cursor);
        cursor = maturityDate.encode(data, cursor);
        cursor = openContracts.encode(data, cursor);
        cursor = contractSize.encode(data, cursor);
        cursor = productCode.encode(data, cursor);
        cursor = dailyMaturity.encode(data, cursor);
        cursor = keyExercisePrice.encode(data, cursor);
        cursor = cfiCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 113) {
            System.arraycopy(buffer, 93, data, cursor, 20); // padding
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
            case "OptionType" -> Optional.of(optionType);
            case "ExercisePrice" -> Optional.of(exercisePrice);
            case "Bid" -> Optional.of(bid);
            case "PriorDaySettlementPrice" -> Optional.of(priorDaySettlementPrice);
            case "LastDayOfOperation" -> Optional.of(lastDayOfOperation);
            case "MaturityDate" -> Optional.of(maturityDate);
            case "OpenContracts" -> Optional.of(openContracts);
            case "ContractSize" -> Optional.of(contractSize);
            case "ProductCode" -> Optional.of(productCode);
            case "DailyMaturity" -> Optional.of(dailyMaturity);
            case "KeyExercisePrice" -> Optional.of(keyExercisePrice);
            case "CfiCode" -> Optional.of(cfiCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage message)) {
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
        if (!(other instanceof OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
