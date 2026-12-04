package omi.athex.oasis.controlchannel.iocp.v5_1.messages.session;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.athex.oasis.controlchannel.iocp.v5_1.fields.ItypeField;
import omi.athex.oasis.controlchannel.iocp.v5_1.fields.RcategField;
import omi.athex.oasis.controlchannel.iocp.v5_1.fields.RidField;
import omi.athex.oasis.controlchannel.iocp.v5_1.fields.RrangebField;
import omi.athex.oasis.controlchannel.iocp.v5_1.fields.RrangeeField;
import omi.athex.oasis.controlchannel.iocp.v5_1.fields.SnumField;
import omi.athex.oasis.controlchannel.iocp.v5_1.fields.StateField;
import omi.athex.oasis.controlchannel.iocp.v5_1.types.Field;
import omi.athex.oasis.controlchannel.iocp.v5_1.types.Message;
import omi.athex.oasis.controlchannel.iocp.v5_1.types.PrintOptions;

/**
 * Represents the ClientRetransmissionMessage message from the ControlChannel protocol.
 *
 * <p>Sent by a client to begin, or to stop and purge, a retransmission</p>
 */
public final class ClientRetransmissionMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Client Retransmission Message";

    /**
     * Packet's Serial number, for future use
     */
    private final SnumField snum = new SnumField();

    /**
     * Transmission or retransmission state
     */
    private final StateField state = new StateField();

    /**
     * Retransmission ID
     */
    private final RidField rid = new RidField();

    /**
     * Instrument type to retransmit: all real time data feed for a time-sensitive account, Other feeds for a relaxed one
     */
    private final ItypeField itype = new ItypeField();

    /**
     * Retransmission category
     */
    private final RcategField rcateg = new RcategField();

    /**
     * The beginning of the retransmission range: 0 or less starts from the beginning
     */
    private final RrangebField rrangeb = new RrangebField();

    /**
     * The ending of the retransmission range: 0 or less retransmits to the end of the client's list
     */
    private final RrangeeField rrangee = new RrangeeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(snum, state, rid, itype, rcateg, rrangeb, rrangee);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Packet's Serial number, for future use
     *
     * @return the Snum field
     */
    public SnumField snum() {
        return snum;
    }

    /**
     * Transmission or retransmission state
     *
     * @return the State field
     */
    public StateField state() {
        return state;
    }

    /**
     * Retransmission ID
     *
     * @return the Rid field
     */
    public RidField rid() {
        return rid;
    }

    /**
     * Instrument type to retransmit: all real time data feed for a time-sensitive account, Other feeds for a relaxed one
     *
     * @return the Itype field
     */
    public ItypeField itype() {
        return itype;
    }

    /**
     * Retransmission category
     *
     * @return the Rcateg field
     */
    public RcategField rcateg() {
        return rcateg;
    }

    /**
     * The beginning of the retransmission range: 0 or less starts from the beginning
     *
     * @return the Rrangeb field
     */
    public RrangebField rrangeb() {
        return rrangeb;
    }

    /**
     * The ending of the retransmission range: 0 or less retransmits to the end of the client's list
     *
     * @return the Rrangee field
     */
    public RrangeeField rrangee() {
        return rrangee;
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
        if (!snum.parse(data, cursor)) {
            return false;
        }
        cursor += SnumField.BYTE_LENGTH;
        if (!state.parse(data, cursor)) {
            return false;
        }
        cursor += StateField.BYTE_LENGTH;
        if (!rid.parse(data, cursor)) {
            return false;
        }
        cursor += RidField.BYTE_LENGTH;
        if (!itype.parse(data, cursor)) {
            return false;
        }
        cursor += ItypeField.BYTE_LENGTH;
        if (!rcateg.parse(data, cursor)) {
            return false;
        }
        cursor += RcategField.BYTE_LENGTH;
        if (!rrangeb.parse(data, cursor)) {
            return false;
        }
        cursor += RrangebField.BYTE_LENGTH;
        return rrangee.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = snum.encode(data, cursor);
        cursor = state.encode(data, cursor);
        cursor = rid.encode(data, cursor);
        cursor = itype.encode(data, cursor);
        cursor = rcateg.encode(data, cursor);
        cursor = rrangeb.encode(data, cursor);
        cursor = rrangee.encode(data, cursor);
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
            case "Snum" -> Optional.of(snum);
            case "State" -> Optional.of(state);
            case "Rid" -> Optional.of(rid);
            case "Itype" -> Optional.of(itype);
            case "Rcateg" -> Optional.of(rcateg);
            case "Rrangeb" -> Optional.of(rrangeb);
            case "Rrangee" -> Optional.of(rrangee);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ClientRetransmissionMessage message)) {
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
        if (!(other instanceof ClientRetransmissionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
