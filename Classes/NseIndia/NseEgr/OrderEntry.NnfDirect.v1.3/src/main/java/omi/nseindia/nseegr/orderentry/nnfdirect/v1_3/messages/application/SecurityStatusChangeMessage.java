package omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.NumberOfRecordsField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.groups.TokenAndEligibilityEntry;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.groups.TokenAndEligibilityList;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Field;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Message;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.PrintOptions;

/**
 * Represents the SecurityStatusChangeMessage message from the OrderEntry protocol.
 *
 * <p>Sent as BCAST_SECURITY_STATUS_CHG, BCAST_SECURITY_STATUS_CHG_PREO</p>
 */
public final class SecurityStatusChangeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 402;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Security Status Change Message";

    /**
     * The number of entries that TokenAndEligibility carries on the wire.
     */
    public static final int TOKEN_AND_ELIGIBILITY_COUNT = 25;

    /**
     * This field contains the number of markets for which Market Statistics is being sent
     */
    private final NumberOfRecordsField numberOfRecords = new NumberOfRecordsField();

    /**
     * TOKEN AND ELIGIBILITY
     */
    private final TokenAndEligibilityList tokenAndEligibility = new TokenAndEligibilityList(TOKEN_AND_ELIGIBILITY_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(numberOfRecords);

    private byte[] buffer;

    private boolean decoded;

    /**
     * This field contains the number of markets for which Market Statistics is being sent
     *
     * @return the NumberOfRecords field
     */
    public NumberOfRecordsField numberOfRecords() {
        return numberOfRecords;
    }

    /**
     * TOKEN AND ELIGIBILITY
     *
     * <p>This list always holds 25 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the TokenAndEligibility entries
     */
    public TokenAndEligibilityList tokenAndEligibility() {
        return tokenAndEligibility;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!numberOfRecords.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfRecordsField.BYTE_LENGTH;
        if (!tokenAndEligibility.parse(data, cursor, end, TOKEN_AND_ELIGIBILITY_COUNT)) {
            return false;
        }
        cursor += tokenAndEligibility.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = numberOfRecords.encode(data, cursor);
        cursor = tokenAndEligibility.encode(data, cursor);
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
        tokenAndEligibility.clear();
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
        return tokenAndEligibility.isRecognized();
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
        if (!tokenAndEligibility.isValid()) {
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
        if (!numberOfRecords.isDecoded()) {
            return Optional.of(numberOfRecords);
        }
        if (!tokenAndEligibility.isDecoded()) {
            return tokenAndEligibility.failedEntry().flatMap(TokenAndEligibilityEntry::failedAt);
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return "NumberOfRecords".equals(name) ? Optional.of(numberOfRecords) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecurityStatusChangeMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(tokenAndEligibility.diffFields(message.tokenAndEligibility));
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
            tokenAndEligibility.toFormattedString(builder, options);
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
        tokenAndEligibility.toFormattedString(builder, nested);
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
        if (!(other instanceof SecurityStatusChangeMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && tokenAndEligibility.equals(message.tokenAndEligibility);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, tokenAndEligibility);
    }
}
