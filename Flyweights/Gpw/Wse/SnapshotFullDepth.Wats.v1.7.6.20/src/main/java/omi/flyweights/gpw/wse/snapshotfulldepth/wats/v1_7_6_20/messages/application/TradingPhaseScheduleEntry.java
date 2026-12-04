package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.TradingPhaseType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the TradingPhaseScheduleEntry message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Trading phase definition
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingPhaseScheduleEntry extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Phase Schedule Entry";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #tradingScheduleId()} starts, from the message's start.
     */
    public static final int TRADING_SCHEDULE_ID_OFFSET = 0;

    /**
     * Where {@link #tradingPhaseId()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_ID_OFFSET = 4;

    /**
     * Where {@link #tradingPhaseSettlementCycle()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_SETTLEMENT_CYCLE_OFFSET = 8;

    /**
     * Where {@link #tradingPhaseMaxBlockSettlementCycle()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_MAX_BLOCK_SETTLEMENT_CYCLE_OFFSET = 9;

    /**
     * Where {@link #staticCollarVolatilityAuctionId()} starts, from the message's start.
     */
    public static final int STATIC_COLLAR_VOLATILITY_AUCTION_ID_OFFSET = 10;

    /**
     * Where {@link #dynamicCollarVolatilityAuctionId()} starts, from the message's start.
     */
    public static final int DYNAMIC_COLLAR_VOLATILITY_AUCTION_ID_OFFSET = 14;

    /**
     * Where {@link #tradingPhaseStartTime()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_START_TIME_OFFSET = 18;

    /**
     * Where {@link #tradingPhaseType()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_TYPE_OFFSET = 26;

    /**
     * Where {@link #uncrossing()} starts, from the message's start.
     */
    public static final int UNCROSSING_OFFSET = 27;

    /**
     * Where {@link #extStaticCollarVolatilityAuctionId()} starts, from the message's start.
     */
    public static final int EXT_STATIC_COLLAR_VOLATILITY_AUCTION_ID_OFFSET = 28;

    /**
     * Where {@link #extDynamicCollarVolatilityAuctionId()} starts, from the message's start.
     */
    public static final int EXT_DYNAMIC_COLLAR_VOLATILITY_AUCTION_ID_OFFSET = 32;

    /**
     * Where {@link #clatId()} starts, from the message's start.
     */
    public static final int CLAT_ID_OFFSET = 36;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingPhaseScheduleEntry() {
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
     * Trading schedule ID
     *
     * @return the value
     */
    public long tradingScheduleId() {
        return Codec.getIntLE(buffer, offset + TRADING_SCHEDULE_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Settlement cycle for transactions made during a continuous phase
     *
     * @return the value
     */
    public short tradingPhaseSettlementCycle() {
        return (short) (buffer.getByte(offset + TRADING_PHASE_SETTLEMENT_CYCLE_OFFSET) & 0xFF);
    }

    /**
     * Max settlement cycle for block transactions
     *
     * @return the value
     */
    public short tradingPhaseMaxBlockSettlementCycle() {
        return (short) (buffer.getByte(offset + TRADING_PHASE_MAX_BLOCK_SETTLEMENT_CYCLE_OFFSET) & 0xFF);
    }

    /**
     * Static collar volatility auction ID
     *
     * @return the value
     */
    public long staticCollarVolatilityAuctionId() {
        return Codec.getIntLE(buffer, offset + STATIC_COLLAR_VOLATILITY_AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Dynamic collar volatility auction ID
     *
     * @return the value
     */
    public long dynamicCollarVolatilityAuctionId() {
        return Codec.getIntLE(buffer, offset + DYNAMIC_COLLAR_VOLATILITY_AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading phase start time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradingPhaseStartTime() {
        return Codec.getLongLE(buffer, offset + TRADING_PHASE_START_TIME_OFFSET);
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
     * True if the phase includes an uncrossing
     *
     * @return the value
     */
    public short uncrossing() {
        return (short) (buffer.getByte(offset + UNCROSSING_OFFSET) & 0xFF);
    }

    /**
     * ID of Static Collar Volatility Auction
     *
     * @return the value
     */
    public long extStaticCollarVolatilityAuctionId() {
        return Codec.getIntLE(buffer, offset + EXT_STATIC_COLLAR_VOLATILITY_AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of Dynamic Collar Volatility Auction
     *
     * @return the value
     */
    public long extDynamicCollarVolatilityAuctionId() {
        return Codec.getIntLE(buffer, offset + EXT_DYNAMIC_COLLAR_VOLATILITY_AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of last auction phase
     *
     * @return the value
     */
    public long clatId() {
        return Codec.getIntLE(buffer, offset + CLAT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingScheduleId=").append(tradingScheduleId());
        builder.append(", tradingPhaseId=").append(tradingPhaseId());
        builder.append(", tradingPhaseSettlementCycle=").append(tradingPhaseSettlementCycle());
        builder.append(", tradingPhaseMaxBlockSettlementCycle=").append(tradingPhaseMaxBlockSettlementCycle());
        builder.append(", staticCollarVolatilityAuctionId=").append(staticCollarVolatilityAuctionId());
        builder.append(", dynamicCollarVolatilityAuctionId=").append(dynamicCollarVolatilityAuctionId());
        builder.append(", tradingPhaseStartTime=").append(tradingPhaseStartTime());
        TradingPhaseType tradingPhaseType = tradingPhaseType();
        if (tradingPhaseType == null) {
            builder.append(", tradingPhaseType=").append(tradingPhaseTypeRaw());
        }
        else {
            builder.append(", tradingPhaseType=").append(tradingPhaseType.name());
        }
        builder.append(", uncrossing=").append(uncrossing());
        builder.append(", extStaticCollarVolatilityAuctionId=").append(extStaticCollarVolatilityAuctionId());
        builder.append(", extDynamicCollarVolatilityAuctionId=").append(extDynamicCollarVolatilityAuctionId());
        builder.append(", clatId=").append(clatId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
