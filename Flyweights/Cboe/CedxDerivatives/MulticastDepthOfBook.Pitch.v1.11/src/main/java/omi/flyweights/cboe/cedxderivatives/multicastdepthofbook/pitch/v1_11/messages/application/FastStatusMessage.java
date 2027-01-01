package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application;

import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums.IsFast;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Codec;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Message;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.TextView;

/**
 * Represents the FastStatusMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Fast Status Message is used to indicate that Cboe Europe now consider the given product to be in a Fast Market
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FastStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fast Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #productCodeShort()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_SHORT_OFFSET = 4;

    /**
     * Where {@link #isFast()} starts, from the message's start.
     */
    public static final int IS_FAST_OFFSET = 10;

    private final TextView productCodeShortView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FastStatusMessage() {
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
     * Nanosecond offset from last unit timestamp
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Product
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCodeShort() {
        return productCodeShortView.wrap(buffer, offset + PRODUCT_CODE_SHORT_OFFSET);
    }

    /**
     * Product
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productCodeShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PRODUCT_CODE_SHORT_OFFSET);
    }

    /**
     * LPP obligations
     *
     * @return the value, or null when the protocol declares none for {@link #isFastRaw()}
     */
    public IsFast isFast() {
        return IsFast.get(isFastRaw());
    }

    /**
     * LPP obligations
     *
     * @return the value as it was sent
     */
    public short isFastRaw() {
        return (short) (buffer.getByte(offset + IS_FAST_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", productCodeShort=").append(productCodeShort());
        IsFast isFast = isFast();
        if (isFast == null) {
            builder.append(", isFast=").append(isFastRaw());
        }
        else {
            builder.append(", isFast=").append(isFast.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
