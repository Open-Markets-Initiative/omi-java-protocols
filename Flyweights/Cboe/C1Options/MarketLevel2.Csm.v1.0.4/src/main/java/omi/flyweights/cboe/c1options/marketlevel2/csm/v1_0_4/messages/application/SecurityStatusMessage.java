package omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.messages.application;

import omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.enums.SecurityTradingStatus;
import omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.types.Codec;
import omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.types.Flyweight;
import omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.types.Message;

/**
 * Represents the SecurityStatusMessage message from the MarketLevel2 protocol.
 *
 * <p>
 * Security Status messages contain the SecurityTradingStatus for a product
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
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #classKey()} starts, from the message's start.
     */
    public static final int CLASS_KEY_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 4;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 8;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 12;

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
     * Product Class key
     *
     * @return the value
     */
    public long classKey() {
        return Codec.getIntBE(buffer, offset + CLASS_KEY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Product key
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Per-product seq number.
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntBE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security Trading Status
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * Security Trading Status
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("classKey=").append(classKey());
        builder.append(", securityId=").append(securityId());
        builder.append(", rptSeq=").append(rptSeq());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
