package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_4.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_4.enums.ResetSeqNum;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_4.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_4.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_4.types.Message;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_4.types.TextView;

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
    public static final int BYTE_LENGTH = 67;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 0;

    /**
     * Where {@link #secret()} starts, from the message's start.
     */
    public static final int SECRET_OFFSET = 16;

    /**
     * Where {@link #resetSeqNum()} starts, from the message's start.
     */
    public static final int RESET_SEQ_NUM_OFFSET = 64;

    /**
     * Where {@link #schemaVersion()} starts, from the message's start.
     */
    public static final int SCHEMA_VERSION_OFFSET = 65;

    private final TextView clientIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView secretView = new TextView(48, (byte) '\u0000', false, true);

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
     * clientId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientId() {
        return clientIdView.wrap(buffer, offset + CLIENT_ID_OFFSET);
    }

    /**
     * secret
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secret() {
        return secretView.wrap(buffer, offset + SECRET_OFFSET);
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

    /**
     * schemaVersion
     *
     * @return the value
     */
    public int schemaVersion() {
        return Codec.getShortLE(buffer, offset + SCHEMA_VERSION_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientId=").append(clientId());
        builder.append(", secret=").append(secret());
        ResetSeqNum resetSeqNum = resetSeqNum();
        if (resetSeqNum == null) {
            builder.append(", resetSeqNum=").append(resetSeqNumRaw());
        }
        else {
            builder.append(", resetSeqNum=").append(resetSeqNum.name());
        }
        builder.append(", schemaVersion=").append(schemaVersion());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
