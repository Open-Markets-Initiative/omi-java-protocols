package omi.bmv.bmvmarketdata.product34.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.IndicesField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.MarketField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.MessagesAskField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.MessagesBidField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.MessagesCanceledField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.MessagesField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.MessagesModifiedField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.OriginField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.RatioField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.SectorField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.fields.TradesField;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.types.PrintOptions;

/**
 * Represents the MessageRatioMessage message from the Product34 protocol.
 *
 * <p>Message to trade ratio conversion.</p>
 */
public final class MessageRatioMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Message Ratio Message";

    /**
     * M-BMV I-BIVA
     */
    private final OriginField origin = new OriginField();

    /**
     * Number of messages received
     */
    private final MessagesField messages = new MessagesField();

    /**
     * Bid quotes messages received
     */
    private final MessagesBidField messagesBid = new MessagesBidField();

    /**
     * Ask quotes messages received
     */
    private final MessagesAskField messagesAsk = new MessagesAskField();

    /**
     * Number of modified messages
     */
    private final MessagesModifiedField messagesModified = new MessagesModifiedField();

    /**
     * Number of canceled messages
     */
    private final MessagesCanceledField messagesCanceled = new MessagesCanceledField();

    /**
     * Total number of trades
     */
    private final TradesField trades = new TradesField();

    /**
     * Message to trade conversion ratio
     */
    private final RatioField ratio = new RatioField();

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
    private final List<Field> fields = List.of(origin, messages, messagesBid, messagesAsk, messagesModified, messagesCanceled, trades, ratio, market, sector, instrumentNumber, indices);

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
     * Number of messages received
     *
     * @return the Messages field
     */
    public MessagesField messages() {
        return messages;
    }

    /**
     * Bid quotes messages received
     *
     * @return the MessagesBid field
     */
    public MessagesBidField messagesBid() {
        return messagesBid;
    }

    /**
     * Ask quotes messages received
     *
     * @return the MessagesAsk field
     */
    public MessagesAskField messagesAsk() {
        return messagesAsk;
    }

    /**
     * Number of modified messages
     *
     * @return the MessagesModified field
     */
    public MessagesModifiedField messagesModified() {
        return messagesModified;
    }

    /**
     * Number of canceled messages
     *
     * @return the MessagesCanceled field
     */
    public MessagesCanceledField messagesCanceled() {
        return messagesCanceled;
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
     * Message to trade conversion ratio
     *
     * @return the Ratio field
     */
    public RatioField ratio() {
        return ratio;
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
        if (!messages.parse(data, cursor)) {
            return false;
        }
        cursor += MessagesField.BYTE_LENGTH;
        if (!messagesBid.parse(data, cursor)) {
            return false;
        }
        cursor += MessagesBidField.BYTE_LENGTH;
        if (!messagesAsk.parse(data, cursor)) {
            return false;
        }
        cursor += MessagesAskField.BYTE_LENGTH;
        if (!messagesModified.parse(data, cursor)) {
            return false;
        }
        cursor += MessagesModifiedField.BYTE_LENGTH;
        if (!messagesCanceled.parse(data, cursor)) {
            return false;
        }
        cursor += MessagesCanceledField.BYTE_LENGTH;
        if (!trades.parse(data, cursor)) {
            return false;
        }
        cursor += TradesField.BYTE_LENGTH;
        if (!ratio.parse(data, cursor)) {
            return false;
        }
        cursor += RatioField.BYTE_LENGTH;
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
        cursor = messages.encode(data, cursor);
        cursor = messagesBid.encode(data, cursor);
        cursor = messagesAsk.encode(data, cursor);
        cursor = messagesModified.encode(data, cursor);
        cursor = messagesCanceled.encode(data, cursor);
        cursor = trades.encode(data, cursor);
        cursor = ratio.encode(data, cursor);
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
            case "Messages" -> Optional.of(messages);
            case "MessagesBid" -> Optional.of(messagesBid);
            case "MessagesAsk" -> Optional.of(messagesAsk);
            case "MessagesModified" -> Optional.of(messagesModified);
            case "MessagesCanceled" -> Optional.of(messagesCanceled);
            case "Trades" -> Optional.of(trades);
            case "Ratio" -> Optional.of(ratio);
            case "Market" -> Optional.of(market);
            case "Sector" -> Optional.of(sector);
            case "InstrumentNumber" -> Optional.of(instrumentNumber);
            case "Indices" -> Optional.of(indices);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MessageRatioMessage message)) {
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
        if (!(other instanceof MessageRatioMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
