package omi.flyweights.lseg.lse24.analyticsreplay.gtp.v1_0.messages.application;

import omi.flyweights.lseg.lse24.analyticsreplay.gtp.v1_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.analyticsreplay.gtp.v1_0.types.Codec;
import omi.flyweights.lseg.lse24.analyticsreplay.gtp.v1_0.types.Flyweight;
import omi.flyweights.lseg.lse24.analyticsreplay.gtp.v1_0.types.Message;

/**
 * Represents the AnalyticsMessage message from the AnalyticsReplay protocol.
 *
 * <p>
 * Analytics Message is used to disseminate additional statistics including order book activity statistics.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AnalyticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Analytics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 106;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 8;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 16;

    /**
     * Where {@link #startTime()} starts, from the message's start.
     */
    public static final int START_TIME_OFFSET = 18;

    /**
     * Where {@link #endTime()} starts, from the message's start.
     */
    public static final int END_TIME_OFFSET = 26;

    /**
     * Where {@link #buyOrderCount()} starts, from the message's start.
     */
    public static final int BUY_ORDER_COUNT_OFFSET = 34;

    /**
     * Where {@link #sellOrderCount()} starts, from the message's start.
     */
    public static final int SELL_ORDER_COUNT_OFFSET = 38;

    /**
     * Where {@link #buyOrderSize()} starts, from the message's start.
     */
    public static final int BUY_ORDER_SIZE_OFFSET = 42;

    /**
     * The decimal places of {@link #buyOrderSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BUY_ORDER_SIZE_DECIMALS = 4;

    /**
     * Where {@link #sellOrderSize()} starts, from the message's start.
     */
    public static final int SELL_ORDER_SIZE_OFFSET = 50;

    /**
     * The decimal places of {@link #sellOrderSize()}: its raw integer is the value times ten to this power.
     */
    public static final int SELL_ORDER_SIZE_DECIMALS = 4;

    /**
     * Where {@link #buyOrderCancellations()} starts, from the message's start.
     */
    public static final int BUY_ORDER_CANCELLATIONS_OFFSET = 58;

    /**
     * Where {@link #sellOrderCancellations()} starts, from the message's start.
     */
    public static final int SELL_ORDER_CANCELLATIONS_OFFSET = 62;

    /**
     * Where {@link #buyLimitOrderCancellations()} starts, from the message's start.
     */
    public static final int BUY_LIMIT_ORDER_CANCELLATIONS_OFFSET = 66;

    /**
     * Where {@link #buyMarketOrderCancellations()} starts, from the message's start.
     */
    public static final int BUY_MARKET_ORDER_CANCELLATIONS_OFFSET = 70;

    /**
     * Where {@link #sellLimitOrderCancellations()} starts, from the message's start.
     */
    public static final int SELL_LIMIT_ORDER_CANCELLATIONS_OFFSET = 74;

    /**
     * Where {@link #sellMarketOrderCancellations()} starts, from the message's start.
     */
    public static final int SELL_MARKET_ORDER_CANCELLATIONS_OFFSET = 78;

    /**
     * Where {@link #bidAskSpread()} starts, from the message's start.
     */
    public static final int BID_ASK_SPREAD_OFFSET = 82;

    /**
     * The decimal places of {@link #bidAskSpread()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_ASK_SPREAD_DECIMALS = 8;

    /**
     * Where {@link #vwapBuy()} starts, from the message's start.
     */
    public static final int VWAP_BUY_OFFSET = 90;

    /**
     * The decimal places of {@link #vwapBuy()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_BUY_DECIMALS = 8;

    /**
     * Where {@link #vwapSell()} starts, from the message's start.
     */
    public static final int VWAP_SELL_OFFSET = 98;

    /**
     * The decimal places of {@link #vwapSell()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_SELL_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AnalyticsMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * GTP Instrument identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * Time the calculation of the statistics on this message began.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long startTime() {
        return Codec.getLongLE(buffer, offset + START_TIME_OFFSET);
    }

    /**
     * Time the calculation of the statistics on this message ended.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long endTime() {
        return Codec.getLongLE(buffer, offset + END_TIME_OFFSET);
    }

    /**
     * Number of buy orders received within the calculation window.
     *
     * @return the value
     */
    public long buyOrderCount() {
        return Codec.getIntLE(buffer, offset + BUY_ORDER_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of sell orders received within the calculation window.
     *
     * @return the value
     */
    public long sellOrderCount() {
        return Codec.getIntLE(buffer, offset + SELL_ORDER_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cumulative quantity of all buy orders received within the calculation window.
     *
     * @return the raw integer, the value times ten to the power of BUY_ORDER_SIZE_DECIMALS
     */
    public long buyOrderSize() {
        return Codec.getLongLE(buffer, offset + BUY_ORDER_SIZE_OFFSET);
    }

    /**
     * Cumulative quantity of all sell orders received within the calculation window.
     *
     * @return the raw integer, the value times ten to the power of SELL_ORDER_SIZE_DECIMALS
     */
    public long sellOrderSize() {
        return Codec.getLongLE(buffer, offset + SELL_ORDER_SIZE_OFFSET);
    }

    /**
     * Number of buy orders cancelled by clients within the calculation window.
     *
     * @return the value
     */
    public long buyOrderCancellations() {
        return Codec.getIntLE(buffer, offset + BUY_ORDER_CANCELLATIONS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of sell orders cancelled by clients within the calculation window.
     *
     * @return the value
     */
    public long sellOrderCancellations() {
        return Codec.getIntLE(buffer, offset + SELL_ORDER_CANCELLATIONS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of buy limit orders cancelled by clients within the calculation window.
     *
     * @return the value
     */
    public long buyLimitOrderCancellations() {
        return Codec.getIntLE(buffer, offset + BUY_LIMIT_ORDER_CANCELLATIONS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of buy market orders cancelled by clients within the calculation window.
     *
     * @return the value
     */
    public long buyMarketOrderCancellations() {
        return Codec.getIntLE(buffer, offset + BUY_MARKET_ORDER_CANCELLATIONS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of sell limit orders cancelled by clients within the calculation window.
     *
     * @return the value
     */
    public long sellLimitOrderCancellations() {
        return Codec.getIntLE(buffer, offset + SELL_LIMIT_ORDER_CANCELLATIONS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of sell market orders cancelled by clients within the calculation window.
     *
     * @return the value
     */
    public long sellMarketOrderCancellations() {
        return Codec.getIntLE(buffer, offset + SELL_MARKET_ORDER_CANCELLATIONS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Most Recent Bid/Ask spread at the time of publication of the message. If the value is set to zero, this means, either: 1) No sell/buy liquidity 2) Order book is locked or crossed 3) No orders on order book.
     *
     * @return the raw integer, the value times ten to the power of BID_ASK_SPREAD_DECIMALS
     */
    public long bidAskSpread() {
        return Codec.getSignMagnitudeLE(buffer, offset + BID_ASK_SPREAD_OFFSET, 8);
    }

    /**
     * Volume Weighted Average Price for trades triggered by an aggressing buy order. Calculated within the calculation window for trades executed in continuous trading.
     *
     * @return the raw integer, the value times ten to the power of VWAP_BUY_DECIMALS
     */
    public long vwapBuy() {
        return Codec.getSignMagnitudeLE(buffer, offset + VWAP_BUY_OFFSET, 8);
    }

    /**
     * Volume Weighted Average Price for trades triggered by an aggressing sell order. Calculated within the calculation window for trades executed in continuous trading.
     *
     * @return the raw integer, the value times ten to the power of VWAP_SELL_DECIMALS
     */
    public long vwapSell() {
        return Codec.getSignMagnitudeLE(buffer, offset + VWAP_SELL_OFFSET, 8);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", startTime=").append(startTime());
        builder.append(", endTime=").append(endTime());
        builder.append(", buyOrderCount=").append(buyOrderCount());
        builder.append(", sellOrderCount=").append(sellOrderCount());
        builder.append(", buyOrderSize=").append(Long.toUnsignedString(buyOrderSize()));
        builder.append(", sellOrderSize=").append(Long.toUnsignedString(sellOrderSize()));
        builder.append(", buyOrderCancellations=").append(buyOrderCancellations());
        builder.append(", sellOrderCancellations=").append(sellOrderCancellations());
        builder.append(", buyLimitOrderCancellations=").append(buyLimitOrderCancellations());
        builder.append(", buyMarketOrderCancellations=").append(buyMarketOrderCancellations());
        builder.append(", sellLimitOrderCancellations=").append(sellLimitOrderCancellations());
        builder.append(", sellMarketOrderCancellations=").append(sellMarketOrderCancellations());
        builder.append(", bidAskSpread=").append(bidAskSpread());
        builder.append(", vwapBuy=").append(vwapBuy());
        builder.append(", vwapSell=").append(vwapSell());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
