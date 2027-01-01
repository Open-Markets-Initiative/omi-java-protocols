package omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.messages.application;

import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.enums.SymbolCondition;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Codec;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Flyweight;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Message;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.TextView;

/**
 * Represents the SymbolMappingMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * A Symbol Mapping message is used to map the 6 character multicast feed symbol field to an OSI symbol. These messages are not sequenced (sequence = 0) and are sent continuously through the day at variable rates as bandwidth allows.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #feedSymbol()} starts, from the message's start.
     */
    public static final int FEED_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #osiSymbol()} starts, from the message's start.
     */
    public static final int OSI_SYMBOL_OFFSET = 6;

    /**
     * Where {@link #symbolCondition()} starts, from the message's start.
     */
    public static final int SYMBOL_CONDITION_OFFSET = 27;

    private final TextView feedSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView osiSymbolView = new TextView(21, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolMappingMessage() {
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
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feedSymbol() {
        return feedSymbolView.wrap(buffer, offset + FEED_SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long feedSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + FEED_SYMBOL_OFFSET);
    }

    /**
     * OSI Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView osiSymbol() {
        return osiSymbolView.wrap(buffer, offset + OSI_SYMBOL_OFFSET);
    }

    /**
     * N = Normal, C = Closing Only
     *
     * @return the value, or null when the protocol declares none for {@link #symbolConditionRaw()}
     */
    public SymbolCondition symbolCondition() {
        return SymbolCondition.get(symbolConditionRaw());
    }

    /**
     * N = Normal, C = Closing Only
     *
     * @return the value as it was sent
     */
    public char symbolConditionRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("feedSymbol=").append(feedSymbol());
        builder.append(", osiSymbol=").append(osiSymbol());
        SymbolCondition symbolCondition = symbolCondition();
        if (symbolCondition == null) {
            builder.append(", symbolCondition=").append(symbolConditionRaw());
        }
        else {
            builder.append(", symbolCondition=").append(symbolCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
