package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums.Side;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums.SingleCancelRestatementReason;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.TextView;

/**
 * Represents the OrderCancelRequestMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * OrderCancelRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 78;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 8;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 16;

    /**
     * Where {@link #padding()} starts, from the message's start.
     */
    public static final int PADDING_OFFSET = 17;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 28;

    /**
     * Where {@link #orderIdOptional()} starts, from the message's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #origclordid()} starts, from the message's start.
     */
    public static final int ORIGCLORDID_OFFSET = 44;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 52;

    /**
     * Where {@link #singleCancelRestatementReason()} starts, from the message's start.
     */
    public static final int SINGLE_CANCEL_RESTATEMENT_REASON_OFFSET = 53;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 56;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 66;

    /**
     * Where {@link #executingTraderOptional()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OPTIONAL_OFFSET = 71;

    /**
     * Where {@link #deskIdDeskIdLength()} starts, from the message's start.
     */
    public static final int DESK_ID_DESK_ID_LENGTH_OFFSET = 76;

    /**
     * Where {@link #deskIdData()} starts, from the message's start.
     */
    public static final int DESK_ID_DATA_OFFSET = 77;

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView enteringTraderView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView executingTraderOptionalView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelRequestMessage() {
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

        at = DESK_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = deskIdDeskIdLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Request Message states a Desk Id Data of " + count + " bytes");
        }
        deskIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        deskIdDataEnd = (int) at;

        at = deskIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = memoMemoLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Request Message states a Memo Data of " + count + " bytes");
        }
        memoDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        memoDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * sessionID
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * marketSegmentID
     *
     * @return the value
     */
    public short marketSegmentId() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * padding
     *
     * @return the character
     */
    public char padding() {
        return (char) (buffer.getByte(offset + PADDING_OFFSET) & 0xFF);
    }

    /**
     * clOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * origClOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origclordid() {
        return Codec.getLongLE(buffer, offset + ORIGCLORDID_OFFSET);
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
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * execRestatementReason
     *
     * @return the value, or null when the protocol declares none for {@link #singleCancelRestatementReasonRaw()}
     */
    public SingleCancelRestatementReason singleCancelRestatementReason() {
        return SingleCancelRestatementReason.get(singleCancelRestatementReasonRaw());
    }

    /**
     * execRestatementReason
     *
     * @return the value as it was sent
     */
    public short singleCancelRestatementReasonRaw() {
        return (short) (buffer.getByte(offset + SINGLE_CANCEL_RESTATEMENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * senderLocation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderLocation() {
        return senderLocationView.wrap(buffer, offset + SENDER_LOCATION_OFFSET);
    }

    /**
     * enteringTrader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView enteringTrader() {
        return enteringTraderView.wrap(buffer, offset + ENTERING_TRADER_OFFSET);
    }

    /**
     * enteringTrader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long enteringTraderRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ENTERING_TRADER_OFFSET);
    }

    /**
     * executingTrader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executingTraderOptional() {
        return executingTraderOptionalView.wrap(buffer, offset + EXECUTING_TRADER_OPTIONAL_OFFSET);
    }

    /**
     * executingTrader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executingTraderOptionalRaw() {
        return Codec.getUnsigned5BE(buffer, offset + EXECUTING_TRADER_OPTIONAL_OFFSET);
    }

    /**
     * Length of trading desk identification.
     *
     * @return the value
     */
    public short deskIdDeskIdLength() {
        return (short) (buffer.getByte(offset + DESK_ID_DESK_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Trading desk identification in ASCII format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView deskIdData() {
        return deskIdDataView.wrap(buffer, offset + DESK_ID_DATA_OFFSET, deskIdDataEnd - deskIdDataStart);
    }

    /**
     * Length of free format text field defined by client.
     *
     * @return the value
     */
    public short memoMemoLength() {
        return (short) (buffer.getByte(offset + offsetOfMemoMemoLength()) & 0xFF);
    }

    private int offsetOfMemoMemoLength() {
        return deskIdDataEnd;
    }

    /**
     * Free ASCII format text field defined by client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView memoData() {
        return memoDataView.wrap(buffer, offset + offsetOfMemoData(), memoDataEnd - memoDataStart);
    }

    private int offsetOfMemoData() {
        return deskIdDataEnd + 1;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", padding=").append(padding());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        builder.append(", origclordid=").append(Long.toUnsignedString(origclordid()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        SingleCancelRestatementReason singleCancelRestatementReason = singleCancelRestatementReason();
        if (singleCancelRestatementReason == null) {
            builder.append(", singleCancelRestatementReason=").append(singleCancelRestatementReasonRaw());
        }
        else {
            builder.append(", singleCancelRestatementReason=").append(singleCancelRestatementReason.name());
        }
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", enteringTrader=").append(enteringTrader());
        builder.append(", executingTraderOptional=").append(executingTraderOptional());
        builder.append(", deskIdDeskIdLength=").append(deskIdDeskIdLength());
        builder.append(", deskIdData=").append(deskIdData());
        builder.append(", memoMemoLength=").append(memoMemoLength());
        builder.append(", memoData=").append(memoData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
