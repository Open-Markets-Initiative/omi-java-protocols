package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.ManualOrderIndicatorOptional;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.SplitMsg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.TextView;

/**
 * Represents the BusinessReject message from the iLink3 protocol.
 *
 * <p>
 * The Business Message Reject message can reject an application-level message, which fulfills session level rules but fails the business rules.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BusinessReject extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Business Reject";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 330;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 4;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 12;

    /**
     * Where {@link #senderIdOptional()} starts, from the message's start.
     */
    public static final int SENDER_ID_OPTIONAL_OFFSET = 268;

    /**
     * Where {@link #partyDetailsListReqIdOptional()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OPTIONAL_OFFSET = 288;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 296;

    /**
     * Where {@link #businessRejectRefId()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_REF_ID_OFFSET = 304;

    /**
     * Where {@link #locationOptional()} starts, from the message's start.
     */
    public static final int LOCATION_OPTIONAL_OFFSET = 312;

    /**
     * Where {@link #refSeqNum()} starts, from the message's start.
     */
    public static final int REF_SEQ_NUM_OFFSET = 317;

    /**
     * Where {@link #refTagId()} starts, from the message's start.
     */
    public static final int REF_TAG_ID_OFFSET = 321;

    /**
     * Where {@link #businessRejectReason()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_REASON_OFFSET = 323;

    /**
     * Where {@link #refMsgType()} starts, from the message's start.
     */
    public static final int REF_MSG_TYPE_OFFSET = 325;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 327;

    /**
     * Where {@link #manualOrderIndicatorOptional()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OPTIONAL_OFFSET = 328;

    /**
     * Where {@link #splitMsg()} starts, from the message's start.
     */
    public static final int SPLIT_MSG_OFFSET = 329;

    private final TextView textView = new TextView(256, (byte) '\u0000', false, true);

    private final TextView senderIdOptionalView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationOptionalView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView refMsgTypeView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BusinessReject() {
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
     * Sequence number as assigned to message
     *
     * @return the value
     */
    public long seqNum() {
        return Codec.getIntLE(buffer, offset + SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Session Identifier defined as type long (uInt64); recommended to use timestamp as number of microseconds since epoch (Jan 1, 1970)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * Reject reason details. Will be used only for descriptive rejects
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    /**
     * Operator ID. Should be unique per Firm ID. Assigned value used to identify specific message originator. Represents last individual or team in charge of the system which modifies the order before submission to the Globex platform, or if not modified from initiator (party role=118), last individual or team in charge of the system, which submit the order to the Globex platform
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderIdOptional() {
        return senderIdOptionalView.wrap(buffer, offset + SENDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * Refers to the ID of the related PartyDetailsDefinitionRequest message which will logically be tied to this message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyDetailsListReqIdOptional() {
        return Codec.getLongLE(buffer, offset + PARTY_DETAILS_LIST_REQ_ID_OPTIONAL_OFFSET);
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
     * The value of the business-level ID field on the message being referenced. Required unless the corresponding ID field was not specified.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long businessRejectRefId() {
        return Codec.getLongLE(buffer, offset + BUSINESS_REJECT_REF_ID_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView locationOptional() {
        return locationOptionalView.wrap(buffer, offset + LOCATION_OPTIONAL_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locationOptionalRaw() {
        return Codec.getUnsigned5BE(buffer, offset + LOCATION_OPTIONAL_OFFSET);
    }

    /**
     * Tag 9726 - SeqNum of the rejected message
     *
     * @return the value
     */
    public long refSeqNum() {
        return Codec.getIntLE(buffer, offset + REF_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The tag number of the FIX/FIXP field being referenced which is invalid
     *
     * @return the value
     */
    public int refTagId() {
        return Codec.getShortLE(buffer, offset + REF_TAG_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Code to identify reason for a Business Message Reject message
     *
     * @return the value
     */
    public int businessRejectReason() {
        return Codec.getShortLE(buffer, offset + BUSINESS_REJECT_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * The MsgType of the FIX message being referenced.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView refMsgType() {
        return refMsgTypeView.wrap(buffer, offset + REF_MSG_TYPE_OFFSET);
    }

    /**
     * The MsgType of the FIX message being referenced.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long refMsgTypeRaw() {
        return (Codec.getShortBE(buffer, offset + REF_MSG_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value, or null when the protocol declares none for {@link #possRetransFlagRaw()}
     */
    public PossRetransFlag possRetransFlag() {
        return PossRetransFlag.get(possRetransFlagRaw());
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value as it was sent
     */
    public short possRetransFlagRaw() {
        return (short) (buffer.getByte(offset + POSS_RETRANS_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates if order was sent manually or generated by automated trading logic
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorOptionalRaw()}
     */
    public ManualOrderIndicatorOptional manualOrderIndicatorOptional() {
        return ManualOrderIndicatorOptional.get(manualOrderIndicatorOptionalRaw());
    }

    /**
     * Indicates if order was sent manually or generated by automated trading logic
     *
     * @return the value as it was sent
     */
    public short manualOrderIndicatorOptionalRaw() {
        return (short) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     *
     * @return the value, or null when the protocol declares none for {@link #splitMsgRaw()}
     */
    public SplitMsg splitMsg() {
        return SplitMsg.get(splitMsgRaw());
    }

    /**
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     *
     * @return the value as it was sent
     */
    public short splitMsgRaw() {
        return (short) (buffer.getByte(offset + SPLIT_MSG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seqNum=").append(seqNum());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", text=").append(text());
        builder.append(", senderIdOptional=").append(senderIdOptional());
        builder.append(", partyDetailsListReqIdOptional=").append(Long.toUnsignedString(partyDetailsListReqIdOptional()));
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", businessRejectRefId=").append(Long.toUnsignedString(businessRejectRefId()));
        builder.append(", locationOptional=").append(locationOptional());
        builder.append(", refSeqNum=").append(refSeqNum());
        builder.append(", refTagId=").append(refTagId());
        builder.append(", businessRejectReason=").append(businessRejectReason());
        builder.append(", refMsgType=").append(refMsgType());
        PossRetransFlag possRetransFlag = possRetransFlag();
        if (possRetransFlag == null) {
            builder.append(", possRetransFlag=").append(possRetransFlagRaw());
        }
        else {
            builder.append(", possRetransFlag=").append(possRetransFlag.name());
        }
        ManualOrderIndicatorOptional manualOrderIndicatorOptional = manualOrderIndicatorOptional();
        if (manualOrderIndicatorOptional == null) {
            builder.append(", manualOrderIndicatorOptional=").append(manualOrderIndicatorOptionalRaw());
        }
        else {
            builder.append(", manualOrderIndicatorOptional=").append(manualOrderIndicatorOptional.name());
        }
        SplitMsg splitMsg = splitMsg();
        if (splitMsg == null) {
            builder.append(", splitMsg=").append(splitMsgRaw());
        }
        else {
            builder.append(", splitMsg=").append(splitMsg.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
