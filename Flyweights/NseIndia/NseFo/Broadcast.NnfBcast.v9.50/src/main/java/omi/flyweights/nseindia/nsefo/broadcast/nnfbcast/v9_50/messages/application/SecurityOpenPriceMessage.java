package omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.messages.application;

import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.Codec;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.Flyweight;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.Message;
import omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.TextView;

/**
 * Represents the SecurityOpenPriceMessage message from the Broadcast protocol.
 *
 * <p>
 * Carries the open price of a security once it opens
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityOpenPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Open Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 10;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 12;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #openingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_DECIMALS = 2;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityOpenPriceMessage() {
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
     * Symbol of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return (Codec.getShortBE(buffer, offset + SERIES_OFFSET) & 0xFFFFL);
    }

    /**
     * Token number of the security
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Price at which the security opened
     *
     * @return the raw integer, the value times ten to the power of OPENING_PRICE_DECIMALS
     */
    public int openingPrice() {
        return Codec.getIntBE(buffer, offset + OPENING_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", series=").append(series());
        builder.append(", token=").append(token());
        builder.append(", openingPrice=").append(openingPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
