package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.messages.application;

import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Codec;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Flyweight;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Message;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.TextView;

/**
 * Represents the MocPriceMovementDelayMessage message from the Level1 protocol.
 *
 * <p>
 * Transmitted when Price Movement Extension is invoked.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MocPriceMovementDelayMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Moc Price Movement Delay Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 59;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 12;

    /**
     * Where {@link #stockState()} starts, from the message's start.
     */
    public static final int STOCK_STATE_OFFSET = 35;

    /**
     * Where {@link #ccp()} starts, from the message's start.
     */
    public static final int CCP_OFFSET = 37;

    /**
     * The decimal places of {@link #ccp()}: its raw integer is the value times ten to this power.
     */
    public static final int CCP_DECIMALS = 5;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 48;

    /**
     * The decimal places of {@link #vwap()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_DECIMALS = 5;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView stockStateView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MocPriceMovementDelayMessage() {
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
     * Stock symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The time at which the business action occurred.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingSystemTimeStamp() {
        return Codec.getClock(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23, "yyyyooddhhiissfffffffff");
    }

    /**
     * The state of the stock.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockState() {
        return stockStateView.wrap(buffer, offset + STOCK_STATE_OFFSET);
    }

    /**
     * The state of the stock.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockStateRaw() {
        return (Codec.getShortBE(buffer, offset + STOCK_STATE_OFFSET) & 0xFFFFL);
    }

    /**
     * The price at which the maximum amount of stock will trade.
     *
     * @return the raw integer, the value times ten to the power of CCP_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long ccp() {
        return Codec.getTextDecimal(buffer, offset + CCP_OFFSET, 11, 5, false);
    }

    /**
     * Volume-weighted average price based on trades.
     *
     * @return the raw integer, the value times ten to the power of VWAP_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long vwap() {
        return Codec.getTextDecimal(buffer, offset + VWAP_OFFSET, 11, 5, false);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", tradingSystemTimeStamp=");
        Codec.appendText(builder, buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23);
        builder.append(", stockState=").append(stockState());
        builder.append(", ccp=");
        Codec.appendText(builder, buffer, offset + CCP_OFFSET, 11);
        builder.append(", vwap=");
        Codec.appendText(builder, buffer, offset + VWAP_OFFSET, 11);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
