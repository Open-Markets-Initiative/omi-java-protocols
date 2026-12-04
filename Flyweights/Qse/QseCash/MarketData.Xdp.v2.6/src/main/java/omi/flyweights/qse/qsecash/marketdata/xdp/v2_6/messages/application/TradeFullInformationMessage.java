package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.OpeningTradeIndicator;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.SmallTradeIndicator;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TickDirection;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TradCond2;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TradCond3;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TradeOrigin;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;

/**
 * Represents the TradeFullInformationMessage message from the MarketData protocol.
 *
 * <p>
 * A Trade Full Information message carries a trade along with the cumulated statistics of the instrument for the trading day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeFullInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Full Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #tradeIdNumber()} starts, from the message's start.
     */
    public static final int TRADE_ID_NUMBER_OFFSET = 8;

    /**
     * Where {@link #quoteLinkId()} starts, from the message's start.
     */
    public static final int QUOTE_LINK_ID_OFFSET = 12;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 24;

    /**
     * Where {@link #cumulativeQuantity()} starts, from the message's start.
     */
    public static final int CUMULATIVE_QUANTITY_OFFSET = 28;

    /**
     * Where {@link #highestPrice()} starts, from the message's start.
     */
    public static final int HIGHEST_PRICE_OFFSET = 32;

    /**
     * Where {@link #lowestPrice()} starts, from the message's start.
     */
    public static final int LOWEST_PRICE_OFFSET = 36;

    /**
     * Where {@link #variationLastPrice()} starts, from the message's start.
     */
    public static final int VARIATION_LAST_PRICE_OFFSET = 40;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 44;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 48;

    /**
     * Where {@link #smallTradeIndicator()} starts, from the message's start.
     */
    public static final int SMALL_TRADE_INDICATOR_OFFSET = 52;

    /**
     * Where {@link #tradCond2()} starts, from the message's start.
     */
    public static final int TRAD_COND_2_OFFSET = 53;

    /**
     * Where {@link #tradCond3()} starts, from the message's start.
     */
    public static final int TRAD_COND_3_OFFSET = 54;

    /**
     * Where {@link #tradeOrigin()} starts, from the message's start.
     */
    public static final int TRADE_ORIGIN_OFFSET = 55;

    /**
     * Where {@link #tickDirection()} starts, from the message's start.
     */
    public static final int TICK_DIRECTION_OFFSET = 56;

    /**
     * Where {@link #openingTradeIndicator()} starts, from the message's start.
     */
    public static final int OPENING_TRADE_INDICATOR_OFFSET = 57;

    /**
     * Where {@link #variationScaleCode()} starts, from the message's start.
     */
    public static final int VARIATION_SCALE_CODE_OFFSET = 58;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 59;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeFullInformationMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique numeric and increasing Identifier of the trade, set by the trading engine
     *
     * @return the value
     */
    public long tradeIdNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_ID_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies a unique quote that the Trade executed against
     *
     * @return the value
     */
    public long quoteLinkId() {
        return Codec.getIntBE(buffer, offset + QUOTE_LINK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the trade (To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares transacted in this trade
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cumulative number of shares traded on UTP/NSC since the start of the current trading session
     *
     * @return the value
     */
    public long cumulativeQuantity() {
        return Codec.getIntBE(buffer, offset + CUMULATIVE_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Highest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long highestPrice() {
        return Codec.getIntBE(buffer, offset + HIGHEST_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Lowest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long lowestPrice() {
        return Codec.getIntBE(buffer, offset + LOWEST_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage variation of today’s price/last reference price(To be calculated with the VariationScaleCode)
     *
     * @return the value
     */
    public int variationLastPrice() {
        return Codec.getIntBE(buffer, offset + VARIATION_LAST_PRICE_OFFSET);
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * QATAR EXCHANGE ONLY: This field indicates if the trade is a small trade or not
     *
     * @return the value, or null when the protocol declares none for {@link #smallTradeIndicatorRaw()}
     */
    public SmallTradeIndicator smallTradeIndicator() {
        return SmallTradeIndicator.get(smallTradeIndicatorRaw());
    }

    /**
     * QATAR EXCHANGE ONLY: This field indicates if the trade is a small trade or not
     *
     * @return the value as it was sent
     */
    public char smallTradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + SMALL_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Sequencing related conditions, Last of a series of trades at the same price
     *
     * @return the value, or null when the protocol declares none for {@link #tradCond2Raw()}
     */
    public TradCond2 tradCond2() {
        return TradCond2.get(tradCond2Raw());
    }

    /**
     * Sequencing related conditions, Last of a series of trades at the same price
     *
     * @return the value as it was sent
     */
    public char tradCond2Raw() {
        return (char) (buffer.getByte(offset + TRAD_COND_2_OFFSET) & 0xFF);
    }

    /**
     * Trade related conditions, Cross trade indicator
     *
     * @return the value, or null when the protocol declares none for {@link #tradCond3Raw()}
     */
    public TradCond3 tradCond3() {
        return TradCond3.get(tradCond3Raw());
    }

    /**
     * Trade related conditions, Cross trade indicator
     *
     * @return the value as it was sent
     */
    public char tradCond3Raw() {
        return (char) (buffer.getByte(offset + TRAD_COND_3_OFFSET) & 0xFF);
    }

    /**
     * QATAR EXCHANGE ONLY: This field indicates the origin of the trade
     *
     * @return the value, or null when the protocol declares none for {@link #tradeOriginRaw()}
     */
    public TradeOrigin tradeOrigin() {
        return TradeOrigin.get(tradeOriginRaw());
    }

    /**
     * QATAR EXCHANGE ONLY: This field indicates the origin of the trade
     *
     * @return the value as it was sent
     */
    public char tradeOriginRaw() {
        return (char) (buffer.getByte(offset + TRADE_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Symbol of the variation of the price versus the previous (traded or reference) price, valid values: ‘+’ - positive ‘-‘ - negative ‘0’ - no variation or data field not significant Null - not significant
     *
     * @return the value, or null when the protocol declares none for {@link #tickDirectionRaw()}
     */
    public TickDirection tickDirection() {
        return TickDirection.get(tickDirectionRaw());
    }

    /**
     * Symbol of the variation of the price versus the previous (traded or reference) price, valid values: ‘+’ - positive ‘-‘ - negative ‘0’ - no variation or data field not significant Null - not significant
     *
     * @return the value as it was sent
     */
    public char tickDirectionRaw() {
        return (char) (buffer.getByte(offset + TICK_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * If the trade took place during the opening auction or during the core session
     *
     * @return the value, or null when the protocol declares none for {@link #openingTradeIndicatorRaw()}
     */
    public OpeningTradeIndicator openingTradeIndicator() {
        return OpeningTradeIndicator.get(openingTradeIndicatorRaw());
    }

    /**
     * If the trade took place during the opening auction or during the core session
     *
     * @return the value as it was sent
     */
    public char openingTradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPENING_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * To be combined with Variation
     *
     * @return the value
     */
    public short variationScaleCode() {
        return (short) (buffer.getByte(offset + VARIATION_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with IMPrice
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", tradeIdNumber=").append(tradeIdNumber());
        builder.append(", quoteLinkId=").append(quoteLinkId());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        builder.append(", cumulativeQuantity=").append(cumulativeQuantity());
        builder.append(", highestPrice=").append(highestPrice());
        builder.append(", lowestPrice=").append(lowestPrice());
        builder.append(", variationLastPrice=").append(variationLastPrice());
        builder.append(", systemId=").append(systemId());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        SmallTradeIndicator smallTradeIndicator = smallTradeIndicator();
        if (smallTradeIndicator == null) {
            builder.append(", smallTradeIndicator=").append(smallTradeIndicatorRaw());
        }
        else {
            builder.append(", smallTradeIndicator=").append(smallTradeIndicator.name());
        }
        TradCond2 tradCond2 = tradCond2();
        if (tradCond2 == null) {
            builder.append(", tradCond2=").append(tradCond2Raw());
        }
        else {
            builder.append(", tradCond2=").append(tradCond2.name());
        }
        TradCond3 tradCond3 = tradCond3();
        if (tradCond3 == null) {
            builder.append(", tradCond3=").append(tradCond3Raw());
        }
        else {
            builder.append(", tradCond3=").append(tradCond3.name());
        }
        TradeOrigin tradeOrigin = tradeOrigin();
        if (tradeOrigin == null) {
            builder.append(", tradeOrigin=").append(tradeOriginRaw());
        }
        else {
            builder.append(", tradeOrigin=").append(tradeOrigin.name());
        }
        TickDirection tickDirection = tickDirection();
        if (tickDirection == null) {
            builder.append(", tickDirection=").append(tickDirectionRaw());
        }
        else {
            builder.append(", tickDirection=").append(tickDirection.name());
        }
        OpeningTradeIndicator openingTradeIndicator = openingTradeIndicator();
        if (openingTradeIndicator == null) {
            builder.append(", openingTradeIndicator=").append(openingTradeIndicatorRaw());
        }
        else {
            builder.append(", openingTradeIndicator=").append(openingTradeIndicator.name());
        }
        builder.append(", variationScaleCode=").append(variationScaleCode());
        builder.append(", priceScaleCode=").append(priceScaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
