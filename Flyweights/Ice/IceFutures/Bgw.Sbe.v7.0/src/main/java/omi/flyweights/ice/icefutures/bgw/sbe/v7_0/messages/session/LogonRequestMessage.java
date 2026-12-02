package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the LogonRequestMessage message from the Bgw protocol.
 *
 * <p>
 * LogonRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 236;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 20;

    /**
     * Where {@link #heartBeatInterval()} starts, from the message's start.
     */
    public static final int HEART_BEAT_INTERVAL_OFFSET = 24;

    /**
     * Where {@link #applicationName()} starts, from the message's start.
     */
    public static final int APPLICATION_NAME_OFFSET = 26;

    /**
     * Where {@link #applicationVersion()} starts, from the message's start.
     */
    public static final int APPLICATION_VERSION_OFFSET = 56;

    /**
     * Where {@link #applicationVendor()} starts, from the message's start.
     */
    public static final int APPLICATION_VENDOR_OFFSET = 106;

    /**
     * Where {@link #rawData()} starts, from the message's start.
     */
    public static final int RAW_DATA_OFFSET = 136;

    /**
     * Where {@link #ipSessionToken()} starts, from the message's start.
     */
    public static final int IP_SESSION_TOKEN_OFFSET = 186;

    private final TextView userIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView applicationNameView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView applicationVersionView = new TextView(50, (byte) '\u0000', false, true);

    private final TextView applicationVendorView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView rawDataView = new TextView(50, (byte) '\u0000', false, true);

    private final TextView ipSessionTokenView = new TextView(50, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonRequestMessage() {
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
     * clientID
     *
     * @return the value
     */
    public int clientId() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_OFFSET);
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
     * applicationName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applicationName() {
        return applicationNameView.wrap(buffer, offset + APPLICATION_NAME_OFFSET);
    }

    /**
     * applicationVersion
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applicationVersion() {
        return applicationVersionView.wrap(buffer, offset + APPLICATION_VERSION_OFFSET);
    }

    /**
     * applicationVendor
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applicationVendor() {
        return applicationVendorView.wrap(buffer, offset + APPLICATION_VENDOR_OFFSET);
    }

    /**
     * rawData
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rawData() {
        return rawDataView.wrap(buffer, offset + RAW_DATA_OFFSET);
    }

    /**
     * ipSessionToken
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ipSessionToken() {
        return ipSessionTokenView.wrap(buffer, offset + IP_SESSION_TOKEN_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        builder.append(", clientId=").append(clientId());
        builder.append(", heartBeatInterval=").append(heartBeatInterval());
        builder.append(", applicationName=").append(applicationName());
        builder.append(", applicationVersion=").append(applicationVersion());
        builder.append(", applicationVendor=").append(applicationVendor());
        builder.append(", rawData=").append(rawData());
        builder.append(", ipSessionToken=").append(ipSessionToken());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
