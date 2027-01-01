package omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.messages.application;

import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.Codec;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.Flyweight;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.Message;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.TextView;

/**
 * Represents the SyntheticFutureValueMessage message from the Mpf protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate current Synthetic Future values. The specific Synthetic Future value is identified by the Synthetic Future Symbol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SyntheticFutureValueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Synthetic Future Value Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #syntheticFutureSymbol()} starts, from the message's start.
     */
    public static final int SYNTHETIC_FUTURE_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 12;

    /**
     * The decimal places of {@link #value()}: its raw integer is the value times ten to this power.
     */
    public static final int VALUE_DECIMALS = 2;

    private final TextView syntheticFutureSymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SyntheticFutureValueMessage() {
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
     * Synthetic Future Symbol: The first 3 characters are the base symbol, followed by a single character expiration month code and a single digit expiration year code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView syntheticFutureSymbol() {
        return syntheticFutureSymbolView.wrap(buffer, offset + SYNTHETIC_FUTURE_SYMBOL_OFFSET);
    }

    /**
     * Synthetic Future Symbol: The first 3 characters are the base symbol, followed by a single character expiration month code and a single digit expiration year code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long syntheticFutureSymbolRaw() {
        return Codec.getLongBE(buffer, offset + SYNTHETIC_FUTURE_SYMBOL_OFFSET);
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
        builder.append(", syntheticFutureSymbol=").append(syntheticFutureSymbol());
        builder.append(", value=").append(value());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
