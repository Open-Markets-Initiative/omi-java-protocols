package omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_45.messages.application;

import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_45.enums.TradingSesControlFlag;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_45.enums.TradingSesStatus;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_45.enums.TradingSessionSubId;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_45.types.Codec;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_45.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_45.types.Message;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_45.types.TextView;

/**
 * Represents the TradingSessionStatusMessage message from the FullTickRefresh protocol.
 *
 * <p>
 * The Trading Session Status provides information on the status of a market segment. It is sent whenever there is change of trading session. This message may be sent on a separate multicast channel from order and trade data and therefore may not be synchronized.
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
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #marketCode()} starts, from the message's start.
     */
    public static final int MARKET_CODE_OFFSET = 0;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 5;

    /**
     * Where {@link #tradingSesStatus()} starts, from the message's start.
     */
    public static final int TRADING_SES_STATUS_OFFSET = 6;

    /**
     * Where {@link #tradingSesControlFlag()} starts, from the message's start.
     */
    public static final int TRADING_SES_CONTROL_FLAG_OFFSET = 7;

    /**
     * Where {@link #startDateTime()} starts, from the message's start.
     */
    public static final int START_DATE_TIME_OFFSET = 12;

    /**
     * Where {@link #endDateTime()} starts, from the message's start.
     */
    public static final int END_DATE_TIME_OFFSET = 20;

    private final TextView marketCodeView = new TextView(4, (byte) ' ', false, true);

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
     * Market segment identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketCode() {
        return marketCodeView.wrap(buffer, offset + MARKET_CODE_OFFSET);
    }

    /**
     * Market segment identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketCodeRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trading session sub-identifier.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionSubIdRaw()}
     */
    public TradingSessionSubId tradingSessionSubId() {
        return TradingSessionSubId.get(tradingSessionSubIdRaw());
    }

    /**
     * Trading session sub-identifier.
     *
     * @return the value as it was sent
     */
    public short tradingSessionSubIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * Status of the current trading session.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSesStatusRaw()}
     */
    public TradingSesStatus tradingSesStatus() {
        return TradingSesStatus.get(tradingSesStatusRaw());
    }

    /**
     * Status of the current trading session.
     *
     * @return the value as it was sent
     */
    public short tradingSesStatusRaw() {
        return (short) (buffer.getByte(offset + TRADING_SES_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Indicates how control of trading session and sub-session transitions are performed.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSesControlFlagRaw()}
     */
    public TradingSesControlFlag tradingSesControlFlag() {
        return TradingSesControlFlag.get(tradingSesControlFlagRaw());
    }

    /**
     * Indicates how control of trading session and sub-session transitions are performed.
     *
     * @return the value as it was sent
     */
    public char tradingSesControlFlagRaw() {
        return (char) (buffer.getByte(offset + TRADING_SES_CONTROL_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Start time of the trading status. Nanoseconds since Unix epoch UTC, precision to the nearest second. 0 if no time is available.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long startDateTime() {
        return Codec.getLongLE(buffer, offset + START_DATE_TIME_OFFSET);
    }

    /**
     * End time of the trading status. Nanoseconds since Unix epoch UTC, precision to the nearest second. 0 if no time is available.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long endDateTime() {
        return Codec.getLongLE(buffer, offset + END_DATE_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketCode=").append(marketCode());
        TradingSessionSubId tradingSessionSubId = tradingSessionSubId();
        if (tradingSessionSubId == null) {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubIdRaw());
        }
        else {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubId.name());
        }
        TradingSesStatus tradingSesStatus = tradingSesStatus();
        if (tradingSesStatus == null) {
            builder.append(", tradingSesStatus=").append(tradingSesStatusRaw());
        }
        else {
            builder.append(", tradingSesStatus=").append(tradingSesStatus.name());
        }
        TradingSesControlFlag tradingSesControlFlag = tradingSesControlFlag();
        if (tradingSesControlFlag == null) {
            builder.append(", tradingSesControlFlag=").append(tradingSesControlFlagRaw());
        }
        else {
            builder.append(", tradingSesControlFlag=").append(tradingSesControlFlag.name());
        }
        builder.append(", startDateTime=").append(startDateTime());
        builder.append(", endDateTime=").append(endDateTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
