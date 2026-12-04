package omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_44.messages.application;

import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_44.enums.TrdCancelFlag;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_44.enums.TrdType;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_44.types.Codec;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_44.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_44.types.Message;

/**
 * Represents the TradeTickerMessage message from the StandardRetrans protocol.
 *
 * <p>
 * The Trade Ticker is an aggregation of several trades into one message, combining quantities of subsequent trades made on a given instrument at a given fixed price.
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
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #tickerId()} starts, from the message's start.
     */
    public static final int TICKER_ID_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 3;

    /**
     * Where {@link #aggregateQuantity()} starts, from the message's start.
     */
    public static final int AGGREGATE_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 20;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 28;

    /**
     * Where {@link #trdCancelFlag()} starts, from the message's start.
     */
    public static final int TRD_CANCEL_FLAG_OFFSET = 30;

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
     * Uniquely identifies a security available for trading.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier per security for each trade ticker generated. Starting from 1, incrementing by 1.
     *
     * @return the value
     */
    public long tickerId() {
        return Codec.getIntLE(buffer, offset + TICKER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * IEP. 3 implied decimal places. Value is 0 if IEP is not available.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * IEV.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long aggregateQuantity() {
        return Codec.getLongLE(buffer, offset + AGGREGATE_QUANTITY_OFFSET);
    }

    /**
     * Time of trade. Nanoseconds since Unix epoch UTC. Precision to microsecond. Not applicable when TrdCancelFlag=Y.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTime() {
        return Codec.getLongLE(buffer, offset + TRADE_TIME_OFFSET);
    }

    /**
     * Public trade type. Not applicable when TrdCancelFlag=Y.
     *
     * @return the value, or null when the protocol declares none for {@link #trdTypeRaw()}
     */
    public TrdType trdType() {
        return TrdType.get(trdTypeRaw());
    }

    /**
     * Public trade type. Not applicable when TrdCancelFlag=Y.
     *
     * @return the value as it was sent
     */
    public short trdTypeRaw() {
        return Codec.getShortLE(buffer, offset + TRD_TYPE_OFFSET);
    }

    /**
     * Indicates that a trade covered in the original Trade Ticker has been cancelled.
     *
     * @return the value, or null when the protocol declares none for {@link #trdCancelFlagRaw()}
     */
    public TrdCancelFlag trdCancelFlag() {
        return TrdCancelFlag.get(trdCancelFlagRaw());
    }

    /**
     * Indicates that a trade covered in the original Trade Ticker has been cancelled.
     *
     * @return the value as it was sent
     */
    public char trdCancelFlagRaw() {
        return (char) (buffer.getByte(offset + TRD_CANCEL_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", tickerId=").append(tickerId());
        builder.append(", price=").append(price());
        builder.append(", aggregateQuantity=").append(Long.toUnsignedString(aggregateQuantity()));
        builder.append(", tradeTime=").append(tradeTime());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        TrdCancelFlag trdCancelFlag = trdCancelFlag();
        if (trdCancelFlag == null) {
            builder.append(", trdCancelFlag=").append(trdCancelFlagRaw());
        }
        else {
            builder.append(", trdCancelFlag=").append(trdCancelFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
