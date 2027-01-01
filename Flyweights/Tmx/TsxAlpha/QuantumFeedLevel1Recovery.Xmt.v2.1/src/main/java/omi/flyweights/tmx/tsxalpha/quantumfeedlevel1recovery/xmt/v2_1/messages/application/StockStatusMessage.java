package omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.messages.application;

import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.types.Codec;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.types.Message;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.types.TextView;

/**
 * Represents the StockStatusMessage message from the QuantumFeedLevel1Recovery protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #comment()} starts, from the message's start.
     */
    public static final int COMMENT_OFFSET = 12;

    /**
     * Where {@link #stockState()} starts, from the message's start.
     */
    public static final int STOCK_STATE_OFFSET = 52;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 54;

    /**
     * Where {@link #resumeTradeTime()} starts, from the message's start.
     */
    public static final int RESUME_TRADE_TIME_OFFSET = 62;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView commentView = new TextView(40, (byte) ' ', false, true);

    private final TextView stockStateView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockStatusMessage() {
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
     * A Unique Alphanumeric Identifier For A Security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * A Text Field Corresponding To A Reason Code Entered When A Stock Is Halted Or The Initiator Of A Delayed Opening On A Stock Or When There Is A Change To The Oddlot Trader On A Stock
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView comment() {
        return commentView.wrap(buffer, offset + COMMENT_OFFSET);
    }

    /**
     * The State Of The Stock
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockState() {
        return stockStateView.wrap(buffer, offset + STOCK_STATE_OFFSET);
    }

    /**
     * The State Of The Stock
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
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
    }

    /**
     * The Time At Which A Halted Stock Will Resume Trading
     *
     * @return the value
     */
    public long resumeTradeTime() {
        return Codec.getIntLE(buffer, offset + RESUME_TRADE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", comment=").append(comment());
        builder.append(", stockState=").append(stockState());
        builder.append(", tradingSystemTimeStamp=").append(tradingSystemTimeStamp());
        builder.append(", resumeTradeTime=").append(resumeTradeTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
