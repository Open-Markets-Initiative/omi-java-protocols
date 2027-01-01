package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.messages.application;

import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums.MarketCenterOriginatorId;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums.MwcbStatusLevelIndicator;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.Codec;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.Message;

/**
 * Represents the MarketWideCircuitBreakerStatusMessage message from the Output protocol.
 *
 * <p>
 * A Market Wide Circuit Breaker (MWCB) Status message will inform participants and the UTP data recipients when a MWCB has breached one of the established levels.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketWideCircuitBreakerStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Wide Circuit Breaker Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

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
     * Where {@link #mwcbStatusLevelIndicator()} starts, from the message's start.
     */
    public static final int MWCB_STATUS_LEVEL_INDICATOR_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketWideCircuitBreakerStatusMessage() {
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
     * MWCB Status Level Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #mwcbStatusLevelIndicatorRaw()}
     */
    public MwcbStatusLevelIndicator mwcbStatusLevelIndicator() {
        return MwcbStatusLevelIndicator.get(mwcbStatusLevelIndicatorRaw());
    }

    /**
     * MWCB Status Level Indicator
     *
     * @return the value as it was sent
     */
    public char mwcbStatusLevelIndicatorRaw() {
        return (char) (buffer.getByte(offset + MWCB_STATUS_LEVEL_INDICATOR_OFFSET) & 0xFF);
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
        MwcbStatusLevelIndicator mwcbStatusLevelIndicator = mwcbStatusLevelIndicator();
        if (mwcbStatusLevelIndicator == null) {
            builder.append(", mwcbStatusLevelIndicator=").append(mwcbStatusLevelIndicatorRaw());
        }
        else {
            builder.append(", mwcbStatusLevelIndicator=").append(mwcbStatusLevelIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
