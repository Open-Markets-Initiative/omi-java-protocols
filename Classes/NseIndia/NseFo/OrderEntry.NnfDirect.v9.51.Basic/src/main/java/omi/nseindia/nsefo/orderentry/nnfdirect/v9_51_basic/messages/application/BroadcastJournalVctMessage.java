package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ActionCodeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BranchNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BroadCastMessageField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BroadCastMessageLengthField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BrokerNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.StBcastDestinationField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.PrintOptions;

/**
 * Represents the BroadcastJournalVctMessage message from the OrderEntry protocol.
 *
 * <p>Carries a general message broadcast to the trading terminals; BCAST_MKT_ORD_RSTRCTN_MSG (6532) is sent in this structure when the preopen market order entry restriction period begins</p>
 */
public final class BroadcastJournalVctMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 279;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Broadcast Journal Vct Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 12, 26 };

    /**
     * Branch number of the trader's branch
     */
    private final BranchNumberField branchNumber = new BranchNumberField();

    /**
     * Trading member Id
     */
    private final BrokerNumberField brokerNumber = new BrokerNumberField();

    /**
     * Action code indicating the action taken
     */
    private final ActionCodeField actionCode = new ActionCodeField();

    /**
     * Destinations the broadcast is intended for
     */
    private final StBcastDestinationField stBcastDestination = new StBcastDestinationField();

    /**
     * Length of the message text
     */
    private final BroadCastMessageLengthField broadCastMessageLength = new BroadCastMessageLengthField();

    /**
     * Text of the message
     */
    private final BroadCastMessageField broadCastMessage = new BroadCastMessageField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(branchNumber, brokerNumber, actionCode, stBcastDestination, broadCastMessageLength, broadCastMessage);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Branch number of the trader's branch
     *
     * @return the BranchNumber field
     */
    public BranchNumberField branchNumber() {
        return branchNumber;
    }

    /**
     * Trading member Id
     *
     * @return the BrokerNumber field
     */
    public BrokerNumberField brokerNumber() {
        return brokerNumber;
    }

    /**
     * Action code indicating the action taken
     *
     * @return the ActionCode field
     */
    public ActionCodeField actionCode() {
        return actionCode;
    }

    /**
     * Destinations the broadcast is intended for
     *
     * @return the StBcastDestination field
     */
    public StBcastDestinationField stBcastDestination() {
        return stBcastDestination;
    }

    /**
     * Length of the message text
     *
     * @return the BroadCastMessageLength field
     */
    public BroadCastMessageLengthField broadCastMessageLength() {
        return broadCastMessageLength;
    }

    /**
     * Text of the message
     *
     * @return the BroadCastMessage field
     */
    public BroadCastMessageField broadCastMessage() {
        return broadCastMessage;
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
        if (!branchNumber.parse(data, cursor)) {
            return false;
        }
        cursor += BranchNumberField.BYTE_LENGTH;
        if (!brokerNumber.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerNumberField.BYTE_LENGTH;
        if (!actionCode.parse(data, cursor)) {
            return false;
        }
        cursor += ActionCodeField.BYTE_LENGTH;
        if (!stBcastDestination.parse(data, cursor)) {
            return false;
        }
        cursor += StBcastDestinationField.BYTE_LENGTH;
        cursor += 26; // padding
        if (!broadCastMessageLength.parse(data, cursor)) {
            return false;
        }
        cursor += BroadCastMessageLengthField.BYTE_LENGTH;
        return broadCastMessage.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = branchNumber.encode(data, cursor);
        cursor = brokerNumber.encode(data, cursor);
        cursor = actionCode.encode(data, cursor);
        cursor = stBcastDestination.encode(data, cursor);
        if (buffer != null && buffer.length >= 38) {
            System.arraycopy(buffer, 12, data, cursor, 26); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 26, (byte) 0); // padding
        }
        cursor += 26;
        cursor = broadCastMessageLength.encode(data, cursor);
        cursor = broadCastMessage.encode(data, cursor);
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
            case "BranchNumber" -> Optional.of(branchNumber);
            case "BrokerNumber" -> Optional.of(brokerNumber);
            case "ActionCode" -> Optional.of(actionCode);
            case "StBcastDestination" -> Optional.of(stBcastDestination);
            case "BroadCastMessageLength" -> Optional.of(broadCastMessageLength);
            case "BroadCastMessage" -> Optional.of(broadCastMessage);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BroadcastJournalVctMessage message)) {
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
        if (!(other instanceof BroadcastJournalVctMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
