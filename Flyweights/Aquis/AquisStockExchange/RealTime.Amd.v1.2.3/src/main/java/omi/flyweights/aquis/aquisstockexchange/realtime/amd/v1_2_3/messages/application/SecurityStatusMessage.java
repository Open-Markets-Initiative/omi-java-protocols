package omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.messages.application;

import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.enums.TradingStatus;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Codec;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Flyweight;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Message;

/**
 * Represents the SecurityStatusMessage message from the RealTime protocol.
 *
 * <p>
 * The Security Status message is published when the trading status of a security changes or when there is a change to the status of the market on AQSE to which the security belongs.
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
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 2;

    /**
     * Where {@link #marketFlags()} starts, from the message's start.
     */
    public static final int MARKET_FLAGS_OFFSET = 3;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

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
    public int securityId() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Trading status of the security
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Trading status of the security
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
     * Continuous trading open or closed, which also states whether AoD is available
     *
     * @return bit 0 of {@link #marketFlags()}
     */
    public boolean marketFlagsTrading() {
        return (marketFlags() & 1L) != 0L;
    }

    /**
     * Spare
     *
     * @return bits 1 through 2 of {@link #marketFlags()}
     */
    public int marketFlagsUnused2() {
        return (int) ((marketFlags() >>> 1) & 0x3L);
    }

    /**
     * Pre-open or pre-close market phase, read with the trading bit: pre-open when trading is closed, pre-close when it is open
     *
     * @return bit 3 of {@link #marketFlags()}
     */
    public boolean marketFlagsPreOpenClose() {
        return ((marketFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 4 through 7 of {@link #marketFlags()}
     */
    public int marketFlagsUnused4() {
        return (int) ((marketFlags() >>> 4) & 0xFL);
    }

    /**
     * Timestamp of this market data event
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
