package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.DecodeException;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the FragmentWrapperMessage message from the Mdf protocol.
 *
 * <p>
 * When multicast messages become too large to fit within a single packet, their serialized content will be split into byte fragments and sent within this Fragment Wrapper Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FragmentWrapperMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fragment Wrapper Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 6;

    /**
     * Where {@link #totalLength()} starts, from the message's start.
     */
    public static final int TOTAL_LENGTH_OFFSET = 0;

    /**
     * Where {@link #fragmentOffset()} starts, from the message's start.
     */
    public static final int FRAGMENT_OFFSET_OFFSET = 2;

    /**
     * Where {@link #fragmentLength()} starts, from the message's start.
     */
    public static final int FRAGMENT_LENGTH_OFFSET = 4;

    /**
     * Where {@link #fragmentBytes()} starts, from the message's start.
     */
    public static final int FRAGMENT_BYTES_OFFSET = 6;

    private final UnsafeBuffer fragmentBytesView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FragmentWrapperMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #fragmentBytes()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when {@link #fragmentLength()} states a width no payload has
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        long stated = fragmentLength();
        if (stated < 0 || stated + 0 < 0) {
            throw new DecodeException("Fragment Wrapper Message states a Fragment Bytes of " + stated + " bytes");
        }
        length += stated + 0;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The total length of the fragmented message.
     *
     * @return the value
     */
    public short totalLength() {
        return Codec.getShortBE(buffer, offset + TOTAL_LENGTH_OFFSET);
    }

    /**
     * The index of the byte where this fragment starts within the total length of the fragmented message.
     *
     * @return the value
     */
    public short fragmentOffset() {
        return Codec.getShortBE(buffer, offset + FRAGMENT_OFFSET_OFFSET);
    }

    /**
     * The number of bytes in this fragment
     *
     * @return the value
     */
    public short fragmentLength() {
        return Codec.getShortBE(buffer, offset + FRAGMENT_LENGTH_OFFSET);
    }

    /**
     * The serialized bytes of the fragmented message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes, as many as the message states
     */
    public DirectBuffer fragmentBytes() {
        fragmentBytesView.wrap(buffer, offset + FRAGMENT_BYTES_OFFSET, byteLength() - FRAGMENT_BYTES_OFFSET);
        return fragmentBytesView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("totalLength=").append(totalLength());
        builder.append(", fragmentOffset=").append(fragmentOffset());
        builder.append(", fragmentLength=").append(fragmentLength());
        builder.append(", fragmentBytes=").append('[').append(fragmentBytes().capacity()).append(" bytes]");
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
