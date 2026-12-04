package omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.messages.application;

import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.MarketCenterOriginator;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.TradingActionCode;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.Codec;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.Message;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.TextView;

/**
 * Represents the MarketCenterTradingActionMessage message from the Snapshot protocol.
 *
 * <p>
 * Market Center Trading Action message — sent when a UTP participant invokes or releases a market center-specific trading halt for a NASDAQ-listed security. Other participants may continue to quote and trade.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketCenterTradingActionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Center Trading Action Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 47;

    /**
     * Where {@link #marketCenterOriginator()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_OFFSET = 0;

    /**
     * Where {@link #subMarketCenterId()} starts, from the message's start.
     */
    public static final int SUB_MARKET_CENTER_ID_OFFSET = 1;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 26;

    /**
     * Where {@link #tradingActionCode()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_CODE_OFFSET = 37;

    /**
     * Where {@link #actionTime()} starts, from the message's start.
     */
    public static final int ACTION_TIME_OFFSET = 38;

    /**
     * Where {@link #marketCenterIdentifier()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_IDENTIFIER_OFFSET = 46;

    private final TextView symbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketCenterTradingActionMessage() {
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
     * Market Center Originator ID
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorRaw()}
     */
    public MarketCenterOriginator marketCenterOriginator() {
        return MarketCenterOriginator.get(marketCenterOriginatorRaw());
    }

    /**
     * Market Center Originator ID
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_OFFSET) & 0xFF);
    }

    /**
     * Sub-Market Center ID
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Sub-Market Center ID
     *
     * @return the value as it was sent
     */
    public char subMarketCenterIdRaw() {
        return (char) (buffer.getByte(offset + SUB_MARKET_CENTER_ID_OFFSET) & 0xFF);
    }

    /**
     * SIP Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTimestamp() {
        return Codec.getLongBE(buffer, offset + SIP_TIMESTAMP_OFFSET);
    }

    /**
     * Participant Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Participant Token
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long participantToken() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TOKEN_OFFSET);
    }

    /**
     * Security Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Trading Action Code
     *
     * @return the value, or null when the protocol declares none for {@link #tradingActionCodeRaw()}
     */
    public TradingActionCode tradingActionCode() {
        return TradingActionCode.get(tradingActionCodeRaw());
    }

    /**
     * Trading Action Code
     *
     * @return the value as it was sent
     */
    public char tradingActionCodeRaw() {
        return (char) (buffer.getByte(offset + TRADING_ACTION_CODE_OFFSET) & 0xFF);
    }

    /**
     * Timestamp of when the action occurred
     *
     * @return nanoseconds since the Unix epoch
     */
    public long actionTime() {
        return Codec.getLongBE(buffer, offset + ACTION_TIME_OFFSET);
    }

    /**
     * Market Center Identifier
     *
     * @return the character
     */
    public char marketCenterIdentifier() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketCenterOriginator marketCenterOriginator = marketCenterOriginator();
        if (marketCenterOriginator == null) {
            builder.append("marketCenterOriginator=").append(marketCenterOriginatorRaw());
        }
        else {
            builder.append("marketCenterOriginator=").append(marketCenterOriginator.name());
        }
        SubMarketCenterId subMarketCenterId = subMarketCenterId();
        if (subMarketCenterId == null) {
            builder.append(", subMarketCenterId=").append(subMarketCenterIdRaw());
        }
        else {
            builder.append(", subMarketCenterId=").append(subMarketCenterId.name());
        }
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", symbol=").append(symbol());
        TradingActionCode tradingActionCode = tradingActionCode();
        if (tradingActionCode == null) {
            builder.append(", tradingActionCode=").append(tradingActionCodeRaw());
        }
        else {
            builder.append(", tradingActionCode=").append(tradingActionCode.name());
        }
        builder.append(", actionTime=").append(actionTime());
        builder.append(", marketCenterIdentifier=").append(marketCenterIdentifier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
