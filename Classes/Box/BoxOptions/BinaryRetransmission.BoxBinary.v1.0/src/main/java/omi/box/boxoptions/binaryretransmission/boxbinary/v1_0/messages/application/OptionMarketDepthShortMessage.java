package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.NumberOfLevelsField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ProductIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.StatusField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups.MarketDepthShortLevelEntry;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups.MarketDepthShortLevelList;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Field;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.PrintOptions;

/**
 * Represents the OptionMarketDepthShortMessage message from the BinaryRetransmission protocol.
 *
 * <p>Market Depth (MD) Short message is applicable to Options only</p>
 */
public final class OptionMarketDepthShortMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = ' ';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 8;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Option Market Depth Short Message";

    /**
     * System-wide unique identifier for the instrument
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     */
    private final StatusField status = new StatusField();

    /**
     * Up to 7 levels. This is a repeating Block of 40 bytes for each Level.
     */
    private final NumberOfLevelsField numberOfLevels = new NumberOfLevelsField();

    /**
     * Market Depth Short Level
     */
    private final MarketDepthShortLevelList marketDepthShortLevel = new MarketDepthShortLevelList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(productId, status, numberOfLevels);

    private byte[] buffer;

    private boolean decoded;

    /**
     * System-wide unique identifier for the instrument
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the Status field
     */
    public StatusField status() {
        return status;
    }

    /**
     * Up to 7 levels. This is a repeating Block of 40 bytes for each Level.
     *
     * @return the NumberOfLevels field
     */
    public NumberOfLevelsField numberOfLevels() {
        return numberOfLevels;
    }

    /**
     * Market Depth Short Level
     *
     * <p>Encode writes this list's size to the NumberOfLevels field.</p>
     *
     * @return the MarketDepthShortLevel entries
     */
    public MarketDepthShortLevelList marketDepthShortLevel() {
        return marketDepthShortLevel;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + marketDepthShortLevel.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 4;
        cursor += 1;
        runs.add(cursor).add(2);
        cursor += 2;
        cursor += 1;
        cursor = marketDepthShortLevel.padding(runs, cursor);
        return cursor;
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!status.parse(data, cursor)) {
            return false;
        }
        cursor += StatusField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!numberOfLevels.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfLevelsField.BYTE_LENGTH;
        if (!marketDepthShortLevel.parse(data, cursor, end, numberOfLevels.value())) {
            return false;
        }
        cursor += marketDepthShortLevel.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (marketDepthShortLevel.size() > 255) {
            throw new IllegalStateException("marketDepthShortLevel holds " + marketDepthShortLevel.size() + " entries, more than its count field can state");
        }
        numberOfLevels.value((short) marketDepthShortLevel.size());
        int cursor = offset;
        cursor = productId.encode(data, cursor);
        cursor = status.encode(data, cursor);
        if (buffer != null && buffer.length >= 7) {
            System.arraycopy(buffer, 5, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = numberOfLevels.encode(data, cursor);
        cursor = marketDepthShortLevel.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        marketDepthShortLevel.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfLevels && !field.isRecognized()) {
                return false;
            }
        }
        return marketDepthShortLevel.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfLevels && !field.isValid()) {
                return false;
            }
        }
        if (!marketDepthShortLevel.isValid()) {
            return false;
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
        if (!productId.isDecoded()) {
            return Optional.of(productId);
        }
        if (!status.isDecoded()) {
            return Optional.of(status);
        }
        if (!numberOfLevels.isDecoded()) {
            return Optional.of(numberOfLevels);
        }
        if (!marketDepthShortLevel.isDecoded()) {
            return Optional.of(marketDepthShortLevel.failedEntry().flatMap(MarketDepthShortLevelEntry::failedAt).orElse(numberOfLevels));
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
            case "ProductId" -> Optional.of(productId);
            case "Status" -> Optional.of(status);
            case "NumberOfLevels" -> Optional.of(numberOfLevels);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OptionMarketDepthShortMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(marketDepthShortLevel.diffFields(message.marketDepthShortLevel));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            marketDepthShortLevel.toFormattedString(builder, options);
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
        marketDepthShortLevel.toFormattedString(builder, nested);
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
        if (!(other instanceof OptionMarketDepthShortMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && marketDepthShortLevel.equals(message.marketDepthShortLevel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, marketDepthShortLevel);
    }
}
