package omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.iex.iexoptions.marketdata.sbe.v1_04.fields.AskCustomerSizeField;
import omi.iex.iexoptions.marketdata.sbe.v1_04.fields.AskPriceField;
import omi.iex.iexoptions.marketdata.sbe.v1_04.fields.AskSizeField;
import omi.iex.iexoptions.marketdata.sbe.v1_04.fields.BidCustomerSizeField;
import omi.iex.iexoptions.marketdata.sbe.v1_04.fields.BidPriceField;
import omi.iex.iexoptions.marketdata.sbe.v1_04.fields.BidSizeField;
import omi.iex.iexoptions.marketdata.sbe.v1_04.fields.InstrumentIdField;
import omi.iex.iexoptions.marketdata.sbe.v1_04.fields.StatusStatusTypeField;
import omi.iex.iexoptions.marketdata.sbe.v1_04.fields.TimeField;
import omi.iex.iexoptions.marketdata.sbe.v1_04.types.Field;
import omi.iex.iexoptions.marketdata.sbe.v1_04.types.Message;
import omi.iex.iexoptions.marketdata.sbe.v1_04.types.PrintOptions;

/**
 * Represents the QuoteUpdateCustomerInterestMessage message from the MarketData protocol.
 *
 * <p>QuoteUpdateCustomerInterestMessage</p>
 */
public final class QuoteUpdateCustomerInterestMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Quote Update Customer Interest Message";

    /**
     * time
     */
    private final TimeField time = new TimeField();

    /**
     * instrumentId
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * bidSize
     */
    private final BidSizeField bidSize = new BidSizeField();

    /**
     * bidCustomerSize
     */
    private final BidCustomerSizeField bidCustomerSize = new BidCustomerSizeField();

    /**
     * bidPrice
     */
    private final BidPriceField bidPrice = new BidPriceField();

    /**
     * askSize
     */
    private final AskSizeField askSize = new AskSizeField();

    /**
     * askCustomerSize
     */
    private final AskCustomerSizeField askCustomerSize = new AskCustomerSizeField();

    /**
     * askPrice
     */
    private final AskPriceField askPrice = new AskPriceField();

    /**
     * status
     */
    private final StatusStatusTypeField statusStatusType = new StatusStatusTypeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(time, instrumentId, bidSize, bidCustomerSize, bidPrice, askSize, askCustomerSize, askPrice, statusStatusType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * time
     *
     * @return the Time field
     */
    public TimeField time() {
        return time;
    }

    /**
     * instrumentId
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * bidSize
     *
     * @return the BidSize field
     */
    public BidSizeField bidSize() {
        return bidSize;
    }

    /**
     * bidCustomerSize
     *
     * @return the BidCustomerSize field
     */
    public BidCustomerSizeField bidCustomerSize() {
        return bidCustomerSize;
    }

    /**
     * bidPrice
     *
     * @return the BidPrice field
     */
    public BidPriceField bidPrice() {
        return bidPrice;
    }

    /**
     * askSize
     *
     * @return the AskSize field
     */
    public AskSizeField askSize() {
        return askSize;
    }

    /**
     * askCustomerSize
     *
     * @return the AskCustomerSize field
     */
    public AskCustomerSizeField askCustomerSize() {
        return askCustomerSize;
    }

    /**
     * askPrice
     *
     * @return the AskPrice field
     */
    public AskPriceField askPrice() {
        return askPrice;
    }

    /**
     * status
     *
     * @return the StatusStatusType field
     */
    public StatusStatusTypeField statusStatusType() {
        return statusStatusType;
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
        return Optional.ofNullable(time.value());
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
        if (!time.parse(data, cursor)) {
            return false;
        }
        cursor += TimeField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!bidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeField.BYTE_LENGTH;
        if (!bidCustomerSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidCustomerSizeField.BYTE_LENGTH;
        if (!bidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceField.BYTE_LENGTH;
        if (!askSize.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeField.BYTE_LENGTH;
        if (!askCustomerSize.parse(data, cursor)) {
            return false;
        }
        cursor += AskCustomerSizeField.BYTE_LENGTH;
        if (!askPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceField.BYTE_LENGTH;
        return statusStatusType.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = time.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = bidSize.encode(data, cursor);
        cursor = bidCustomerSize.encode(data, cursor);
        cursor = bidPrice.encode(data, cursor);
        cursor = askSize.encode(data, cursor);
        cursor = askCustomerSize.encode(data, cursor);
        cursor = askPrice.encode(data, cursor);
        cursor = statusStatusType.encode(data, cursor);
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
            case "Time" -> Optional.of(time);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "BidSize" -> Optional.of(bidSize);
            case "BidCustomerSize" -> Optional.of(bidCustomerSize);
            case "BidPrice" -> Optional.of(bidPrice);
            case "AskSize" -> Optional.of(askSize);
            case "AskCustomerSize" -> Optional.of(askCustomerSize);
            case "AskPrice" -> Optional.of(askPrice);
            case "StatusStatusType" -> Optional.of(statusStatusType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof QuoteUpdateCustomerInterestMessage message)) {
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
        if (!(other instanceof QuoteUpdateCustomerInterestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
