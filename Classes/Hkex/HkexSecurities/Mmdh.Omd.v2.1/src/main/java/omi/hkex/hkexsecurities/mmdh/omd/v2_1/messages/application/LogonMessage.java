package omi.hkex.hkexsecurities.mmdh.omd.v2_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexsecurities.mmdh.omd.v2_1.fields.ClientPublicKeyField;
import omi.hkex.hkexsecurities.mmdh.omd.v2_1.fields.EncryptedNewPasswordField;
import omi.hkex.hkexsecurities.mmdh.omd.v2_1.fields.EncryptedNewPasswordLenField;
import omi.hkex.hkexsecurities.mmdh.omd.v2_1.fields.EncryptedPasswordField;
import omi.hkex.hkexsecurities.mmdh.omd.v2_1.fields.EncryptedPasswordLenField;
import omi.hkex.hkexsecurities.mmdh.omd.v2_1.fields.InternalSeqNumField;
import omi.hkex.hkexsecurities.mmdh.omd.v2_1.fields.UsernameField;
import omi.hkex.hkexsecurities.mmdh.omd.v2_1.types.Field;
import omi.hkex.hkexsecurities.mmdh.omd.v2_1.types.Message;
import omi.hkex.hkexsecurities.mmdh.omd.v2_1.types.PrintOptions;

/**
 * Represents the LogonMessage message from the Mmdh protocol.
 *
 * <p>Client-to-server message initiating authentication. Password is encrypted using an AES key derived from the Diffie-Hellman shared secret (SHA-256 hashed) with the IV received in SendKey. InternalSeqNum is 0 at start of day or the last received internal sequence number for intraday recovery. If EncryptedNewPasswordLen/EncryptedNewPassword are populated, the logon is treated as a password-change attempt.</p>
 */
public final class LogonMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 186;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Logon Message";

    /**
     * Username to log on, padded with binary null characters.
     */
    private final UsernameField username = new UsernameField();

    /**
     * Set to the last received internal sequence number for intraday recovery, or 0 at start of day.
     */
    private final InternalSeqNumField internalSeqNum = new InternalSeqNumField();

    /**
     * Client public key generated per Diffie-Hellman exchange.
     */
    private final ClientPublicKeyField clientPublicKey = new ClientPublicKeyField();

    /**
     * Length of the EncryptedPassword in bytes.
     */
    private final EncryptedPasswordLenField encryptedPasswordLen = new EncryptedPasswordLenField();

    /**
     * AES-CFB encrypted password.
     */
    private final EncryptedPasswordField encryptedPassword = new EncryptedPasswordField();

    /**
     * Length of the EncryptedNewPassword in bytes.
     */
    private final EncryptedNewPasswordLenField encryptedNewPasswordLen = new EncryptedNewPasswordLenField();

    /**
     * AES-CFB encrypted new password (for password change; empty for normal logon).
     */
    private final EncryptedNewPasswordField encryptedNewPassword = new EncryptedNewPasswordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(username, internalSeqNum, clientPublicKey, encryptedPasswordLen, encryptedPassword, encryptedNewPasswordLen, encryptedNewPassword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Username to log on, padded with binary null characters.
     *
     * @return the Username field
     */
    public UsernameField username() {
        return username;
    }

    /**
     * Set to the last received internal sequence number for intraday recovery, or 0 at start of day.
     *
     * @return the InternalSeqNum field
     */
    public InternalSeqNumField internalSeqNum() {
        return internalSeqNum;
    }

    /**
     * Client public key generated per Diffie-Hellman exchange.
     *
     * @return the ClientPublicKey field
     */
    public ClientPublicKeyField clientPublicKey() {
        return clientPublicKey;
    }

    /**
     * Length of the EncryptedPassword in bytes.
     *
     * @return the EncryptedPasswordLen field
     */
    public EncryptedPasswordLenField encryptedPasswordLen() {
        return encryptedPasswordLen;
    }

    /**
     * AES-CFB encrypted password.
     *
     * @return the EncryptedPassword field
     */
    public EncryptedPasswordField encryptedPassword() {
        return encryptedPassword;
    }

    /**
     * Length of the EncryptedNewPassword in bytes.
     *
     * @return the EncryptedNewPasswordLen field
     */
    public EncryptedNewPasswordLenField encryptedNewPasswordLen() {
        return encryptedNewPasswordLen;
    }

    /**
     * AES-CFB encrypted new password (for password change; empty for normal logon).
     *
     * @return the EncryptedNewPassword field
     */
    public EncryptedNewPasswordField encryptedNewPassword() {
        return encryptedNewPassword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!username.parse(data, cursor)) {
            return false;
        }
        cursor += UsernameField.BYTE_LENGTH;
        if (!internalSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += InternalSeqNumField.BYTE_LENGTH;
        if (!clientPublicKey.parse(data, cursor)) {
            return false;
        }
        cursor += ClientPublicKeyField.BYTE_LENGTH;
        if (!encryptedPasswordLen.parse(data, cursor)) {
            return false;
        }
        cursor += EncryptedPasswordLenField.BYTE_LENGTH;
        if (!encryptedPassword.parse(data, cursor)) {
            return false;
        }
        cursor += EncryptedPasswordField.BYTE_LENGTH;
        if (!encryptedNewPasswordLen.parse(data, cursor)) {
            return false;
        }
        cursor += EncryptedNewPasswordLenField.BYTE_LENGTH;
        return encryptedNewPassword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = username.encode(data, cursor);
        cursor = internalSeqNum.encode(data, cursor);
        cursor = clientPublicKey.encode(data, cursor);
        cursor = encryptedPasswordLen.encode(data, cursor);
        cursor = encryptedPassword.encode(data, cursor);
        cursor = encryptedNewPasswordLen.encode(data, cursor);
        cursor = encryptedNewPassword.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "Username" -> Optional.of(username);
            case "InternalSeqNum" -> Optional.of(internalSeqNum);
            case "ClientPublicKey" -> Optional.of(clientPublicKey);
            case "EncryptedPasswordLen" -> Optional.of(encryptedPasswordLen);
            case "EncryptedPassword" -> Optional.of(encryptedPassword);
            case "EncryptedNewPasswordLen" -> Optional.of(encryptedNewPasswordLen);
            case "EncryptedNewPassword" -> Optional.of(encryptedNewPassword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LogonMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogonMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
