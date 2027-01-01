package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.MassActionScope;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.MassActionType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.MassCancelRestatementReason;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.SideOptional;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.TextView;

/**
 * Represents the OrderMassActionRequestMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * OrderMassActionRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassActionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Action Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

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
     * Where {@link #massActionType()} starts, from the message's start.
     */
    public static final int MASS_ACTION_TYPE_OFFSET = 18;

    /**
     * Where {@link #massActionScope()} starts, from the message's start.
     */
    public static final int MASS_ACTION_SCOPE_OFFSET = 19;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #massCancelRestatementReason()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_RESTATEMENT_REASON_OFFSET = 28;

    /**
     * Where {@link #ordtagid()} starts, from the message's start.
     */
    public static final int ORDTAGID_OFFSET = 29;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 30;

    /**
     * Where {@link #asset()} starts, from the message's start.
     */
    public static final int ASSET_OFFSET = 32;

    /**
     * Where {@link #securityIdOptional()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OPTIONAL_OFFSET = 38;

    /**
     * Where {@link #actionTargetSessionId()} starts, from the message's start.
     */
    public static final int ACTION_TARGET_SESSION_ID_OFFSET = 46;

    /**
     * Where {@link #actionTargetGroupId()} starts, from the message's start.
     */
    public static final int ACTION_TARGET_GROUP_ID_OFFSET = 50;

    private final TextView assetView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassActionRequestMessage() {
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
     * massActionType
     *
     * @return the value, or null when the protocol declares none for {@link #massActionTypeRaw()}
     */
    public MassActionType massActionType() {
        return MassActionType.get(massActionTypeRaw());
    }

    /**
     * massActionType
     *
     * @return the value as it was sent
     */
    public short massActionTypeRaw() {
        return (short) (buffer.getByte(offset + MASS_ACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * massActionScope
     *
     * @return the value, or null when the protocol declares none for {@link #massActionScopeRaw()}
     */
    public MassActionScope massActionScope() {
        return MassActionScope.get(massActionScopeRaw());
    }

    /**
     * massActionScope
     *
     * @return the value as it was sent
     */
    public short massActionScopeRaw() {
        return (short) (buffer.getByte(offset + MASS_ACTION_SCOPE_OFFSET) & 0xFF);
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
     * execRestatementReason
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRestatementReasonRaw()}
     */
    public MassCancelRestatementReason massCancelRestatementReason() {
        return MassCancelRestatementReason.get(massCancelRestatementReasonRaw());
    }

    /**
     * execRestatementReason
     *
     * @return the value as it was sent
     */
    public short massCancelRestatementReasonRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_RESTATEMENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * ordTagID
     *
     * @return the value
     */
    public short ordtagid() {
        return (short) (buffer.getByte(offset + ORDTAGID_OFFSET) & 0xFF);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public char sideOptionalRaw() {
        return (char) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * asset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView asset() {
        return assetView.wrap(buffer, offset + ASSET_OFFSET);
    }

    /**
     * asset
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long assetRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ASSET_OFFSET);
    }

    /**
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityIdOptional() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OPTIONAL_OFFSET);
    }

    /**
     * actionTargetSessionID
     *
     * @return the value
     */
    public long actionTargetSessionId() {
        return Codec.getIntLE(buffer, offset + ACTION_TARGET_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * actionTargetGroupID
     *
     * @return the value
     */
    public long actionTargetGroupId() {
        return Codec.getIntLE(buffer, offset + ACTION_TARGET_GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", padding=").append(padding());
        MassActionType massActionType = massActionType();
        if (massActionType == null) {
            builder.append(", massActionType=").append(massActionTypeRaw());
        }
        else {
            builder.append(", massActionType=").append(massActionType.name());
        }
        MassActionScope massActionScope = massActionScope();
        if (massActionScope == null) {
            builder.append(", massActionScope=").append(massActionScopeRaw());
        }
        else {
            builder.append(", massActionScope=").append(massActionScope.name());
        }
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        MassCancelRestatementReason massCancelRestatementReason = massCancelRestatementReason();
        if (massCancelRestatementReason == null) {
            builder.append(", massCancelRestatementReason=").append(massCancelRestatementReasonRaw());
        }
        else {
            builder.append(", massCancelRestatementReason=").append(massCancelRestatementReason.name());
        }
        builder.append(", ordtagid=").append(ordtagid());
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        builder.append(", asset=").append(asset());
        builder.append(", securityIdOptional=").append(Long.toUnsignedString(securityIdOptional()));
        builder.append(", actionTargetSessionId=").append(actionTargetSessionId());
        builder.append(", actionTargetGroupId=").append(actionTargetGroupId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
