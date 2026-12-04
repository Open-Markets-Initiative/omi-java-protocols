package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.ErrorNumberField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.InformationOrErrorIndicatorField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.MarketNumberIField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.MarketShardNumberIField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.MessageP;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Field;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.PrintOptions;

/**
 * Represents the ExchangeAnnouncementsMessage message from the MarketData protocol.
 *
 * <p>Error and information messages.</p>
 */
public final class ExchangeAnnouncementsMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '}';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 263;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Exchange Announcements Message";

    /**
     * Indicates the market number on which an announcement was generated.
     */
    private final MarketNumberIField marketNumberI = new MarketNumberIField();

    /**
     * Indicates the market shard number on which you would like to re-request data from.
     */
    private final MarketShardNumberIField marketShardNumberI = new MarketShardNumberIField();

    /**
     * This is the error number of the associated error message.
     */
    private final ErrorNumberField errorNumber = new ErrorNumberField();

    /**
     * 0 - information message, 1 - error message.
     */
    private final InformationOrErrorIndicatorField informationOrErrorIndicator = new InformationOrErrorIndicatorField();

    /**
     * A Description of the error.
     */
    private final MessageP messageP = new MessageP();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(marketNumberI), List.<Field>of(marketShardNumberI), List.<Field>of(errorNumber), List.<Field>of(informationOrErrorIndicator), messageP.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Indicates the market number on which an announcement was generated.
     *
     * @return the MarketNumberI field
     */
    public MarketNumberIField marketNumberI() {
        return marketNumberI;
    }

    /**
     * Indicates the market shard number on which you would like to re-request data from.
     *
     * @return the MarketShardNumberI field
     */
    public MarketShardNumberIField marketShardNumberI() {
        return marketShardNumberI;
    }

    /**
     * This is the error number of the associated error message.
     *
     * @return the ErrorNumber field
     */
    public ErrorNumberField errorNumber() {
        return errorNumber;
    }

    /**
     * 0 - information message, 1 - error message.
     *
     * @return the InformationOrErrorIndicator field
     */
    public InformationOrErrorIndicatorField informationOrErrorIndicator() {
        return informationOrErrorIndicator;
    }

    /**
     * A Description of the error.
     *
     * @return the MessageP record
     */
    public MessageP messageP() {
        return messageP;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!marketNumberI.parse(data, cursor)) {
            return false;
        }
        cursor += MarketNumberIField.BYTE_LENGTH;
        if (!marketShardNumberI.parse(data, cursor)) {
            return false;
        }
        cursor += MarketShardNumberIField.BYTE_LENGTH;
        if (!errorNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ErrorNumberField.BYTE_LENGTH;
        if (!informationOrErrorIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += InformationOrErrorIndicatorField.BYTE_LENGTH;
        return messageP.parseFrom(data, cursor, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = marketNumberI.encode(data, cursor);
        cursor = marketShardNumberI.encode(data, cursor);
        cursor = errorNumber.encode(data, cursor);
        cursor = informationOrErrorIndicator.encode(data, cursor);
        cursor = messageP.encode(data, cursor);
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
        messageP.clear();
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
            case "MarketNumberI" -> Optional.of(marketNumberI);
            case "MarketShardNumberI" -> Optional.of(marketShardNumberI);
            case "ErrorNumber" -> Optional.of(errorNumber);
            case "InformationOrErrorIndicator" -> Optional.of(informationOrErrorIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExchangeAnnouncementsMessage message)) {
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
        if (!(other instanceof ExchangeAnnouncementsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
