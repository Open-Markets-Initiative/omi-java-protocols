package omi.bmv.bmvmarketdata.product29.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.DepthAsk10LField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.DepthAskField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.DepthBid10LField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.DepthBidField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.IndicesField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.MarketField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.OriginField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.SectorField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.VwpAsk10LField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.VwpAskField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.VwpBid10LField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.fields.VwpBidField;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.types.PrintOptions;

/**
 * Represents the TradingSniperMessage message from the Product29 protocol.
 *
 * <p>Quotes composition analysis, full and first ten depth levels</p>
 */
public final class TradingSniperMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 73;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trading Sniper Message";

    /**
     * M-BMV I-BIVA
     */
    private final OriginField origin = new OriginField();

    /**
     * Total volume of bid’s full depth
     */
    private final DepthBidField depthBid = new DepthBidField();

    /**
     * Total volume of ask’s full depth
     */
    private final DepthAskField depthAsk = new DepthAskField();

    /**
     * Total volume of bid’s first 10 levels
     */
    private final DepthBid10LField depthBid10L = new DepthBid10LField();

    /**
     * Total volume of ask’s first 10 levels
     */
    private final DepthAsk10LField depthAsk10L = new DepthAsk10LField();

    /**
     * Bid’s first 10 levels volume weighted price
     */
    private final VwpBid10LField vwpBid10L = new VwpBid10LField();

    /**
     * Ask’s first 10 levels volume weighted price
     */
    private final VwpAsk10LField vwpAsk10L = new VwpAsk10LField();

    /**
     * Full bid’s depth volume weighted price
     */
    private final VwpBidField vwpBid = new VwpBidField();

    /**
     * Full ask’s depth volume weighted price
     */
    private final VwpAskField vwpAsk = new VwpAskField();

    /**
     * L-Local / G-Global / T-ETF’s / F-REIT’s
     */
    private final MarketField market = new MarketField();

    /**
     * See Industry Classification on the Connections and Appendix document
     */
    private final SectorField sector = new SectorField();

    /**
     * Sole code throughout the life on the instrument
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * See Indices Samples Catalog on the Connections and Appendix document
     */
    private final IndicesField indices = new IndicesField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(origin, depthBid, depthAsk, depthBid10L, depthAsk10L, vwpBid10L, vwpAsk10L, vwpBid, vwpAsk, market, sector, instrumentNumber, indices);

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
     * Total volume of bid’s full depth
     *
     * @return the DepthBid field
     */
    public DepthBidField depthBid() {
        return depthBid;
    }

    /**
     * Total volume of ask’s full depth
     *
     * @return the DepthAsk field
     */
    public DepthAskField depthAsk() {
        return depthAsk;
    }

    /**
     * Total volume of bid’s first 10 levels
     *
     * @return the DepthBid10L field
     */
    public DepthBid10LField depthBid10L() {
        return depthBid10L;
    }

    /**
     * Total volume of ask’s first 10 levels
     *
     * @return the DepthAsk10L field
     */
    public DepthAsk10LField depthAsk10L() {
        return depthAsk10L;
    }

    /**
     * Bid’s first 10 levels volume weighted price
     *
     * @return the VwpBid10L field
     */
    public VwpBid10LField vwpBid10L() {
        return vwpBid10L;
    }

    /**
     * Ask’s first 10 levels volume weighted price
     *
     * @return the VwpAsk10L field
     */
    public VwpAsk10LField vwpAsk10L() {
        return vwpAsk10L;
    }

    /**
     * Full bid’s depth volume weighted price
     *
     * @return the VwpBid field
     */
    public VwpBidField vwpBid() {
        return vwpBid;
    }

    /**
     * Full ask’s depth volume weighted price
     *
     * @return the VwpAsk field
     */
    public VwpAskField vwpAsk() {
        return vwpAsk;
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
     * Sole code throughout the life on the instrument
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
        if (!depthBid.parse(data, cursor)) {
            return false;
        }
        cursor += DepthBidField.BYTE_LENGTH;
        if (!depthAsk.parse(data, cursor)) {
            return false;
        }
        cursor += DepthAskField.BYTE_LENGTH;
        if (!depthBid10L.parse(data, cursor)) {
            return false;
        }
        cursor += DepthBid10LField.BYTE_LENGTH;
        if (!depthAsk10L.parse(data, cursor)) {
            return false;
        }
        cursor += DepthAsk10LField.BYTE_LENGTH;
        if (!vwpBid10L.parse(data, cursor)) {
            return false;
        }
        cursor += VwpBid10LField.BYTE_LENGTH;
        if (!vwpAsk10L.parse(data, cursor)) {
            return false;
        }
        cursor += VwpAsk10LField.BYTE_LENGTH;
        if (!vwpBid.parse(data, cursor)) {
            return false;
        }
        cursor += VwpBidField.BYTE_LENGTH;
        if (!vwpAsk.parse(data, cursor)) {
            return false;
        }
        cursor += VwpAskField.BYTE_LENGTH;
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
        cursor = depthBid.encode(data, cursor);
        cursor = depthAsk.encode(data, cursor);
        cursor = depthBid10L.encode(data, cursor);
        cursor = depthAsk10L.encode(data, cursor);
        cursor = vwpBid10L.encode(data, cursor);
        cursor = vwpAsk10L.encode(data, cursor);
        cursor = vwpBid.encode(data, cursor);
        cursor = vwpAsk.encode(data, cursor);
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
            case "DepthBid" -> Optional.of(depthBid);
            case "DepthAsk" -> Optional.of(depthAsk);
            case "DepthBid10L" -> Optional.of(depthBid10L);
            case "DepthAsk10L" -> Optional.of(depthAsk10L);
            case "VwpBid10L" -> Optional.of(vwpBid10L);
            case "VwpAsk10L" -> Optional.of(vwpAsk10L);
            case "VwpBid" -> Optional.of(vwpBid);
            case "VwpAsk" -> Optional.of(vwpAsk);
            case "Market" -> Optional.of(market);
            case "Sector" -> Optional.of(sector);
            case "InstrumentNumber" -> Optional.of(instrumentNumber);
            case "Indices" -> Optional.of(indices);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradingSniperMessage message)) {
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
        if (!(other instanceof TradingSniperMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
