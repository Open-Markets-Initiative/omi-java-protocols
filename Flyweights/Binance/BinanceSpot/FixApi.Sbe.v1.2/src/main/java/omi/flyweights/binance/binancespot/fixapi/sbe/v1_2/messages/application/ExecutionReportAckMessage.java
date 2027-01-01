package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.ExecType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.OrdRejReason;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.OrdStatus;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.TextView;

/**
 * Represents the ExecutionReportAckMessage message from the FixApi protocol.
 *
 * <p>
 * ExecutionReportAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Ack Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 35;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #listId()} starts, from the message's start.
     */
    public static final int LIST_ID_OFFSET = 8;

    /**
     * Where {@link #transactTimeOptional()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 24;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 25;

    /**
     * Where {@link #ordRejReason()} starts, from the message's start.
     */
    public static final int ORD_REJ_REASON_OFFSET = 26;

    /**
     * Where {@link #errorCodeOptional()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OPTIONAL_OFFSET = 27;

    /**
     * Where {@link #clOrdIdClOrdIdLength()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_CL_ORD_ID_LENGTH_OFFSET = 31;

    /**
     * Where {@link #clOrdIdData()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_DATA_OFFSET = 32;

    private final TextView clOrdIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView errorTextDataView = new TextView(0, (byte) ' ', false, false);

    private int clOrdIdDataStart;

    private int clOrdIdDataEnd;

    private int symbolDataStart;

    private int symbolDataEnd;

    private int errorTextDataStart;

    private int errorTextDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportAckMessage() {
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

        at = CL_ORD_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = clOrdIdClOrdIdLength();
        if (count < 0) {
            throw new DecodeException("Execution Report Ack Message states a Cl Ord Id Data of " + count + " bytes");
        }
        clOrdIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        clOrdIdDataEnd = (int) at;

        at = clOrdIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Execution Report Ack Message states a Symbol Data of " + count + " bytes");
        }
        symbolDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolDataEnd = (int) at;

        at = symbolDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = errorTextErrorTextLength();
        if (count < 0) {
            throw new DecodeException("Execution Report Ack Message states a Error Text Data of " + count + " bytes");
        }
        errorTextDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        errorTextDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * OrderID
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * ListID
     *
     * @return the value
     */
    public long listId() {
        return Codec.getLongLE(buffer, offset + LIST_ID_OFFSET);
    }

    /**
     * TransactTime
     *
     * @return the value
     */
    public long transactTimeOptional() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OPTIONAL_OFFSET);
    }

    /**
     * ExecType
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * ExecType
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * OrdStatus
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * OrdStatus
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * OrdRejReason
     *
     * @return the value, or null when the protocol declares none for {@link #ordRejReasonRaw()}
     */
    public OrdRejReason ordRejReason() {
        return OrdRejReason.get(ordRejReasonRaw());
    }

    /**
     * OrdRejReason
     *
     * @return the value as it was sent
     */
    public short ordRejReasonRaw() {
        return (short) (buffer.getByte(offset + ORD_REJ_REASON_OFFSET) & 0xFF);
    }

    /**
     * ErrorCode
     *
     * @return the value
     */
    public int errorCodeOptional() {
        return Codec.getIntLE(buffer, offset + ERROR_CODE_OPTIONAL_OFFSET);
    }

    /**
     * Cl Ord Id Length
     *
     * @return the value
     */
    public short clOrdIdClOrdIdLength() {
        return (short) (buffer.getByte(offset + CL_ORD_ID_CL_ORD_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Cl Ord Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView clOrdIdData() {
        return clOrdIdDataView.wrap(buffer, offset + CL_ORD_ID_DATA_OFFSET, clOrdIdDataEnd - clOrdIdDataStart);
    }

    /**
     * Symbol Length
     *
     * @return the value
     */
    public short symbolSymbolLength() {
        return (short) (buffer.getByte(offset + offsetOfSymbolSymbolLength()) & 0xFF);
    }

    private int offsetOfSymbolSymbolLength() {
        return clOrdIdDataEnd;
    }

    /**
     * Symbol Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolData() {
        return symbolDataView.wrap(buffer, offset + offsetOfSymbolData(), symbolDataEnd - symbolDataStart);
    }

    private int offsetOfSymbolData() {
        return clOrdIdDataEnd + 1;
    }

    /**
     * Error Text Length
     *
     * @return the value
     */
    public int errorTextErrorTextLength() {
        return Codec.getShortLE(buffer, offset + offsetOfErrorTextErrorTextLength()) & 0xFFFF;
    }

    private int offsetOfErrorTextErrorTextLength() {
        return symbolDataEnd;
    }

    /**
     * Error Text Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView errorTextData() {
        return errorTextDataView.wrap(buffer, offset + offsetOfErrorTextData(), errorTextDataEnd - errorTextDataStart);
    }

    private int offsetOfErrorTextData() {
        return symbolDataEnd + 2;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(orderId());
        builder.append(", listId=").append(listId());
        builder.append(", transactTimeOptional=").append(transactTimeOptional());
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        OrdRejReason ordRejReason = ordRejReason();
        if (ordRejReason == null) {
            builder.append(", ordRejReason=").append(ordRejReasonRaw());
        }
        else {
            builder.append(", ordRejReason=").append(ordRejReason.name());
        }
        builder.append(", errorCodeOptional=").append(errorCodeOptional());
        builder.append(", clOrdIdClOrdIdLength=").append(clOrdIdClOrdIdLength());
        builder.append(", clOrdIdData=").append(clOrdIdData());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        builder.append(", errorTextErrorTextLength=").append(errorTextErrorTextLength());
        builder.append(", errorTextData=").append(errorTextData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
