package omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.messages.application;

import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.HaltReason;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.SecurityTradingStatus;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.SecurityTradingStatusReason;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Codec;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Flyweight;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Message;

/**
 * Represents the SecurityTradingStatusMessage message from the MemoirTopOfBook protocol.
 *
 * <p>
 * SecurityTradingStatusMessage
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
    public static final int BYTE_LENGTH = 13;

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
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 12;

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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * SecurityTradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * SecurityTradingStatus
     *
     * @return the value as it was sent
     */
    public char securityTradingStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * SecurityTradingStatusReason
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusReasonRaw()}
     */
    public SecurityTradingStatusReason securityTradingStatusReason() {
        return SecurityTradingStatusReason.get(securityTradingStatusReasonRaw());
    }

    /**
     * SecurityTradingStatusReason
     *
     * @return the value as it was sent
     */
    public char securityTradingStatusReasonRaw() {
        return (char) (buffer.getByte(offset + SECURITY_TRADING_STATUS_REASON_OFFSET) & 0xFF);
    }

    /**
     * HaltReason
     *
     * @return the value, or null when the protocol declares none for {@link #haltReasonRaw()}
     */
    public HaltReason haltReason() {
        return HaltReason.get(haltReasonRaw());
    }

    /**
     * HaltReason
     *
     * @return the value as it was sent
     */
    public short haltReasonRaw() {
        return (short) (buffer.getByte(offset + HALT_REASON_OFFSET) & 0xFF);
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
        HaltReason haltReason = haltReason();
        if (haltReason == null) {
            builder.append(", haltReason=").append(haltReasonRaw());
        }
        else {
            builder.append(", haltReason=").append(haltReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
