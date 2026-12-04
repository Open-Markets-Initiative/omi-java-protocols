package omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.BulkQuoteStatusField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.ClientMessageIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.InvalidQuoteCountField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.MpidField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.QuoteAckTimeField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.QuoteCountField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.groups.SingleSideQuoteResponseEntry;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.groups.SingleSideQuoteResponseList;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.Field;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.Message;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.PrintOptions;

/**
 * Represents the SimpleBulkQuoteResponse message from the ExpressInterface protocol.
 *
 * <p>This message format will be used to inform the firm of the status of quotes sent in the bulk quote request.</p>
 */
public final class SimpleBulkQuoteResponse implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 19;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Simple Bulk Quote Response";

    /**
     * Unique message ID assigned by the firm
     */
    private final ClientMessageIdField clientMessageId = new ClientMessageIdField();

    /**
     * Emerald assigned ID of the Market Maker
     */
    private final MpidField mpid = new MpidField();

    /**
     * Bulk Quote Status
     */
    private final BulkQuoteStatusField bulkQuoteStatus = new BulkQuoteStatusField();

    /**
     * Number of quotes in this bulk quote message.
     */
    private final QuoteCountField quoteCount = new QuoteCountField();

    /**
     * Number of quotes that were rejected (quotes with a status other than “ “)
     */
    private final InvalidQuoteCountField invalidQuoteCount = new InvalidQuoteCountField();

    /**
     * Time at which Emerald engine generated this response.
     */
    private final QuoteAckTimeField quoteAckTime = new QuoteAckTimeField();

    /**
     * 1 to 50 single-side quote responses
     */
    private final SingleSideQuoteResponseList singleSideQuoteResponse = new SingleSideQuoteResponseList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientMessageId, mpid, bulkQuoteStatus, quoteCount, invalidQuoteCount, quoteAckTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique message ID assigned by the firm
     *
     * @return the ClientMessageId field
     */
    public ClientMessageIdField clientMessageId() {
        return clientMessageId;
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Bulk Quote Status
     *
     * @return the BulkQuoteStatus field
     */
    public BulkQuoteStatusField bulkQuoteStatus() {
        return bulkQuoteStatus;
    }

    /**
     * Number of quotes in this bulk quote message.
     *
     * @return the QuoteCount field
     */
    public QuoteCountField quoteCount() {
        return quoteCount;
    }

    /**
     * Number of quotes that were rejected (quotes with a status other than “ “)
     *
     * @return the InvalidQuoteCount field
     */
    public InvalidQuoteCountField invalidQuoteCount() {
        return invalidQuoteCount;
    }

    /**
     * Time at which Emerald engine generated this response.
     *
     * @return the QuoteAckTime field
     */
    public QuoteAckTimeField quoteAckTime() {
        return quoteAckTime;
    }

    /**
     * 1 to 50 single-side quote responses
     *
     * <p>Encode writes this list's size to the QuoteCount field.</p>
     *
     * @return the SingleSideQuoteResponse entries
     */
    public SingleSideQuoteResponseList singleSideQuoteResponse() {
        return singleSideQuoteResponse;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + singleSideQuoteResponse.byteLength();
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
        if (!clientMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientMessageIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!bulkQuoteStatus.parse(data, cursor)) {
            return false;
        }
        cursor += BulkQuoteStatusField.BYTE_LENGTH;
        if (!quoteCount.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteCountField.BYTE_LENGTH;
        if (!invalidQuoteCount.parse(data, cursor)) {
            return false;
        }
        cursor += InvalidQuoteCountField.BYTE_LENGTH;
        if (!quoteAckTime.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteAckTimeField.BYTE_LENGTH;
        if (!singleSideQuoteResponse.parse(data, cursor, end, quoteCount.value())) {
            return false;
        }
        cursor += singleSideQuoteResponse.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (singleSideQuoteResponse.size() > 255) {
            throw new IllegalStateException("singleSideQuoteResponse holds " + singleSideQuoteResponse.size() + " entries, more than its count field can state");
        }
        quoteCount.value((short) singleSideQuoteResponse.size());
        int cursor = offset;
        cursor = clientMessageId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = bulkQuoteStatus.encode(data, cursor);
        cursor = quoteCount.encode(data, cursor);
        cursor = invalidQuoteCount.encode(data, cursor);
        cursor = quoteAckTime.encode(data, cursor);
        cursor = singleSideQuoteResponse.encode(data, cursor);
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
        singleSideQuoteResponse.clear();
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
            if (field != quoteCount && !field.isRecognized()) {
                return false;
            }
        }
        return singleSideQuoteResponse.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != quoteCount && !field.isValid()) {
                return false;
            }
        }
        if (!singleSideQuoteResponse.isValid()) {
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
        if (!clientMessageId.isDecoded()) {
            return Optional.of(clientMessageId);
        }
        if (!mpid.isDecoded()) {
            return Optional.of(mpid);
        }
        if (!bulkQuoteStatus.isDecoded()) {
            return Optional.of(bulkQuoteStatus);
        }
        if (!quoteCount.isDecoded()) {
            return Optional.of(quoteCount);
        }
        if (!invalidQuoteCount.isDecoded()) {
            return Optional.of(invalidQuoteCount);
        }
        if (!quoteAckTime.isDecoded()) {
            return Optional.of(quoteAckTime);
        }
        if (!singleSideQuoteResponse.isDecoded()) {
            return Optional.of(singleSideQuoteResponse.failedEntry().flatMap(SingleSideQuoteResponseEntry::failedAt).orElse(quoteCount));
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
            case "ClientMessageId" -> Optional.of(clientMessageId);
            case "Mpid" -> Optional.of(mpid);
            case "BulkQuoteStatus" -> Optional.of(bulkQuoteStatus);
            case "QuoteCount" -> Optional.of(quoteCount);
            case "InvalidQuoteCount" -> Optional.of(invalidQuoteCount);
            case "QuoteAckTime" -> Optional.of(quoteAckTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SimpleBulkQuoteResponse message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(singleSideQuoteResponse.diffFields(message.singleSideQuoteResponse));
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
            singleSideQuoteResponse.toFormattedString(builder, options);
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
        singleSideQuoteResponse.toFormattedString(builder, nested);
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
        if (!(other instanceof SimpleBulkQuoteResponse message)) {
            return false;
        }
        return fields.equals(message.fields) && singleSideQuoteResponse.equals(message.singleSideQuoteResponse);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, singleSideQuoteResponse);
    }
}
