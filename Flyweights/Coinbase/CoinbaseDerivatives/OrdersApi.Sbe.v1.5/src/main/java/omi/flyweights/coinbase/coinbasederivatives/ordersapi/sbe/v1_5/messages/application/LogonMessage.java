package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_5.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_5.enums.ResetSeqNum;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_5.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_5.types.Message;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_5.types.TextView;

/**
 * Represents the LogonMessage message from the OrdersApi protocol.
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
    public static final int BYTE_LENGTH = 49;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 0;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 16;

    /**
     * Where {@link #resetSeqNum()} starts, from the message's start.
     */
    public static final int RESET_SEQ_NUM_OFFSET = 48;

    private final TextView usernameView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView passwordView = new TextView(32, (byte) '\u0000', false, true);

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
     * Logon username
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Logon password
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * resetSeqNum
     *
     * @return the value, or null when the protocol declares none for {@link #resetSeqNumRaw()}
     */
    public ResetSeqNum resetSeqNum() {
        return ResetSeqNum.get(resetSeqNumRaw());
    }

    /**
     * resetSeqNum
     *
     * @return the value as it was sent
     */
    public byte resetSeqNumRaw() {
        return buffer.getByte(offset + RESET_SEQ_NUM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("username=").append(username());
        builder.append(", password=").append(password());
        ResetSeqNum resetSeqNum = resetSeqNum();
        if (resetSeqNum == null) {
            builder.append(", resetSeqNum=").append(resetSeqNumRaw());
        }
        else {
            builder.append(", resetSeqNum=").append(resetSeqNum.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
