package omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.ClientMessageIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.ClientSendTimeField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.MpidField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.QuoteCountField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.groups.SingleSideQuoteEntry;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.groups.SingleSideQuoteList;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.Field;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.Message;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.PrintOptions;

/**
 * Represents the SimpleBulkQuoteMessage message from the ExpressInterface protocol.
 *
 * <p>Firms can use this message format to send up to 50 single-sided quotes. Single sided quotes enables the firms to prioritize the update of more important quotes and sides ahead of other quotes.</p>
 */
public final class SimpleBulkQuoteMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 49;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Simple Bulk Quote Message";

    /**
     * Unique message ID assigned by the firm
     */
    private final ClientMessageIdField clientMessageId = new ClientMessageIdField();

    /**
     * Emerald assigned ID of the Market Maker
     */
    private final MpidField mpid = new MpidField();

    /**
     * Firm’s send time for the Quotes. Nanoseconds since Epoch.
     */
    private final ClientSendTimeField clientSendTime = new ClientSendTimeField();

    /**
     * Number of quotes in this bulk quote message.
     */
    private final QuoteCountField quoteCount = new QuoteCountField();

    /**
     * 1 to 50 single-side quotes
     */
    private final SingleSideQuoteList singleSideQuote = new SingleSideQuoteList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientMessageId, mpid, clientSendTime, quoteCount);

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
     * Firm’s send time for the Quotes. Nanoseconds since Epoch.
     *
     * @return the ClientSendTime field
     */
    public ClientSendTimeField clientSendTime() {
        return clientSendTime;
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
     * 1 to 50 single-side quotes
     *
     * <p>Encode writes this list's size to the QuoteCount field.</p>
     *
     * @return the SingleSideQuote entries
     */
    public SingleSideQuoteList singleSideQuote() {
        return singleSideQuote;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + singleSideQuote.byteLength();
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
        cursor += 4;
        cursor += 8;
        cursor += 1;
        runs.add(cursor).add(32);
        cursor += 32;
        cursor = singleSideQuote.padding(runs, cursor);
        return cursor;
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(clientSendTime.value());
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
        if (!clientSendTime.parse(data, cursor)) {
            return false;
        }
        cursor += ClientSendTimeField.BYTE_LENGTH;
        if (!quoteCount.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteCountField.BYTE_LENGTH;
        cursor += 32; // padding
        if (!singleSideQuote.parse(data, cursor, end, quoteCount.value())) {
            return false;
        }
        cursor += singleSideQuote.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (singleSideQuote.size() > 255) {
            throw new IllegalStateException("singleSideQuote holds " + singleSideQuote.size() + " entries, more than its count field can state");
        }
        quoteCount.value((short) singleSideQuote.size());
        int cursor = offset;
        cursor = clientMessageId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = clientSendTime.encode(data, cursor);
        cursor = quoteCount.encode(data, cursor);
        if (buffer != null && buffer.length >= 49) {
            System.arraycopy(buffer, 17, data, cursor, 32); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 32, (byte) 0); // padding
        }
        cursor += 32;
        cursor = singleSideQuote.encode(data, cursor);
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
        singleSideQuote.clear();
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
        return singleSideQuote.isRecognized();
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
        if (!singleSideQuote.isValid()) {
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
        if (!clientSendTime.isDecoded()) {
            return Optional.of(clientSendTime);
        }
        if (!quoteCount.isDecoded()) {
            return Optional.of(quoteCount);
        }
        if (!singleSideQuote.isDecoded()) {
            return Optional.of(singleSideQuote.failedEntry().flatMap(SingleSideQuoteEntry::failedAt).orElse(quoteCount));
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
            case "ClientSendTime" -> Optional.of(clientSendTime);
            case "QuoteCount" -> Optional.of(quoteCount);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SimpleBulkQuoteMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(singleSideQuote.diffFields(message.singleSideQuote));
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
            singleSideQuote.toFormattedString(builder, options);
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
        singleSideQuote.toFormattedString(builder, nested);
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
        if (!(other instanceof SimpleBulkQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && singleSideQuote.equals(message.singleSideQuote);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, singleSideQuote);
    }
}
