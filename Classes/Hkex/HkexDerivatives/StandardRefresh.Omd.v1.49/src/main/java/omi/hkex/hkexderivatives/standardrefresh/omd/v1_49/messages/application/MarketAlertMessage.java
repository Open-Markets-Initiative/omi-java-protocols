package omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.AlertIdField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.HeaderField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.InfoTypeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.LastFragmentField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.NoLinesField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.PriorityField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.SourceField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.groups.ContentEntry;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.groups.ContentList;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.Field;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.Message;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.PrintOptions;

/**
 * Represents the MarketAlertMessage message from the StandardRefresh protocol.
 *
 * <p>The Market Alert message is generated periodically to relay market announcements and alerts</p>
 */
public final class MarketAlertMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 328;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market Alert Message";

    /**
     * The reference ID for this alert,
     */
    private final AlertIdField alertId = new AlertIdField();

    /**
     * Source ID for this alert message
     */
    private final SourceField source = new SourceField();

    /**
     * Header
     */
    private final HeaderField header = new HeaderField();

    /**
     * Indicates whether this message is
     */
    private final LastFragmentField lastFragment = new LastFragmentField();

    /**
     * Information Type
     */
    private final InfoTypeField infoType = new InfoTypeField();

    /**
     * Priority
     */
    private final PriorityField priority = new PriorityField();

    /**
     * Maximum 3 lines
     */
    private final NoLinesField noLines = new NoLinesField();

    /**
     * Market Alert Content
     */
    private final ContentList content = new ContentList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(alertId, source, header, lastFragment, infoType, priority, noLines);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The reference ID for this alert,
     *
     * @return the AlertId field
     */
    public AlertIdField alertId() {
        return alertId;
    }

    /**
     * Source ID for this alert message
     *
     * @return the Source field
     */
    public SourceField source() {
        return source;
    }

    /**
     * Header
     *
     * @return the Header field
     */
    public HeaderField header() {
        return header;
    }

    /**
     * Indicates whether this message is
     *
     * @return the LastFragment field
     */
    public LastFragmentField lastFragment() {
        return lastFragment;
    }

    /**
     * Information Type
     *
     * @return the InfoType field
     */
    public InfoTypeField infoType() {
        return infoType;
    }

    /**
     * Priority
     *
     * @return the Priority field
     */
    public PriorityField priority() {
        return priority;
    }

    /**
     * Maximum 3 lines
     *
     * @return the NoLines field
     */
    public NoLinesField noLines() {
        return noLines;
    }

    /**
     * Market Alert Content
     *
     * <p>Encode writes this list's size to the NoLines field.</p>
     *
     * @return the Content entries
     */
    public ContentList content() {
        return content;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + content.byteLength();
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
        cursor += 2;
        cursor += 1;
        runs.add(cursor).add(1);
        cursor += 1;
        cursor += 320;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += content.byteLength();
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
        if (!alertId.parse(data, cursor)) {
            return false;
        }
        cursor += AlertIdField.BYTE_LENGTH;
        if (!source.parse(data, cursor)) {
            return false;
        }
        cursor += SourceField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!header.parse(data, cursor)) {
            return false;
        }
        cursor += HeaderField.BYTE_LENGTH;
        if (!lastFragment.parse(data, cursor)) {
            return false;
        }
        cursor += LastFragmentField.BYTE_LENGTH;
        if (!infoType.parse(data, cursor)) {
            return false;
        }
        cursor += InfoTypeField.BYTE_LENGTH;
        if (!priority.parse(data, cursor)) {
            return false;
        }
        cursor += PriorityField.BYTE_LENGTH;
        if (!noLines.parse(data, cursor)) {
            return false;
        }
        cursor += NoLinesField.BYTE_LENGTH;
        if (!content.parse(data, cursor, end, noLines.value())) {
            return false;
        }
        cursor += content.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (content.size() > 255) {
            throw new IllegalStateException("content holds " + content.size() + " entries, more than its count field can state");
        }
        noLines.value((short) content.size());
        int cursor = offset;
        cursor = alertId.encode(data, cursor);
        cursor = source.encode(data, cursor);
        if (buffer != null && buffer.length >= 4) {
            System.arraycopy(buffer, 3, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = header.encode(data, cursor);
        cursor = lastFragment.encode(data, cursor);
        cursor = infoType.encode(data, cursor);
        cursor = priority.encode(data, cursor);
        cursor = noLines.encode(data, cursor);
        cursor = content.encode(data, cursor);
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
        content.clear();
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
            if (field != noLines && !field.isRecognized()) {
                return false;
            }
        }
        return content.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != noLines && !field.isValid()) {
                return false;
            }
        }
        if (!content.isValid()) {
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
        if (!alertId.isDecoded()) {
            return Optional.of(alertId);
        }
        if (!source.isDecoded()) {
            return Optional.of(source);
        }
        if (!header.isDecoded()) {
            return Optional.of(header);
        }
        if (!lastFragment.isDecoded()) {
            return Optional.of(lastFragment);
        }
        if (!infoType.isDecoded()) {
            return Optional.of(infoType);
        }
        if (!priority.isDecoded()) {
            return Optional.of(priority);
        }
        if (!noLines.isDecoded()) {
            return Optional.of(noLines);
        }
        if (!content.isDecoded()) {
            return Optional.of(content.failedEntry().flatMap(ContentEntry::failedAt).orElse(noLines));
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
            case "AlertId" -> Optional.of(alertId);
            case "Source" -> Optional.of(source);
            case "Header" -> Optional.of(header);
            case "LastFragment" -> Optional.of(lastFragment);
            case "InfoType" -> Optional.of(infoType);
            case "Priority" -> Optional.of(priority);
            case "NoLines" -> Optional.of(noLines);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketAlertMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(content.diffFields(message.content));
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
            content.toFormattedString(builder, options);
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
        content.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketAlertMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && content.equals(message.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, content);
    }
}
