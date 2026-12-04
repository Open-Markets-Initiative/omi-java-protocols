package omi.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexsecurities.standardretrans.omd.v1_46.fields.AggregateQuantityField;
import omi.hkex.hkexsecurities.standardretrans.omd.v1_46.fields.PriceField;
import omi.hkex.hkexsecurities.standardretrans.omd.v1_46.fields.SecurityCodeField;
import omi.hkex.hkexsecurities.standardretrans.omd.v1_46.fields.TickerIdField;
import omi.hkex.hkexsecurities.standardretrans.omd.v1_46.fields.TradeTimeField;
import omi.hkex.hkexsecurities.standardretrans.omd.v1_46.fields.TrdCancelFlagField;
import omi.hkex.hkexsecurities.standardretrans.omd.v1_46.fields.TrdTypeField;
import omi.hkex.hkexsecurities.standardretrans.omd.v1_46.types.Field;
import omi.hkex.hkexsecurities.standardretrans.omd.v1_46.types.Message;
import omi.hkex.hkexsecurities.standardretrans.omd.v1_46.types.PrintOptions;

/**
 * Represents the TradeTickerMessage message from the StandardRetrans protocol.
 *
 * <p>The Trade Ticker is an aggregation of several trades into one message, combining quantities of subsequent trades made on a given instrument at a given fixed price.</p>
 */
public final class TradeTickerMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Ticker Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 31, 1 };

    /**
     * Uniquely identifies a security available for trading.
     */
    private final SecurityCodeField securityCode = new SecurityCodeField();

    /**
     * Unique identifier per security for each trade ticker generated. Starting from 1, incrementing by 1.
     */
    private final TickerIdField tickerId = new TickerIdField();

    /**
     * IEP. 3 implied decimal places. Value is 0 if IEP is not available.
     */
    private final PriceField price = new PriceField();

    /**
     * IEV.
     */
    private final AggregateQuantityField aggregateQuantity = new AggregateQuantityField();

    /**
     * Time of trade. Nanoseconds since Unix epoch UTC. Precision to microsecond. Not applicable when TrdCancelFlag=Y.
     */
    private final TradeTimeField tradeTime = new TradeTimeField();

    /**
     * Public trade type. Not applicable when TrdCancelFlag=Y.
     */
    private final TrdTypeField trdType = new TrdTypeField();

    /**
     * Indicates that a trade covered in the original Trade Ticker has been cancelled.
     */
    private final TrdCancelFlagField trdCancelFlag = new TrdCancelFlagField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(securityCode, tickerId, price, aggregateQuantity, tradeTime, trdType, trdCancelFlag);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Uniquely identifies a security available for trading.
     *
     * @return the SecurityCode field
     */
    public SecurityCodeField securityCode() {
        return securityCode;
    }

    /**
     * Unique identifier per security for each trade ticker generated. Starting from 1, incrementing by 1.
     *
     * @return the TickerId field
     */
    public TickerIdField tickerId() {
        return tickerId;
    }

    /**
     * IEP. 3 implied decimal places. Value is 0 if IEP is not available.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * IEV.
     *
     * @return the AggregateQuantity field
     */
    public AggregateQuantityField aggregateQuantity() {
        return aggregateQuantity;
    }

    /**
     * Time of trade. Nanoseconds since Unix epoch UTC. Precision to microsecond. Not applicable when TrdCancelFlag=Y.
     *
     * @return the TradeTime field
     */
    public TradeTimeField tradeTime() {
        return tradeTime;
    }

    /**
     * Public trade type. Not applicable when TrdCancelFlag=Y.
     *
     * @return the TrdType field
     */
    public TrdTypeField trdType() {
        return trdType;
    }

    /**
     * Indicates that a trade covered in the original Trade Ticker has been cancelled.
     *
     * @return the TrdCancelFlag field
     */
    public TrdCancelFlagField trdCancelFlag() {
        return trdCancelFlag;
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
        return Optional.ofNullable(tradeTime.value());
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
        if (!securityCode.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityCodeField.BYTE_LENGTH;
        if (!tickerId.parse(data, cursor)) {
            return false;
        }
        cursor += TickerIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!aggregateQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AggregateQuantityField.BYTE_LENGTH;
        if (!tradeTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTimeField.BYTE_LENGTH;
        if (!trdType.parse(data, cursor)) {
            return false;
        }
        cursor += TrdTypeField.BYTE_LENGTH;
        if (!trdCancelFlag.parse(data, cursor)) {
            return false;
        }
        cursor += TrdCancelFlagField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = securityCode.encode(data, cursor);
        cursor = tickerId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = aggregateQuantity.encode(data, cursor);
        cursor = tradeTime.encode(data, cursor);
        cursor = trdType.encode(data, cursor);
        cursor = trdCancelFlag.encode(data, cursor);
        if (buffer != null && buffer.length >= 32) {
            System.arraycopy(buffer, 31, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
            case "SecurityCode" -> Optional.of(securityCode);
            case "TickerId" -> Optional.of(tickerId);
            case "Price" -> Optional.of(price);
            case "AggregateQuantity" -> Optional.of(aggregateQuantity);
            case "TradeTime" -> Optional.of(tradeTime);
            case "TrdType" -> Optional.of(trdType);
            case "TrdCancelFlag" -> Optional.of(trdCancelFlag);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeTickerMessage message)) {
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
        if (!(other instanceof TradeTickerMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
