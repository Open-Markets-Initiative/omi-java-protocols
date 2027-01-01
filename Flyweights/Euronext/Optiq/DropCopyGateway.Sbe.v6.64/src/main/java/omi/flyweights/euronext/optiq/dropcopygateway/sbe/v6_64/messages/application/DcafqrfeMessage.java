package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.enums.AfqReason;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Message;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.TextView;

/**
 * Represents the DcafqrfeMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCAFQRFEMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcafqrfeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dcafqrfe Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 59;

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
     * Where {@link #afqReason()} starts, from the message's start.
     */
    public static final int AFQ_REASON_OFFSET = 20;

    /**
     * Where {@link #bookOutTime()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OFFSET = 21;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 29;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 30;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 38;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 42;

    /**
     * Where {@link #afqIndicator()} starts, from the message's start.
     */
    public static final int AFQ_INDICATOR_OFFSET = 50;

    /**
     * Where {@link #oeSessionId()} starts, from the message's start.
     */
    public static final int OE_SESSION_ID_OFFSET = 51;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcafqrfeMessage() {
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
     * aFQReason
     *
     * @return the value, or null when the protocol declares none for {@link #afqReasonRaw()}
     */
    public AfqReason afqReason() {
        return AfqReason.get(afqReasonRaw());
    }

    /**
     * aFQReason
     *
     * @return the value as it was sent
     */
    public short afqReasonRaw() {
        return (short) (buffer.getByte(offset + AFQ_REASON_OFFSET) & 0xFF);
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
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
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
     * aFQIndicator
     *
     * @return the value
     */
    public short afqIndicator() {
        return (short) (buffer.getByte(offset + AFQ_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * oESessionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oeSessionId() {
        return Codec.getLongLE(buffer, offset + OE_SESSION_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        AfqReason afqReason = afqReason();
        if (afqReason == null) {
            builder.append(", afqReason=").append(afqReasonRaw());
        }
        else {
            builder.append(", afqReason=").append(afqReason.name());
        }
        builder.append(", bookOutTime=").append(bookOutTime());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", firmId=").append(firmId());
        builder.append(", afqIndicator=").append(afqIndicator());
        builder.append(", oeSessionId=").append(Long.toUnsignedString(oeSessionId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
