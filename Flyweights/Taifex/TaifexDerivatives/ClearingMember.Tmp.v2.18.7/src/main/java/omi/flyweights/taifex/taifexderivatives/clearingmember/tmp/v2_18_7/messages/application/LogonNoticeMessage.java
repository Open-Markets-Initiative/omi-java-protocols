package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums.EncryptMethod;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums.StatusCode;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums.SystemType;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Message;

/**
 * Represents the LogonNoticeMessage message from the ClearingMember protocol.
 *
 * <p>
 * Logon notice message, carrying the sequence No of the last message Taifex sent the futures commission merchant in the session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonNoticeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Notice Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #statusCode()} starts, from the message's start.
     */
    public static final int STATUS_CODE_OFFSET = 0;

    /**
     * Where {@link #appendNo()} starts, from the message's start.
     */
    public static final int APPEND_NO_OFFSET = 1;

    /**
     * Where {@link #endOutBoundNum()} starts, from the message's start.
     */
    public static final int END_OUT_BOUND_NUM_OFFSET = 3;

    /**
     * Where {@link #systemType()} starts, from the message's start.
     */
    public static final int SYSTEM_TYPE_OFFSET = 7;

    /**
     * Where {@link #encryptMethod()} starts, from the message's start.
     */
    public static final int ENCRYPT_METHOD_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonNoticeMessage() {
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
     * The last end message No, the number of the last valid response message Taifex sent the futures commission merchant.
     *
     * @return the value
     */
    public long endOutBoundNum() {
        return Codec.getIntBE(buffer, offset + END_OUT_BOUND_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * Encryption method, 0 if unencrypted.
     *
     * @return the value, or null when the protocol declares none for {@link #encryptMethodRaw()}
     */
    public EncryptMethod encryptMethod() {
        return EncryptMethod.get(encryptMethodRaw());
    }

    /**
     * Encryption method, 0 if unencrypted.
     *
     * @return the value as it was sent
     */
    public short encryptMethodRaw() {
        return (short) (buffer.getByte(offset + ENCRYPT_METHOD_OFFSET) & 0xFF);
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
        builder.append(", endOutBoundNum=").append(endOutBoundNum());
        SystemType systemType = systemType();
        if (systemType == null) {
            builder.append(", systemType=").append(systemTypeRaw());
        }
        else {
            builder.append(", systemType=").append(systemType.name());
        }
        EncryptMethod encryptMethod = encryptMethod();
        if (encryptMethod == null) {
            builder.append(", encryptMethod=").append(encryptMethodRaw());
        }
        else {
            builder.append(", encryptMethod=").append(encryptMethod.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
