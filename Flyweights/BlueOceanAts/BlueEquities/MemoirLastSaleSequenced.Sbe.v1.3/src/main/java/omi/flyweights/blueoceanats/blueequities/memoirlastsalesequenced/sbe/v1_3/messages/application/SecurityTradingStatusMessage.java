package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application;

import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.SecurityTradingStatus;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.SecurityTradingStatusReason;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Message;

/**
 * Represents the SecurityTradingStatusMessage message from the MemoirLastSaleSequenced protocol.
 *
 * <p>
 * Current trading status of a security, halted or paused by the listing market over the Sip or by the exchange itself; assume Halted until one is received
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityTradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 10;

    /**
     * Where {@link #securityTradingStatusReason()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_REASON_OFFSET = 11;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityTradingStatusMessage() {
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
     * The timestamp when the event occurred, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * An instrument code uniquely identifying the security from the Instrument Directory
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * The current trading state
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * The current trading state
     *
     * @return the value as it was sent
     */
    public char securityTradingStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The source of the trading status change
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusReasonRaw()}
     */
    public SecurityTradingStatusReason securityTradingStatusReason() {
        return SecurityTradingStatusReason.get(securityTradingStatusReasonRaw());
    }

    /**
     * The source of the trading status change
     *
     * @return the value as it was sent
     */
    public char securityTradingStatusReasonRaw() {
        return (char) (buffer.getByte(offset + SECURITY_TRADING_STATUS_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        SecurityTradingStatusReason securityTradingStatusReason = securityTradingStatusReason();
        if (securityTradingStatusReason == null) {
            builder.append(", securityTradingStatusReason=").append(securityTradingStatusReasonRaw());
        }
        else {
            builder.append(", securityTradingStatusReason=").append(securityTradingStatusReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
