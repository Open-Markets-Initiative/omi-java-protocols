package omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.messages.application;

import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Codec;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the SendKeyMessage message from the Mmdh protocol.
 *
 * <p>
 * Sent by MMDH to the client on TCP session establishment. Carries Diffie-Hellman parameters (Prime, Generator, PrimeOrderSubgroup) and the OMD Public Key concatenated with a 16-byte Initialization Vector for AES-CFB password encryption during Logon.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SendKeyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Send Key Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 528;

    /**
     * Where {@link #prime()} starts, from the message's start.
     */
    public static final int PRIME_OFFSET = 0;

    /**
     * Where {@link #generator()} starts, from the message's start.
     */
    public static final int GENERATOR_OFFSET = 128;

    /**
     * Where {@link #primeOrderSubgroup()} starts, from the message's start.
     */
    public static final int PRIME_ORDER_SUBGROUP_OFFSET = 256;

    /**
     * Where {@link #omdPublicKey()} starts, from the message's start.
     */
    public static final int OMD_PUBLIC_KEY_OFFSET = 384;

    private final UnsafeBuffer primeView = new UnsafeBuffer(new byte[0]);

    private final UnsafeBuffer generatorView = new UnsafeBuffer(new byte[0]);

    private final UnsafeBuffer primeOrderSubgroupView = new UnsafeBuffer(new byte[0]);

    private final UnsafeBuffer omdPublicKeyView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SendKeyMessage() {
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
     * A large Prime number in hexadecimal format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer prime() {
        primeView.wrap(buffer, offset + PRIME_OFFSET, 128);
        return primeView;
    }

    /**
     * Generator — a primitive root modulo the value of Prime in hexadecimal format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer generator() {
        generatorView.wrap(buffer, offset + GENERATOR_OFFSET, 128);
        return generatorView;
    }

    /**
     * Prime-order subgroup value used by the Diffie-Hellman exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer primeOrderSubgroup() {
        primeOrderSubgroupView.wrap(buffer, offset + PRIME_ORDER_SUBGROUP_OFFSET, 128);
        return primeOrderSubgroupView;
    }

    /**
     * First 128 bytes: the Public Key being shared. Last 16 bytes: the Initialization Vector for AES-CFB.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer omdPublicKey() {
        omdPublicKeyView.wrap(buffer, offset + OMD_PUBLIC_KEY_OFFSET, 144);
        return omdPublicKeyView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("prime=");
        Codec.appendHex(builder, buffer, offset + PRIME_OFFSET, 128);
        builder.append(", generator=");
        Codec.appendHex(builder, buffer, offset + GENERATOR_OFFSET, 128);
        builder.append(", primeOrderSubgroup=");
        Codec.appendHex(builder, buffer, offset + PRIME_ORDER_SUBGROUP_OFFSET, 128);
        builder.append(", omdPublicKey=");
        Codec.appendHex(builder, buffer, offset + OMD_PUBLIC_KEY_OFFSET, 144);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
