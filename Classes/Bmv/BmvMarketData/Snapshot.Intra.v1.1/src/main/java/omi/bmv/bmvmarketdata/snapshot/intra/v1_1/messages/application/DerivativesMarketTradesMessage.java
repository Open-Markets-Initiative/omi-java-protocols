package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.AmountField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ConcertationTypeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.LegTypeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.OperationTypeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ParentTradeNumberField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.PriceRateField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TradeNumberField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TradeTimeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.VolumeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.PrintOptions;

/**
 * Represents the DerivativesMarketTradesMessage message from the Snapshot protocol.
 *
 * <p>Contains information on any MexDer accepted transaction.</p>
 */
public final class DerivativesMarketTradesMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Derivatives Market Trades Message";

    /**
     * Always zero
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * Time the operation was carried out
     */
    private final TradeTimeField tradeTime = new TradeTimeField();

    /**
     * Traded stocks
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Operation registry price
     */
    private final PriceRateField priceRate = new PriceRateField();

    /**
     * See the table of Concertation Type Catalog on the Connections and Appendix document
     */
    private final ConcertationTypeField concertationType = new ConcertationTypeField();

    /**
     * Stamp number by instrument
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * See the table of Type of Operation Catalog on the Connections and Appendix document
     */
    private final OperationTypeField operationType = new OperationTypeField();

    /**
     * Amount
     */
    private final AmountField amount = new AmountField();

    /**
     * Will only contain a value if and only if is about a strategy leg.
     */
    private final ParentTradeNumberField parentTradeNumber = new ParentTradeNumberField();

    /**
     * L-Long leg C-Short leg X-Forwards chain leg P-Indicates if its parent strategy ""-Fact not generated from a strategy
     */
    private final LegTypeField legType = new LegTypeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, tradeTime, volume, priceRate, concertationType, tradeNumber, operationType, amount, parentTradeNumber, legType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Always zero
     *
     * @return the InstrumentNumber field
     */
    public InstrumentNumberField instrumentNumber() {
        return instrumentNumber;
    }

    /**
     * Time the operation was carried out
     *
     * @return the TradeTime field
     */
    public TradeTimeField tradeTime() {
        return tradeTime;
    }

    /**
     * Traded stocks
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Operation registry price
     *
     * @return the PriceRate field
     */
    public PriceRateField priceRate() {
        return priceRate;
    }

    /**
     * See the table of Concertation Type Catalog on the Connections and Appendix document
     *
     * @return the ConcertationType field
     */
    public ConcertationTypeField concertationType() {
        return concertationType;
    }

    /**
     * Stamp number by instrument
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * See the table of Type of Operation Catalog on the Connections and Appendix document
     *
     * @return the OperationType field
     */
    public OperationTypeField operationType() {
        return operationType;
    }

    /**
     * Amount
     *
     * @return the Amount field
     */
    public AmountField amount() {
        return amount;
    }

    /**
     * Will only contain a value if and only if is about a strategy leg.
     *
     * @return the ParentTradeNumber field
     */
    public ParentTradeNumberField parentTradeNumber() {
        return parentTradeNumber;
    }

    /**
     * L-Long leg C-Short leg X-Forwards chain leg P-Indicates if its parent strategy ""-Fact not generated from a strategy
     *
     * @return the LegType field
     */
    public LegTypeField legType() {
        return legType;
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
        if (!instrumentNumber.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNumberField.BYTE_LENGTH;
        if (!tradeTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTimeField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!priceRate.parse(data, cursor)) {
            return false;
        }
        cursor += PriceRateField.BYTE_LENGTH;
        if (!concertationType.parse(data, cursor)) {
            return false;
        }
        cursor += ConcertationTypeField.BYTE_LENGTH;
        if (!tradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeNumberField.BYTE_LENGTH;
        if (!operationType.parse(data, cursor)) {
            return false;
        }
        cursor += OperationTypeField.BYTE_LENGTH;
        if (!amount.parse(data, cursor)) {
            return false;
        }
        cursor += AmountField.BYTE_LENGTH;
        if (!parentTradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ParentTradeNumberField.BYTE_LENGTH;
        return legType.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = tradeTime.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = priceRate.encode(data, cursor);
        cursor = concertationType.encode(data, cursor);
        cursor = tradeNumber.encode(data, cursor);
        cursor = operationType.encode(data, cursor);
        cursor = amount.encode(data, cursor);
        cursor = parentTradeNumber.encode(data, cursor);
        cursor = legType.encode(data, cursor);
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
            case "TradeTime" -> Optional.of(tradeTime);
            case "Volume" -> Optional.of(volume);
            case "PriceRate" -> Optional.of(priceRate);
            case "ConcertationType" -> Optional.of(concertationType);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "OperationType" -> Optional.of(operationType);
            case "Amount" -> Optional.of(amount);
            case "ParentTradeNumber" -> Optional.of(parentTradeNumber);
            case "LegType" -> Optional.of(legType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DerivativesMarketTradesMessage message)) {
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
        if (!(other instanceof DerivativesMarketTradesMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
