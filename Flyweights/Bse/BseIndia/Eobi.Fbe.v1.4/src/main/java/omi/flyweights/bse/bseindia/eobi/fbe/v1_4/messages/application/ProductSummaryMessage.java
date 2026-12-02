package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application;

import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.FastMarketIndicator;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.TradSesStatus;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.TradingSessionId;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.TradingSessionSubId;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Codec;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Flyweight;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Message;

/**
 * Represents the ProductSummaryMessage message from the Eobi protocol.
 *
 * <p>
 * Published once each snapshot cycle, carrying attributes that are equal for all instruments in the product.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ProductSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Product Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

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
     * Where {@link #fastMarketIndicator()} starts, from the message's start.
     */
    public static final int FAST_MARKET_INDICATOR_OFFSET = 7;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ProductSummaryMessage() {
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
     * Last Message Sequence number that was processed.
     *
     * @return the value
     */
    public long lastMsgSeqNumProcessed() {
        return Codec.getIntLE(buffer, offset + LAST_MSG_SEQ_NUM_PROCESSED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Miscellaneous state information.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * Miscellaneous state information.
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * Product state information.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionSubIdRaw()}
     */
    public TradingSessionSubId tradingSessionSubId() {
        return TradingSessionSubId.get(tradingSessionSubIdRaw());
    }

    /**
     * Product state information.
     *
     * @return the value as it was sent
     */
    public short tradingSessionSubIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * Miscellaneous state information.
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesStatusRaw()}
     */
    public TradSesStatus tradSesStatus() {
        return TradSesStatus.get(tradSesStatusRaw());
    }

    /**
     * Miscellaneous state information.
     *
     * @return the value as it was sent
     */
    public short tradSesStatusRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Indicates if product is in the state Fast Market.
     *
     * @return the value, or null when the protocol declares none for {@link #fastMarketIndicatorRaw()}
     */
    public FastMarketIndicator fastMarketIndicator() {
        return FastMarketIndicator.get(fastMarketIndicatorRaw());
    }

    /**
     * Indicates if product is in the state Fast Market.
     *
     * @return the value as it was sent
     */
    public short fastMarketIndicatorRaw() {
        return (short) (buffer.getByte(offset + FAST_MARKET_INDICATOR_OFFSET) & 0xFF);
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
        FastMarketIndicator fastMarketIndicator = fastMarketIndicator();
        if (fastMarketIndicator == null) {
            builder.append(", fastMarketIndicator=").append(fastMarketIndicatorRaw());
        }
        else {
            builder.append(", fastMarketIndicator=").append(fastMarketIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
