package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.ApCodeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.AppendNoField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.CancelOrderSecField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.FcmIdField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.KeyValueField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.RequestStartSeqField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.SessionIdField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.StatusCodeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.SystemTypeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Field;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Message;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.PrintOptions;

/**
 * Represents the RequestLogonMessage message from the ClearingMember protocol.
 *
 * <p>Request logon, sent by the futures commission merchant to Taifex with the start sequence of the messages it requests Taifex to resend.</p>
 */
public final class RequestLogonMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '(';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Request Logon Message";

    /**
     * Status code, referring to the Error Message Tables.
     */
    private final StatusCodeField statusCode = new StatusCodeField();

    /**
     * Appended check value, a three-digit random number the futures commission merchant is asked to include in its logon message for the calculation of KEY-VALUE.
     */
    private final AppendNoField appendNo = new AppendNoField();

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     */
    private final FcmIdField fcmId = new FcmIdField();

    /**
     * Tcp connection session number, connection to the trading system being allowed only if fcm_id and session_id are provided together.
     */
    private final SessionIdField sessionId = new SessionIdField();

    /**
     * System type, naming the market and the trading session.
     */
    private final SystemTypeField systemType = new SystemTypeField();

    /**
     * Application system code, naming the line the session joins.
     */
    private final ApCodeField apCode = new ApCodeField();

    /**
     * Key value, the two-digit number at the thousandth and hundredth place of append_no multiplied by the password the futures commission merchant set on line application.
     */
    private final KeyValueField keyValue = new KeyValueField();

    /**
     * The start message No this time, entered as 0 for the Clearing member order and execution report Line and the TMPDC Session.
     */
    private final RequestStartSeqField requestStartSeq = new RequestStartSeqField();

    /**
     * Reject order second on an order line, and the reply data per second in units of 100 on a TMPCM or TMPDC session.
     */
    private final CancelOrderSecField cancelOrderSec = new CancelOrderSecField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(statusCode, appendNo, fcmId, sessionId, systemType, apCode, keyValue, requestStartSeq, cancelOrderSec);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Status code, referring to the Error Message Tables.
     *
     * @return the StatusCode field
     */
    public StatusCodeField statusCode() {
        return statusCode;
    }

    /**
     * Appended check value, a three-digit random number the futures commission merchant is asked to include in its logon message for the calculation of KEY-VALUE.
     *
     * @return the AppendNo field
     */
    public AppendNoField appendNo() {
        return appendNo;
    }

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     *
     * @return the FcmId field
     */
    public FcmIdField fcmId() {
        return fcmId;
    }

    /**
     * Tcp connection session number, connection to the trading system being allowed only if fcm_id and session_id are provided together.
     *
     * @return the SessionId field
     */
    public SessionIdField sessionId() {
        return sessionId;
    }

    /**
     * System type, naming the market and the trading session.
     *
     * @return the SystemType field
     */
    public SystemTypeField systemType() {
        return systemType;
    }

    /**
     * Application system code, naming the line the session joins.
     *
     * @return the ApCode field
     */
    public ApCodeField apCode() {
        return apCode;
    }

    /**
     * Key value, the two-digit number at the thousandth and hundredth place of append_no multiplied by the password the futures commission merchant set on line application.
     *
     * @return the KeyValue field
     */
    public KeyValueField keyValue() {
        return keyValue;
    }

    /**
     * The start message No this time, entered as 0 for the Clearing member order and execution report Line and the TMPDC Session.
     *
     * @return the RequestStartSeq field
     */
    public RequestStartSeqField requestStartSeq() {
        return requestStartSeq;
    }

    /**
     * Reject order second on an order line, and the reply data per second in units of 100 on a TMPCM or TMPDC session.
     *
     * @return the CancelOrderSec field
     */
    public CancelOrderSecField cancelOrderSec() {
        return cancelOrderSec;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!statusCode.parse(data, cursor)) {
            return false;
        }
        cursor += StatusCodeField.BYTE_LENGTH;
        if (!appendNo.parse(data, cursor)) {
            return false;
        }
        cursor += AppendNoField.BYTE_LENGTH;
        if (!fcmId.parse(data, cursor)) {
            return false;
        }
        cursor += FcmIdField.BYTE_LENGTH;
        if (!sessionId.parse(data, cursor)) {
            return false;
        }
        cursor += SessionIdField.BYTE_LENGTH;
        if (!systemType.parse(data, cursor)) {
            return false;
        }
        cursor += SystemTypeField.BYTE_LENGTH;
        if (!apCode.parse(data, cursor)) {
            return false;
        }
        cursor += ApCodeField.BYTE_LENGTH;
        if (!keyValue.parse(data, cursor)) {
            return false;
        }
        cursor += KeyValueField.BYTE_LENGTH;
        if (!requestStartSeq.parse(data, cursor)) {
            return false;
        }
        cursor += RequestStartSeqField.BYTE_LENGTH;
        return cancelOrderSec.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = statusCode.encode(data, cursor);
        cursor = appendNo.encode(data, cursor);
        cursor = fcmId.encode(data, cursor);
        cursor = sessionId.encode(data, cursor);
        cursor = systemType.encode(data, cursor);
        cursor = apCode.encode(data, cursor);
        cursor = keyValue.encode(data, cursor);
        cursor = requestStartSeq.encode(data, cursor);
        cursor = cancelOrderSec.encode(data, cursor);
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
            case "StatusCode" -> Optional.of(statusCode);
            case "AppendNo" -> Optional.of(appendNo);
            case "FcmId" -> Optional.of(fcmId);
            case "SessionId" -> Optional.of(sessionId);
            case "SystemType" -> Optional.of(systemType);
            case "ApCode" -> Optional.of(apCode);
            case "KeyValue" -> Optional.of(keyValue);
            case "RequestStartSeq" -> Optional.of(requestStartSeq);
            case "CancelOrderSec" -> Optional.of(cancelOrderSec);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RequestLogonMessage message)) {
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
        if (!(other instanceof RequestLogonMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
