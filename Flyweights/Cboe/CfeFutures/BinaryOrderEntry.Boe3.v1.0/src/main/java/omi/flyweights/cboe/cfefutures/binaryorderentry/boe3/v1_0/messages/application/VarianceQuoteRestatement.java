package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_0.types.TextView;

/**
 * Represents the VarianceQuoteRestatement message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Variance Quote Restatement is sent post-settlement time for each VA and VAO execution during the associated business day to communicate updated Price, Size, and Symbol values associated with the cleared execution
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VarianceQuoteRestatement extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Variance Quote Restatement";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 8;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 24;

    /**
     * Where {@link #quoteSymbol()} starts, from the message's start.
     */
    public static final int QUOTE_SYMBOL_OFFSET = 32;

    /**
     * Where {@link #clearingSymbol()} starts, from the message's start.
     */
    public static final int CLEARING_SYMBOL_OFFSET = 38;

    /**
     * Where {@link #clearingPrice()} starts, from the message's start.
     */
    public static final int CLEARING_PRICE_OFFSET = 46;

    /**
     * The decimal places of {@link #clearingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLEARING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #clearingSize()} starts, from the message's start.
     */
    public static final int CLEARING_SIZE_OFFSET = 54;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView quoteSymbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView clearingSymbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VarianceQuoteRestatement() {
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
     * The time the event occurred in the CFE Matching Engine (not the time the message was sent)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Id chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * Sent to the OCC in the Trade Id field
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * CFE native identifier of the instrument being quoted
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteSymbol() {
        return quoteSymbolView.wrap(buffer, offset + QUOTE_SYMBOL_OFFSET);
    }

    /**
     * CFE native identifier of the instrument being quoted
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quoteSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + QUOTE_SYMBOL_OFFSET);
    }

    /**
     * Symbol as sent to clearing; after applying post-close conversions to the original Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingSymbol() {
        return clearingSymbolView.wrap(buffer, offset + CLEARING_SYMBOL_OFFSET);
    }

    /**
     * Symbol as sent to clearing; after applying post-close conversions to the original Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingSymbolRaw() {
        return Codec.getLongBE(buffer, offset + CLEARING_SYMBOL_OFFSET);
    }

    /**
     * Price as sent to clearing after applying post-close conversions to the original LastPx value
     *
     * @return the raw integer, the value times ten to the power of CLEARING_PRICE_DECIMALS
     */
    public long clearingPrice() {
        return Codec.getLongLE(buffer, offset + CLEARING_PRICE_OFFSET);
    }

    /**
     * Size to clear with OCC
     *
     * @return the value
     */
    public long clearingSize() {
        return Codec.getIntLE(buffer, offset + CLEARING_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", quoteUpdateId=").append(quoteUpdateId());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", quoteSymbol=").append(quoteSymbol());
        builder.append(", clearingSymbol=").append(clearingSymbol());
        builder.append(", clearingPrice=").append(clearingPrice());
        builder.append(", clearingSize=").append(clearingSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
