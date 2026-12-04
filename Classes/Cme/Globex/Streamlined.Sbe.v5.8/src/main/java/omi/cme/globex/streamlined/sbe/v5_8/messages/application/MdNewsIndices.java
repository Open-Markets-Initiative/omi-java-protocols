package omi.cme.globex.streamlined.sbe.v5_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cme.globex.streamlined.sbe.v5_8.fields.HeadlineField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.MdFeedTypeField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.OrigTimeField;
import omi.cme.globex.streamlined.sbe.v5_8.structs.LinesOfTextGroups;
import omi.cme.globex.streamlined.sbe.v5_8.structs.NewsIndicesRelatedSymGroups;
import omi.cme.globex.streamlined.sbe.v5_8.types.Field;
import omi.cme.globex.streamlined.sbe.v5_8.types.Message;
import omi.cme.globex.streamlined.sbe.v5_8.types.PrintOptions;

/**
 * Represents the MdNewsIndices message from the Streamlined protocol.
 *
 * <p>MDNewsIndices</p>
 */
public final class MdNewsIndices implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 66;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Md News Indices";

    /**
     * The headline of a News message.
     */
    private final HeadlineField headline = new HeadlineField();

    /**
     * Time of message origination expressed as number of nanoseconds since unix epoch
     */
    private final OrigTimeField origTime = new OrigTimeField();

    /**
     * Describes a class of service for a given data feed.
     */
    private final MdFeedTypeField mdFeedType = new MdFeedTypeField();

    /**
     * NoRelatedSym Block
     */
    private final NewsIndicesRelatedSymGroups newsIndicesRelatedSymGroups = new NewsIndicesRelatedSymGroups();

    /**
     * NoLinesOfText Block
     */
    private final LinesOfTextGroups linesOfTextGroups = new LinesOfTextGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(headline, origTime, mdFeedType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The headline of a News message.
     *
     * @return the Headline field
     */
    public HeadlineField headline() {
        return headline;
    }

    /**
     * Time of message origination expressed as number of nanoseconds since unix epoch
     *
     * @return the OrigTime field
     */
    public OrigTimeField origTime() {
        return origTime;
    }

    /**
     * Describes a class of service for a given data feed.
     *
     * @return the MdFeedType field
     */
    public MdFeedTypeField mdFeedType() {
        return mdFeedType;
    }

    /**
     * NoRelatedSym Block
     *
     * @return the NewsIndicesRelatedSymGroups record
     */
    public NewsIndicesRelatedSymGroups newsIndicesRelatedSymGroups() {
        return newsIndicesRelatedSymGroups;
    }

    /**
     * NoLinesOfText Block
     *
     * @return the LinesOfTextGroups record
     */
    public LinesOfTextGroups linesOfTextGroups() {
        return linesOfTextGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + newsIndicesRelatedSymGroups.byteLength() - NewsIndicesRelatedSymGroups.MINIMUM_BYTE_LENGTH + linesOfTextGroups.byteLength() - LinesOfTextGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(origTime.value());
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
        if (!headline.parse(data, cursor)) {
            return false;
        }
        cursor += HeadlineField.BYTE_LENGTH;
        if (!origTime.parse(data, cursor)) {
            return false;
        }
        cursor += OrigTimeField.BYTE_LENGTH;
        if (!mdFeedType.parse(data, cursor)) {
            return false;
        }
        cursor += MdFeedTypeField.BYTE_LENGTH;
        if (!newsIndicesRelatedSymGroups.parseFrom(data, cursor, end - 3)) {
            return false;
        }
        cursor += newsIndicesRelatedSymGroups.byteLength();
        if (end - cursor < 3) {
            return false;
        }
        if (!linesOfTextGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += linesOfTextGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = headline.encode(data, cursor);
        cursor = origTime.encode(data, cursor);
        cursor = mdFeedType.encode(data, cursor);
        cursor = newsIndicesRelatedSymGroups.encode(data, cursor);
        cursor = linesOfTextGroups.encode(data, cursor);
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
        newsIndicesRelatedSymGroups.clear();
        linesOfTextGroups.clear();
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        if (!newsIndicesRelatedSymGroups.isRecognized()) {
            return false;
        }
        return linesOfTextGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!newsIndicesRelatedSymGroups.isValid()) {
            return false;
        }
        if (!linesOfTextGroups.isValid()) {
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
        if (!headline.isDecoded()) {
            return Optional.of(headline);
        }
        if (!origTime.isDecoded()) {
            return Optional.of(origTime);
        }
        if (!mdFeedType.isDecoded()) {
            return Optional.of(mdFeedType);
        }
        if (!newsIndicesRelatedSymGroups.isDecoded()) {
            return newsIndicesRelatedSymGroups.failedAt();
        }
        if (!linesOfTextGroups.isDecoded()) {
            return linesOfTextGroups.failedAt();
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
            case "Headline" -> Optional.of(headline);
            case "OrigTime" -> Optional.of(origTime);
            case "MdFeedType" -> Optional.of(mdFeedType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MdNewsIndices message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(newsIndicesRelatedSymGroups.diffFields(message.newsIndicesRelatedSymGroups));
        changed.addAll(linesOfTextGroups.diffFields(message.linesOfTextGroups));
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
            newsIndicesRelatedSymGroups.toFormattedString(builder, options);
            builder.append(", ");
            linesOfTextGroups.toFormattedString(builder, options);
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
        newsIndicesRelatedSymGroups.toFormattedString(builder, nested);
        linesOfTextGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof MdNewsIndices message)) {
            return false;
        }
        return fields.equals(message.fields) && newsIndicesRelatedSymGroups.equals(message.newsIndicesRelatedSymGroups) && linesOfTextGroups.equals(message.linesOfTextGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, newsIndicesRelatedSymGroups, linesOfTextGroups);
    }
}
