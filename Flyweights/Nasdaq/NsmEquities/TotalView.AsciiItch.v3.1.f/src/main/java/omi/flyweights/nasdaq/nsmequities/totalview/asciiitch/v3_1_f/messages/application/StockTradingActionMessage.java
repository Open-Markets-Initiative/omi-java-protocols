package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.enums.TradingState;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.TextView;

/**
 * Represents the StockTradingActionMessage message from the TotalView protocol.
 *
 * <p>
 * NASDAQ uses this administrative message to indicate the current trading status of a security to the trading community.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockTradingActionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Trading Action Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 0;

    /**
     * Where {@link #tradingState()} starts, from the message's start.
     */
    public static final int TRADING_STATE_OFFSET = 6;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 7;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 8;

    private final TextView stockView = new TextView(6, (byte) ' ', false, true);

    private final TextView reasonView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockTradingActionMessage() {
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
     * Denotes the security symbol for the issue in NASDAQ Single Book. Refer to Appendix B for NASDAQ Single Book stock symbol convention information.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in NASDAQ Single Book. Refer to Appendix B for NASDAQ Single Book stock symbol convention information.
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
     * The current trading state for the stock. The 3.1f table gives only the allowable values for this field.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStateRaw()}
     */
    public TradingState tradingState() {
        return TradingState.get(tradingStateRaw());
    }

    /**
     * The current trading state for the stock. The 3.1f table gives only the allowable values for this field.
     *
     * @return the value as it was sent
     */
    public char tradingStateRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATE_OFFSET) & 0xFF);
    }

    /**
     * Reserved.
     *
     * @return the character
     */
    public char reserved() {
        return (char) (buffer.getByte(offset + RESERVED_OFFSET) & 0xFF);
    }

    /**
     * Trading Action reason. For the list of reason codes, please refer to Appendix C.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reason() {
        return reasonView.wrap(buffer, offset + REASON_OFFSET);
    }

    /**
     * Trading Action reason. For the list of reason codes, please refer to Appendix C.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reasonRaw() {
        return (Codec.getIntBE(buffer, offset + REASON_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stock=").append(stock());
        TradingState tradingState = tradingState();
        if (tradingState == null) {
            builder.append(", tradingState=").append(tradingStateRaw());
        }
        else {
            builder.append(", tradingState=").append(tradingState.name());
        }
        builder.append(", reserved=").append(reserved());
        builder.append(", reason=").append(reason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
