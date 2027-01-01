package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.AmountsStatus;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.TextView;

/**
 * Represents the RealTimeMarketStatusMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Released every 3 seconds, carrying the trading session state of a market and, for stock connect, the daily quota balance.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RealTimeMarketStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Real Time Market Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 69;

    /**
     * Where {@link #origTime()} starts, from the message's start.
     */
    public static final int ORIG_TIME_OFFSET = 0;

    /**
     * Where {@link #channelNo()} starts, from the message's start.
     */
    public static final int CHANNEL_NO_OFFSET = 8;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 10;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 18;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 26;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 30;

    /**
     * Where {@link #tradSesStatus()} starts, from the message's start.
     */
    public static final int TRAD_SES_STATUS_OFFSET = 34;

    /**
     * Where {@link #tradSesStartTime()} starts, from the message's start.
     */
    public static final int TRAD_SES_START_TIME_OFFSET = 36;

    /**
     * Where {@link #tradSesEndTime()} starts, from the message's start.
     */
    public static final int TRAD_SES_END_TIME_OFFSET = 44;

    /**
     * Where {@link #thredholdAmount()} starts, from the message's start.
     */
    public static final int THREDHOLD_AMOUNT_OFFSET = 52;

    /**
     * The decimal places of {@link #thredholdAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int THREDHOLD_AMOUNT_DECIMALS = 4;

    /**
     * Where {@link #posAmt()} starts, from the message's start.
     */
    public static final int POS_AMT_OFFSET = 60;

    /**
     * The decimal places of {@link #posAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int POS_AMT_DECIMALS = 4;

    /**
     * Where {@link #amountsStatus()} starts, from the message's start.
     */
    public static final int AMOUNTS_STATUS_OFFSET = 68;

    private final TextView marketIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView marketSegmentIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView tradingSessionIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradingSessionSubIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RealTimeMarketStatusMessage() {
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
     * Originated time of data
     *
     * @return the value
     */
    public long origTime() {
        return Codec.getLongBE(buffer, offset + ORIG_TIME_OFFSET);
    }

    /**
     * Channel code
     *
     * @return the value
     */
    public int channelNo() {
        return Codec.getShortBE(buffer, offset + CHANNEL_NO_OFFSET) & 0xFFFF;
    }

    /**
     * Market code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId() {
        return marketIdView.wrap(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Market code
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
     * Market segment ID, reserved
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketSegmentId() {
        return marketSegmentIdView.wrap(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Market segment ID, reserved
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
     * Trading session ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSessionId() {
        return tradingSessionIdView.wrap(buffer, offset + TRADING_SESSION_ID_OFFSET);
    }

    /**
     * Trading session ID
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
     * Trading session sub-ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSessionSubId() {
        return tradingSessionSubIdView.wrap(buffer, offset + TRADING_SESSION_SUB_ID_OFFSET);
    }

    /**
     * Trading session sub-ID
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
     * Starting time of a trading session, reserved
     *
     * @return the value
     */
    public long tradSesStartTime() {
        return Codec.getLongBE(buffer, offset + TRAD_SES_START_TIME_OFFSET);
    }

    /**
     * Ending time of a trading session, reserved
     *
     * @return the value
     */
    public long tradSesEndTime() {
        return Codec.getLongBE(buffer, offset + TRAD_SES_END_TIME_OFFSET);
    }

    /**
     * Daily initial amount
     *
     * @return the raw integer, the value times ten to the power of THREDHOLD_AMOUNT_DECIMALS
     */
    public long thredholdAmount() {
        return Codec.getLongBE(buffer, offset + THREDHOLD_AMOUNT_OFFSET);
    }

    /**
     * Intraday remaining amount, fixed at 0.0000 when the amount is not available
     *
     * @return the raw integer, the value times ten to the power of POS_AMT_DECIMALS
     */
    public long posAmt() {
        return Codec.getLongBE(buffer, offset + POS_AMT_OFFSET);
    }

    /**
     * Status of the amount
     *
     * @return the value, or null when the protocol declares none for {@link #amountsStatusRaw()}
     */
    public AmountsStatus amountsStatus() {
        return AmountsStatus.get(amountsStatusRaw());
    }

    /**
     * Status of the amount
     *
     * @return the value as it was sent
     */
    public char amountsStatusRaw() {
        return (char) (buffer.getByte(offset + AMOUNTS_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origTime=").append(origTime());
        builder.append(", channelNo=").append(channelNo());
        builder.append(", marketId=").append(marketId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", tradingSessionId=").append(tradingSessionId());
        builder.append(", tradingSessionSubId=").append(tradingSessionSubId());
        builder.append(", tradSesStatus=").append(tradSesStatus());
        builder.append(", tradSesStartTime=").append(tradSesStartTime());
        builder.append(", tradSesEndTime=").append(tradSesEndTime());
        builder.append(", thredholdAmount=").append(thredholdAmount());
        builder.append(", posAmt=").append(posAmt());
        AmountsStatus amountsStatus = amountsStatus();
        if (amountsStatus == null) {
            builder.append(", amountsStatus=").append(amountsStatusRaw());
        }
        else {
            builder.append(", amountsStatus=").append(amountsStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
