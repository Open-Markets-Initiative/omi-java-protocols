package omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.messages.application;

import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.MarketCenterOriginator;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.Codec;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.Message;

/**
 * Represents the MarketWideCircuitBreakerDeclineLevelMessage message from the Snapshot protocol.
 *
 * <p>
 * MWCB Decline Message. Communicates the daily MWCB breach points (Levels 1/2/3) set based on the prior day's closing value of the S&amp;P 500 index. May be re-sent if levels are reset due to erroneous activity; participants should use the most recently disseminated values.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketWideCircuitBreakerDeclineLevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Wide Circuit Breaker Decline Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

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
     * Where {@link #mwcbLevel1()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_1_OFFSET = 26;

    /**
     * Where {@link #mwcbLevel2()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_2_OFFSET = 34;

    /**
     * Where {@link #mwcbLevel3()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_3_OFFSET = 42;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketWideCircuitBreakerDeclineLevelMessage() {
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
     * MWCB Level 1 (7% decline) price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mwcbLevel1() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_1_OFFSET);
    }

    /**
     * MWCB Level 2 (13% decline) price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mwcbLevel2() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_2_OFFSET);
    }

    /**
     * MWCB Level 3 (20% decline) price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mwcbLevel3() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_3_OFFSET);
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
        builder.append(", mwcbLevel1=").append(Long.toUnsignedString(mwcbLevel1()));
        builder.append(", mwcbLevel2=").append(Long.toUnsignedString(mwcbLevel2()));
        builder.append(", mwcbLevel3=").append(Long.toUnsignedString(mwcbLevel3()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
