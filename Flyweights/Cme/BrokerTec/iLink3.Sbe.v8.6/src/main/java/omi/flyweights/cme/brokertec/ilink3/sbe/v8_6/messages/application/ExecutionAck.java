package omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.enums.DkReason;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.enums.ExecAckStatus;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.enums.Side;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.types.TextView;

/**
 * Represents the ExecutionAck message from the iLink3 protocol.
 *
 * <p>
 * The Execution Acknowledgment message notifies CME that a given fill has either been accepted or rejected by a counterparty for EU bilateral trades.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionAck extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Ack";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 101;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #execAckStatus()} starts, from the message's start.
     */
    public static final int EXEC_ACK_STATUS_OFFSET = 16;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 17;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 21;

    /**
     * Where {@link #secExecId()} starts, from the message's start.
     */
    public static final int SEC_EXEC_ID_OFFSET = 41;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 49;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 9;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 57;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 61;

    /**
     * Where {@link #dkReason()} starts, from the message's start.
     */
    public static final int DK_REASON_OFFSET = 65;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 66;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 67;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 87;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 95;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 100;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionAck() {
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
     * Refers to the ID of the related PartyDetailsDefinitionRequest message which will logically be tied to this message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyDetailsListReqId() {
        return Codec.getLongLE(buffer, offset + PARTY_DETAILS_LIST_REQ_ID_OFFSET);
    }

    /**
     * Unique identifier for order as assigned by the exchange. Uniqueness is guaranteed within a single trading day across all instruments.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Indicates the status of the execution acknowledgement
     *
     * @return the value, or null when the protocol declares none for {@link #execAckStatusRaw()}
     */
    public ExecAckStatus execAckStatus() {
        return ExecAckStatus.get(execAckStatusRaw());
    }

    /**
     * Indicates the status of the execution acknowledgement
     *
     * @return the value as it was sent
     */
    public short execAckStatusRaw() {
        return (short) (buffer.getByte(offset + EXEC_ACK_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Sequence number as assigned to message
     *
     * @return the value
     */
    public long seqNum() {
        return Codec.getIntLE(buffer, offset + SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier for Order as assigned by the buy-side (institution, broker, intermediary etc.). Uniqueness must be guaranteed within a single trading day. Firms, particularly those which electronically submit multi-day orders, trade globally or throughout market close periods, should ensure uniqueness across days, for example by embedding a date within the ClOrdID field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Unique identifier that allows linking id spread summary fill notice with leg fill notice and trade cancel messages
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secExecId() {
        return Codec.getLongLE(buffer, offset + SEC_EXEC_ID_OFFSET);
    }

    /**
     * Price of this (last) fill
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Security ID as defined by CME. For the security ID list, see the security definition messages
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Quantity of shares bought/sold on this (last) fill
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reason for execution rejection
     *
     * @return the value, or null when the protocol declares none for {@link #dkReasonRaw()}
     */
    public DkReason dkReason() {
        return DkReason.get(dkReasonRaw());
    }

    /**
     * Reason for execution rejection
     *
     * @return the value as it was sent
     */
    public char dkReasonRaw() {
        return (char) (buffer.getByte(offset + DK_REASON_OFFSET) & 0xFF);
    }

    /**
     * Side of order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Operator ID. Should be unique per Firm ID. Assigned value used to identify specific message originator. Represents last individual or team in charge of the system which modifies the order before submission to the Globex platform, or if not modified from initiator (party role=118), last individual or team in charge of the system, which submit the order to the Globex platform
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderId() {
        return senderIdView.wrap(buffer, offset + SENDER_ID_OFFSET);
    }

    /**
     * Time when the message is sent. 64-bit integer expressing the number of nano seconds since midnight January 1, 1970.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeEpoch() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_EPOCH_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView location() {
        return locationView.wrap(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locationRaw() {
        return Codec.getUnsigned5BE(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Indicates if the order was initially received manually (as opposed to electronically)
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Indicates if the order was initially received manually (as opposed to electronically)
     *
     * @return the value as it was sent
     */
    public short manualOrderIndicatorRaw() {
        return (short) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        ExecAckStatus execAckStatus = execAckStatus();
        if (execAckStatus == null) {
            builder.append(", execAckStatus=").append(execAckStatusRaw());
        }
        else {
            builder.append(", execAckStatus=").append(execAckStatus.name());
        }
        builder.append(", seqNum=").append(seqNum());
        builder.append(", clordid=").append(clordid());
        builder.append(", secExecId=").append(Long.toUnsignedString(secExecId()));
        builder.append(", lastPx=").append(lastPx());
        builder.append(", securityId=").append(securityId());
        builder.append(", lastQty=").append(lastQty());
        DkReason dkReason = dkReason();
        if (dkReason == null) {
            builder.append(", dkReason=").append(dkReasonRaw());
        }
        else {
            builder.append(", dkReason=").append(dkReason.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", senderId=").append(senderId());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", location=").append(location());
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
