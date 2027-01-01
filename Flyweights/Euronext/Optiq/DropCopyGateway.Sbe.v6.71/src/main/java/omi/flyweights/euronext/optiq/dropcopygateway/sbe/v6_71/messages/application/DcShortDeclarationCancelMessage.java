package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.DeclarationEventType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.DeclarationKillReason;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Message;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.TextView;

/**
 * Represents the DcShortDeclarationCancelMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCShortDeclarationCancelMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcShortDeclarationCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Short Declaration Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 107;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #produceTime()} starts, from the message's start.
     */
    public static final int PRODUCE_TIME_OFFSET = 4;

    /**
     * Where {@link #consumeTime()} starts, from the message's start.
     */
    public static final int CONSUME_TIME_OFFSET = 12;

    /**
     * Where {@link #messageSendingTime()} starts, from the message's start.
     */
    public static final int MESSAGE_SENDING_TIME_OFFSET = 20;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 28;

    /**
     * Where {@link #bookOutTime()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OFFSET = 36;

    /**
     * Where {@link #oeginFromMember()} starts, from the message's start.
     */
    public static final int OEGIN_FROM_MEMBER_OFFSET = 44;

    /**
     * Where {@link #oegoutTimeToMe()} starts, from the message's start.
     */
    public static final int OEGOUT_TIME_TO_ME_OFFSET = 52;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 60;

    /**
     * Where {@link #declarationEventType()} starts, from the message's start.
     */
    public static final int DECLARATION_EVENT_TYPE_OFFSET = 68;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 69;

    /**
     * Where {@link #oeSessionId()} starts, from the message's start.
     */
    public static final int OE_SESSION_ID_OFFSET = 77;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 85;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 93;

    /**
     * Where {@link #declarationId()} starts, from the message's start.
     */
    public static final int DECLARATION_ID_OFFSET = 94;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 102;

    /**
     * Where {@link #declarationKillReason()} starts, from the message's start.
     */
    public static final int DECLARATION_KILL_REASON_OFFSET = 106;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcShortDeclarationCancelMessage() {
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
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * produceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long produceTime() {
        return Codec.getLongLE(buffer, offset + PRODUCE_TIME_OFFSET);
    }

    /**
     * consumeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long consumeTime() {
        return Codec.getLongLE(buffer, offset + CONSUME_TIME_OFFSET);
    }

    /**
     * messageSendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long messageSendingTime() {
        return Codec.getLongLE(buffer, offset + MESSAGE_SENDING_TIME_OFFSET);
    }

    /**
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookIn() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookOutTime() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OFFSET);
    }

    /**
     * oEGINFromMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oeginFromMember() {
        return Codec.getLongLE(buffer, offset + OEGIN_FROM_MEMBER_OFFSET);
    }

    /**
     * oEGOUTTimeToME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegoutTimeToMe() {
        return Codec.getLongLE(buffer, offset + OEGOUT_TIME_TO_ME_OFFSET);
    }

    /**
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
    }

    /**
     * declarationEventType
     *
     * @return the value, or null when the protocol declares none for {@link #declarationEventTypeRaw()}
     */
    public DeclarationEventType declarationEventType() {
        return DeclarationEventType.get(declarationEventTypeRaw());
    }

    /**
     * declarationEventType
     *
     * @return the value as it was sent
     */
    public short declarationEventTypeRaw() {
        return (short) (buffer.getByte(offset + DECLARATION_EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * oESessionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oeSessionId() {
        return Codec.getLongLE(buffer, offset + OE_SESSION_ID_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * declarationID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long declarationId() {
        return Codec.getLongLE(buffer, offset + DECLARATION_ID_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * declarationKillReason
     *
     * @return the value, or null when the protocol declares none for {@link #declarationKillReasonRaw()}
     */
    public DeclarationKillReason declarationKillReason() {
        return DeclarationKillReason.get(declarationKillReasonRaw());
    }

    /**
     * declarationKillReason
     *
     * @return the value as it was sent
     */
    public short declarationKillReasonRaw() {
        return (short) (buffer.getByte(offset + DECLARATION_KILL_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        builder.append(", messageSendingTime=").append(messageSendingTime());
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTime=").append(bookOutTime());
        builder.append(", oeginFromMember=").append(oeginFromMember());
        builder.append(", oegoutTimeToMe=").append(oegoutTimeToMe());
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        DeclarationEventType declarationEventType = declarationEventType();
        if (declarationEventType == null) {
            builder.append(", declarationEventType=").append(declarationEventTypeRaw());
        }
        else {
            builder.append(", declarationEventType=").append(declarationEventType.name());
        }
        builder.append(", firmId=").append(firmId());
        builder.append(", oeSessionId=").append(Long.toUnsignedString(oeSessionId()));
        builder.append(", clientOrderId=").append(clientOrderId());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", declarationId=").append(Long.toUnsignedString(declarationId()));
        builder.append(", symbolIndex=").append(symbolIndex());
        DeclarationKillReason declarationKillReason = declarationKillReason();
        if (declarationKillReason == null) {
            builder.append(", declarationKillReason=").append(declarationKillReasonRaw());
        }
        else {
            builder.append(", declarationKillReason=").append(declarationKillReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
