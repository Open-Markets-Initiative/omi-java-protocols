package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.messages.application;

import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.enums.SymbolCondition;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.Message;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.TextView;

/**
 * Represents the ConstituentSymbolMappingMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * C1 Only. The Constituent Symbol Mapping message is only available on the C1 Exchange. This message is used to communicate which options series (if any) are Constituent Series in a Volatility Settlement Special Opening Quote (SOQ). The message is identical to the Symbol Mapping message with the addition of the SOQ Identifier field, which is set to the CSMi symbol on which the final settlement SOQ value is disseminated. The Constituent Symbol Mapping message is sent as an unsequenced message with one message sent for each Constituent Series in a continuous loop as bandwidth allows.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConstituentSymbolMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Constituent Symbol Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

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

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 28;

    /**
     * Where {@link #soqIdentifier()} starts, from the message's start.
     */
    public static final int SOQ_IDENTIFIER_OFFSET = 36;

    private final TextView feedSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView osiSymbolView = new TextView(21, (byte) ' ', false, true);

    private final TextView underlyingView = new TextView(8, (byte) ' ', false, true);

    private final TextView soqIdentifierView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConstituentSymbolMappingMessage() {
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
     * OSI Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView osiSymbol() {
        return osiSymbolView.wrap(buffer, offset + OSI_SYMBOL_OFFSET);
    }

    /**
     * N = Normal, C = Closing Only.
     *
     * @return the value, or null when the protocol declares none for {@link #symbolConditionRaw()}
     */
    public SymbolCondition symbolCondition() {
        return SymbolCondition.get(symbolConditionRaw());
    }

    /**
     * N = Normal, C = Closing Only.
     *
     * @return the value as it was sent
     */
    public char symbolConditionRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_CONDITION_OFFSET) & 0xFF);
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
     * Dissemination symbol of the final SOQ right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView soqIdentifier() {
        return soqIdentifierView.wrap(buffer, offset + SOQ_IDENTIFIER_OFFSET);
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
        builder.append(", underlying=").append(underlying());
        builder.append(", soqIdentifier=").append(soqIdentifier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
