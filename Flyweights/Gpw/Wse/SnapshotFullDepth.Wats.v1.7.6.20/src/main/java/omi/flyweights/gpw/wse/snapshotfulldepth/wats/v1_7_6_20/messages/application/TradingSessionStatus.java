package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.TradingSessionEvent;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the TradingSessionStatus message from the SnapshotFullDepth protocol.
 *
 * <p>
 * The Trading Session Status provides information on the status of a market and on a trading day events
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingSessionStatus extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Session Status";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #marketStructureId()} starts, from the message's start.
     */
    public static final int MARKET_STRUCTURE_ID_OFFSET = 4;

    /**
     * Where {@link #tradingSessionEvent()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_EVENT_OFFSET = 8;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 9;

    private final TextView marketIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingSessionStatus() {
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
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId() {
        return marketIdView.wrap(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * ID of the financial instrument’s market segment
     *
     * @return the value
     */
    public long marketStructureId() {
        return Codec.getIntLE(buffer, offset + MARKET_STRUCTURE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies an event related to the trading status of a trading session
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionEventRaw()}
     */
    public TradingSessionEvent tradingSessionEvent() {
        return TradingSessionEvent.get(tradingSessionEventRaw());
    }

    /**
     * Identifies an event related to the trading status of a trading session
     *
     * @return the value as it was sent
     */
    public short tradingSessionEventRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_EVENT_OFFSET) & 0xFF);
    }

    /**
     * Date of the business session when provided and 0 for StartOfTechnicalSession and EndOfTechnicalSession events
     *
     * @return the value
     */
    public long date() {
        return Codec.getIntLE(buffer, offset + DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", marketStructureId=").append(marketStructureId());
        TradingSessionEvent tradingSessionEvent = tradingSessionEvent();
        if (tradingSessionEvent == null) {
            builder.append(", tradingSessionEvent=").append(tradingSessionEventRaw());
        }
        else {
            builder.append(", tradingSessionEvent=").append(tradingSessionEvent.name());
        }
        builder.append(", date=").append(date());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
