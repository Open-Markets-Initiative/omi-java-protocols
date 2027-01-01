package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.TextView;

/**
 * Represents the LogonAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * LogonAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #lastClMsgSeqNum()} starts, from the message's start.
     */
    public static final int LAST_CL_MSG_SEQ_NUM_OFFSET = 8;

    private final TextView exchangeIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonAckMessage() {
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
     * exchangeID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeId() {
        return exchangeIdView.wrap(buffer, offset + EXCHANGE_ID_OFFSET);
    }

    /**
     * exchangeID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeIdRaw() {
        return Codec.getLongBE(buffer, offset + EXCHANGE_ID_OFFSET);
    }

    /**
     * lastClMsgSeqNum
     *
     * @return the value
     */
    public long lastClMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + LAST_CL_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", lastClMsgSeqNum=").append(lastClMsgSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
