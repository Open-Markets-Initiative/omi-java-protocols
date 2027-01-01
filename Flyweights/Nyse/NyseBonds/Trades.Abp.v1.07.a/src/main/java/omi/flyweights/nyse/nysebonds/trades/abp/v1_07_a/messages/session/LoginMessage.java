package omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.messages.session;

import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.types.Codec;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.types.Flyweight;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.types.Message;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.types.TextView;

/**
 * Represents the LoginMessage message from the Trades protocol.
 *
 * <p>
 * Authenticates the subscriber and names which trade data the session subscribes to.
 * A starting sequence number of 0 requests current data; a greater number than the exchange holds
 * is treated as 0, and a negative one is rejected
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 0;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 8;

    /**
     * Where {@link #loginSequenceNumber()} starts, from the message's start.
     */
    public static final int LOGIN_SEQUENCE_NUMBER_OFFSET = 18;

    /**
     * Where {@link #listedSubscription()} starts, from the message's start.
     */
    public static final int LISTED_SUBSCRIPTION_OFFSET = 28;

    /**
     * Where {@link #etfSubscription()} starts, from the message's start.
     */
    public static final int ETF_SUBSCRIPTION_OFFSET = 29;

    /**
     * Where {@link #otcSubscription()} starts, from the message's start.
     */
    public static final int OTC_SUBSCRIPTION_OFFSET = 30;

    /**
     * Where {@link #arcaEdgeSubscription()} starts, from the message's start.
     */
    public static final int ARCA_EDGE_SUBSCRIPTION_OFFSET = 31;

    /**
     * Where {@link #bondSubscription()} starts, from the message's start.
     */
    public static final int BOND_SUBSCRIPTION_OFFSET = 32;

    /**
     * Where {@link #optionsSubscription()} starts, from the message's start.
     */
    public static final int OPTIONS_SUBSCRIPTION_OFFSET = 33;

    /**
     * Where {@link #clientPadding()} starts, from the message's start.
     */
    public static final int CLIENT_PADDING_OFFSET = 34;

    /**
     * Where {@link #etx()} starts, from the message's start.
     */
    public static final int ETX_OFFSET = 39;

    private final TextView usernameView = new TextView(8, (byte) ' ', false, true);

    private final TextView passwordView = new TextView(10, (byte) ' ', false, true);

    private final TextView loginSequenceNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView clientPaddingView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginMessage() {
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
     * Username authenticating the session
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Username authenticating the session
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long usernameRaw() {
        return Codec.getLongBE(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Password authenticating the session
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Recovery sequence number, or 0 to receive current updates. 0 to 2147483647. Written as text, not binary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView loginSequenceNumber() {
        return loginSequenceNumberView.wrap(buffer, offset + LOGIN_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return the character
     */
    public char listedSubscription() {
        return (char) (buffer.getByte(offset + LISTED_SUBSCRIPTION_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the character
     */
    public char etfSubscription() {
        return (char) (buffer.getByte(offset + ETF_SUBSCRIPTION_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the character
     */
    public char otcSubscription() {
        return (char) (buffer.getByte(offset + OTC_SUBSCRIPTION_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the character
     */
    public char arcaEdgeSubscription() {
        return (char) (buffer.getByte(offset + ARCA_EDGE_SUBSCRIPTION_OFFSET) & 0xFF);
    }

    /**
     * Whether the session subscribes to bond trades. Y is yes, N is no
     *
     * @return the character
     */
    public char bondSubscription() {
        return (char) (buffer.getByte(offset + BOND_SUBSCRIPTION_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the character
     */
    public char optionsSubscription() {
        return (char) (buffer.getByte(offset + OPTIONS_SUBSCRIPTION_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientPadding() {
        return clientPaddingView.wrap(buffer, offset + CLIENT_PADDING_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clientPaddingRaw() {
        return Codec.getUnsigned5BE(buffer, offset + CLIENT_PADDING_OFFSET);
    }

    /**
     * Message terminating character, 0x03
     *
     * @return the value
     */
    public short etx() {
        return (short) (buffer.getByte(offset + ETX_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("username=").append(username());
        builder.append(", password=").append(password());
        builder.append(", loginSequenceNumber=").append(loginSequenceNumber());
        builder.append(", listedSubscription=").append(listedSubscription());
        builder.append(", etfSubscription=").append(etfSubscription());
        builder.append(", otcSubscription=").append(otcSubscription());
        builder.append(", arcaEdgeSubscription=").append(arcaEdgeSubscription());
        builder.append(", bondSubscription=").append(bondSubscription());
        builder.append(", optionsSubscription=").append(optionsSubscription());
        builder.append(", clientPadding=").append(clientPadding());
        builder.append(", etx=").append(etx());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
