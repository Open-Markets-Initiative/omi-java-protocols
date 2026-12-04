package omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.ApplIdField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.ApplSeqNoField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MdHaltReasonField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MdSecurityTradingStatusField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MdSubBookTypeField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.SecurityIdField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.TransactTimeField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.Field;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.PrintOptions;

/**
 * Represents the SecurityStatusMessage message from the MarketData protocol.
 *
 * <p>SecurityStatusMessage</p>
 */
public final class SecurityStatusMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Security Status Message";

    /**
     * TransactTime
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * ApplID
     */
    private final ApplIdField applId = new ApplIdField();

    /**
     * ApplSeqNo
     */
    private final ApplSeqNoField applSeqNo = new ApplSeqNoField();

    /**
     * SecurityID
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * MDSecurityTradingStatus
     */
    private final MdSecurityTradingStatusField mdSecurityTradingStatus = new MdSecurityTradingStatusField();

    /**
     * MDSubBookType
     */
    private final MdSubBookTypeField mdSubBookType = new MdSubBookTypeField();

    /**
     * MDHaltReason
     */
    private final MdHaltReasonField mdHaltReason = new MdHaltReasonField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTime, applId, applSeqNo, securityId, mdSecurityTradingStatus, mdSubBookType, mdHaltReason);

    private byte[] buffer;

    private boolean decoded;

    /**
     * TransactTime
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * ApplID
     *
     * @return the ApplId field
     */
    public ApplIdField applId() {
        return applId;
    }

    /**
     * ApplSeqNo
     *
     * @return the ApplSeqNo field
     */
    public ApplSeqNoField applSeqNo() {
        return applSeqNo;
    }

    /**
     * SecurityID
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * MDSecurityTradingStatus
     *
     * @return the MdSecurityTradingStatus field
     */
    public MdSecurityTradingStatusField mdSecurityTradingStatus() {
        return mdSecurityTradingStatus;
    }

    /**
     * MDSubBookType
     *
     * @return the MdSubBookType field
     */
    public MdSubBookTypeField mdSubBookType() {
        return mdSubBookType;
    }

    /**
     * MDHaltReason
     *
     * @return the MdHaltReason field
     */
    public MdHaltReasonField mdHaltReason() {
        return mdHaltReason;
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
        return Optional.ofNullable(transactTime.value());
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
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!applId.parse(data, cursor)) {
            return false;
        }
        cursor += ApplIdField.BYTE_LENGTH;
        if (!applSeqNo.parse(data, cursor)) {
            return false;
        }
        cursor += ApplSeqNoField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!mdSecurityTradingStatus.parse(data, cursor)) {
            return false;
        }
        cursor += MdSecurityTradingStatusField.BYTE_LENGTH;
        if (!mdSubBookType.parse(data, cursor)) {
            return false;
        }
        cursor += MdSubBookTypeField.BYTE_LENGTH;
        return mdHaltReason.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = transactTime.encode(data, cursor);
        cursor = applId.encode(data, cursor);
        cursor = applSeqNo.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = mdSecurityTradingStatus.encode(data, cursor);
        cursor = mdSubBookType.encode(data, cursor);
        cursor = mdHaltReason.encode(data, cursor);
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
            case "TransactTime" -> Optional.of(transactTime);
            case "ApplId" -> Optional.of(applId);
            case "ApplSeqNo" -> Optional.of(applSeqNo);
            case "SecurityId" -> Optional.of(securityId);
            case "MdSecurityTradingStatus" -> Optional.of(mdSecurityTradingStatus);
            case "MdSubBookType" -> Optional.of(mdSubBookType);
            case "MdHaltReason" -> Optional.of(mdHaltReason);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecurityStatusMessage message)) {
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
        if (!(other instanceof SecurityStatusMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
