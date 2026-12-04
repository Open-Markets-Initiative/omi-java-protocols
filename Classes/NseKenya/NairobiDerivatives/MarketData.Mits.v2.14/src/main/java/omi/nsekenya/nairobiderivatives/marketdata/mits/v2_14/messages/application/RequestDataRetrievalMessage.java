package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.ActionField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.DataTypeField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.LastPieceOfChunkField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.ReRequestField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.SpecificRecordField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.DownloadDate;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Field;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.PrintOptions;

/**
 * Represents the RequestDataRetrievalMessage message from the MarketData protocol.
 *
 * <p>Allows users to request data from the system.</p>
 */
public final class RequestDataRetrievalMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '$';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Request Data Retrieval Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 1, 1 };

    /**
     * File identifier requested.
     */
    private final DataTypeField dataType = new DataTypeField();

    /**
     * Not used for request.
     */
    private final LastPieceOfChunkField lastPieceOfChunk = new LastPieceOfChunkField();

    /**
     * Indicates if this is a re-request for data.
     */
    private final ReRequestField reRequest = new ReRequestField();

    /**
     * Not used for request.
     */
    private final ActionField action = new ActionField();

    /**
     * Allows the download of a specific record sequence number and onwards.
     */
    private final SpecificRecordField specificRecord = new SpecificRecordField();

    /**
     * Download Date
     */
    private final DownloadDate downloadDate = new DownloadDate();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(dataType), List.<Field>of(lastPieceOfChunk), List.<Field>of(reRequest), List.<Field>of(action), List.<Field>of(specificRecord), downloadDate.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * File identifier requested.
     *
     * @return the DataType field
     */
    public DataTypeField dataType() {
        return dataType;
    }

    /**
     * Not used for request.
     *
     * @return the LastPieceOfChunk field
     */
    public LastPieceOfChunkField lastPieceOfChunk() {
        return lastPieceOfChunk;
    }

    /**
     * Indicates if this is a re-request for data.
     *
     * @return the ReRequest field
     */
    public ReRequestField reRequest() {
        return reRequest;
    }

    /**
     * Not used for request.
     *
     * @return the Action field
     */
    public ActionField action() {
        return action;
    }

    /**
     * Allows the download of a specific record sequence number and onwards.
     *
     * @return the SpecificRecord field
     */
    public SpecificRecordField specificRecord() {
        return specificRecord;
    }

    /**
     * Download Date
     *
     * @return the DownloadDate record
     */
    public DownloadDate downloadDate() {
        return downloadDate;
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
        return PADDING.clone();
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
        if (!dataType.parse(data, cursor)) {
            return false;
        }
        cursor += DataTypeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!lastPieceOfChunk.parse(data, cursor)) {
            return false;
        }
        cursor += LastPieceOfChunkField.BYTE_LENGTH;
        if (!reRequest.parse(data, cursor)) {
            return false;
        }
        cursor += ReRequestField.BYTE_LENGTH;
        if (!action.parse(data, cursor)) {
            return false;
        }
        cursor += ActionField.BYTE_LENGTH;
        if (!specificRecord.parse(data, cursor)) {
            return false;
        }
        cursor += SpecificRecordField.BYTE_LENGTH;
        return downloadDate.parseFrom(data, cursor, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = dataType.encode(data, cursor);
        if (buffer != null && buffer.length >= 2) {
            System.arraycopy(buffer, 1, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = lastPieceOfChunk.encode(data, cursor);
        cursor = reRequest.encode(data, cursor);
        cursor = action.encode(data, cursor);
        cursor = specificRecord.encode(data, cursor);
        cursor = downloadDate.encode(data, cursor);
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
        downloadDate.clear();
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
            case "DataType" -> Optional.of(dataType);
            case "LastPieceOfChunk" -> Optional.of(lastPieceOfChunk);
            case "ReRequest" -> Optional.of(reRequest);
            case "Action" -> Optional.of(action);
            case "SpecificRecord" -> Optional.of(specificRecord);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RequestDataRetrievalMessage message)) {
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
        if (!(other instanceof RequestDataRetrievalMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
