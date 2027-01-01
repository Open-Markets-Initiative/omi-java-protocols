package omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application;

import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Codec;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Flyweight;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Message;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.TextView;

/**
 * Represents the TradingStatusMessage message from the TcpDepthOfBook protocol.
 *
 * <p>
 * The Trading Status Message is used to indicate the current trading status of a security. A Trading Status Message will be sent whenever a security's trading status changes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 0;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 8;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 9;

    private final TextView symbolLongView = new TextView(8, (byte) ' ', false, true);

    private final TextView reservedView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusMessage() {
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
     * Symbol, right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Symbol, right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolLongRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * "T" = Trading "R" = Off-Book Reporting "C" = Closed "S" = Suspended "N" = No Reference Price "V" = Volatility Interruption "O" = Opening Auction "E" = Closing Auction "H" = Halt "M" = Market Order Imbalance "P" = Price Monitoring Extension
     *
     * @return the character
     */
    public char status() {
        return (char) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reserved
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * Reserved
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return Codec.getUnsigned3BE(buffer, offset + RESERVED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolLong=").append(symbolLong());
        builder.append(", status=").append(status());
        builder.append(", reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
