package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.Status;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.TradingPhaseType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the InstrumentStatusChange message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Start of a new trading phase
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentStatusChange extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Status Change";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #tradingPhaseId()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_ID_OFFSET = 4;

    /**
     * Where {@link #tradingPhaseType()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_TYPE_OFFSET = 8;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 9;

    /**
     * Where {@link #stressedMarket()} starts, from the message's start.
     */
    public static final int STRESSED_MARKET_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentStatusChange() {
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
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading phase ID
     *
     * @return the value
     */
    public long tradingPhaseId() {
        return Codec.getIntLE(buffer, offset + TRADING_PHASE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of matching algorithm
     *
     * @return the value, or null when the protocol declares none for {@link #tradingPhaseTypeRaw()}
     */
    public TradingPhaseType tradingPhaseType() {
        return TradingPhaseType.get(tradingPhaseTypeRaw());
    }

    /**
     * Type of matching algorithm
     *
     * @return the value as it was sent
     */
    public short tradingPhaseTypeRaw() {
        return (short) (buffer.getByte(offset + TRADING_PHASE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument status
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Instrument status
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return (short) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    /**
     * Stressed market conditions is called for when instrument experience high and short term intraday volatility
     *
     * @return the value
     */
    public short stressedMarket() {
        return (short) (buffer.getByte(offset + STRESSED_MARKET_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", tradingPhaseId=").append(tradingPhaseId());
        TradingPhaseType tradingPhaseType = tradingPhaseType();
        if (tradingPhaseType == null) {
            builder.append(", tradingPhaseType=").append(tradingPhaseTypeRaw());
        }
        else {
            builder.append(", tradingPhaseType=").append(tradingPhaseType.name());
        }
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        builder.append(", stressedMarket=").append(stressedMarket());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
