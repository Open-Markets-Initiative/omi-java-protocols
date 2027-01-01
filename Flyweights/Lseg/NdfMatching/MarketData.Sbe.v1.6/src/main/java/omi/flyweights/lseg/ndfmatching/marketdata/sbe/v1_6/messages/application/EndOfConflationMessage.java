package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.DecodeException;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the EndOfConflationMessage message from the MarketData protocol.
 *
 * <p>
 * EndOfConflationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfConflationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Conflation Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 10;

    /**
     * Where {@link #conflationId()} starts, from the message's start.
     */
    public static final int CONFLATION_ID_OFFSET = 0;

    /**
     * Where {@link #decryptionKeyDecryptionKeyLength()} starts, from the message's start.
     */
    public static final int DECRYPTION_KEY_DECRYPTION_KEY_LENGTH_OFFSET = 8;

    /**
     * Where {@link #decryptionKeyData()} starts, from the message's start.
     */
    public static final int DECRYPTION_KEY_DATA_OFFSET = 10;

    private final UnsafeBuffer decryptionKeyDataView = new UnsafeBuffer(new byte[0]);

    private int decryptionKeyDataStart;

    private int decryptionKeyDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfConflationMessage() {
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

        at = DECRYPTION_KEY_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = decryptionKeyDecryptionKeyLength();
        if (count < 0) {
            throw new DecodeException("End Of Conflation Message states a Decryption Key Data of " + count + " bytes");
        }
        decryptionKeyDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        decryptionKeyDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * ConflationID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long conflationId() {
        return Codec.getLongBE(buffer, offset + CONFLATION_ID_OFFSET);
    }

    /**
     * Decryption Key Length
     *
     * @return the value
     */
    public int decryptionKeyDecryptionKeyLength() {
        return Codec.getShortBE(buffer, offset + DECRYPTION_KEY_DECRYPTION_KEY_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Decryption Key Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes, as many as the message states
     */
    public DirectBuffer decryptionKeyData() {
        decryptionKeyDataView.wrap(buffer, offset + DECRYPTION_KEY_DATA_OFFSET, decryptionKeyDataEnd - decryptionKeyDataStart);
        return decryptionKeyDataView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("conflationId=").append(Long.toUnsignedString(conflationId()));
        builder.append(", decryptionKeyDecryptionKeyLength=").append(decryptionKeyDecryptionKeyLength());
        builder.append(", decryptionKeyData=").append('[').append(decryptionKeyData().capacity()).append(" bytes]");
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
