package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.MassActionRejectReason;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.MassActionResponse;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.MassActionScope;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.MassActionType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.MassCancelRestatementReason;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.SideOptional;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.groups.CompIdsGroupEntry;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.groups.CompIdsGroupList;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.TextView;

/**
 * Represents the OrderMassActionReportMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * OrderMassActionReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassActionReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Action Report Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 76;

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
     * Where {@link #possResend()} starts, from the message's start.
     */
    public static final int POSS_RESEND_OFFSET = 16;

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
     * Where {@link #massActionReportId()} starts, from the message's start.
     */
    public static final int MASS_ACTION_REPORT_ID_OFFSET = 28;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 36;

    /**
     * Where {@link #massActionResponse()} starts, from the message's start.
     */
    public static final int MASS_ACTION_RESPONSE_OFFSET = 44;

    /**
     * Where {@link #massActionRejectReason()} starts, from the message's start.
     */
    public static final int MASS_ACTION_REJECT_REASON_OFFSET = 45;

    /**
     * Where {@link #massCancelRestatementReason()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_RESTATEMENT_REASON_OFFSET = 46;

    /**
     * Where {@link #ordtagid()} starts, from the message's start.
     */
    public static final int ORDTAGID_OFFSET = 47;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 48;

    /**
     * Where {@link #asset()} starts, from the message's start.
     */
    public static final int ASSET_OFFSET = 50;

    /**
     * Where {@link #securityIdOptional()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OPTIONAL_OFFSET = 56;

    /**
     * Where {@link #actionTargetSessionId()} starts, from the message's start.
     */
    public static final int ACTION_TARGET_SESSION_ID_OFFSET = 64;

    /**
     * Where {@link #actionTargetGroupId()} starts, from the message's start.
     */
    public static final int ACTION_TARGET_GROUP_ID_OFFSET = 68;

    /**
     * Where {@link #compIdsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int COMP_IDS_GROUPS_BLOCK_LENGTH_OFFSET = 72;

    /**
     * Where {@link #compIdsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int COMP_IDS_GROUPS_NUM_IN_GROUP_OFFSET = 74;

    /**
     * Where {@link #compIdsGroup()} starts, from the message's start.
     */
    public static final int COMP_IDS_GROUP_OFFSET = 75;

    private final TextView assetView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView textDataView = new TextView(0, (byte) ' ', false, false);

    private final CompIdsGroupList compIdsGroupList = new CompIdsGroupList();

    private int compIdsGroupStart;

    private int compIdsGroupCount;

    private int compIdsGroupStride;

    private int compIdsGroupEnd;

    private int textDataStart;

    private int textDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassActionReportMessage() {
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

        at = COMP_IDS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = compIdsGroupsNumInGroup();
        stride = compIdsGroupsBlockLength();
        if (stride < CompIdsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Order Mass Action Report Message states its Comp Ids Group entries are " + stride + " bytes, fewer than the " + CompIdsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        compIdsGroupStart = (int) at;
        compIdsGroupCount = (int) count;
        compIdsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        compIdsGroupEnd = (int) at;

        at = compIdsGroupEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = textTextLength();
        if (count < 0) {
            throw new DecodeException("Order Mass Action Report Message states a Text Data of " + count + " bytes");
        }
        textDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        textDataEnd = (int) at;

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
     * possResend
     *
     * @return the value
     */
    public short possResend() {
        return (short) (buffer.getByte(offset + POSS_RESEND_OFFSET) & 0xFF);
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
     * massActionReportID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long massActionReportId() {
        return Codec.getLongLE(buffer, offset + MASS_ACTION_REPORT_ID_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * massActionResponse
     *
     * @return the value, or null when the protocol declares none for {@link #massActionResponseRaw()}
     */
    public MassActionResponse massActionResponse() {
        return MassActionResponse.get(massActionResponseRaw());
    }

    /**
     * massActionResponse
     *
     * @return the value as it was sent
     */
    public char massActionResponseRaw() {
        return (char) (buffer.getByte(offset + MASS_ACTION_RESPONSE_OFFSET) & 0xFF);
    }

    /**
     * massActionRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #massActionRejectReasonRaw()}
     */
    public MassActionRejectReason massActionRejectReason() {
        return MassActionRejectReason.get(massActionRejectReasonRaw());
    }

    /**
     * massActionRejectReason
     *
     * @return the value as it was sent
     */
    public short massActionRejectReasonRaw() {
        return (short) (buffer.getByte(offset + MASS_ACTION_REJECT_REASON_OFFSET) & 0xFF);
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

    /**
     * blockLength
     *
     * @return the value
     */
    public int compIdsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + COMP_IDS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short compIdsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + COMP_IDS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Length of free format text string generated by exchange.
     *
     * @return the value
     */
    public short textTextLength() {
        return (short) (buffer.getByte(offset + offsetOfTextTextLength()) & 0xFF);
    }

    private int offsetOfTextTextLength() {
        return compIdsGroupEnd;
    }

    /**
     * Free ASCII format text string generated by exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView textData() {
        return textDataView.wrap(buffer, offset + offsetOfTextData(), textDataEnd - textDataStart);
    }

    private int offsetOfTextData() {
        return compIdsGroupEnd + 1;
    }

    /**
     * noCompIDs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #compIdsGroupsNumInGroup()} counts
     */
    public CompIdsGroupList compIdsGroup() {
        return compIdsGroupList.wrap(buffer, offset + compIdsGroupStart, compIdsGroupCount, compIdsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", possResend=").append(possResend());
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
        builder.append(", massActionReportId=").append(Long.toUnsignedString(massActionReportId()));
        builder.append(", transactTime=").append(transactTime());
        MassActionResponse massActionResponse = massActionResponse();
        if (massActionResponse == null) {
            builder.append(", massActionResponse=").append(massActionResponseRaw());
        }
        else {
            builder.append(", massActionResponse=").append(massActionResponse.name());
        }
        MassActionRejectReason massActionRejectReason = massActionRejectReason();
        if (massActionRejectReason == null) {
            builder.append(", massActionRejectReason=").append(massActionRejectReasonRaw());
        }
        else {
            builder.append(", massActionRejectReason=").append(massActionRejectReason.name());
        }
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
        builder.append(", compIdsGroupsBlockLength=").append(compIdsGroupsBlockLength());
        builder.append(", compIdsGroupsNumInGroup=").append(compIdsGroupsNumInGroup());
        builder.append(", textTextLength=").append(textTextLength());
        builder.append(", textData=").append(textData());
        builder.append(", compIdsGroup=[");
        CompIdsGroupList entries = compIdsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
