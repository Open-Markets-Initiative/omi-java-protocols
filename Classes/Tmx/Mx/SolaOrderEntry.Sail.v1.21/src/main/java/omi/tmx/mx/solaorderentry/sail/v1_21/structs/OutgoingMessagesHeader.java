package omi.tmx.mx.solaorderentry.sail.v1_21.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.ExchangeMessageIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GapSequenceIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TradingEngineTimestampLocalHhmmssField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.UserSequenceIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.GroupEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * The OutgoingMessagesHeader record a message holds.
 *
 * <p>The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.</p>
 */
public final class OutgoingMessagesHeader implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "OutgoingMessagesHeader";

    /**
     * User message or trading engine timestamp, Local, HHMMSS
     */
    private final TradingEngineTimestampLocalHhmmssField tradingEngineTimestampLocalHhmmss = new TradingEngineTimestampLocalHhmmssField();

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     */
    private final UserSequenceIdField userSequenceId = new UserSequenceIdField();

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a connection message as a retransmission starting point. • Zeroes = start from 1st message of the session • Blanks = start from next message for Participant • Valid Exchange Message ID = start at this message ID or the next message for the Participant • Contains spaces = it means that this field is not subject to re-transmission
     */
    private final ExchangeMessageIdField exchangeMessageId = new ExchangeMessageIdField();

    /**
     * A numeric sequence (base 10) used to track gaps, running from 0 to 99 over and over. If the Participant detects a gap, they must reconnect with a Trader Connection message.
     */
    private final GapSequenceIdField gapSequenceId = new GapSequenceIdField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(tradingEngineTimestampLocalHhmmss, userSequenceId, exchangeMessageId, gapSequenceId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return the TradingEngineTimestampLocalHhmmss field
     */
    public TradingEngineTimestampLocalHhmmssField tradingEngineTimestampLocalHhmmss() {
        return tradingEngineTimestampLocalHhmmss;
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the UserSequenceId field
     */
    public UserSequenceIdField userSequenceId() {
        return userSequenceId;
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a connection message as a retransmission starting point. • Zeroes = start from 1st message of the session • Blanks = start from next message for Participant • Valid Exchange Message ID = start at this message ID or the next message for the Participant • Contains spaces = it means that this field is not subject to re-transmission
     *
     * @return the ExchangeMessageId field
     */
    public ExchangeMessageIdField exchangeMessageId() {
        return exchangeMessageId;
    }

    /**
     * A numeric sequence (base 10) used to track gaps, running from 0 to 99 over and over. If the Participant detects a gap, they must reconnect with a Trader Connection message.
     *
     * @return the GapSequenceId field
     */
    public GapSequenceIdField gapSequenceId() {
        return gapSequenceId;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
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
        if (!tradingEngineTimestampLocalHhmmss.parse(data, cursor)) {
            return false;
        }
        cursor += TradingEngineTimestampLocalHhmmssField.BYTE_LENGTH;
        if (!userSequenceId.parse(data, cursor)) {
            return false;
        }
        cursor += UserSequenceIdField.BYTE_LENGTH;
        if (!exchangeMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeMessageIdField.BYTE_LENGTH;
        return gapSequenceId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = tradingEngineTimestampLocalHhmmss.encode(data, cursor);
        cursor = userSequenceId.encode(data, cursor);
        cursor = exchangeMessageId.encode(data, cursor);
        cursor = gapSequenceId.encode(data, cursor);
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "TradingEngineTimestampLocalHhmmss" -> Optional.of(tradingEngineTimestampLocalHhmmss);
            case "UserSequenceId" -> Optional.of(userSequenceId);
            case "ExchangeMessageId" -> Optional.of(exchangeMessageId);
            case "GapSequenceId" -> Optional.of(gapSequenceId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof OutgoingMessagesHeader message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof OutgoingMessagesHeader message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
