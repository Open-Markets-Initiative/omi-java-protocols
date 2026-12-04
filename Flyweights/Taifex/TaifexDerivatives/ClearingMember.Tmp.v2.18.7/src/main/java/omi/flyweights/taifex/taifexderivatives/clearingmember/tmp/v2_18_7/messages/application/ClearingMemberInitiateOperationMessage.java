package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums.TargetId;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Message;

/**
 * Represents the ClearingMemberInitiateOperationMessage message from the ClearingMember protocol.
 *
 * <p>
 * Clearing member initiate operation message, with which the clearing member requests the report start sequence of its downline FCM data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClearingMemberInitiateOperationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Clearing Member Initiate Operation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 7;

    /**
     * Where {@link #memberId()} starts, from the message's start.
     */
    public static final int MEMBER_ID_OFFSET = 0;

    /**
     * Where {@link #targetId()} starts, from the message's start.
     */
    public static final int TARGET_ID_OFFSET = 2;

    /**
     * Where {@link #reqCmSeq()} starts, from the message's start.
     */
    public static final int REQ_CM_SEQ_OFFSET = 3;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClearingMemberInitiateOperationMessage() {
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
     * Member id, the cm_id where target_id is 8, 9, 18 or 19 and the fcm_id where it is 3, 13 or 23.
     *
     * @return the value
     */
    public int memberId() {
        return Codec.getShortBE(buffer, offset + MEMBER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Target ID, naming the report this message carries and the line it is sent on.
     *
     * @return the value, or null when the protocol declares none for {@link #targetIdRaw()}
     */
    public TargetId targetId() {
        return TargetId.get(targetIdRaw());
    }

    /**
     * Target ID, naming the report this message carries and the line it is sent on.
     *
     * @return the value as it was sent
     */
    public short targetIdRaw() {
        return (short) (buffer.getByte(offset + TARGET_ID_OFFSET) & 0xFF);
    }

    /**
     * Request report start No, corresponding to the rpt_seq of the reports the connection will receive.
     *
     * @return the value
     */
    public long reqCmSeq() {
        return Codec.getIntBE(buffer, offset + REQ_CM_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("memberId=").append(memberId());
        TargetId targetId = targetId();
        if (targetId == null) {
            builder.append(", targetId=").append(targetIdRaw());
        }
        else {
            builder.append(", targetId=").append(targetId.name());
        }
        builder.append(", reqCmSeq=").append(reqCmSeq());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
