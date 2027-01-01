package omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.messages.application;

import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.Codec;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.Flyweight;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.Message;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.TextView;

/**
 * Represents the IndexValueMessage message from the Mpf protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate current index value. The index value may be the index cash value or the index settlement value, as identified by the Index Symbol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexValueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Value Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 9;

    /**
     * The decimal places of {@link #value()}: its raw integer is the value times ten to this power.
     */
    public static final int VALUE_DECIMALS = 2;

    private final TextView symbolView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexValueMessage() {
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
     * Time at which this product is added/updated on MIAX system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Index or Settlement Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Index or Settlement Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Index or Settlement Value
     *
     * @return the raw integer, the value times ten to the power of VALUE_DECIMALS
     */
    public long value() {
        return Codec.getIntLE(buffer, offset + VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", symbol=").append(symbol());
        builder.append(", value=").append(value());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
