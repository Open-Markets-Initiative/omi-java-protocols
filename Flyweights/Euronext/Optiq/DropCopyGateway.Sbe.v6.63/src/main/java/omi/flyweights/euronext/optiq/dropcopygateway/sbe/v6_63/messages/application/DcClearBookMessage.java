package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.enums.ClearBookOrigin;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.types.Message;

/**
 * Represents the DcClearBookMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCClearBookMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcClearBookMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Clear Book Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #produceTime()} starts, from the message's start.
     */
    public static final int PRODUCE_TIME_OFFSET = 0;

    /**
     * Where {@link #consumeTime()} starts, from the message's start.
     */
    public static final int CONSUME_TIME_OFFSET = 8;

    /**
     * Where {@link #sequenceTime()} starts, from the message's start.
     */
    public static final int SEQUENCE_TIME_OFFSET = 16;

    /**
     * Where {@link #bookInTime()} starts, from the message's start.
     */
    public static final int BOOK_IN_TIME_OFFSET = 24;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 32;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 36;

    /**
     * Where {@link #clearBookOrigin()} starts, from the message's start.
     */
    public static final int CLEAR_BOOK_ORIGIN_OFFSET = 37;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcClearBookMessage() {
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
     * sequenceTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sequenceTime() {
        return Codec.getLongLE(buffer, offset + SEQUENCE_TIME_OFFSET);
    }

    /**
     * bookINTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookInTime() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_TIME_OFFSET);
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
     * clearBookOrigin
     *
     * @return the value, or null when the protocol declares none for {@link #clearBookOriginRaw()}
     */
    public ClearBookOrigin clearBookOrigin() {
        return ClearBookOrigin.get(clearBookOriginRaw());
    }

    /**
     * clearBookOrigin
     *
     * @return the value as it was sent
     */
    public short clearBookOriginRaw() {
        return (short) (buffer.getByte(offset + CLEAR_BOOK_ORIGIN_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        builder.append(", sequenceTime=").append(Long.toUnsignedString(sequenceTime()));
        builder.append(", bookInTime=").append(bookInTime());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        ClearBookOrigin clearBookOrigin = clearBookOrigin();
        if (clearBookOrigin == null) {
            builder.append(", clearBookOrigin=").append(clearBookOriginRaw());
        }
        else {
            builder.append(", clearBookOrigin=").append(clearBookOrigin.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
