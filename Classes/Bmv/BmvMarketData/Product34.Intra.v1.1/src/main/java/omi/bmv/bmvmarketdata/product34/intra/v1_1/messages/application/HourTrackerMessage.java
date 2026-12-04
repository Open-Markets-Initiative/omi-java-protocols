package omi.bmv.bmvmarketdata.product34.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.AverageTradedValueField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.AverageVolumeField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.IndicesField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.MarketField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.OriginField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.SectorField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.SpreadBasisPointsField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.SpreadMxnField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.TradedValueField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.TradesField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.VolumeField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.types.PrintOptions;

/**
 * Represents the HourTrackerMessage message from the Product34 protocol.
 *
 * <p>Trading performance evolution per hour.</p>
 */
public final class HourTrackerMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Hour Tracker Message";

    /**
     * M-BMV I-BIVA
     */
    private final OriginField origin = new OriginField();

    /**
     * Total number of trades
     */
    private final TradesField trades = new TradesField();

    /**
     * Volume sum
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Traded value sum
     */
    private final TradedValueField tradedValue = new TradedValueField();

    /**
     * Spread expressed in monetary units (MXN)
     */
    private final SpreadMxnField spreadMxn = new SpreadMxnField();

    /**
     * Spread expressed in basis points
     */
    private final SpreadBasisPointsField spreadBasisPoints = new SpreadBasisPointsField();

    /**
     * Average volume per trade
     */
    private final AverageVolumeField averageVolume = new AverageVolumeField();

    /**
     * Average traded value per trade
     */
    private final AverageTradedValueField averageTradedValue = new AverageTradedValueField();

    /**
     * L-Local / G-Global / T-ETF’s / F-REIT’s
     */
    private final MarketField market = new MarketField();

    /**
     * See Industry Classification on the Connections and Appendix document
     */
    private final SectorField sector = new SectorField();

    /**
     * Unique code during instruments life
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * See Indices Samples Catalog on the Connections and Appendix document
     */
    private final IndicesField indices = new IndicesField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(origin, trades, volume, tradedValue, spreadMxn, spreadBasisPoints, averageVolume, averageTradedValue, market, sector, instrumentNumber, indices);

    private byte[] buffer;

    private boolean decoded;

    /**
     * M-BMV I-BIVA
     *
     * @return the Origin field
     */
    public OriginField origin() {
        return origin;
    }

    /**
     * Total number of trades
     *
     * @return the Trades field
     */
    public TradesField trades() {
        return trades;
    }

    /**
     * Volume sum
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Traded value sum
     *
     * @return the TradedValue field
     */
    public TradedValueField tradedValue() {
        return tradedValue;
    }

    /**
     * Spread expressed in monetary units (MXN)
     *
     * @return the SpreadMxn field
     */
    public SpreadMxnField spreadMxn() {
        return spreadMxn;
    }

    /**
     * Spread expressed in basis points
     *
     * @return the SpreadBasisPoints field
     */
    public SpreadBasisPointsField spreadBasisPoints() {
        return spreadBasisPoints;
    }

    /**
     * Average volume per trade
     *
     * @return the AverageVolume field
     */
    public AverageVolumeField averageVolume() {
        return averageVolume;
    }

    /**
     * Average traded value per trade
     *
     * @return the AverageTradedValue field
     */
    public AverageTradedValueField averageTradedValue() {
        return averageTradedValue;
    }

    /**
     * L-Local / G-Global / T-ETF’s / F-REIT’s
     *
     * @return the Market field
     */
    public MarketField market() {
        return market;
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the Sector field
     */
    public SectorField sector() {
        return sector;
    }

    /**
     * Unique code during instruments life
     *
     * @return the InstrumentNumber field
     */
    public InstrumentNumberField instrumentNumber() {
        return instrumentNumber;
    }

    /**
     * See Indices Samples Catalog on the Connections and Appendix document
     *
     * @return the Indices field
     */
    public IndicesField indices() {
        return indices;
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
        if (!origin.parse(data, cursor)) {
            return false;
        }
        cursor += OriginField.BYTE_LENGTH;
        if (!trades.parse(data, cursor)) {
            return false;
        }
        cursor += TradesField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!tradedValue.parse(data, cursor)) {
            return false;
        }
        cursor += TradedValueField.BYTE_LENGTH;
        if (!spreadMxn.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadMxnField.BYTE_LENGTH;
        if (!spreadBasisPoints.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadBasisPointsField.BYTE_LENGTH;
        if (!averageVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AverageVolumeField.BYTE_LENGTH;
        if (!averageTradedValue.parse(data, cursor)) {
            return false;
        }
        cursor += AverageTradedValueField.BYTE_LENGTH;
        if (!market.parse(data, cursor)) {
            return false;
        }
        cursor += MarketField.BYTE_LENGTH;
        if (!sector.parse(data, cursor)) {
            return false;
        }
        cursor += SectorField.BYTE_LENGTH;
        if (!instrumentNumber.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNumberField.BYTE_LENGTH;
        return indices.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = origin.encode(data, cursor);
        cursor = trades.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = tradedValue.encode(data, cursor);
        cursor = spreadMxn.encode(data, cursor);
        cursor = spreadBasisPoints.encode(data, cursor);
        cursor = averageVolume.encode(data, cursor);
        cursor = averageTradedValue.encode(data, cursor);
        cursor = market.encode(data, cursor);
        cursor = sector.encode(data, cursor);
        cursor = instrumentNumber.encode(data, cursor);
        cursor = indices.encode(data, cursor);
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
            case "Origin" -> Optional.of(origin);
            case "Trades" -> Optional.of(trades);
            case "Volume" -> Optional.of(volume);
            case "TradedValue" -> Optional.of(tradedValue);
            case "SpreadMxn" -> Optional.of(spreadMxn);
            case "SpreadBasisPoints" -> Optional.of(spreadBasisPoints);
            case "AverageVolume" -> Optional.of(averageVolume);
            case "AverageTradedValue" -> Optional.of(averageTradedValue);
            case "Market" -> Optional.of(market);
            case "Sector" -> Optional.of(sector);
            case "InstrumentNumber" -> Optional.of(instrumentNumber);
            case "Indices" -> Optional.of(indices);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof HourTrackerMessage message)) {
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
        if (!(other instanceof HourTrackerMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
