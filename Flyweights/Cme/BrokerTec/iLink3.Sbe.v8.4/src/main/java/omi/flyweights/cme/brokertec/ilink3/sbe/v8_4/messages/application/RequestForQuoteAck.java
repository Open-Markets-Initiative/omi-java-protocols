package omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.enums.QuoteAckStatus;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.enums.SplitMsg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.TextView;

/**
 * Represents the RequestForQuoteAck message from the iLink3 protocol.
 *
 * <p>
 * Request for Quote Acknowledgment message is used in response to a Request for Quote message to either accept it or reject it.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestForQuoteAck extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request For Quote Ack";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 358;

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
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 268;

    /**
     * Where {@link #exchangeQuoteReqId()} starts, from the message's start.
     */
    public static final int EXCHANGE_QUOTE_REQ_ID_OFFSET = 288;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 305;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 313;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 321;

    /**
     * Where {@link #quoteReqId()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OFFSET = 329;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 337;

    /**
     * Where {@link #quoteRejectReason()} starts, from the message's start.
     */
    public static final int QUOTE_REJECT_REASON_OFFSET = 342;

    /**
     * Where {@link #delayDuration()} starts, from the message's start.
     */
    public static final int DELAY_DURATION_OFFSET = 344;

    /**
     * Where {@link #quoteAckStatus()} starts, from the message's start.
     */
    public static final int QUOTE_ACK_STATUS_OFFSET = 346;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 347;

    /**
     * Where {@link #splitMsg()} starts, from the message's start.
     */
    public static final int SPLIT_MSG_OFFSET = 348;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 349;

    /**
     * Where {@link #delayToTime()} starts, from the message's start.
     */
    public static final int DELAY_TO_TIME_OFFSET = 350;

    private final TextView textView = new TextView(256, (byte) '\u0000', false, true);

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView exchangeQuoteReqIdView = new TextView(17, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestForQuoteAck() {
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
    public TextView senderId() {
        return senderIdView.wrap(buffer, offset + SENDER_ID_OFFSET);
    }

    /**
     * CME Globex generated QuoteID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeQuoteReqId() {
        return exchangeQuoteReqIdView.wrap(buffer, offset + EXCHANGE_QUOTE_REQ_ID_OFFSET);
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
     * Information carried on a response to convey the time (UTC) when the request was received by the MSGW application. UTC timestamps are sent in number of nanoseconds since the UNIX epoch with microsecond precision
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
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
     * Unique identifier for quote request message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteReqId() {
        return Codec.getLongLE(buffer, offset + QUOTE_REQ_ID_OFFSET);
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
     * Contains reason (error code) the corresponding MassQuote message has been rejected. When this tag is returned, all quotes in the corresponding Mass Quote message are rejected.
     *
     * @return the value
     */
    public int quoteRejectReason() {
        return Codec.getShortLE(buffer, offset + QUOTE_REJECT_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the amount of time that a message was delayed as a result of being split (9553=0) or as a result of being out of order due to TCP retransmission (9553=1) or as a result of being queued behind a split message (9553=2). Represented as number of nanoseconds in unix epoch format (since Jan 1, 1970). Subtracting this number from FIFO time will represent original received time of delayed message
     *
     * @return the value
     */
    public int delayDuration() {
        return Codec.getShortLE(buffer, offset + DELAY_DURATION_OFFSET) & 0xFFFF;
    }

    /**
     * Identifies the status of the quote acknowledgement.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteAckStatusRaw()}
     */
    public QuoteAckStatus quoteAckStatus() {
        return QuoteAckStatus.get(quoteAckStatusRaw());
    }

    /**
     * Identifies the status of the quote acknowledgement.
     *
     * @return the value as it was sent
     */
    public short quoteAckStatusRaw() {
        return (short) (buffer.getByte(offset + QUOTE_ACK_STATUS_OFFSET) & 0xFF);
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
     * Indicates the amount of time that a message was delayed as a result of being split (9553=0) or as a result of being out of order due to TCP retransmission (9553=1) or as a result of being queued behind a split message (9553=2). Represented as number of nanoseconds in unix epoch format (since Jan 1, 1970). Subtracting this number from FIFO time will represent original received time of delayed message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long delayToTime() {
        return Codec.getLongLE(buffer, offset + DELAY_TO_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seqNum=").append(seqNum());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", text=").append(text());
        builder.append(", senderId=").append(senderId());
        builder.append(", exchangeQuoteReqId=").append(exchangeQuoteReqId());
        builder.append(", partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", requestTime=").append(requestTime());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", quoteReqId=").append(Long.toUnsignedString(quoteReqId()));
        builder.append(", location=").append(location());
        builder.append(", quoteRejectReason=").append(quoteRejectReason());
        builder.append(", delayDuration=").append(delayDuration());
        QuoteAckStatus quoteAckStatus = quoteAckStatus();
        if (quoteAckStatus == null) {
            builder.append(", quoteAckStatus=").append(quoteAckStatusRaw());
        }
        else {
            builder.append(", quoteAckStatus=").append(quoteAckStatus.name());
        }
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        SplitMsg splitMsg = splitMsg();
        if (splitMsg == null) {
            builder.append(", splitMsg=").append(splitMsgRaw());
        }
        else {
            builder.append(", splitMsg=").append(splitMsg.name());
        }
        PossRetransFlag possRetransFlag = possRetransFlag();
        if (possRetransFlag == null) {
            builder.append(", possRetransFlag=").append(possRetransFlagRaw());
        }
        else {
            builder.append(", possRetransFlag=").append(possRetransFlag.name());
        }
        builder.append(", delayToTime=").append(Long.toUnsignedString(delayToTime()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
