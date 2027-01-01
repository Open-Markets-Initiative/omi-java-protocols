package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.LogonRejectCode;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.TextView;

/**
 * Represents the LogonRejectMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * LogonRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #logonRejectCode()} starts, from the message's start.
     */
    public static final int LOGON_REJECT_CODE_OFFSET = 8;

    /**
     * Where {@link #lastClMsgSeqNum()} starts, from the message's start.
     */
    public static final int LAST_CL_MSG_SEQ_NUM_OFFSET = 9;

    /**
     * Where {@link #lastMsgSeqNum()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_OFFSET = 13;

    private final TextView exchangeIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonRejectMessage() {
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
     * logonRejectCode
     *
     * @return the value, or null when the protocol declares none for {@link #logonRejectCodeRaw()}
     */
    public LogonRejectCode logonRejectCode() {
        return LogonRejectCode.get(logonRejectCodeRaw());
    }

    /**
     * logonRejectCode
     *
     * @return the value as it was sent
     */
    public short logonRejectCodeRaw() {
        return (short) (buffer.getByte(offset + LOGON_REJECT_CODE_OFFSET) & 0xFF);
    }

    /**
     * lastClMsgSeqNum
     *
     * @return the value
     */
    public long lastClMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + LAST_CL_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * lastMsgSeqNum
     *
     * @return the value
     */
    public long lastMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + LAST_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        LogonRejectCode logonRejectCode = logonRejectCode();
        if (logonRejectCode == null) {
            builder.append(", logonRejectCode=").append(logonRejectCodeRaw());
        }
        else {
            builder.append(", logonRejectCode=").append(logonRejectCode.name());
        }
        builder.append(", lastClMsgSeqNum=").append(lastClMsgSeqNum());
        builder.append(", lastMsgSeqNum=").append(lastMsgSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
