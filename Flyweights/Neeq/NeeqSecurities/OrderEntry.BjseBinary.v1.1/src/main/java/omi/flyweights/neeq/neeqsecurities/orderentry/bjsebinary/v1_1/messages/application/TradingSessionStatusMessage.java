package omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application;

import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.types.Codec;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.types.Message;
import omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.types.TextView;

/**
 * Represents the TradingSessionStatusMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent by the trading gateway after logon and whenever the trading session of the connected platform changes; only the fixed income platform currently sends it.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingSessionStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Session Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 8;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 16;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 20;

    /**
     * Where {@link #tradSesStatus()} starts, from the message's start.
     */
    public static final int TRAD_SES_STATUS_OFFSET = 24;

    /**
     * Where {@link #tradSesStartTime()} starts, from the message's start.
     */
    public static final int TRAD_SES_START_TIME_OFFSET = 26;

    /**
     * Where {@link #tradSesEndTime()} starts, from the message's start.
     */
    public static final int TRAD_SES_END_TIME_OFFSET = 34;

    private final TextView marketIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView marketSegmentIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView tradingSessionIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradingSessionSubIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingSessionStatusMessage() {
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
     * Market code, reserved
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId() {
        return marketIdView.wrap(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Market code, reserved
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketIdRaw() {
        return Codec.getLongBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Market segment code; only the first character is used, giving the platform: 2 = fixed income platform
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketSegmentId() {
        return marketSegmentIdView.wrap(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Market segment code; only the first character is used, giving the platform: 2 = fixed income platform
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketSegmentIdRaw() {
        return Codec.getLongBE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Trading session ID, reserved
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSessionId() {
        return tradingSessionIdView.wrap(buffer, offset + TRADING_SESSION_ID_OFFSET);
    }

    /**
     * Trading session ID, reserved
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingSessionIdRaw() {
        return (Codec.getIntBE(buffer, offset + TRADING_SESSION_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trading session sub ID, a numeric string
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSessionSubId() {
        return tradingSessionSubIdView.wrap(buffer, offset + TRADING_SESSION_SUB_ID_OFFSET);
    }

    /**
     * Trading session sub ID, a numeric string
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingSessionSubIdRaw() {
        return (Codec.getIntBE(buffer, offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trading session status, reserved
     *
     * @return the value
     */
    public int tradSesStatus() {
        return Codec.getShortBE(buffer, offset + TRAD_SES_STATUS_OFFSET) & 0xFFFF;
    }

    /**
     * Trading session start time, reserved
     *
     * @return the value
     */
    public long tradSesStartTime() {
        return Codec.getLongBE(buffer, offset + TRAD_SES_START_TIME_OFFSET);
    }

    /**
     * Trading session end time, reserved
     *
     * @return the value
     */
    public long tradSesEndTime() {
        return Codec.getLongBE(buffer, offset + TRAD_SES_END_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", tradingSessionId=").append(tradingSessionId());
        builder.append(", tradingSessionSubId=").append(tradingSessionSubId());
        builder.append(", tradSesStatus=").append(tradSesStatus());
        builder.append(", tradSesStartTime=").append(tradSesStartTime());
        builder.append(", tradSesEndTime=").append(tradSesEndTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
