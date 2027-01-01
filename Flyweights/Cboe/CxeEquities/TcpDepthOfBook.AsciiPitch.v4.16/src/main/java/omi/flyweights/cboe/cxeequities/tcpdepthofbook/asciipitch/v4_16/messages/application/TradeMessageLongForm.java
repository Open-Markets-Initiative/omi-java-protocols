package omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application;

import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Codec;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Flyweight;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Message;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.TextView;

/**
 * Represents the TradeMessageLongForm message from the TcpDepthOfBook protocol.
 *
 * <p>
 * Only used on the Cboe European platform. As Trade Message above, but with longer fields for Shares and Price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessageLongForm extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message Long Form";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #sideIndicator()} starts, from the message's start.
     */
    public static final int SIDE_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #sharesLong()} starts, from the message's start.
     */
    public static final int SHARES_LONG_OFFSET = 13;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 23;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 31;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 6;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 50;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 62;

    private final TextView orderIdView = new TextView(12, (byte) '0', true, false);

    private final TextView symbolLongView = new TextView(8, (byte) ' ', false, true);

    private final TextView executionIdView = new TextView(12, (byte) '0', true, false);

    private final TextView tradeFlagsView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessageLongForm() {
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
     * Day-specific identifier assigned to this order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * B = Buy S = Sell
     *
     * @return the character
     */
    public char sideIndicator() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of shares being added to the book (may be less than the number of shares entered).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sharesLong() {
        return Codec.getDigits(buffer, offset + SHARES_LONG_OFFSET, 10);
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
     * Order price (long format).
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long priceLong() {
        return Codec.getTextDecimal(buffer, offset + PRICE_LONG_OFFSET, 19, 6, false);
    }

    /**
     * Cboe generated day-unique execution identifier of this execution. Execution ID is also reference in the Trade Break Message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionId() {
        return executionIdView.wrap(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Type flags based on MMT v3.04 standard
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeFlags() {
        return tradeFlagsView.wrap(buffer, offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * Type flags based on MMT v3.04 standard
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradeFlagsRaw() {
        return Codec.getUnsigned5BE(buffer, offset + TRADE_FLAGS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(orderId());
        builder.append(", sideIndicator=").append(sideIndicator());
        builder.append(", sharesLong=");
        Codec.appendText(builder, buffer, offset + SHARES_LONG_OFFSET, 10);
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", priceLong=");
        Codec.appendText(builder, buffer, offset + PRICE_LONG_OFFSET, 19);
        builder.append(", executionId=").append(executionId());
        builder.append(", tradeFlags=").append(tradeFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
