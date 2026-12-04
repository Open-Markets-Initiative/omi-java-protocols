package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NbOfInstrumentsField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TraderIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.ExcludedInstrumentNoticeOccurrenceEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.ExcludedInstrumentNoticeOccurrenceList;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.OutgoingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the ExcludedInstrumentNotice message from the SolaOrderEntry protocol.
 *
 * <p>This message is sent by the Exchange to specify a list of instruments excluded from the next KG: Global Cancellation Confirmation or NP: Cancellation of All Quotes Notice messages.</p>
 */
public final class ExcludedInstrumentNotice implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 42;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Excluded Instrument Notice";

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final GroupField group = new GroupField();

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Stated inline as Numeric (4)
     */
    private final NbOfInstrumentsField nbOfInstruments = new NbOfInstrumentsField();

    /**
     * The guide states this block as (1 to 200 occurrences).
     */
    private final ExcludedInstrumentNoticeOccurrenceList excludedInstrumentNoticeOccurrence = new ExcludedInstrumentNoticeOccurrenceList();

    /**
     * The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final OutgoingMessagesHeader outgoingMessagesHeader = new OutgoingMessagesHeader();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(outgoingMessagesHeader.fields(), List.<Field>of(group), List.<Field>of(traderId), List.<Field>of(nbOfInstruments)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Stated inline as Numeric (4)
     *
     * @return the NbOfInstruments field
     */
    public NbOfInstrumentsField nbOfInstruments() {
        return nbOfInstruments;
    }

    /**
     * The guide states this block as (1 to 200 occurrences).
     *
     * <p>Encode writes this list's size to the NbOfInstruments field.</p>
     *
     * @return the ExcludedInstrumentNoticeOccurrence entries
     */
    public ExcludedInstrumentNoticeOccurrenceList excludedInstrumentNoticeOccurrence() {
        return excludedInstrumentNoticeOccurrence;
    }

    /**
     * The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the OutgoingMessagesHeader record
     */
    public OutgoingMessagesHeader outgoingMessagesHeader() {
        return outgoingMessagesHeader;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + excludedInstrumentNoticeOccurrence.byteLength();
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
        for (int[] run = OutgoingMessagesHeader.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += OutgoingMessagesHeader.BYTE_LENGTH;
        cursor += 2;
        runs.add(cursor).add(2);
        cursor += 2;
        cursor += 8;
        runs.add(cursor).add(4);
        cursor += 4;
        cursor += 4;
        cursor += excludedInstrumentNoticeOccurrence.byteLength();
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
        if (!outgoingMessagesHeader.parseFrom(data, cursor, end - 20)) {
            return false;
        }
        cursor += outgoingMessagesHeader.byteLength();
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!nbOfInstruments.parse(data, cursor)) {
            return false;
        }
        cursor += NbOfInstrumentsField.BYTE_LENGTH;
        if (nbOfInstruments.value() == null) {
            return false;
        }
        if (!excludedInstrumentNoticeOccurrence.parse(data, cursor, end, nbOfInstruments.value())) {
            return false;
        }
        cursor += excludedInstrumentNoticeOccurrence.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (excludedInstrumentNoticeOccurrence.size() > 9999) {
            throw new IllegalStateException("excludedInstrumentNoticeOccurrence holds " + excludedInstrumentNoticeOccurrence.size() + " entries, more than its count field can state");
        }
        nbOfInstruments.value((long) excludedInstrumentNoticeOccurrence.size());
        int cursor = offset;
        cursor = outgoingMessagesHeader.encode(data, cursor);
        cursor = group.encode(data, cursor);
        if (buffer != null && buffer.length >= 26) {
            System.arraycopy(buffer, 24, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = traderId.encode(data, cursor);
        if (buffer != null && buffer.length >= 38) {
            System.arraycopy(buffer, 34, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = nbOfInstruments.encode(data, cursor);
        cursor = excludedInstrumentNoticeOccurrence.encode(data, cursor);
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
        outgoingMessagesHeader.clear();
        excludedInstrumentNoticeOccurrence.clear();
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
            if (field != nbOfInstruments && !field.isRecognized()) {
                return false;
            }
        }
        return excludedInstrumentNoticeOccurrence.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != nbOfInstruments && !field.isValid()) {
                return false;
            }
        }
        if (!excludedInstrumentNoticeOccurrence.isValid()) {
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
        if (!outgoingMessagesHeader.isDecoded()) {
            return outgoingMessagesHeader.failedAt();
        }
        if (!group.isDecoded()) {
            return Optional.of(group);
        }
        if (!traderId.isDecoded()) {
            return Optional.of(traderId);
        }
        if (!nbOfInstruments.isDecoded()) {
            return Optional.of(nbOfInstruments);
        }
        if (!excludedInstrumentNoticeOccurrence.isDecoded()) {
            return Optional.of(excludedInstrumentNoticeOccurrence.failedEntry().flatMap(ExcludedInstrumentNoticeOccurrenceEntry::failedAt).orElse(nbOfInstruments));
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
            case "Group" -> Optional.of(group);
            case "TraderId" -> Optional.of(traderId);
            case "NbOfInstruments" -> Optional.of(nbOfInstruments);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExcludedInstrumentNotice message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(excludedInstrumentNoticeOccurrence.diffFields(message.excludedInstrumentNoticeOccurrence));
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
            excludedInstrumentNoticeOccurrence.toFormattedString(builder, options);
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
        excludedInstrumentNoticeOccurrence.toFormattedString(builder, nested);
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
        if (!(other instanceof ExcludedInstrumentNotice message)) {
            return false;
        }
        return fields.equals(message.fields) && excludedInstrumentNoticeOccurrence.equals(message.excludedInstrumentNoticeOccurrence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, excludedInstrumentNoticeOccurrence);
    }
}
