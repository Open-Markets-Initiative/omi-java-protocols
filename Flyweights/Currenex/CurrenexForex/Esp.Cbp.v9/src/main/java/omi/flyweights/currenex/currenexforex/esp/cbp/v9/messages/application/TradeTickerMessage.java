package omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application;

import omi.flyweights.currenex.currenexforex.esp.cbp.v9.enums.TickerType;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Codec;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Flyweight;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Message;

/**
 * Represents the TradeTickerMessage message from the Esp protocol.
 *
 * <p>
 * A MP can subscribe to TradeTicker messages by setting SubscribeToTicker=0 in the SubscriptionRequest message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeTickerMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Ticker Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 0;

    /**
     * Where {@link #rate()} starts, from the message's start.
     */
    public static final int RATE_OFFSET = 2;

    /**
     * The decimal places of {@link #rate()}: its raw integer is the value times ten to this power.
     */
    public static final int RATE_DECIMALS = 5;

    /**
     * Where {@link #tickerType()} starts, from the message's start.
     */
    public static final int TICKER_TYPE_OFFSET = 6;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 7;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeTickerMessage() {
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
     * Numeric identifier for currency pair identified by the instrument id
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * Trade execution rate
     *
     * @return the raw integer, the value times ten to the power of RATE_DECIMALS
     */
    public int rate() {
        return Codec.getIntBE(buffer, offset + RATE_OFFSET);
    }

    /**
     * Trade execution rate
     *
     * @return the value, or null when the protocol declares none for {@link #tickerTypeRaw()}
     */
    public TickerType tickerType() {
        return TickerType.get(tickerTypeRaw());
    }

    /**
     * Trade execution rate
     *
     * @return the value as it was sent
     */
    public char tickerTypeRaw() {
        return (char) (buffer.getByte(offset + TICKER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade transaction time in epoch time GMT
     *
     * @return the value
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentIndex=").append(instrumentIndex());
        builder.append(", rate=").append(rate());
        TickerType tickerType = tickerType();
        if (tickerType == null) {
            builder.append(", tickerType=").append(tickerTypeRaw());
        }
        else {
            builder.append(", tickerType=").append(tickerType.name());
        }
        builder.append(", transactTime=").append(transactTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
