package omi.flyweights.nasdaq.utdf.output.utp.v1_5.messages.application;

import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.LuldPriceBandIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.MarketCenterOriginatorId;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Message;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.TextView;

/**
 * Represents the LimitUpLimitDownPriceBandMessage message from the Output protocol.
 *
 * <p>
 * Designed to prevent trades in individual NMS Stocks from occurring outside of specified Upper and Lower Limit Price Bands
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LimitUpLimitDownPriceBandMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Limit Up Limit Down Price Band Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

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
     * Where {@link #luldPriceBandIndicator()} starts, from the message's start.
     */
    public static final int LULD_PRICE_BAND_INDICATOR_OFFSET = 37;

    /**
     * Where {@link #luldTimestamp()} starts, from the message's start.
     */
    public static final int LULD_TIMESTAMP_OFFSET = 38;

    /**
     * Where {@link #limitDownPrice()} starts, from the message's start.
     */
    public static final int LIMIT_DOWN_PRICE_OFFSET = 46;

    /**
     * The decimal places of {@link #limitDownPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_DOWN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #limitUpPrice()} starts, from the message's start.
     */
    public static final int LIMIT_UP_PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #limitUpPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_UP_PRICE_DECIMALS = 6;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LimitUpLimitDownPriceBandMessage() {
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
     * LULD Price Band Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #luldPriceBandIndicatorRaw()}
     */
    public LuldPriceBandIndicator luldPriceBandIndicator() {
        return LuldPriceBandIndicator.get(luldPriceBandIndicatorRaw());
    }

    /**
     * LULD Price Band Indicator
     *
     * @return the value as it was sent
     */
    public char luldPriceBandIndicatorRaw() {
        return (char) (buffer.getByte(offset + LULD_PRICE_BAND_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * LULD Price Band Effective Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long luldTimestamp() {
        return Codec.getLongBE(buffer, offset + LULD_TIMESTAMP_OFFSET);
    }

    /**
     * Limit Down Price
     *
     * @return the raw integer, the value times ten to the power of LIMIT_DOWN_PRICE_DECIMALS
     */
    public long limitDownPrice() {
        return Codec.getLongBE(buffer, offset + LIMIT_DOWN_PRICE_OFFSET);
    }

    /**
     * Limit Up Price
     *
     * @return the raw integer, the value times ten to the power of LIMIT_UP_PRICE_DECIMALS
     */
    public long limitUpPrice() {
        return Codec.getLongBE(buffer, offset + LIMIT_UP_PRICE_OFFSET);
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
        LuldPriceBandIndicator luldPriceBandIndicator = luldPriceBandIndicator();
        if (luldPriceBandIndicator == null) {
            builder.append(", luldPriceBandIndicator=").append(luldPriceBandIndicatorRaw());
        }
        else {
            builder.append(", luldPriceBandIndicator=").append(luldPriceBandIndicator.name());
        }
        builder.append(", luldTimestamp=").append(luldTimestamp());
        builder.append(", limitDownPrice=").append(Long.toUnsignedString(limitDownPrice()));
        builder.append(", limitUpPrice=").append(Long.toUnsignedString(limitUpPrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
