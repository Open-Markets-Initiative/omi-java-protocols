package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ApplBegSeqNumField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ApplEndSeqNumField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ChannelNoField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.NewsIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.RejectTextField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ResendStatusField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ResendTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * Represents the RetransmittingMessage message from the MulticastMarketData protocol.
 *
 * <p>Vendor Supplied System sends a re-transmission message to Market Data GateWay, which returns the re-transmission data needed followed by a re-transmission message indicating completion, or the failure reason if it fails. Market Data GateWay handles multiple requests in the order in which they arrive, so this message type is transmitted by both sides; ResendStatus and RejectText are only effective on the gateway reply.</p>
 */
public final class RetransmittingMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Retransmitting Message";

    /**
     * Category of Re-transmission
     */
    private final ResendTypeField resendType = new ResendTypeField();

    /**
     * Channel code
     */
    private final ChannelNoField channelNo = new ChannelNoField();

    /**
     * The starting sequence number, effective when ResendType=1, indicating the area of record number
     */
    private final ApplBegSeqNumField applBegSeqNum = new ApplBegSeqNumField();

    /**
     * The ending sequence number. When ResendType=1 it indicates the area of record number. When ApplEndSeqNum=0 the Market Data GateWay sets it to the max value of this channel data record in memory on receiving the request
     */
    private final ApplEndSeqNumField applEndSeqNum = new ApplEndSeqNumField();

    /**
     * Unique mark of the announcement. Empty strings indicate announcement summary, which will be sent repeatedly
     */
    private final NewsIdField newsId = new NewsIdField();

    /**
     * Re-transmitting status, only effective when the Market Data GateWay front-end processor returns to the Vendor Supplied System server
     */
    private final ResendStatusField resendStatus = new ResendStatusField();

    /**
     * Only effective when the Market Data GateWay front-end processor returns to the Vendor Supplied System server. If the request is rejected the failure code is returned in this field
     */
    private final RejectTextField rejectText = new RejectTextField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(resendType, channelNo, applBegSeqNum, applEndSeqNum, newsId, resendStatus, rejectText);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Category of Re-transmission
     *
     * @return the ResendType field
     */
    public ResendTypeField resendType() {
        return resendType;
    }

    /**
     * Channel code
     *
     * @return the ChannelNo field
     */
    public ChannelNoField channelNo() {
        return channelNo;
    }

    /**
     * The starting sequence number, effective when ResendType=1, indicating the area of record number
     *
     * @return the ApplBegSeqNum field
     */
    public ApplBegSeqNumField applBegSeqNum() {
        return applBegSeqNum;
    }

    /**
     * The ending sequence number. When ResendType=1 it indicates the area of record number. When ApplEndSeqNum=0 the Market Data GateWay sets it to the max value of this channel data record in memory on receiving the request
     *
     * @return the ApplEndSeqNum field
     */
    public ApplEndSeqNumField applEndSeqNum() {
        return applEndSeqNum;
    }

    /**
     * Unique mark of the announcement. Empty strings indicate announcement summary, which will be sent repeatedly
     *
     * @return the NewsId field
     */
    public NewsIdField newsId() {
        return newsId;
    }

    /**
     * Re-transmitting status, only effective when the Market Data GateWay front-end processor returns to the Vendor Supplied System server
     *
     * @return the ResendStatus field
     */
    public ResendStatusField resendStatus() {
        return resendStatus;
    }

    /**
     * Only effective when the Market Data GateWay front-end processor returns to the Vendor Supplied System server. If the request is rejected the failure code is returned in this field
     *
     * @return the RejectText field
     */
    public RejectTextField rejectText() {
        return rejectText;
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
        if (!resendType.parse(data, cursor)) {
            return false;
        }
        cursor += ResendTypeField.BYTE_LENGTH;
        if (!channelNo.parse(data, cursor)) {
            return false;
        }
        cursor += ChannelNoField.BYTE_LENGTH;
        if (!applBegSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += ApplBegSeqNumField.BYTE_LENGTH;
        if (!applEndSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += ApplEndSeqNumField.BYTE_LENGTH;
        if (!newsId.parse(data, cursor)) {
            return false;
        }
        cursor += NewsIdField.BYTE_LENGTH;
        if (!resendStatus.parse(data, cursor)) {
            return false;
        }
        cursor += ResendStatusField.BYTE_LENGTH;
        return rejectText.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = resendType.encode(data, cursor);
        cursor = channelNo.encode(data, cursor);
        cursor = applBegSeqNum.encode(data, cursor);
        cursor = applEndSeqNum.encode(data, cursor);
        cursor = newsId.encode(data, cursor);
        cursor = resendStatus.encode(data, cursor);
        cursor = rejectText.encode(data, cursor);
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
            case "ResendType" -> Optional.of(resendType);
            case "ChannelNo" -> Optional.of(channelNo);
            case "ApplBegSeqNum" -> Optional.of(applBegSeqNum);
            case "ApplEndSeqNum" -> Optional.of(applEndSeqNum);
            case "NewsId" -> Optional.of(newsId);
            case "ResendStatus" -> Optional.of(resendStatus);
            case "RejectText" -> Optional.of(rejectText);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RetransmittingMessage message)) {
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
        if (!(other instanceof RetransmittingMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
