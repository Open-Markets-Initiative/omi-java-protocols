package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.ClosingOnlyIndicatorField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.ContractMultiplierField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.MaturityDateField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.OccSymbolRootField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.PutOrCallField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.SeriesIndexField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.SeriesTypeField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.StrikePriceField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.SymbolIdField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.TransactTimeField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.types.Field;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.types.Message;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.types.PrintOptions;

/**
 * Represents the SeriesReferenceDataMessage message from the BinaryGateway protocol.
 *
 * <p>Publishes reference data for each options series, including series index and symbology required for order entry</p>
 */
public final class SeriesReferenceDataMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Series Reference Data Message";

    /**
     * Exchange application time
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * Options series index used for order entry
     */
    private final SeriesIndexField seriesIndex = new SeriesIndexField();

    /**
     * Identifier of the security; both sides of a cross must match
     */
    private final SymbolIdField symbolId = new SymbolIdField();

    /**
     * OCC root symbol for the option series
     */
    private final OccSymbolRootField occSymbolRoot = new OccSymbolRootField();

    /**
     * Indicates whether the option is a put or a call
     */
    private final PutOrCallField putOrCall = new PutOrCallField();

    /**
     * Strike price of the option series
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Maturity date of the option in YYYYMMDD format
     */
    private final MaturityDateField maturityDate = new MaturityDateField();

    /**
     * Number of underlying shares per option contract
     */
    private final ContractMultiplierField contractMultiplier = new ContractMultiplierField();

    /**
     * Indicates whether the series is standard or another type
     */
    private final SeriesTypeField seriesType = new SeriesTypeField();

    /**
     * Indicates whether the series is closing-only
     */
    private final ClosingOnlyIndicatorField closingOnlyIndicator = new ClosingOnlyIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTime, seriesIndex, symbolId, occSymbolRoot, putOrCall, strikePrice, maturityDate, contractMultiplier, seriesType, closingOnlyIndicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Exchange application time
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * Options series index used for order entry
     *
     * @return the SeriesIndex field
     */
    public SeriesIndexField seriesIndex() {
        return seriesIndex;
    }

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the SymbolId field
     */
    public SymbolIdField symbolId() {
        return symbolId;
    }

    /**
     * OCC root symbol for the option series
     *
     * @return the OccSymbolRoot field
     */
    public OccSymbolRootField occSymbolRoot() {
        return occSymbolRoot;
    }

    /**
     * Indicates whether the option is a put or a call
     *
     * @return the PutOrCall field
     */
    public PutOrCallField putOrCall() {
        return putOrCall;
    }

    /**
     * Strike price of the option series
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Maturity date of the option in YYYYMMDD format
     *
     * @return the MaturityDate field
     */
    public MaturityDateField maturityDate() {
        return maturityDate;
    }

    /**
     * Number of underlying shares per option contract
     *
     * @return the ContractMultiplier field
     */
    public ContractMultiplierField contractMultiplier() {
        return contractMultiplier;
    }

    /**
     * Indicates whether the series is standard or another type
     *
     * @return the SeriesType field
     */
    public SeriesTypeField seriesType() {
        return seriesType;
    }

    /**
     * Indicates whether the series is closing-only
     *
     * @return the ClosingOnlyIndicator field
     */
    public ClosingOnlyIndicatorField closingOnlyIndicator() {
        return closingOnlyIndicator;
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
        return Optional.ofNullable(transactTime.value());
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
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!seriesIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesIndexField.BYTE_LENGTH;
        if (!symbolId.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIdField.BYTE_LENGTH;
        if (!occSymbolRoot.parse(data, cursor)) {
            return false;
        }
        cursor += OccSymbolRootField.BYTE_LENGTH;
        if (!putOrCall.parse(data, cursor)) {
            return false;
        }
        cursor += PutOrCallField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!maturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateField.BYTE_LENGTH;
        if (!contractMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += ContractMultiplierField.BYTE_LENGTH;
        if (!seriesType.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesTypeField.BYTE_LENGTH;
        return closingOnlyIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = transactTime.encode(data, cursor);
        cursor = seriesIndex.encode(data, cursor);
        cursor = symbolId.encode(data, cursor);
        cursor = occSymbolRoot.encode(data, cursor);
        cursor = putOrCall.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = maturityDate.encode(data, cursor);
        cursor = contractMultiplier.encode(data, cursor);
        cursor = seriesType.encode(data, cursor);
        cursor = closingOnlyIndicator.encode(data, cursor);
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
            case "TransactTime" -> Optional.of(transactTime);
            case "SeriesIndex" -> Optional.of(seriesIndex);
            case "SymbolId" -> Optional.of(symbolId);
            case "OccSymbolRoot" -> Optional.of(occSymbolRoot);
            case "PutOrCall" -> Optional.of(putOrCall);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "MaturityDate" -> Optional.of(maturityDate);
            case "ContractMultiplier" -> Optional.of(contractMultiplier);
            case "SeriesType" -> Optional.of(seriesType);
            case "ClosingOnlyIndicator" -> Optional.of(closingOnlyIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SeriesReferenceDataMessage message)) {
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
        if (!(other instanceof SeriesReferenceDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
