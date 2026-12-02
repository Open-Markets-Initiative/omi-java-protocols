package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.enums.TradingStatus;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Message;

/**
 * Represents the InstrumentStatusUpdateMessage message from the MarketDataApi protocol.
 *
 * <p>
 * InstrumentStatusUpdateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentStatusUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Status Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentStatusUpdateMessage() {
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
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * tradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * tradingStatus
     *
     * @return the value as it was sent
     */
    public byte tradingStatusRaw() {
        return buffer.getByte(offset + TRADING_STATUS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
