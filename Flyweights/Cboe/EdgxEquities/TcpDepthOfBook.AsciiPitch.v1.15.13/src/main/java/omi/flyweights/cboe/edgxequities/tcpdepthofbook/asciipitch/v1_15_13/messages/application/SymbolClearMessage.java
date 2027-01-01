package omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_13.messages.application;

import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_13.types.Codec;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_13.types.Flyweight;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_13.types.Message;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_13.types.TextView;

/**
 * Represents the SymbolClearMessage message from the TcpDepthOfBook protocol.
 *
 * <p>
 * The Symbol Clear message instructs feed recipients to clear all orders for the Cboe book in the specified symbol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolClearMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Clear Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #stockSymbolLong()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_LONG_OFFSET = 0;

    private final TextView stockSymbolLongView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolClearMessage() {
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
     * Stock symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbolLong() {
        return stockSymbolLongView.wrap(buffer, offset + STOCK_SYMBOL_LONG_OFFSET);
    }

    /**
     * Stock symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockSymbolLongRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_SYMBOL_LONG_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockSymbolLong=").append(stockSymbolLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
