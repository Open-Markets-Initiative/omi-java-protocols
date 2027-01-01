package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the LogonMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * The Logon message is used to start a session by the client application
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
    public static final int BYTE_LENGTH = 53;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 0;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 7;

    /**
     * Where {@link #softwareName()} starts, from the message's start.
     */
    public static final int SOFTWARE_NAME_OFFSET = 17;

    /**
     * Where {@link #expectedSequenceNumber()} starts, from the message's start.
     */
    public static final int EXPECTED_SEQUENCE_NUMBER_OFFSET = 42;

    /**
     * Where {@link #subscriptions()} starts, from the message's start.
     */
    public static final int SUBSCRIPTIONS_OFFSET = 46;

    /**
     * Where {@link #protocolVersion()} starts, from the message's start.
     */
    public static final int PROTOCOL_VERSION_OFFSET = 47;

    private final TextView usernameView = new TextView(7, (byte) '\u0000', false, true);

    private final TextView passwordView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView softwareNameView = new TextView(25, (byte) '\u0000', false, true);

    private final TextView protocolVersionView = new TextView(6, (byte) '\u0000', false, true);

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
     * Identifier of the user as assigned by BME
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Identifier of the user as assigned by BME
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long usernameRaw() {
        return Codec.getUnsigned7BE(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * User password
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Descriptive string of the software name used
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView softwareName() {
        return softwareNameView.wrap(buffer, offset + SOFTWARE_NAME_OFFSET);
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
     * Bit mask: 0: Snapshot mode (only relevant in the Market and Order channel) 1: Public orders (only relevant in the Market &amp; Order channel) 2: Public trades (only relevant in the Market &amp; Order channel) 3: RFQ information (only relevant in the Market &amp; Order channel) and Indications of Interest (relevant in the Market &amp; Order channel and in the Order channel) 4: Security List (only relevant in the Order channel) 5: Trading Session Status and News (only relevant in the Order channel) 6: Security Status / Family Status (only relevant in the Order channel) 7: Statistics (only relevant in the Order channel)
     *
     * @return the value
     */
    public short subscriptions() {
        return (short) (buffer.getByte(offset + SUBSCRIPTIONS_OFFSET) & 0xFF);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("username=").append(username());
        builder.append(", password=").append(password());
        builder.append(", softwareName=").append(softwareName());
        builder.append(", expectedSequenceNumber=").append(expectedSequenceNumber());
        builder.append(", subscriptions=").append(subscriptions());
        builder.append(", protocolVersion=").append(protocolVersion());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
