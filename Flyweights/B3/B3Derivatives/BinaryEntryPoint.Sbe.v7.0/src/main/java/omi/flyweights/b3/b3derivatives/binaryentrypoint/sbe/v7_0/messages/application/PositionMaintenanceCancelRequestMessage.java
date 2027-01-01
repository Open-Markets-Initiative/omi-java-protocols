package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.TextView;

/**
 * Represents the PositionMaintenanceCancelRequestMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * PositionMaintenanceCancelRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PositionMaintenanceCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Position Maintenance Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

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
     * Where {@link #posReqId()} starts, from the message's start.
     */
    public static final int POS_REQ_ID_OFFSET = 18;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 26;

    /**
     * Where {@link #origPosReqRefId()} starts, from the message's start.
     */
    public static final int ORIG_POS_REQ_REF_ID_OFFSET = 34;

    /**
     * Where {@link #posMaintRptRefId()} starts, from the message's start.
     */
    public static final int POS_MAINT_RPT_REF_ID_OFFSET = 42;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 50;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 60;

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView enteringTraderView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PositionMaintenanceCancelRequestMessage() {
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
     * posReqID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long posReqId() {
        return Codec.getLongLE(buffer, offset + POS_REQ_ID_OFFSET);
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
     * origPosReqRefID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origPosReqRefId() {
        return Codec.getLongLE(buffer, offset + ORIG_POS_REQ_REF_ID_OFFSET);
    }

    /**
     * posMaintRptRefID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long posMaintRptRefId() {
        return Codec.getLongLE(buffer, offset + POS_MAINT_RPT_REF_ID_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", padding=").append(padding());
        builder.append(", posReqId=").append(Long.toUnsignedString(posReqId()));
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", origPosReqRefId=").append(Long.toUnsignedString(origPosReqRefId()));
        builder.append(", posMaintRptRefId=").append(Long.toUnsignedString(posMaintRptRefId()));
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", enteringTrader=").append(enteringTrader());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
