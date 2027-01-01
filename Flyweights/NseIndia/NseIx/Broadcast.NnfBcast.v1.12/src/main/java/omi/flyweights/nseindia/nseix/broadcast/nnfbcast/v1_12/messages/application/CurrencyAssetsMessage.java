package omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.TextView;

/**
 * Represents the CurrencyAssetsMessage message from the Broadcast protocol.
 *
 * <p>
 * Broadcasts the price details of an asset
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CurrencyAssetsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Currency Assets Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 0;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 4;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 8;

    /**
     * Where {@link #dealPrice()} starts, from the message's start.
     */
    public static final int DEAL_PRICE_OFFSET = 12;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 16;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 26;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 32;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView instrumentView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CurrencyAssetsMessage() {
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
     * Token number of the security, unique for a symbol and series
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Bid price
     *
     * @return the value
     */
    public int bidPrice() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Ask price
     *
     * @return the value
     */
    public int askPrice() {
        return Codec.getIntBE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Deal price
     *
     * @return the value
     */
    public int dealPrice() {
        return Codec.getIntBE(buffer, offset + DEAL_PRICE_OFFSET);
    }

    /**
     * Symbol of the security last traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Instrument of the underlying asset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Instrument of the underlying asset
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Closing price
     *
     * @return the value
     */
    public int closingPrice() {
        return Codec.getIntBE(buffer, offset + CLOSING_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("token=").append(token());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", dealPrice=").append(dealPrice());
        builder.append(", symbol=").append(symbol());
        builder.append(", instrument=").append(instrument());
        builder.append(", closingPrice=").append(closingPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
