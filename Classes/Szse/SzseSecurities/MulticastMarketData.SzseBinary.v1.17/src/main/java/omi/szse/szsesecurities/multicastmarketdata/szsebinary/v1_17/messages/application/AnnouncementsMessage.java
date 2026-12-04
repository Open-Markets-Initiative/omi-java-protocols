package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ChannelNoField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.HeadlineField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.NewsIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.OrigTimeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.RawDataFormatField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.RawDataLengthField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.SizedField;

/**
 * Represents the AnnouncementsMessage message from the MulticastMarketData protocol.
 *
 * <p>Carries an announcement file. An empty NewsID indicates an announcement summary, an aggregate list of the current announcement files in text format carried in RawData as repeated BulletNum, ID, NAME, SIZE and TIME lines; under the multicast distribution protocol the summary carries no content and RawDataLength is fixed to 0.</p>
 */
public final class AnnouncementsMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 158;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Announcements Message";

    /**
     * Originated time of data
     */
    private final OrigTimeField origTime = new OrigTimeField();

    /**
     * Channel code
     */
    private final ChannelNoField channelNo = new ChannelNoField();

    /**
     * Unique mark of the announcement. Empty strings indicate announcement summary, which will be sent repeatedly
     */
    private final NewsIdField newsId = new NewsIdField();

    /**
     * Announcement title, may include Chinese characters
     */
    private final HeadlineField headline = new HeadlineField();

    /**
     * Format of binary data, such as TXT, PDF or DOC
     */
    private final RawDataFormatField rawDataFormat = new RawDataFormatField();

    /**
     * Length of binary data
     */
    private final RawDataLengthField rawDataLength = new RawDataLengthField();

    /**
     * Binary data, its length given by the leading RawDataLength
     */
    private final SizedField rawData = new SizedField("RawData", false);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(origTime, channelNo, newsId, headline, rawDataFormat, rawDataLength, rawData);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Originated time of data
     *
     * @return the OrigTime field
     */
    public OrigTimeField origTime() {
        return origTime;
    }

    /**
     * Channel code
     *
     * @return the ChannelNo field
     */
    public ChannelNoField channelNo() {
        return channelNo;
    }

    /**
     * Unique mark of the announcement. Empty strings indicate announcement summary, which will be sent repeatedly
     *
     * @return the NewsId field
     */
    public NewsIdField newsId() {
        return newsId;
    }

    /**
     * Announcement title, may include Chinese characters
     *
     * @return the Headline field
     */
    public HeadlineField headline() {
        return headline;
    }

    /**
     * Format of binary data, such as TXT, PDF or DOC
     *
     * @return the RawDataFormat field
     */
    public RawDataFormatField rawDataFormat() {
        return rawDataFormat;
    }

    /**
     * Length of binary data
     *
     * @return the RawDataLength field
     */
    public RawDataLengthField rawDataLength() {
        return rawDataLength;
    }

    /**
     * Binary data, its length given by the leading RawDataLength
     *
     * @return the RawData field
     */
    public SizedField rawData() {
        return rawData;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + rawData.byteLength();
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
        if (!origTime.parse(data, cursor)) {
            return false;
        }
        cursor += OrigTimeField.BYTE_LENGTH;
        if (!channelNo.parse(data, cursor)) {
            return false;
        }
        cursor += ChannelNoField.BYTE_LENGTH;
        if (!newsId.parse(data, cursor)) {
            return false;
        }
        cursor += NewsIdField.BYTE_LENGTH;
        if (!headline.parse(data, cursor)) {
            return false;
        }
        cursor += HeadlineField.BYTE_LENGTH;
        if (!rawDataFormat.parse(data, cursor)) {
            return false;
        }
        cursor += RawDataFormatField.BYTE_LENGTH;
        if (!rawDataLength.parse(data, cursor)) {
            return false;
        }
        cursor += RawDataLengthField.BYTE_LENGTH;
        if (!rawData.parse(data, cursor, rawDataLength.value(), end)) {
            return false;
        }
        cursor += rawData.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        rawDataLength.value((rawData.byteLength()));
        int cursor = offset;
        cursor = origTime.encode(data, cursor);
        cursor = channelNo.encode(data, cursor);
        cursor = newsId.encode(data, cursor);
        cursor = headline.encode(data, cursor);
        cursor = rawDataFormat.encode(data, cursor);
        cursor = rawDataLength.encode(data, cursor);
        cursor = rawData.encode(data, cursor);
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
            if (field != rawDataLength && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != rawDataLength && !field.isValid()) {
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
            case "OrigTime" -> Optional.of(origTime);
            case "ChannelNo" -> Optional.of(channelNo);
            case "NewsId" -> Optional.of(newsId);
            case "Headline" -> Optional.of(headline);
            case "RawDataFormat" -> Optional.of(rawDataFormat);
            case "RawDataLength" -> Optional.of(rawDataLength);
            case "RawData" -> Optional.of(rawData);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AnnouncementsMessage message)) {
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
        if (!(other instanceof AnnouncementsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
