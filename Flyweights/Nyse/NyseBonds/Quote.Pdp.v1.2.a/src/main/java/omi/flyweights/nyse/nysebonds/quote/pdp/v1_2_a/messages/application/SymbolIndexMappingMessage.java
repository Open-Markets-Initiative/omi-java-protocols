package omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.messages.application;

import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Codec;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Flyweight;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Message;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.TextView;

/**
 * Represents the SymbolIndexMappingMessage message from the Quote protocol.
 *
 * <p>
 * Maps a symbol index to its bond symbol and Cusip.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolIndexMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Index Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #cusip()} starts, from the message's start.
     */
    public static final int CUSIP_OFFSET = 26;

    /**
     * Where {@link #fillerAscii()} starts, from the message's start.
     */
    public static final int FILLER_ASCII_OFFSET = 40;

    private final TextView symbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView cusipView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView fillerAsciiView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolIndexMappingMessage() {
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
     * The numerical representation of the symbol.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The bond symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The bond Cusip.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + CUSIP_OFFSET);
    }

    /**
     * Reserved for future use.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fillerAscii() {
        return fillerAsciiView.wrap(buffer, offset + FILLER_ASCII_OFFSET);
    }

    /**
     * Reserved for future use.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillerAsciiRaw() {
        return (Codec.getIntBE(buffer, offset + FILLER_ASCII_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", symbol=").append(symbol());
        builder.append(", cusip=").append(cusip());
        builder.append(", fillerAscii=").append(fillerAscii());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
