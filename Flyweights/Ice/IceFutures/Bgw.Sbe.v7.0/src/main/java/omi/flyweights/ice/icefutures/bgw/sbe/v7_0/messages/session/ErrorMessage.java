package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SeverityLevel;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the ErrorMessage message from the Bgw protocol.
 *
 * <p>
 * ErrorMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ErrorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Error Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 129;

    /**
     * Where {@link #refSequenceId()} starts, from the message's start.
     */
    public static final int REF_SEQUENCE_ID_OFFSET = 0;

    /**
     * Where {@link #severityLevel()} starts, from the message's start.
     */
    public static final int SEVERITY_LEVEL_OFFSET = 4;

    /**
     * Where {@link #supportedSchemaVersion()} starts, from the message's start.
     */
    public static final int SUPPORTED_SCHEMA_VERSION_OFFSET = 5;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 25;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 29;

    private final TextView supportedSchemaVersionView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(100, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ErrorMessage() {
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
     * refSequenceId
     *
     * @return the value
     */
    public long refSequenceId() {
        return Codec.getIntLE(buffer, offset + REF_SEQUENCE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * severityLevel
     *
     * @return the value, or null when the protocol declares none for {@link #severityLevelRaw()}
     */
    public SeverityLevel severityLevel() {
        return SeverityLevel.get(severityLevelRaw());
    }

    /**
     * severityLevel
     *
     * @return the value as it was sent
     */
    public short severityLevelRaw() {
        return (short) (buffer.getByte(offset + SEVERITY_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * supportedSchemaVersion
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView supportedSchemaVersion() {
        return supportedSchemaVersionView.wrap(buffer, offset + SUPPORTED_SCHEMA_VERSION_OFFSET);
    }

    /**
     * exchangeCode
     *
     * @return the value
     */
    public int exchangeCode() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_CODE_OFFSET);
    }

    /**
     * text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("refSequenceId=").append(refSequenceId());
        SeverityLevel severityLevel = severityLevel();
        if (severityLevel == null) {
            builder.append(", severityLevel=").append(severityLevelRaw());
        }
        else {
            builder.append(", severityLevel=").append(severityLevel.name());
        }
        builder.append(", supportedSchemaVersion=").append(supportedSchemaVersion());
        builder.append(", exchangeCode=").append(exchangeCode());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
