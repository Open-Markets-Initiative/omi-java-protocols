package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.messages.application;

import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Codec;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Message;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.TextView;

/**
 * Represents the ClientSignon message from the SolaTradeReporting protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClientSignon extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Client Signon";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #memberNumber()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_OFFSET = 0;

    /**
     * Where {@link #initialSequenceNumber()} starts, from the message's start.
     */
    public static final int INITIAL_SEQUENCE_NUMBER_OFFSET = 4;

    /**
     * Where {@link #protocolVersion()} starts, from the message's start.
     */
    public static final int PROTOCOL_VERSION_OFFSET = 12;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 14;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 20;

    /**
     * Where {@link #passwordMd5Encryption()} starts, from the message's start.
     */
    public static final int PASSWORD_MD_5_ENCRYPTION_OFFSET = 28;

    private final TextView protocolVersionView = new TextView(2, (byte) ' ', false, true);

    private final TextView usernameView = new TextView(8, (byte) '0', true, false);

    private final TextView passwordMd5EncryptionView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClientSignon() {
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
     * In the [0001,9999] range Right justified, zero padded
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long memberNumber() {
        return Codec.getDigits(buffer, offset + MEMBER_NUMBER_OFFSET, 4);
    }

    /**
     * The ATR Server will begin at this specific sequence number In the [1,99999999] range Right justified, zero padded
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long initialSequenceNumber() {
        return Codec.getDigits(buffer, offset + INITIAL_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * Protocol versions supported: A2, A3
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView protocolVersion() {
        return protocolVersionView.wrap(buffer, offset + PROTOCOL_VERSION_OFFSET);
    }

    /**
     * Protocol versions supported: A2, A3
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long protocolVersionRaw() {
        return (Codec.getShortBE(buffer, offset + PROTOCOL_VERSION_OFFSET) & 0xFFFFL);
    }

    /**
     * Time at which the Client Signon is sent (HHMMSS)
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Identifies the User for a connection. The Username must be configured by BOX MOC (Please contact BOX MOC for details)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Identifies the User for a connection. The Username must be configured by BOX MOC (Please contact BOX MOC for details)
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
     * Used when establishing an ATR Logical connection See Section 7 for details on how to encode password. (Please contact BOX MOC for details about new password procedure or password reset)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView passwordMd5Encryption() {
        return passwordMd5EncryptionView.wrap(buffer, offset + PASSWORD_MD_5_ENCRYPTION_OFFSET);
    }

    /**
     * Used when establishing an ATR Logical connection See Section 7 for details on how to encode password. (Please contact BOX MOC for details about new password procedure or password reset)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long passwordMd5EncryptionRaw() {
        return Codec.getLongBE(buffer, offset + PASSWORD_MD_5_ENCRYPTION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("memberNumber=");
        Codec.appendText(builder, buffer, offset + MEMBER_NUMBER_OFFSET, 4);
        builder.append(", initialSequenceNumber=");
        Codec.appendText(builder, buffer, offset + INITIAL_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", protocolVersion=").append(protocolVersion());
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        builder.append(", username=").append(username());
        builder.append(", passwordMd5Encryption=").append(passwordMd5Encryption());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
