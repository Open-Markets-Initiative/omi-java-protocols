package omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.messages.application;

import omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.enums.TradingSessionId;
import omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.enums.TradingSessionSubId;
import omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.types.Codec;
import omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.types.Flyweight;
import omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.types.Message;
import omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.types.TextView;

/**
 * Represents the SecurityStatusMessage message from the InstrumentStatus protocol.
 *
 * <p>
 * SecurityStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 1;

    /**
     * Where {@link #board()} starts, from the message's start.
     */
    public static final int BOARD_OFFSET = 2;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 6;

    /**
     * Where {@link #lowLimitPx()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PX_OFFSET = 18;

    /**
     * The decimal places of {@link #lowLimitPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PX_DECIMALS = 9;

    /**
     * Where {@link #highLimitPx()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PX_OFFSET = 26;

    /**
     * The decimal places of {@link #highLimitPx()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PX_DECIMALS = 9;

    /**
     * Where {@link #secStatus()} starts, from the message's start.
     */
    public static final int SEC_STATUS_OFFSET = 34;

    private final TextView boardView = new TextView(4, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityStatusMessage() {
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
     * TradingSessionID
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * TradingSessionID
     *
     * @return the value as it was sent
     */
    public char tradingSessionIdRaw() {
        return (char) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * TradingSessionSubID
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionSubIdRaw()}
     */
    public TradingSessionSubId tradingSessionSubId() {
        return TradingSessionSubId.get(tradingSessionSubIdRaw());
    }

    /**
     * TradingSessionSubID
     *
     * @return the value as it was sent
     */
    public char tradingSessionSubIdRaw() {
        return (char) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * Board
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView board() {
        return boardView.wrap(buffer, offset + BOARD_OFFSET);
    }

    /**
     * Board
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardRaw() {
        return (Codec.getIntBE(buffer, offset + BOARD_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * LowLimitPx
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PX_DECIMALS
     */
    public long lowLimitPx() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PX_OFFSET);
    }

    /**
     * HighLimitPx
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PX_DECIMALS
     */
    public long highLimitPx() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PX_OFFSET);
    }

    /**
     * SecStatus
     *
     * @return the character
     */
    public char secStatus() {
        return (char) (buffer.getByte(offset + SEC_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append("tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append("tradingSessionId=").append(tradingSessionId.name());
        }
        TradingSessionSubId tradingSessionSubId = tradingSessionSubId();
        if (tradingSessionSubId == null) {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubIdRaw());
        }
        else {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubId.name());
        }
        builder.append(", board=").append(board());
        builder.append(", symbol=").append(symbol());
        builder.append(", lowLimitPx=").append(lowLimitPx());
        builder.append(", highLimitPx=").append(highLimitPx());
        builder.append(", secStatus=").append(secStatus());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
