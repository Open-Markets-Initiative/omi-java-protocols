package omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application;

import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.enums.TradingPhase;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.enums.TradingStatus;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Codec;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Message;

/**
 * Represents the SecurityStatusMessage message from the RealTime protocol.
 *
 * <p>
 * The Security Status message is published when the trading status of a security changes or when there is a change to the status of the market on AsiaNext to which the security belongs.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 4;

    /**
     * Where {@link #marketFlags()} starts, from the message's start.
     */
    public static final int MARKET_FLAGS_OFFSET = 5;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 6;

    /**
     * Where {@link #tradingPhase()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityStatusMessage() {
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
     * Numeric identifier of the relevant security
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Possible values: 1 = Active, 2 = Halted, 3 = Suspended
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Possible values: 1 = Active, 2 = Halted, 3 = Suspended
     *
     * @return the value as it was sent
     */
    public short tradingStatusRaw() {
        return (short) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Market status flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte marketFlags() {
        return buffer.getByte(offset + MARKET_FLAGS_OFFSET);
    }

    /**
     * 0 = Continuous Trading Closed, 1 = Continuous Trading Open
     *
     * @return bit 0 of {@link #marketFlags()}
     */
    public boolean marketFlagsTrading() {
        return (marketFlags() & 1L) != 0L;
    }

    /**
     * 0 = MaC is Closed, 1 = MaC is Open. Not Applicable to AsiaNext
     *
     * @return bit 1 of {@link #marketFlags()}
     */
    public boolean marketFlagsMacOpen() {
        return ((marketFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * 0 = MaC is not locked down, 1 = MaC is locked down. Not Applicable to AsiaNext
     *
     * @return bit 2 of {@link #marketFlags()}
     */
    public boolean marketFlagsMacRun() {
        return ((marketFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 3 through 7 of {@link #marketFlags()}
     */
    public int marketFlagsUnused() {
        return (int) ((marketFlags() >>> 3) & 0x1FL);
    }

    /**
     * Timestamp of this market data event
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * 1= Continuous trading
     *
     * @return the value, or null when the protocol declares none for {@link #tradingPhaseRaw()}
     */
    public TradingPhase tradingPhase() {
        return TradingPhase.get(tradingPhaseRaw());
    }

    /**
     * 1= Continuous trading
     *
     * @return the value as it was sent
     */
    public short tradingPhaseRaw() {
        return (short) (buffer.getByte(offset + TRADING_PHASE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", marketFlags=").append(marketFlags());
        builder.append(", timestamp=").append(timestamp());
        TradingPhase tradingPhase = tradingPhase();
        if (tradingPhase == null) {
            builder.append(", tradingPhase=").append(tradingPhaseRaw());
        }
        else {
            builder.append(", tradingPhase=").append(tradingPhase.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
