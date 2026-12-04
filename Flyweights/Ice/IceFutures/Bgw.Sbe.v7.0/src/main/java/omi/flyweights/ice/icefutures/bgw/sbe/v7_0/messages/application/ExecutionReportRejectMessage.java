package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrdTypeOptional;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrderStatus;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.RejectReason;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.RejectResponseTo;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.Side;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the ExecutionReportRejectMessage message from the Bgw protocol.
 *
 * <p>
 * ExecutionReport_RejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 215;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 0;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 20;

    /**
     * Where {@link #systemSequenceId()} starts, from the message's start.
     */
    public static final int SYSTEM_SEQUENCE_ID_OFFSET = 28;

    /**
     * Where {@link #transactTimeUtcTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_UTC_TIMESTAMP_OFFSET = 32;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 40;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 48;

    /**
     * Where {@link #ordTypeOptional()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OPTIONAL_OFFSET = 52;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 53;

    /**
     * Where {@link #originalSystemId()} starts, from the message's start.
     */
    public static final int ORIGINAL_SYSTEM_ID_OFFSET = 54;

    /**
     * Where {@link #originalCreationTimestamp()} starts, from the message's start.
     */
    public static final int ORIGINAL_CREATION_TIMESTAMP_OFFSET = 62;

    /**
     * Where {@link #origClOrdIDOptional()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OPTIONAL_OFFSET = 70;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 78;

    /**
     * Where {@link #rejectResponseTo()} starts, from the message's start.
     */
    public static final int REJECT_RESPONSE_TO_OFFSET = 79;

    /**
     * Where {@link #rejectReason()} starts, from the message's start.
     */
    public static final int REJECT_REASON_OFFSET = 80;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 81;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 85;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 115;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView memoView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(100, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportRejectMessage() {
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
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * systemID
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getLongLE(buffer, offset + SYSTEM_ID_OFFSET);
    }

    /**
     * systemSequenceID
     *
     * @return the value
     */
    public int systemSequenceId() {
        return Codec.getIntLE(buffer, offset + SYSTEM_SEQUENCE_ID_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeUtcTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_UTC_TIMESTAMP_OFFSET);
    }

    /**
     * clOrdID
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeOptionalRaw()}
     */
    public OrdTypeOptional ordTypeOptional() {
        return OrdTypeOptional.get(ordTypeOptionalRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public short ordTypeOptionalRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * originalSystemID
     *
     * @return the value
     */
    public long originalSystemId() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_SYSTEM_ID_OFFSET);
    }

    /**
     * originalCreationTimestamp
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalCreationTimestamp() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_CREATION_TIMESTAMP_OFFSET);
    }

    /**
     * origClOrdID
     *
     * @return the value
     */
    public long origClOrdIDOptional() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OPTIONAL_OFFSET);
    }

    /**
     * orderStatus
     *
     * @return the value, or null when the protocol declares none for {@link #orderStatusRaw()}
     */
    public OrderStatus orderStatus() {
        return OrderStatus.get(orderStatusRaw());
    }

    /**
     * orderStatus
     *
     * @return the value as it was sent
     */
    public short orderStatusRaw() {
        return (short) (buffer.getByte(offset + ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * rejectResponseTo
     *
     * @return the value, or null when the protocol declares none for {@link #rejectResponseToRaw()}
     */
    public RejectResponseTo rejectResponseTo() {
        return RejectResponseTo.get(rejectResponseToRaw());
    }

    /**
     * rejectResponseTo
     *
     * @return the value as it was sent
     */
    public short rejectResponseToRaw() {
        return (short) (buffer.getByte(offset + REJECT_RESPONSE_TO_OFFSET) & 0xFF);
    }

    /**
     * rejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #rejectReasonRaw()}
     */
    public RejectReason rejectReason() {
        return RejectReason.get(rejectReasonRaw());
    }

    /**
     * rejectReason
     *
     * @return the value as it was sent
     */
    public short rejectReasonRaw() {
        return (short) (buffer.getByte(offset + REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * exchangeCode
     *
     * @return the value
     */
    public int exchangeCode() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_CODE_OFFSET);
    }

    /**
     * memo
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("originatorUserId=").append(originatorUserId());
        builder.append(", systemId=").append(systemId());
        builder.append(", systemSequenceId=").append(systemSequenceId());
        builder.append(", transactTimeUtcTimestamp=").append(transactTimeUtcTimestamp());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", symbol=").append(symbol());
        OrdTypeOptional ordTypeOptional = ordTypeOptional();
        if (ordTypeOptional == null) {
            builder.append(", ordTypeOptional=").append(ordTypeOptionalRaw());
        }
        else {
            builder.append(", ordTypeOptional=").append(ordTypeOptional.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", originalSystemId=").append(originalSystemId());
        builder.append(", originalCreationTimestamp=").append(Long.toUnsignedString(originalCreationTimestamp()));
        builder.append(", origClOrdIDOptional=").append(origClOrdIDOptional());
        OrderStatus orderStatus = orderStatus();
        if (orderStatus == null) {
            builder.append(", orderStatus=").append(orderStatusRaw());
        }
        else {
            builder.append(", orderStatus=").append(orderStatus.name());
        }
        RejectResponseTo rejectResponseTo = rejectResponseTo();
        if (rejectResponseTo == null) {
            builder.append(", rejectResponseTo=").append(rejectResponseToRaw());
        }
        else {
            builder.append(", rejectResponseTo=").append(rejectResponseTo.name());
        }
        RejectReason rejectReason = rejectReason();
        if (rejectReason == null) {
            builder.append(", rejectReason=").append(rejectReasonRaw());
        }
        else {
            builder.append(", rejectReason=").append(rejectReason.name());
        }
        builder.append(", exchangeCode=").append(exchangeCode());
        builder.append(", memo=").append(memo());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
