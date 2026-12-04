package omi.sse.ssesecurities.mdgw.is120.v0_63.messages.public_;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.ApplbegseqnumField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.ApplendseqnumField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.RejecttextField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.ResendstatusField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.ResendtypeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.RetransmissionMessageChannelnoField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Field;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Message;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.PrintOptions;

/**
 * Represents the RetransmissionMessage message from the Mdgw protocol.
 *
 * <p>The retransmission message is used to request market data on a channel that supports retransmission. For application messages that can be retransmitted (all types of tick-by-tick market data messages), if application messages are missing, the user can send a retransmission message upstream, which represents a retransmission request. The upstream handles retransmission requests in a "request–reply" manner: it returns the data to be retransmitted according to the start and end sequence numbers specified in the retransmission message, and after the retransmission is complete it returns a retransmission message reporting that the retransmission is complete; if the retransmission fails, it returns a retransmission message reporting that the retransmission failed. The upstream system supports retransmission of only one message gap at a time; when the upstream receives multiple retransmission requests, it returns a retransmission failure for the other request messages. For tick-by-tick market data, the channel code and the message record number can be used to determine whether messages have been lost. When the message record number received is &lt;= the largest message record number already received on this channel, the message has already been received and should be ignored. When the message record number received is &gt; the largest message record number already received +1 (for example, the largest message record number received is 100 and the new message record number is 102), messages have been lost, and the lost data should be recovered by sending a retransmission request.</p>
 */
public final class RetransmissionMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Retransmission Message";

    /**
     * Channel number
     */
    private final RetransmissionMessageChannelnoField retransmissionMessageChannelno = new RetransmissionMessageChannelnoField();

    /**
     * Retransmission category
     */
    private final ResendtypeField resendtype = new ResendtypeField();

    /**
     * Retransmission start message record number. The value is greater than 0.
     */
    private final ApplbegseqnumField applbegseqnum = new ApplbegseqnumField();

    /**
     * Retransmission end message record number. When the value is 0, the exchange sets this field to the largest message record number published on this channel; in a reply, the value is the largest message record number actually transmitted.
     */
    private final ApplendseqnumField applendseqnum = new ApplendseqnumField();

    /**
     * Valid only in retransmission reply messages.
     */
    private final ResendstatusField resendstatus = new ResendstatusField();

    /**
     * Valid only in retransmission reply messages. Gives the reason the retransmission was rejected (if any).
     */
    private final RejecttextField rejecttext = new RejecttextField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(retransmissionMessageChannelno, resendtype, applbegseqnum, applendseqnum, resendstatus, rejecttext);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Channel number
     *
     * @return the RetransmissionMessageChannelno field
     */
    public RetransmissionMessageChannelnoField retransmissionMessageChannelno() {
        return retransmissionMessageChannelno;
    }

    /**
     * Retransmission category
     *
     * @return the Resendtype field
     */
    public ResendtypeField resendtype() {
        return resendtype;
    }

    /**
     * Retransmission start message record number. The value is greater than 0.
     *
     * @return the Applbegseqnum field
     */
    public ApplbegseqnumField applbegseqnum() {
        return applbegseqnum;
    }

    /**
     * Retransmission end message record number. When the value is 0, the exchange sets this field to the largest message record number published on this channel; in a reply, the value is the largest message record number actually transmitted.
     *
     * @return the Applendseqnum field
     */
    public ApplendseqnumField applendseqnum() {
        return applendseqnum;
    }

    /**
     * Valid only in retransmission reply messages.
     *
     * @return the Resendstatus field
     */
    public ResendstatusField resendstatus() {
        return resendstatus;
    }

    /**
     * Valid only in retransmission reply messages. Gives the reason the retransmission was rejected (if any).
     *
     * @return the Rejecttext field
     */
    public RejecttextField rejecttext() {
        return rejecttext;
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
        if (!retransmissionMessageChannelno.parse(data, cursor)) {
            return false;
        }
        cursor += RetransmissionMessageChannelnoField.BYTE_LENGTH;
        if (!resendtype.parse(data, cursor)) {
            return false;
        }
        cursor += ResendtypeField.BYTE_LENGTH;
        if (!applbegseqnum.parse(data, cursor)) {
            return false;
        }
        cursor += ApplbegseqnumField.BYTE_LENGTH;
        if (!applendseqnum.parse(data, cursor)) {
            return false;
        }
        cursor += ApplendseqnumField.BYTE_LENGTH;
        if (!resendstatus.parse(data, cursor)) {
            return false;
        }
        cursor += ResendstatusField.BYTE_LENGTH;
        return rejecttext.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = retransmissionMessageChannelno.encode(data, cursor);
        cursor = resendtype.encode(data, cursor);
        cursor = applbegseqnum.encode(data, cursor);
        cursor = applendseqnum.encode(data, cursor);
        cursor = resendstatus.encode(data, cursor);
        cursor = rejecttext.encode(data, cursor);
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
            case "RetransmissionMessageChannelno" -> Optional.of(retransmissionMessageChannelno);
            case "Resendtype" -> Optional.of(resendtype);
            case "Applbegseqnum" -> Optional.of(applbegseqnum);
            case "Applendseqnum" -> Optional.of(applendseqnum);
            case "Resendstatus" -> Optional.of(resendstatus);
            case "Rejecttext" -> Optional.of(rejecttext);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RetransmissionMessage message)) {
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
        if (!(other instanceof RetransmissionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
