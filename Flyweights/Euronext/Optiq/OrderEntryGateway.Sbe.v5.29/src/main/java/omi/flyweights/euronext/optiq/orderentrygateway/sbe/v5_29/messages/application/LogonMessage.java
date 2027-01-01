package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_29.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_29.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_29.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_29.types.TextView;

/**
 * Represents the LogonMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * LogonMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #logicalAccessId()} starts, from the message's start.
     */
    public static final int LOGICAL_ACCESS_ID_OFFSET = 0;

    /**
     * Where {@link #oePartitionId()} starts, from the message's start.
     */
    public static final int OE_PARTITION_ID_OFFSET = 4;

    /**
     * Where {@link #lastMsgSeqNumOptional()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_OPTIONAL_OFFSET = 6;

    /**
     * Where {@link #softwareProvider()} starts, from the message's start.
     */
    public static final int SOFTWARE_PROVIDER_OFFSET = 10;

    /**
     * Where {@link #queueingIndicator()} starts, from the message's start.
     */
    public static final int QUEUEING_INDICATOR_OFFSET = 18;

    private final TextView softwareProviderView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonMessage() {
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
     * logicalAccessID
     *
     * @return the value
     */
    public long logicalAccessId() {
        return Codec.getIntLE(buffer, offset + LOGICAL_ACCESS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * oEPartitionID
     *
     * @return the value
     */
    public int oePartitionId() {
        return Codec.getShortLE(buffer, offset + OE_PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * lastMsgSeqNum
     *
     * @return the value
     */
    public long lastMsgSeqNumOptional() {
        return Codec.getIntLE(buffer, offset + LAST_MSG_SEQ_NUM_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * softwareProvider
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView softwareProvider() {
        return softwareProviderView.wrap(buffer, offset + SOFTWARE_PROVIDER_OFFSET);
    }

    /**
     * softwareProvider
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long softwareProviderRaw() {
        return Codec.getLongBE(buffer, offset + SOFTWARE_PROVIDER_OFFSET);
    }

    /**
     * queueingIndicator
     *
     * @return the value
     */
    public short queueingIndicator() {
        return (short) (buffer.getByte(offset + QUEUEING_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("logicalAccessId=").append(logicalAccessId());
        builder.append(", oePartitionId=").append(oePartitionId());
        builder.append(", lastMsgSeqNumOptional=").append(lastMsgSeqNumOptional());
        builder.append(", softwareProvider=").append(softwareProvider());
        builder.append(", queueingIndicator=").append(queueingIndicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
