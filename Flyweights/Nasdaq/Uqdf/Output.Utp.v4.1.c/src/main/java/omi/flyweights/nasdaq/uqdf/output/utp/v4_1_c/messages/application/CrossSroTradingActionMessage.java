package omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.messages.application;

import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.MarketCenterOriginator;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.TradingActionStateIndicator;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.types.Codec;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.types.Flyweight;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.types.Message;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.types.TextView;

/**
 * Represents the CrossSroTradingActionMessage message from the Output protocol.
 *
 * <p>
 * Informs subscribers of trading actions (halts, pauses, quotation resumptions and trading resumptions) impacting the trading of a NASDAQ-listed issue across all UTP participants
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossSroTradingActionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Sro Trading Action Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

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
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 26;

    /**
     * Where {@link #tradingActionStateIndicator()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_STATE_INDICATOR_OFFSET = 37;

    /**
     * Where {@link #tradingActionSequenceNumber()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_SEQUENCE_NUMBER_OFFSET = 38;

    /**
     * Where {@link #actionTime()} starts, from the message's start.
     */
    public static final int ACTION_TIME_OFFSET = 42;

    /**
     * Where {@link #reasonForTheTradingAction()} starts, from the message's start.
     */
    public static final int REASON_FOR_THE_TRADING_ACTION_OFFSET = 50;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final TextView reasonForTheTradingActionView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossSroTradingActionMessage() {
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
     * UTP participant or system that originated the message
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorRaw()}
     */
    public MarketCenterOriginator marketCenterOriginator() {
        return MarketCenterOriginator.get(marketCenterOriginatorRaw());
    }

    /**
     * UTP participant or system that originated the message
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_OFFSET) & 0xFF);
    }

    /**
     * Used for reporting trades originated by FINRA ADF or a FINRA TRF
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Used for reporting trades originated by FINRA ADF or a FINRA TRF
     *
     * @return the value as it was sent
     */
    public char subMarketCenterIdRaw() {
        return (char) (buffer.getByte(offset + SUB_MARKET_CENTER_ID_OFFSET) & 0xFF);
    }

    /**
     * Time the outbound message is produced by the SIP, nanoseconds since Epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTimestamp() {
        return Codec.getLongBE(buffer, offset + SIP_TIMESTAMP_OFFSET);
    }

    /**
     * Participant-provided timestamp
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
     * Security symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Trading Action Code
     *
     * @return the value, or null when the protocol declares none for {@link #tradingActionStateIndicatorRaw()}
     */
    public TradingActionStateIndicator tradingActionStateIndicator() {
        return TradingActionStateIndicator.get(tradingActionStateIndicatorRaw());
    }

    /**
     * Trading Action Code
     *
     * @return the value as it was sent
     */
    public char tradingActionStateIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADING_ACTION_STATE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Trading Action Sequence Number (UTP SIP internal use only)
     *
     * @return the value
     */
    public long tradingActionSequenceNumber() {
        return Codec.getIntBE(buffer, offset + TRADING_ACTION_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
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
     * Reason for the Trading Action
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reasonForTheTradingAction() {
        return reasonForTheTradingActionView.wrap(buffer, offset + REASON_FOR_THE_TRADING_ACTION_OFFSET);
    }

    /**
     * Reason for the Trading Action
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reasonForTheTradingActionRaw() {
        return Codec.getUnsigned6BE(buffer, offset + REASON_FOR_THE_TRADING_ACTION_OFFSET);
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
        builder.append(", symbolLong=").append(symbolLong());
        TradingActionStateIndicator tradingActionStateIndicator = tradingActionStateIndicator();
        if (tradingActionStateIndicator == null) {
            builder.append(", tradingActionStateIndicator=").append(tradingActionStateIndicatorRaw());
        }
        else {
            builder.append(", tradingActionStateIndicator=").append(tradingActionStateIndicator.name());
        }
        builder.append(", tradingActionSequenceNumber=").append(tradingActionSequenceNumber());
        builder.append(", actionTime=").append(actionTime());
        builder.append(", reasonForTheTradingAction=").append(reasonForTheTradingAction());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
