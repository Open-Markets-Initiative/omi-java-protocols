package omi.nasdaq.index.gids.itch.v1_0_i.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.InstrumentIdField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.IssueMicField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.IssueSymbolField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NameLengthField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NanosecondsField;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Field;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.nasdaq.index.gids.itch.v1_0_i.types.PrintOptions;
import omi.nasdaq.index.gids.itch.v1_0_i.types.SizedField;

/**
 * Represents the IssueSymbolParticipationMessage message from the Gids protocol.
 *
 * <p>Relays the component securities for select Nasdaq indexes.</p>
 */
public final class IssueSymbolParticipationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'P';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 46;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Issue Symbol Participation Message";

    /**
     * Reflects nanosecond portion of timestamp.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * The instrument identifier for the Index.
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * The security trading symbol for the component security, as assigned by the Issue MIC.
     */
    private final IssueSymbolField issueSymbol = new IssueSymbolField();

    /**
     * The ISO 10383 Market Identification Code (MIC) of the component security's primary listing market.
     */
    private final IssueMicField issueMic = new IssueMicField();

    /**
     * The number of bytes for the Instrument Name field to follow.
     */
    private final NameLengthField nameLength = new NameLengthField();

    /**
     * The issue name for the component security, as defined by the Issue MIC.
     */
    private final SizedField issueName = new SizedField("IssueName", true);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, instrumentId, issueSymbol, issueMic, nameLength, issueName);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Reflects nanosecond portion of timestamp.
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * The instrument identifier for the Index.
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * The security trading symbol for the component security, as assigned by the Issue MIC.
     *
     * @return the IssueSymbol field
     */
    public IssueSymbolField issueSymbol() {
        return issueSymbol;
    }

    /**
     * The ISO 10383 Market Identification Code (MIC) of the component security's primary listing market.
     *
     * @return the IssueMic field
     */
    public IssueMicField issueMic() {
        return issueMic;
    }

    /**
     * The number of bytes for the Instrument Name field to follow.
     *
     * @return the NameLength field
     */
    public NameLengthField nameLength() {
        return nameLength;
    }

    /**
     * The issue name for the component security, as defined by the Issue MIC.
     *
     * @return the IssueName field
     */
    public SizedField issueName() {
        return issueName;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + issueName.byteLength();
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
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!issueSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += IssueSymbolField.BYTE_LENGTH;
        if (!issueMic.parse(data, cursor)) {
            return false;
        }
        cursor += IssueMicField.BYTE_LENGTH;
        if (!nameLength.parse(data, cursor)) {
            return false;
        }
        cursor += NameLengthField.BYTE_LENGTH;
        if (!issueName.parse(data, cursor, nameLength.value(), end)) {
            return false;
        }
        cursor += issueName.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (issueName.byteLength() > 32767) {
            throw new IllegalStateException("issueName holds " + issueName.byteLength() + " bytes, more than its length field can state");
        }
        nameLength.value((short) (issueName.byteLength()));
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = issueSymbol.encode(data, cursor);
        cursor = issueMic.encode(data, cursor);
        cursor = nameLength.encode(data, cursor);
        cursor = issueName.encode(data, cursor);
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
            if (field != nameLength && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != nameLength && !field.isValid()) {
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
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "IssueSymbol" -> Optional.of(issueSymbol);
            case "IssueMic" -> Optional.of(issueMic);
            case "NameLength" -> Optional.of(nameLength);
            case "IssueName" -> Optional.of(issueName);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IssueSymbolParticipationMessage message)) {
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
        if (!(other instanceof IssueSymbolParticipationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
