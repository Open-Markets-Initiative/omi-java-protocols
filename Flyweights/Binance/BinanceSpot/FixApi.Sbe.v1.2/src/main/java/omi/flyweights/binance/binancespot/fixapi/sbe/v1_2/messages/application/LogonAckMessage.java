package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums.SbeSchemaIdVersionDeprecated;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.TextView;

/**
 * Represents the LogonAckMessage message from the FixApi protocol.
 *
 * <p>
 * LogonAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Ack Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 7;

    /**
     * Where {@link #encryptMethod()} starts, from the message's start.
     */
    public static final int ENCRYPT_METHOD_OFFSET = 0;

    /**
     * Where {@link #heartBtInt()} starts, from the message's start.
     */
    public static final int HEART_BT_INT_OFFSET = 1;

    /**
     * Where {@link #sbeSchemaIdVersionDeprecated()} starts, from the message's start.
     */
    public static final int SBE_SCHEMA_ID_VERSION_DEPRECATED_OFFSET = 5;

    /**
     * Where {@link #uuidUuidLength()} starts, from the message's start.
     */
    public static final int UUID_UUID_LENGTH_OFFSET = 6;

    /**
     * Where {@link #uuidData()} starts, from the message's start.
     */
    public static final int UUID_DATA_OFFSET = 7;

    private final TextView uuidDataView = new TextView(0, (byte) ' ', false, false);

    private int uuidDataStart;

    private int uuidDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonAckMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = UUID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = uuidUuidLength();
        if (count < 0) {
            throw new DecodeException("Logon Ack Message states a Uuid Data of " + count + " bytes");
        }
        uuidDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        uuidDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * EncryptMethod
     *
     * @return the value
     */
    public short encryptMethod() {
        return (short) (buffer.getByte(offset + ENCRYPT_METHOD_OFFSET) & 0xFF);
    }

    /**
     * HeartBtInt
     *
     * @return the value
     */
    public long heartBtInt() {
        return Codec.getIntLE(buffer, offset + HEART_BT_INT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * SbeSchemaIdVersionDeprecated
     *
     * @return the value, or null when the protocol declares none for {@link #sbeSchemaIdVersionDeprecatedRaw()}
     */
    public SbeSchemaIdVersionDeprecated sbeSchemaIdVersionDeprecated() {
        return SbeSchemaIdVersionDeprecated.get(sbeSchemaIdVersionDeprecatedRaw());
    }

    /**
     * SbeSchemaIdVersionDeprecated
     *
     * @return the value as it was sent
     */
    public short sbeSchemaIdVersionDeprecatedRaw() {
        return (short) (buffer.getByte(offset + SBE_SCHEMA_ID_VERSION_DEPRECATED_OFFSET) & 0xFF);
    }

    /**
     * Uuid Length
     *
     * @return the value
     */
    public short uuidUuidLength() {
        return (short) (buffer.getByte(offset + UUID_UUID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Uuid Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView uuidData() {
        return uuidDataView.wrap(buffer, offset + UUID_DATA_OFFSET, uuidDataEnd - uuidDataStart);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("encryptMethod=").append(encryptMethod());
        builder.append(", heartBtInt=").append(heartBtInt());
        SbeSchemaIdVersionDeprecated sbeSchemaIdVersionDeprecated = sbeSchemaIdVersionDeprecated();
        if (sbeSchemaIdVersionDeprecated == null) {
            builder.append(", sbeSchemaIdVersionDeprecated=").append(sbeSchemaIdVersionDeprecatedRaw());
        }
        else {
            builder.append(", sbeSchemaIdVersionDeprecated=").append(sbeSchemaIdVersionDeprecated.name());
        }
        builder.append(", uuidUuidLength=").append(uuidUuidLength());
        builder.append(", uuidData=").append(uuidData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
