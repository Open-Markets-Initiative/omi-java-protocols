package omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.messages.application;

import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Codec;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Message;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.TextView;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the LogonMessage message from the Mmdh protocol.
 *
 * <p>
 * Client-to-server message initiating authentication. Password is encrypted using an AES key derived from the Diffie-Hellman shared secret (SHA-256 hashed) with the IV received in SendKey. InternalSeqNum is 0 at start of day or the last received internal sequence number for intraday recovery. If EncryptedNewPasswordLen/EncryptedNewPassword are populated, the logon is treated as a password-change attempt.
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
    public static final int BYTE_LENGTH = 186;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 0;

    /**
     * Where {@link #internalSeqNum()} starts, from the message's start.
     */
    public static final int INTERNAL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #clientPublicKey()} starts, from the message's start.
     */
    public static final int CLIENT_PUBLIC_KEY_OFFSET = 16;

    /**
     * Where {@link #encryptedPasswordLen()} starts, from the message's start.
     */
    public static final int ENCRYPTED_PASSWORD_LEN_OFFSET = 144;

    /**
     * Where {@link #encryptedPassword()} starts, from the message's start.
     */
    public static final int ENCRYPTED_PASSWORD_OFFSET = 145;

    /**
     * Where {@link #encryptedNewPasswordLen()} starts, from the message's start.
     */
    public static final int ENCRYPTED_NEW_PASSWORD_LEN_OFFSET = 165;

    /**
     * Where {@link #encryptedNewPassword()} starts, from the message's start.
     */
    public static final int ENCRYPTED_NEW_PASSWORD_OFFSET = 166;

    private final TextView usernameView = new TextView(12, (byte) '\u0000', false, true);

    private final UnsafeBuffer clientPublicKeyView = new UnsafeBuffer(new byte[0]);

    private final UnsafeBuffer encryptedPasswordView = new UnsafeBuffer(new byte[0]);

    private final UnsafeBuffer encryptedNewPasswordView = new UnsafeBuffer(new byte[0]);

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
     * Username to log on, padded with binary null characters.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Set to the last received internal sequence number for intraday recovery, or 0 at start of day.
     *
     * @return the value
     */
    public long internalSeqNum() {
        return Codec.getIntLE(buffer, offset + INTERNAL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Client public key generated per Diffie-Hellman exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer clientPublicKey() {
        clientPublicKeyView.wrap(buffer, offset + CLIENT_PUBLIC_KEY_OFFSET, 128);
        return clientPublicKeyView;
    }

    /**
     * Length of the EncryptedPassword in bytes.
     *
     * @return the value
     */
    public short encryptedPasswordLen() {
        return (short) (buffer.getByte(offset + ENCRYPTED_PASSWORD_LEN_OFFSET) & 0xFF);
    }

    /**
     * AES-CFB encrypted password.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer encryptedPassword() {
        encryptedPasswordView.wrap(buffer, offset + ENCRYPTED_PASSWORD_OFFSET, 20);
        return encryptedPasswordView;
    }

    /**
     * Length of the EncryptedNewPassword in bytes.
     *
     * @return the value
     */
    public short encryptedNewPasswordLen() {
        return (short) (buffer.getByte(offset + ENCRYPTED_NEW_PASSWORD_LEN_OFFSET) & 0xFF);
    }

    /**
     * AES-CFB encrypted new password (for password change; empty for normal logon).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer encryptedNewPassword() {
        encryptedNewPasswordView.wrap(buffer, offset + ENCRYPTED_NEW_PASSWORD_OFFSET, 20);
        return encryptedNewPasswordView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("username=").append(username());
        builder.append(", internalSeqNum=").append(internalSeqNum());
        builder.append(", clientPublicKey=");
        Codec.appendHex(builder, buffer, offset + CLIENT_PUBLIC_KEY_OFFSET, 128);
        builder.append(", encryptedPasswordLen=").append(encryptedPasswordLen());
        builder.append(", encryptedPassword=");
        Codec.appendHex(builder, buffer, offset + ENCRYPTED_PASSWORD_OFFSET, 20);
        builder.append(", encryptedNewPasswordLen=").append(encryptedNewPasswordLen());
        builder.append(", encryptedNewPassword=");
        Codec.appendHex(builder, buffer, offset + ENCRYPTED_NEW_PASSWORD_OFFSET, 20);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
