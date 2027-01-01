package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.DropCopyFlag;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.ExecutionReportType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.MessageHandling;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.ResetSeqNumFlag;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.ResponseMode;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the LogonMessage message from the FixApi protocol.
 *
 * <p>
 * LogonMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

    /**
     * Where {@link #encryptMethod()} starts, from the message's start.
     */
    public static final int ENCRYPT_METHOD_OFFSET = 0;

    /**
     * Where {@link #heartBtInt()} starts, from the message's start.
     */
    public static final int HEART_BT_INT_OFFSET = 1;

    /**
     * Where {@link #resetSeqNumFlag()} starts, from the message's start.
     */
    public static final int RESET_SEQ_NUM_FLAG_OFFSET = 5;

    /**
     * Where {@link #messageHandling()} starts, from the message's start.
     */
    public static final int MESSAGE_HANDLING_OFFSET = 6;

    /**
     * Where {@link #responseMode()} starts, from the message's start.
     */
    public static final int RESPONSE_MODE_OFFSET = 7;

    /**
     * Where {@link #executionReportType()} starts, from the message's start.
     */
    public static final int EXECUTION_REPORT_TYPE_OFFSET = 8;

    /**
     * Where {@link #dropCopyFlag()} starts, from the message's start.
     */
    public static final int DROP_COPY_FLAG_OFFSET = 9;

    /**
     * Where {@link #recvWindow()} starts, from the message's start.
     */
    public static final int RECV_WINDOW_OFFSET = 10;

    /**
     * Where {@link #senderCompIdSenderCompIdLength()} starts, from the message's start.
     */
    public static final int SENDER_COMP_ID_SENDER_COMP_ID_LENGTH_OFFSET = 14;

    /**
     * Where {@link #senderCompIdData()} starts, from the message's start.
     */
    public static final int SENDER_COMP_ID_DATA_OFFSET = 15;

    private final TextView senderCompIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView targetCompIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView rawDataDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView usernameDataView = new TextView(0, (byte) ' ', false, false);

    private int senderCompIdDataStart;

    private int senderCompIdDataEnd;

    private int targetCompIdDataStart;

    private int targetCompIdDataEnd;

    private int rawDataDataStart;

    private int rawDataDataEnd;

    private int usernameDataStart;

    private int usernameDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = SENDER_COMP_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = senderCompIdSenderCompIdLength();
        if (count < 0) {
            throw new DecodeException("Logon Message states a Sender Comp Id Data of " + count + " bytes");
        }
        senderCompIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        senderCompIdDataEnd = (int) at;

        at = senderCompIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = targetCompIdTargetCompIdLength();
        if (count < 0) {
            throw new DecodeException("Logon Message states a Target Comp Id Data of " + count + " bytes");
        }
        targetCompIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        targetCompIdDataEnd = (int) at;

        at = targetCompIdDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = rawDataRawDataLength();
        if (count < 0) {
            throw new DecodeException("Logon Message states a Raw Data Data of " + count + " bytes");
        }
        rawDataDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        rawDataDataEnd = (int) at;

        at = rawDataDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = usernameUsernameLength();
        if (count < 0) {
            throw new DecodeException("Logon Message states a Username Data of " + count + " bytes");
        }
        usernameDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        usernameDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * EncryptMethod
     *
     * @return the value
     */
    public short encryptMethod() {
        return (short) (buffer.getByte(offset + ENCRYPT_METHOD_OFFSET) & 0xFF);
    }

    /**
     * HeartBtInt
     *
     * @return the value
     */
    public long heartBtInt() {
        return Codec.getIntLE(buffer, offset + HEART_BT_INT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ResetSeqNumFlag
     *
     * @return the value, or null when the protocol declares none for {@link #resetSeqNumFlagRaw()}
     */
    public ResetSeqNumFlag resetSeqNumFlag() {
        return ResetSeqNumFlag.get(resetSeqNumFlagRaw());
    }

    /**
     * ResetSeqNumFlag
     *
     * @return the value as it was sent
     */
    public short resetSeqNumFlagRaw() {
        return (short) (buffer.getByte(offset + RESET_SEQ_NUM_FLAG_OFFSET) & 0xFF);
    }

    /**
     * MessageHandling
     *
     * @return the value, or null when the protocol declares none for {@link #messageHandlingRaw()}
     */
    public MessageHandling messageHandling() {
        return MessageHandling.get(messageHandlingRaw());
    }

    /**
     * MessageHandling
     *
     * @return the value as it was sent
     */
    public short messageHandlingRaw() {
        return (short) (buffer.getByte(offset + MESSAGE_HANDLING_OFFSET) & 0xFF);
    }

    /**
     * ResponseMode
     *
     * @return the value, or null when the protocol declares none for {@link #responseModeRaw()}
     */
    public ResponseMode responseMode() {
        return ResponseMode.get(responseModeRaw());
    }

    /**
     * ResponseMode
     *
     * @return the value as it was sent
     */
    public short responseModeRaw() {
        return (short) (buffer.getByte(offset + RESPONSE_MODE_OFFSET) & 0xFF);
    }

    /**
     * ExecutionReportType
     *
     * @return the value, or null when the protocol declares none for {@link #executionReportTypeRaw()}
     */
    public ExecutionReportType executionReportType() {
        return ExecutionReportType.get(executionReportTypeRaw());
    }

    /**
     * ExecutionReportType
     *
     * @return the value as it was sent
     */
    public short executionReportTypeRaw() {
        return (short) (buffer.getByte(offset + EXECUTION_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * DropCopyFlag
     *
     * @return the value, or null when the protocol declares none for {@link #dropCopyFlagRaw()}
     */
    public DropCopyFlag dropCopyFlag() {
        return DropCopyFlag.get(dropCopyFlagRaw());
    }

    /**
     * DropCopyFlag
     *
     * @return the value as it was sent
     */
    public short dropCopyFlagRaw() {
        return (short) (buffer.getByte(offset + DROP_COPY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * RecvWindow
     *
     * @return the value
     */
    public long recvWindow() {
        return Codec.getIntLE(buffer, offset + RECV_WINDOW_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Comp Id Length
     *
     * @return the value
     */
    public short senderCompIdSenderCompIdLength() {
        return (short) (buffer.getByte(offset + SENDER_COMP_ID_SENDER_COMP_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Sender Comp Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView senderCompIdData() {
        return senderCompIdDataView.wrap(buffer, offset + SENDER_COMP_ID_DATA_OFFSET, senderCompIdDataEnd - senderCompIdDataStart);
    }

    /**
     * Target Comp Id Length
     *
     * @return the value
     */
    public short targetCompIdTargetCompIdLength() {
        return (short) (buffer.getByte(offset + offsetOfTargetCompIdTargetCompIdLength()) & 0xFF);
    }

    private int offsetOfTargetCompIdTargetCompIdLength() {
        return senderCompIdDataEnd;
    }

    /**
     * Target Comp Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView targetCompIdData() {
        return targetCompIdDataView.wrap(buffer, offset + offsetOfTargetCompIdData(), targetCompIdDataEnd - targetCompIdDataStart);
    }

    private int offsetOfTargetCompIdData() {
        return senderCompIdDataEnd + 1;
    }

    /**
     * Raw Data Length
     *
     * @return the value
     */
    public int rawDataRawDataLength() {
        return Codec.getShortLE(buffer, offset + offsetOfRawDataRawDataLength()) & 0xFFFF;
    }

    private int offsetOfRawDataRawDataLength() {
        return targetCompIdDataEnd;
    }

    /**
     * Raw Data Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView rawDataData() {
        return rawDataDataView.wrap(buffer, offset + offsetOfRawDataData(), rawDataDataEnd - rawDataDataStart);
    }

    private int offsetOfRawDataData() {
        return targetCompIdDataEnd + 2;
    }

    /**
     * Username Length
     *
     * @return the value
     */
    public int usernameUsernameLength() {
        return Codec.getShortLE(buffer, offset + offsetOfUsernameUsernameLength()) & 0xFFFF;
    }

    private int offsetOfUsernameUsernameLength() {
        return rawDataDataEnd;
    }

    /**
     * Username Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView usernameData() {
        return usernameDataView.wrap(buffer, offset + offsetOfUsernameData(), usernameDataEnd - usernameDataStart);
    }

    private int offsetOfUsernameData() {
        return rawDataDataEnd + 2;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("encryptMethod=").append(encryptMethod());
        builder.append(", heartBtInt=").append(heartBtInt());
        ResetSeqNumFlag resetSeqNumFlag = resetSeqNumFlag();
        if (resetSeqNumFlag == null) {
            builder.append(", resetSeqNumFlag=").append(resetSeqNumFlagRaw());
        }
        else {
            builder.append(", resetSeqNumFlag=").append(resetSeqNumFlag.name());
        }
        MessageHandling messageHandling = messageHandling();
        if (messageHandling == null) {
            builder.append(", messageHandling=").append(messageHandlingRaw());
        }
        else {
            builder.append(", messageHandling=").append(messageHandling.name());
        }
        ResponseMode responseMode = responseMode();
        if (responseMode == null) {
            builder.append(", responseMode=").append(responseModeRaw());
        }
        else {
            builder.append(", responseMode=").append(responseMode.name());
        }
        ExecutionReportType executionReportType = executionReportType();
        if (executionReportType == null) {
            builder.append(", executionReportType=").append(executionReportTypeRaw());
        }
        else {
            builder.append(", executionReportType=").append(executionReportType.name());
        }
        DropCopyFlag dropCopyFlag = dropCopyFlag();
        if (dropCopyFlag == null) {
            builder.append(", dropCopyFlag=").append(dropCopyFlagRaw());
        }
        else {
            builder.append(", dropCopyFlag=").append(dropCopyFlag.name());
        }
        builder.append(", recvWindow=").append(recvWindow());
        builder.append(", senderCompIdSenderCompIdLength=").append(senderCompIdSenderCompIdLength());
        builder.append(", senderCompIdData=").append(senderCompIdData());
        builder.append(", targetCompIdTargetCompIdLength=").append(targetCompIdTargetCompIdLength());
        builder.append(", targetCompIdData=").append(targetCompIdData());
        builder.append(", rawDataRawDataLength=").append(rawDataRawDataLength());
        builder.append(", rawDataData=").append(rawDataData());
        builder.append(", usernameUsernameLength=").append(usernameUsernameLength());
        builder.append(", usernameData=").append(usernameData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
