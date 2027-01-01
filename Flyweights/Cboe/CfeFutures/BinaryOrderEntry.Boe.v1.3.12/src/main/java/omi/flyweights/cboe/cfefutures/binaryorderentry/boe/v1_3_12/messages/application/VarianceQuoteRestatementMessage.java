package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.TextView;

/**
 * Represents the VarianceQuoteRestatementMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Variance Quote Restatement Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VarianceQuoteRestatementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Variance Quote Restatement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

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
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 32;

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

    private final TextView symbolShortView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView clearingSymbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VarianceQuoteRestatementMessage() {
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
     * The time the event occurred in the CFE Matching Engine (not the time the message was sent).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe. All quote response messages will include this identifier. Note: CFE only enforces uniqueness of QuoteUpdateID values among those not yet acknowledged by the ME. However, we strongly recommend that you keep your QuoteUpdateID values unique for a trading day.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * Corresponds to ExecID (17) in CFE FIX. Sent to the OCC in the Trade ID field. Execution ID. Unique across all matching units on a given day. Note: ExecIDs will be represented on ODROP and FIXDROP ports as base 36 ASCII. Example conversion: Decimal Base 36 28294005440239 A1234B567 76335905726621 R248BC23H 728557228187 09AP05V2Z
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * CFE native identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * CFE native identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Clearing Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingSymbol() {
        return clearingSymbolView.wrap(buffer, offset + CLEARING_SYMBOL_OFFSET);
    }

    /**
     * Clearing Symbol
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
     * Clearing Price
     *
     * @return the raw integer, the value times ten to the power of CLEARING_PRICE_DECIMALS
     */
    public long clearingPrice() {
        return Codec.getLongLE(buffer, offset + CLEARING_PRICE_OFFSET);
    }

    /**
     * Clearing Size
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
        builder.append(", symbolShort=").append(symbolShort());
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
