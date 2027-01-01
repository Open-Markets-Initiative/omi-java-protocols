package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.enums.StockHalted;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.types.TextView;

/**
 * Represents the StockHaltStatusMessage message from the TotalView protocol.
 *
 * <p>
 * Prior to the start of system hours, NASDAQ will send out a Stock Halt Status spin. After the start of system hours, NASDAQ will use this message to relay trading status changes for an individual security.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockHaltStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Halt Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 7;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 0;

    /**
     * Where {@link #stockHalted()} starts, from the message's start.
     */
    public static final int STOCK_HALTED_OFFSET = 6;

    private final TextView stockView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockHaltStatusMessage() {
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
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Stock symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getUnsigned6BE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Indicates if the stock symbol is halted on NASDAQ system.
     *
     * @return the value, or null when the protocol declares none for {@link #stockHaltedRaw()}
     */
    public StockHalted stockHalted() {
        return StockHalted.get(stockHaltedRaw());
    }

    /**
     * Indicates if the stock symbol is halted on NASDAQ system.
     *
     * @return the value as it was sent
     */
    public char stockHaltedRaw() {
        return (char) (buffer.getByte(offset + STOCK_HALTED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stock=").append(stock());
        StockHalted stockHalted = stockHalted();
        if (stockHalted == null) {
            builder.append(", stockHalted=").append(stockHaltedRaw());
        }
        else {
            builder.append(", stockHalted=").append(stockHalted.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
