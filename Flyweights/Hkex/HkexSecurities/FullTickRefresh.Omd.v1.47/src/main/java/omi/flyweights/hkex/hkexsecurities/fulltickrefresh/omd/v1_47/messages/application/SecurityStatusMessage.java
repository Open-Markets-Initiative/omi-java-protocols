package omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_47.enums.SuspensionIndicator;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_47.types.Message;

/**
 * Represents the SecurityStatusMessage message from the FullTickRefresh protocol.
 *
 * <p>
 * The Security Status message is generated at the start of the business day if the security is not available for trading, and whenever a security state changes.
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
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #suspensionIndicator()} starts, from the message's start.
     */
    public static final int SUSPENSION_INDICATOR_OFFSET = 4;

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
     * Uniquely identifies a security available for trading. 5 digit security codes with possible values 1 to 99999.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicate whether the security is currently halted/suspended for trading. 'Resume' means the security is now available for trading.
     *
     * @return the value, or null when the protocol declares none for {@link #suspensionIndicatorRaw()}
     */
    public SuspensionIndicator suspensionIndicator() {
        return SuspensionIndicator.get(suspensionIndicatorRaw());
    }

    /**
     * Indicate whether the security is currently halted/suspended for trading. 'Resume' means the security is now available for trading.
     *
     * @return the value as it was sent
     */
    public short suspensionIndicatorRaw() {
        return (short) (buffer.getByte(offset + SUSPENSION_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        SuspensionIndicator suspensionIndicator = suspensionIndicator();
        if (suspensionIndicator == null) {
            builder.append(", suspensionIndicator=").append(suspensionIndicatorRaw());
        }
        else {
            builder.append(", suspensionIndicator=").append(suspensionIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
