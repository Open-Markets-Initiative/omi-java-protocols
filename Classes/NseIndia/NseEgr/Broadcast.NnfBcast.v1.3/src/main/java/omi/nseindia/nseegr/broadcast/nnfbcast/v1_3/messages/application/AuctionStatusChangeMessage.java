package omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.ActionCodeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AuctionNumberField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AuctionStatusCharField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.BroadcastDestinationField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.BroadcastMessageField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.BroadcastMessageLengthField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.structs.SecInfo;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Field;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Message;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.PrintOptions;

/**
 * Represents the AuctionStatusChangeMessage message from the Broadcast protocol.
 *
 * <p>Sent when the status of an auction changes</p>
 */
public final class AuctionStatusChangeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 262;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Auction Status Change Message";

    /**
     * Auction number.
     */
    private final AuctionNumberField auctionNumber = new AuctionNumberField();

    /**
     * Status of the auction.
     */
    private final AuctionStatusCharField auctionStatusChar = new AuctionStatusCharField();

    /**
     * Contains the action code to indicate the action taken.
     */
    private final ActionCodeField actionCode = new ActionCodeField();

    /**
     * Destination the broadcast is intended for
     */
    private final BroadcastDestinationField broadcastDestination = new BroadcastDestinationField();

    /**
     * Length of the broadcast message.
     */
    private final BroadcastMessageLengthField broadcastMessageLength = new BroadcastMessageLengthField();

    /**
     * Contents of the broadcast message.
     */
    private final BroadcastMessageField broadcastMessage = new BroadcastMessageField();

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(secInfo.fields(), List.<Field>of(auctionNumber), List.<Field>of(auctionStatusChar), List.<Field>of(actionCode), List.<Field>of(broadcastDestination), List.<Field>of(broadcastMessageLength), List.<Field>of(broadcastMessage)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Auction number.
     *
     * @return the AuctionNumber field
     */
    public AuctionNumberField auctionNumber() {
        return auctionNumber;
    }

    /**
     * Status of the auction.
     *
     * @return the AuctionStatusChar field
     */
    public AuctionStatusCharField auctionStatusChar() {
        return auctionStatusChar;
    }

    /**
     * Contains the action code to indicate the action taken.
     *
     * @return the ActionCode field
     */
    public ActionCodeField actionCode() {
        return actionCode;
    }

    /**
     * Destination the broadcast is intended for
     *
     * @return the BroadcastDestination field
     */
    public BroadcastDestinationField broadcastDestination() {
        return broadcastDestination;
    }

    /**
     * Length of the broadcast message.
     *
     * @return the BroadcastMessageLength field
     */
    public BroadcastMessageLengthField broadcastMessageLength() {
        return broadcastMessageLength;
    }

    /**
     * Contents of the broadcast message.
     *
     * @return the BroadcastMessage field
     */
    public BroadcastMessageField broadcastMessage() {
        return broadcastMessage;
    }

    /**
     * SEC_INFO
     *
     * @return the SecInfo record
     */
    public SecInfo secInfo() {
        return secInfo;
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
        if (!secInfo.parseFrom(data, cursor, end - 250)) {
            return false;
        }
        cursor += secInfo.byteLength();
        if (!auctionNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionNumberField.BYTE_LENGTH;
        if (!auctionStatusChar.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionStatusCharField.BYTE_LENGTH;
        if (!actionCode.parse(data, cursor)) {
            return false;
        }
        cursor += ActionCodeField.BYTE_LENGTH;
        if (!broadcastDestination.parse(data, cursor)) {
            return false;
        }
        cursor += BroadcastDestinationField.BYTE_LENGTH;
        if (!broadcastMessageLength.parse(data, cursor)) {
            return false;
        }
        cursor += BroadcastMessageLengthField.BYTE_LENGTH;
        return broadcastMessage.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = secInfo.encode(data, cursor);
        cursor = auctionNumber.encode(data, cursor);
        cursor = auctionStatusChar.encode(data, cursor);
        cursor = actionCode.encode(data, cursor);
        cursor = broadcastDestination.encode(data, cursor);
        cursor = broadcastMessageLength.encode(data, cursor);
        cursor = broadcastMessage.encode(data, cursor);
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
        secInfo.clear();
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
            case "AuctionNumber" -> Optional.of(auctionNumber);
            case "AuctionStatusChar" -> Optional.of(auctionStatusChar);
            case "ActionCode" -> Optional.of(actionCode);
            case "BroadcastDestination" -> Optional.of(broadcastDestination);
            case "BroadcastMessageLength" -> Optional.of(broadcastMessageLength);
            case "BroadcastMessage" -> Optional.of(broadcastMessage);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AuctionStatusChangeMessage message)) {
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
        if (!(other instanceof AuctionStatusChangeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
