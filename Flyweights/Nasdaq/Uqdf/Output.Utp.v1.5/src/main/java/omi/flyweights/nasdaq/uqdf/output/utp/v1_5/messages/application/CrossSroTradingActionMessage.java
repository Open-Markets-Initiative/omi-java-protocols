package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.messages.application;

import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums.MarketCenterOriginatorId;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums.TradingActionCode;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.Codec;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.Message;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.TextView;

/**
 * Represents the CrossSroTradingActionMessage message from the Output protocol.
 *
 * <p>
 * This fixed format message will be used to inform subscribers of trading actions – such as halts, pauses, quotation resumptions and trading resumptions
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
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 0;

    /**
     * Where {@link #subMarketCenterId()} starts, from the message's start.
     */
    public static final int SUB_MARKET_CENTER_ID_OFFSET = 1;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #participantTimestamp()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 26;

    /**
     * Where {@link #tradingActionCode()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_CODE_OFFSET = 37;

    /**
     * Where {@link #tradingActionSequenceNumber()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_SEQUENCE_NUMBER_OFFSET = 38;

    /**
     * Where {@link #actionTimestamp()} starts, from the message's start.
     */
    public static final int ACTION_TIMESTAMP_OFFSET = 42;

    /**
     * Where {@link #tradingActionReason()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_REASON_OFFSET = 50;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final TextView tradingActionReasonView = new TextView(6, (byte) ' ', false, true);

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
     * Market Center Originator ID
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorIdRaw()}
     */
    public MarketCenterOriginatorId marketCenterOriginatorId() {
        return MarketCenterOriginatorId.get(marketCenterOriginatorIdRaw());
    }

    /**
     * Market Center Originator ID
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorIdRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFF);
    }

    /**
     * Sub Market Center ID
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Sub Market Center ID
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
    public long participantTimestamp() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TIMESTAMP_OFFSET);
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
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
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
     * Trading Action Sequence Number
     *
     * @return the value
     */
    public long tradingActionSequenceNumber() {
        return Codec.getIntBE(buffer, offset + TRADING_ACTION_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Timestamp of when the action occurred.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long actionTimestamp() {
        return Codec.getLongBE(buffer, offset + ACTION_TIMESTAMP_OFFSET);
    }

    /**
     * Reason for the Trading Action
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingActionReason() {
        return tradingActionReasonView.wrap(buffer, offset + TRADING_ACTION_REASON_OFFSET);
    }

    /**
     * Reason for the Trading Action
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingActionReasonRaw() {
        return Codec.getUnsigned6BE(buffer, offset + TRADING_ACTION_REASON_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketCenterOriginatorId marketCenterOriginatorId = marketCenterOriginatorId();
        if (marketCenterOriginatorId == null) {
            builder.append("marketCenterOriginatorId=").append(marketCenterOriginatorIdRaw());
        }
        else {
            builder.append("marketCenterOriginatorId=").append(marketCenterOriginatorId.name());
        }
        SubMarketCenterId subMarketCenterId = subMarketCenterId();
        if (subMarketCenterId == null) {
            builder.append(", subMarketCenterId=").append(subMarketCenterIdRaw());
        }
        else {
            builder.append(", subMarketCenterId=").append(subMarketCenterId.name());
        }
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", participantTimestamp=").append(participantTimestamp());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", symbolLong=").append(symbolLong());
        TradingActionCode tradingActionCode = tradingActionCode();
        if (tradingActionCode == null) {
            builder.append(", tradingActionCode=").append(tradingActionCodeRaw());
        }
        else {
            builder.append(", tradingActionCode=").append(tradingActionCode.name());
        }
        builder.append(", tradingActionSequenceNumber=").append(tradingActionSequenceNumber());
        builder.append(", actionTimestamp=").append(actionTimestamp());
        builder.append(", tradingActionReason=").append(tradingActionReason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
