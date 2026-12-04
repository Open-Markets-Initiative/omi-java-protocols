package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.OpeningTradeIndicator;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.SmallTradeIndicator;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TradCond2;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TradCond3;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TradeOrigin;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;

/**
 * Represents the TradeCreationMessage message from the MarketData protocol.
 *
 * <p>
 * A Trade Creation message announces a trade that has just been created in the trading engine.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCreationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Creation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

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
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 28;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 32;

    /**
     * Where {@link #smallTradeIndicator()} starts, from the message's start.
     */
    public static final int SMALL_TRADE_INDICATOR_OFFSET = 34;

    /**
     * Where {@link #tradCond2()} starts, from the message's start.
     */
    public static final int TRAD_COND_2_OFFSET = 35;

    /**
     * Where {@link #tradCond3()} starts, from the message's start.
     */
    public static final int TRAD_COND_3_OFFSET = 36;

    /**
     * Where {@link #tradeOrigin()} starts, from the message's start.
     */
    public static final int TRADE_ORIGIN_OFFSET = 37;

    /**
     * Where {@link #openingTradeIndicator()} starts, from the message's start.
     */
    public static final int OPENING_TRADE_INDICATOR_OFFSET = 38;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 39;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCreationMessage() {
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
        OpeningTradeIndicator openingTradeIndicator = openingTradeIndicator();
        if (openingTradeIndicator == null) {
            builder.append(", openingTradeIndicator=").append(openingTradeIndicatorRaw());
        }
        else {
            builder.append(", openingTradeIndicator=").append(openingTradeIndicator.name());
        }
        builder.append(", priceScaleCode=").append(priceScaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
