package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application;

import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.PlatformId;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.PlatformState;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Codec;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Message;

/**
 * Represents the PlatformStateInfoMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent by the trading gateway after logon and whenever a platform changes state, so the order management system can control when it submits orders.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PlatformStateInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Platform State Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #platformId()} starts, from the message's start.
     */
    public static final int PLATFORM_ID_OFFSET = 0;

    /**
     * Where {@link #platformState()} starts, from the message's start.
     */
    public static final int PLATFORM_STATE_OFFSET = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PlatformStateInfoMessage() {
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
     * Platform number
     *
     * @return the value, or null when the protocol declares none for {@link #platformIdRaw()}
     */
    public PlatformId platformId() {
        return PlatformId.get(platformIdRaw());
    }

    /**
     * Platform number
     *
     * @return the value as it was sent
     */
    public int platformIdRaw() {
        return Codec.getShortBE(buffer, offset + PLATFORM_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Platform state
     *
     * @return the value, or null when the protocol declares none for {@link #platformStateRaw()}
     */
    public PlatformState platformState() {
        return PlatformState.get(platformStateRaw());
    }

    /**
     * Platform state
     *
     * @return the value as it was sent
     */
    public int platformStateRaw() {
        return Codec.getShortBE(buffer, offset + PLATFORM_STATE_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        PlatformId platformId = platformId();
        if (platformId == null) {
            builder.append("platformId=").append(platformIdRaw());
        }
        else {
            builder.append("platformId=").append(platformId.name());
        }
        PlatformState platformState = platformState();
        if (platformState == null) {
            builder.append(", platformState=").append(platformStateRaw());
        }
        else {
            builder.append(", platformState=").append(platformState.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
