package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_80.messages.application;

import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_80.enums.WidthType;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_80.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_80.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_80.types.Message;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_80.types.TextView;

/**
 * Represents the WidthUpdateMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Options Only. The Width Update message is used to communicate opening quote width multiplier. This message will be sent in the event that the exchange decides to change the quote width multiplier on a per underlying basis. For complete details on the opening collars see the US Options Opening Process Specification.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WidthUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Width Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 4;

    /**
     * Where {@link #widthType()} starts, from the message's start.
     */
    public static final int WIDTH_TYPE_OFFSET = 12;

    /**
     * Where {@link #multiplier()} starts, from the message's start.
     */
    public static final int MULTIPLIER_OFFSET = 13;

    /**
     * The decimal places of {@link #multiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int MULTIPLIER_DECIMALS = 1;

    private final TextView underlyingView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WidthUpdateMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol of underlying equity right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlying() {
        return underlyingView.wrap(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * Symbol of underlying equity right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingRaw() {
        return Codec.getLongBE(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * R = Regular, V = Volatility.
     *
     * @return the value, or null when the protocol declares none for {@link #widthTypeRaw()}
     */
    public WidthType widthType() {
        return WidthType.get(widthTypeRaw());
    }

    /**
     * R = Regular, V = Volatility.
     *
     * @return the value as it was sent
     */
    public char widthTypeRaw() {
        return (char) (buffer.getByte(offset + WIDTH_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Width multiplier.
     *
     * @return the raw integer, the value times ten to the power of MULTIPLIER_DECIMALS
     */
    public long multiplier() {
        return Codec.getIntLE(buffer, offset + MULTIPLIER_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", underlying=").append(underlying());
        WidthType widthType = widthType();
        if (widthType == null) {
            builder.append(", widthType=").append(widthTypeRaw());
        }
        else {
            builder.append(", widthType=").append(widthType.name());
        }
        builder.append(", multiplier=").append(multiplier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
