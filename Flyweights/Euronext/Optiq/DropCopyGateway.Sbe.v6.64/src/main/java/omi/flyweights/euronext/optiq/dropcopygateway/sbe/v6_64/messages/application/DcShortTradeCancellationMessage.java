package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Message;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.TextView;

/**
 * Represents the DcShortTradeCancellationMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCShortTradeCancellationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcShortTradeCancellationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Short Trade Cancellation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 77;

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
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 20;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 24;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 25;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 33;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 37;

    /**
     * Where {@link #lastTradedPx()} starts, from the message's start.
     */
    public static final int LAST_TRADED_PX_OFFSET = 45;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 53;

    /**
     * Where {@link #tradeUniqueIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_UNIQUE_IDENTIFIER_OFFSET = 61;

    private final TextView tradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcShortTradeCancellationMessage() {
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
     * executionID
     *
     * @return the value
     */
    public long executionId() {
        return Codec.getIntLE(buffer, offset + EXECUTION_ID_OFFSET) & 0xFFFFFFFFL;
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
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookIn() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OFFSET);
    }

    /**
     * lastTradedPx
     *
     * @return the value
     */
    public long lastTradedPx() {
        return Codec.getLongLE(buffer, offset + LAST_TRADED_PX_OFFSET);
    }

    /**
     * lastShares
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastShares() {
        return Codec.getLongLE(buffer, offset + LAST_SHARES_OFFSET);
    }

    /**
     * tradeUniqueIdentifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeUniqueIdentifier() {
        return tradeUniqueIdentifierView.wrap(buffer, offset + TRADE_UNIQUE_IDENTIFIER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        builder.append(", executionId=").append(executionId());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", bookIn=").append(bookIn());
        builder.append(", lastTradedPx=").append(lastTradedPx());
        builder.append(", lastShares=").append(Long.toUnsignedString(lastShares()));
        builder.append(", tradeUniqueIdentifier=").append(tradeUniqueIdentifier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
