package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SeverityLevel;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the LogonReportMessage message from the Bgw protocol.
 *
 * <p>
 * LogonReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 127;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #heartBeatInterval()} starts, from the message's start.
     */
    public static final int HEART_BEAT_INTERVAL_OFFSET = 20;

    /**
     * Where {@link #severityLevel()} starts, from the message's start.
     */
    public static final int SEVERITY_LEVEL_OFFSET = 22;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 23;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 27;

    private final TextView userIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(100, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonReportMessage() {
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
     * userID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userId() {
        return userIdView.wrap(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * heartBeatInterval
     *
     * @return the value
     */
    public int heartBeatInterval() {
        return Codec.getShortLE(buffer, offset + HEART_BEAT_INTERVAL_OFFSET) & 0xFFFF;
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
        builder.append("userId=").append(userId());
        builder.append(", heartBeatInterval=").append(heartBeatInterval());
        SeverityLevel severityLevel = severityLevel();
        if (severityLevel == null) {
            builder.append(", severityLevel=").append(severityLevelRaw());
        }
        else {
            builder.append(", severityLevel=").append(severityLevel.name());
        }
        builder.append(", exchangeCode=").append(exchangeCode());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
