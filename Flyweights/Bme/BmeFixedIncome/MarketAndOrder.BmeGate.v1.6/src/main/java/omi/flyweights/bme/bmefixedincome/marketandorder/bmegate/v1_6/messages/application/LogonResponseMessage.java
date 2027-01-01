package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TestProductionInd;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the LogonResponseMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * The Logon Response message is used by the Server to accept a new session. In this message the sequence number will always be 0
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #heartBtInt()} starts, from the message's start.
     */
    public static final int HEART_BT_INT_OFFSET = 4;

    /**
     * Where {@link #protocolVersion()} starts, from the message's start.
     */
    public static final int PROTOCOL_VERSION_OFFSET = 5;

    /**
     * Where {@link #testProductionInd()} starts, from the message's start.
     */
    public static final int TEST_PRODUCTION_IND_OFFSET = 11;

    /**
     * Where {@link #environmentCode()} starts, from the message's start.
     */
    public static final int ENVIRONMENT_CODE_OFFSET = 12;

    /**
     * Where {@link #sessionDate()} starts, from the message's start.
     */
    public static final int SESSION_DATE_OFFSET = 14;

    /**
     * Where {@link #expectedSequenceNumber()} starts, from the message's start.
     */
    public static final int EXPECTED_SEQUENCE_NUMBER_OFFSET = 18;

    /**
     * Where {@link #sequenceNumberTo()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_TO_OFFSET = 22;

    private final TextView protocolVersionView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView environmentCodeView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonResponseMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Interval at which messages are sent to verify the connection (Heartbeat message) expressed in seconds
     *
     * @return the value
     */
    public short heartBtInt() {
        return (short) (buffer.getByte(offset + HEART_BT_INT_OFFSET) & 0xFF);
    }

    /**
     * Identification of the binary protocol version
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView protocolVersion() {
        return protocolVersionView.wrap(buffer, offset + PROTOCOL_VERSION_OFFSET);
    }

    /**
     * Identification of the binary protocol version
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long protocolVersionRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PROTOCOL_VERSION_OFFSET);
    }

    /**
     * T: Test P: Production
     *
     * @return the value, or null when the protocol declares none for {@link #testProductionIndRaw()}
     */
    public TestProductionInd testProductionInd() {
        return TestProductionInd.get(testProductionIndRaw());
    }

    /**
     * T: Test P: Production
     *
     * @return the value as it was sent
     */
    public char testProductionIndRaw() {
        return (char) (buffer.getByte(offset + TEST_PRODUCTION_IND_OFFSET) & 0xFF);
    }

    /**
     * Environment code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView environmentCode() {
        return environmentCodeView.wrap(buffer, offset + ENVIRONMENT_CODE_OFFSET);
    }

    /**
     * Environment code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long environmentCodeRaw() {
        return (Codec.getShortBE(buffer, offset + ENVIRONMENT_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Session Date
     *
     * @return the value
     */
    public int sessionDate() {
        return Codec.getIntLE(buffer, offset + SESSION_DATE_OFFSET);
    }

    /**
     * Requested sequence number
     *
     * @return the value
     */
    public long expectedSequenceNumber() {
        return Codec.getIntLE(buffer, offset + EXPECTED_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Actual sequence number corresponding to the Snapshot
     *
     * @return the value
     */
    public long sequenceNumberTo() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_TO_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", heartBtInt=").append(heartBtInt());
        builder.append(", protocolVersion=").append(protocolVersion());
        TestProductionInd testProductionInd = testProductionInd();
        if (testProductionInd == null) {
            builder.append(", testProductionInd=").append(testProductionIndRaw());
        }
        else {
            builder.append(", testProductionInd=").append(testProductionInd.name());
        }
        builder.append(", environmentCode=").append(environmentCode());
        builder.append(", sessionDate=").append(sessionDate());
        builder.append(", expectedSequenceNumber=").append(expectedSequenceNumber());
        builder.append(", sequenceNumberTo=").append(sequenceNumberTo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
