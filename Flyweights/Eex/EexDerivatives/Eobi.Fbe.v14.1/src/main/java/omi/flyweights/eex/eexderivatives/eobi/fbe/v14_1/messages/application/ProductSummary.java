package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.FastMarketIndicator;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.MarketCondition;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.TesTradSesStatus;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.TradSesStatus;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.TradingSessionId;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.TradingSessionSubId;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Message;

/**
 * Represents the ProductSummary message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ProductSummary extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Product Summary";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #lastMsgSeqNumProcessed()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_PROCESSED_OFFSET = 0;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 4;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 5;

    /**
     * Where {@link #tradSesStatus()} starts, from the message's start.
     */
    public static final int TRAD_SES_STATUS_OFFSET = 6;

    /**
     * Where {@link #marketCondition()} starts, from the message's start.
     */
    public static final int MARKET_CONDITION_OFFSET = 7;

    /**
     * Where {@link #fastMarketIndicator()} starts, from the message's start.
     */
    public static final int FAST_MARKET_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #tesTradSesStatus()} starts, from the message's start.
     */
    public static final int TES_TRAD_SES_STATUS_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ProductSummary() {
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
     * Last message sequence number that was processed, regardless of message type
     *
     * @return the value
     */
    public long lastMsgSeqNumProcessed() {
        return Codec.getIntLE(buffer, offset + LAST_MSG_SEQ_NUM_PROCESSED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading Session Id
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * Trading Session Id
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * Trading Session Sub Id
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionSubIdRaw()}
     */
    public TradingSessionSubId tradingSessionSubId() {
        return TradingSessionSubId.get(tradingSessionSubIdRaw());
    }

    /**
     * Trading Session Sub Id
     *
     * @return the value as it was sent
     */
    public short tradingSessionSubIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * Trad Ses Status
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesStatusRaw()}
     */
    public TradSesStatus tradSesStatus() {
        return TradSesStatus.get(tradSesStatusRaw());
    }

    /**
     * Trad Ses Status
     *
     * @return the value as it was sent
     */
    public short tradSesStatusRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Market Condition
     *
     * @return the value, or null when the protocol declares none for {@link #marketConditionRaw()}
     */
    public MarketCondition marketCondition() {
        return MarketCondition.get(marketConditionRaw());
    }

    /**
     * Market Condition
     *
     * @return the value as it was sent
     */
    public short marketConditionRaw() {
        return (short) (buffer.getByte(offset + MARKET_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Fast Market Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #fastMarketIndicatorRaw()}
     */
    public FastMarketIndicator fastMarketIndicator() {
        return FastMarketIndicator.get(fastMarketIndicatorRaw());
    }

    /**
     * Fast Market Indicator
     *
     * @return the value as it was sent
     */
    public short fastMarketIndicatorRaw() {
        return (short) (buffer.getByte(offset + FAST_MARKET_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Tes Trad Ses Status
     *
     * @return the value, or null when the protocol declares none for {@link #tesTradSesStatusRaw()}
     */
    public TesTradSesStatus tesTradSesStatus() {
        return TesTradSesStatus.get(tesTradSesStatusRaw());
    }

    /**
     * Tes Trad Ses Status
     *
     * @return the value as it was sent
     */
    public short tesTradSesStatusRaw() {
        return (short) (buffer.getByte(offset + TES_TRAD_SES_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastMsgSeqNumProcessed=").append(lastMsgSeqNumProcessed());
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        TradingSessionSubId tradingSessionSubId = tradingSessionSubId();
        if (tradingSessionSubId == null) {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubIdRaw());
        }
        else {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubId.name());
        }
        TradSesStatus tradSesStatus = tradSesStatus();
        if (tradSesStatus == null) {
            builder.append(", tradSesStatus=").append(tradSesStatusRaw());
        }
        else {
            builder.append(", tradSesStatus=").append(tradSesStatus.name());
        }
        MarketCondition marketCondition = marketCondition();
        if (marketCondition == null) {
            builder.append(", marketCondition=").append(marketConditionRaw());
        }
        else {
            builder.append(", marketCondition=").append(marketCondition.name());
        }
        FastMarketIndicator fastMarketIndicator = fastMarketIndicator();
        if (fastMarketIndicator == null) {
            builder.append(", fastMarketIndicator=").append(fastMarketIndicatorRaw());
        }
        else {
            builder.append(", fastMarketIndicator=").append(fastMarketIndicator.name());
        }
        TesTradSesStatus tesTradSesStatus = tesTradSesStatus();
        if (tesTradSesStatus == null) {
            builder.append(", tesTradSesStatus=").append(tesTradSesStatusRaw());
        }
        else {
            builder.append(", tesTradSesStatus=").append(tesTradSesStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
