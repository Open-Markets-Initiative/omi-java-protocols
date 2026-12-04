package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.messages.application;

import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums.ApCode;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums.StatusCode;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums.SystemType;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.types.Codec;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.types.Message;

/**
 * Represents the RequestLogonMessage message from the ClearingMember protocol.
 *
 * <p>
 * Request logon, sent by the futures commission merchant to Taifex with the start sequence of the messages it requests Taifex to resend.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestLogonMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request Logon Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #statusCode()} starts, from the message's start.
     */
    public static final int STATUS_CODE_OFFSET = 0;

    /**
     * Where {@link #appendNo()} starts, from the message's start.
     */
    public static final int APPEND_NO_OFFSET = 1;

    /**
     * Where {@link #fcmId()} starts, from the message's start.
     */
    public static final int FCM_ID_OFFSET = 3;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 5;

    /**
     * Where {@link #systemType()} starts, from the message's start.
     */
    public static final int SYSTEM_TYPE_OFFSET = 7;

    /**
     * Where {@link #apCode()} starts, from the message's start.
     */
    public static final int AP_CODE_OFFSET = 8;

    /**
     * Where {@link #keyValue()} starts, from the message's start.
     */
    public static final int KEY_VALUE_OFFSET = 9;

    /**
     * Where {@link #requestStartSeq()} starts, from the message's start.
     */
    public static final int REQUEST_START_SEQ_OFFSET = 10;

    /**
     * Where {@link #cancelOrderSec()} starts, from the message's start.
     */
    public static final int CANCEL_ORDER_SEC_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestLogonMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Status code, referring to the Error Message Tables.
     *
     * @return the value, or null when the protocol declares none for {@link #statusCodeRaw()}
     */
    public StatusCode statusCode() {
        return StatusCode.get(statusCodeRaw());
    }

    /**
     * Status code, referring to the Error Message Tables.
     *
     * @return the value as it was sent
     */
    public short statusCodeRaw() {
        return (short) (buffer.getByte(offset + STATUS_CODE_OFFSET) & 0xFF);
    }

    /**
     * Appended check value, a three-digit random number the futures commission merchant is asked to include in its logon message for the calculation of KEY-VALUE.
     *
     * @return the value
     */
    public int appendNo() {
        return Codec.getShortBE(buffer, offset + APPEND_NO_OFFSET) & 0xFFFF;
    }

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     *
     * @return the value
     */
    public int fcmId() {
        return Codec.getShortBE(buffer, offset + FCM_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Tcp connection session number, connection to the trading system being allowed only if fcm_id and session_id are provided together.
     *
     * @return the value
     */
    public int sessionId() {
        return Codec.getShortBE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * System type, naming the market and the trading session.
     *
     * @return the value, or null when the protocol declares none for {@link #systemTypeRaw()}
     */
    public SystemType systemType() {
        return SystemType.get(systemTypeRaw());
    }

    /**
     * System type, naming the market and the trading session.
     *
     * @return the value as it was sent
     */
    public short systemTypeRaw() {
        return (short) (buffer.getByte(offset + SYSTEM_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Application system code, naming the line the session joins.
     *
     * @return the value, or null when the protocol declares none for {@link #apCodeRaw()}
     */
    public ApCode apCode() {
        return ApCode.get(apCodeRaw());
    }

    /**
     * Application system code, naming the line the session joins.
     *
     * @return the value as it was sent
     */
    public short apCodeRaw() {
        return (short) (buffer.getByte(offset + AP_CODE_OFFSET) & 0xFF);
    }

    /**
     * Key value, the two-digit number at the thousandth and hundredth place of append_no multiplied by the password the futures commission merchant set on line application.
     *
     * @return the value
     */
    public short keyValue() {
        return (short) (buffer.getByte(offset + KEY_VALUE_OFFSET) & 0xFF);
    }

    /**
     * The start message No this time, entered as 0 for the Clearing member order and execution report Line and the TMPDC Session.
     *
     * @return the value
     */
    public long requestStartSeq() {
        return Codec.getIntBE(buffer, offset + REQUEST_START_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reject order second on an order line, and the reply data per second in units of 100 on a TMPCM or TMPDC session.
     *
     * @return the value
     */
    public short cancelOrderSec() {
        return (short) (buffer.getByte(offset + CANCEL_ORDER_SEC_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        StatusCode statusCode = statusCode();
        if (statusCode == null) {
            builder.append("statusCode=").append(statusCodeRaw());
        }
        else {
            builder.append("statusCode=").append(statusCode.name());
        }
        builder.append(", appendNo=").append(appendNo());
        builder.append(", fcmId=").append(fcmId());
        builder.append(", sessionId=").append(sessionId());
        SystemType systemType = systemType();
        if (systemType == null) {
            builder.append(", systemType=").append(systemTypeRaw());
        }
        else {
            builder.append(", systemType=").append(systemType.name());
        }
        ApCode apCode = apCode();
        if (apCode == null) {
            builder.append(", apCode=").append(apCodeRaw());
        }
        else {
            builder.append(", apCode=").append(apCode.name());
        }
        builder.append(", keyValue=").append(keyValue());
        builder.append(", requestStartSeq=").append(requestStartSeq());
        builder.append(", cancelOrderSec=").append(cancelOrderSec());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
