package omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.messages.application;

import omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.types.Codec;
import omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.types.Flyweight;
import omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.types.Message;
import omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.types.TextView;

/**
 * Represents the LastSaleMessage message from the LastSale protocol.
 *
 * <p>
 * Last Sale messages are sent when an order on the Cboe book is executed in whole or in part.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LastSaleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Last Sale Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #executedShares()} starts, from the message's start.
     */
    public static final int EXECUTED_SHARES_OFFSET = 0;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 16;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 4;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 26;

    private final TextView stockSymbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView executionIdView = new TextView(12, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LastSaleMessage() {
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
     * Number of shares executed
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executedShares() {
        return Codec.getDigits(buffer, offset + EXECUTED_SHARES_OFFSET, 8);
    }

    /**
     * Stock symbol right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbol() {
        return stockSymbolView.wrap(buffer, offset + STOCK_SYMBOL_OFFSET);
    }

    /**
     * Stock symbol right padded with spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockSymbolRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_SYMBOL_OFFSET);
    }

    /**
     * The execution price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long priceShort() {
        return Codec.getTextDecimal(buffer, offset + PRICE_SHORT_OFFSET, 10, 4, false);
    }

    /**
     * Cboe generated day-unique execution identifier of this execution. Execution Id is also referenced in the Trade Break message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionId() {
        return executionIdView.wrap(buffer, offset + EXECUTION_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("executedShares=");
        Codec.appendText(builder, buffer, offset + EXECUTED_SHARES_OFFSET, 8);
        builder.append(", stockSymbol=").append(stockSymbol());
        builder.append(", priceShort=");
        Codec.appendText(builder, buffer, offset + PRICE_SHORT_OFFSET, 10);
        builder.append(", executionId=").append(executionId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
