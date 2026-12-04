package omi.nasdaq.gemxoptions.quoting.sqf.v9_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.ActiveCounterValueField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.BadgeField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.MessageIdField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.RequestedReplenishmentValueField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.SetContractLimitField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.StatusCodeField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.UnderlyingSymbolField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Field;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Message;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.types.PrintOptions;

/**
 * Represents the ActiveQpSelfReplenishmentRequestReentryReplyMessage message from the Quoting protocol.
 *
 * <p>Acknowledgement for the ActiveQP Request/Reentry Message. Unsequenced.</p>
 */
public final class ActiveQpSelfReplenishmentRequestReentryReplyMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Active Qp Self Replenishment Request Reentry Reply Message";

    /**
     * Participant identifier
     */
    private final BadgeField badge = new BadgeField();

    /**
     * Message ID. Binary data type: any combination of bits.
     */
    private final MessageIdField messageId = new MessageIdField();

    /**
     * Denotes the unique underlying stock symbol for the option symbol. Normally matches the stock symbol.
     */
    private final UnderlyingSymbolField underlyingSymbol = new UnderlyingSymbolField();

    /**
     * See Status Code Appendix
     */
    private final StatusCodeField statusCode = new StatusCodeField();

    /**
     * Echo requested replenishment value
     */
    private final RequestedReplenishmentValueField requestedReplenishmentValue = new RequestedReplenishmentValueField();

    /**
     * Risk counter value after processing replenishment request.
     */
    private final ActiveCounterValueField activeCounterValue = new ActiveCounterValueField();

    /**
     * Current Set Contract limit for triggering purge
     */
    private final SetContractLimitField setContractLimit = new SetContractLimitField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(badge, messageId, underlyingSymbol, statusCode, requestedReplenishmentValue, activeCounterValue, setContractLimit);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Participant identifier
     *
     * @return the Badge field
     */
    public BadgeField badge() {
        return badge;
    }

    /**
     * Message ID. Binary data type: any combination of bits.
     *
     * @return the MessageId field
     */
    public MessageIdField messageId() {
        return messageId;
    }

    /**
     * Denotes the unique underlying stock symbol for the option symbol. Normally matches the stock symbol.
     *
     * @return the UnderlyingSymbol field
     */
    public UnderlyingSymbolField underlyingSymbol() {
        return underlyingSymbol;
    }

    /**
     * See Status Code Appendix
     *
     * @return the StatusCode field
     */
    public StatusCodeField statusCode() {
        return statusCode;
    }

    /**
     * Echo requested replenishment value
     *
     * @return the RequestedReplenishmentValue field
     */
    public RequestedReplenishmentValueField requestedReplenishmentValue() {
        return requestedReplenishmentValue;
    }

    /**
     * Risk counter value after processing replenishment request.
     *
     * @return the ActiveCounterValue field
     */
    public ActiveCounterValueField activeCounterValue() {
        return activeCounterValue;
    }

    /**
     * Current Set Contract limit for triggering purge
     *
     * @return the SetContractLimit field
     */
    public SetContractLimitField setContractLimit() {
        return setContractLimit;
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
        if (!badge.parse(data, cursor)) {
            return false;
        }
        cursor += BadgeField.BYTE_LENGTH;
        if (!messageId.parse(data, cursor)) {
            return false;
        }
        cursor += MessageIdField.BYTE_LENGTH;
        if (!underlyingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolField.BYTE_LENGTH;
        if (!statusCode.parse(data, cursor)) {
            return false;
        }
        cursor += StatusCodeField.BYTE_LENGTH;
        if (!requestedReplenishmentValue.parse(data, cursor)) {
            return false;
        }
        cursor += RequestedReplenishmentValueField.BYTE_LENGTH;
        if (!activeCounterValue.parse(data, cursor)) {
            return false;
        }
        cursor += ActiveCounterValueField.BYTE_LENGTH;
        return setContractLimit.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = badge.encode(data, cursor);
        cursor = messageId.encode(data, cursor);
        cursor = underlyingSymbol.encode(data, cursor);
        cursor = statusCode.encode(data, cursor);
        cursor = requestedReplenishmentValue.encode(data, cursor);
        cursor = activeCounterValue.encode(data, cursor);
        cursor = setContractLimit.encode(data, cursor);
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
            case "Badge" -> Optional.of(badge);
            case "MessageId" -> Optional.of(messageId);
            case "UnderlyingSymbol" -> Optional.of(underlyingSymbol);
            case "StatusCode" -> Optional.of(statusCode);
            case "RequestedReplenishmentValue" -> Optional.of(requestedReplenishmentValue);
            case "ActiveCounterValue" -> Optional.of(activeCounterValue);
            case "SetContractLimit" -> Optional.of(setContractLimit);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ActiveQpSelfReplenishmentRequestReentryReplyMessage message)) {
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
        if (!(other instanceof ActiveQpSelfReplenishmentRequestReentryReplyMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
