package omi.siac.cts.output.cta.v2_11_hft.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.siac.cts.output.cta.v2_11_hft.fields.NumberOfParticipantsField;
import omi.siac.cts.output.cta.v2_11_hft.groups.ApproximateVolumeParticipantEntry;
import omi.siac.cts.output.cta.v2_11_hft.groups.ApproximateVolumeParticipantList;
import omi.siac.cts.output.cta.v2_11_hft.types.Field;
import omi.siac.cts.output.cta.v2_11_hft.types.Message;
import omi.siac.cts.output.cta.v2_11_hft.types.PrintOptions;

/**
 * Represents the ApproximateAdjustedVolumeMarketCenterMessage message from the Output protocol.
 *
 * <p>Used to report the volume of adjusted trading activity for each Participant. To be descoped when Fractional Trade Volume publication is activated</p>
 */
public final class ApproximateAdjustedVolumeMarketCenterMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 1;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Approximate Adjusted Volume Market Center Message";

    /**
     * Represents the actual number of Participants for which an issue will be reported
     */
    private final NumberOfParticipantsField numberOfParticipants = new NumberOfParticipantsField();

    /**
     * Active Participants for Approximate Adjusted Volume Market Center
     */
    private final ApproximateVolumeParticipantList approximateVolumeParticipant = new ApproximateVolumeParticipantList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(numberOfParticipants);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Represents the actual number of Participants for which an issue will be reported
     *
     * @return the NumberOfParticipants field
     */
    public NumberOfParticipantsField numberOfParticipants() {
        return numberOfParticipants;
    }

    /**
     * Active Participants for Approximate Adjusted Volume Market Center
     *
     * <p>Encode writes this list's size to the NumberOfParticipants field.</p>
     *
     * @return the ApproximateVolumeParticipant entries
     */
    public ApproximateVolumeParticipantList approximateVolumeParticipant() {
        return approximateVolumeParticipant;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + approximateVolumeParticipant.byteLength();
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
        if (!numberOfParticipants.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfParticipantsField.BYTE_LENGTH;
        if (!approximateVolumeParticipant.parse(data, cursor, end, numberOfParticipants.value())) {
            return false;
        }
        cursor += approximateVolumeParticipant.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (approximateVolumeParticipant.size() > 255) {
            throw new IllegalStateException("approximateVolumeParticipant holds " + approximateVolumeParticipant.size() + " entries, more than its count field can state");
        }
        numberOfParticipants.value((short) approximateVolumeParticipant.size());
        int cursor = offset;
        cursor = numberOfParticipants.encode(data, cursor);
        cursor = approximateVolumeParticipant.encode(data, cursor);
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
        approximateVolumeParticipant.clear();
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
            if (field != numberOfParticipants && !field.isRecognized()) {
                return false;
            }
        }
        return approximateVolumeParticipant.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfParticipants && !field.isValid()) {
                return false;
            }
        }
        if (!approximateVolumeParticipant.isValid()) {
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
        if (!numberOfParticipants.isDecoded()) {
            return Optional.of(numberOfParticipants);
        }
        if (!approximateVolumeParticipant.isDecoded()) {
            return Optional.of(approximateVolumeParticipant.failedEntry().flatMap(ApproximateVolumeParticipantEntry::failedAt).orElse(numberOfParticipants));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return "NumberOfParticipants".equals(name) ? Optional.of(numberOfParticipants) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ApproximateAdjustedVolumeMarketCenterMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(approximateVolumeParticipant.diffFields(message.approximateVolumeParticipant));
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
            approximateVolumeParticipant.toFormattedString(builder, options);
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
        approximateVolumeParticipant.toFormattedString(builder, nested);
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
        if (!(other instanceof ApproximateAdjustedVolumeMarketCenterMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && approximateVolumeParticipant.equals(message.approximateVolumeParticipant);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, approximateVolumeParticipant);
    }
}
