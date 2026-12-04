package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.messages.application;

import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums.Version;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.types.Message;

/**
 * Represents the WakeUpCallConfirmedMessage message from the ClearingMember protocol.
 *
 * <p>
 * Wake up call confirmed message, sent by the futures commission merchant to Taifex.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WakeUpCallConfirmedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Wake Up Call Confirmed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #version()} starts, from the message's start.
     */
    public static final int VERSION_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WakeUpCallConfirmedMessage() {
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
     * Version, indicating the message version, with 1 denoting the use of the new FLEX message.
     *
     * @return the value, or null when the protocol declares none for {@link #versionRaw()}
     */
    public Version version() {
        return Version.get(versionRaw());
    }

    /**
     * Version, indicating the message version, with 1 denoting the use of the new FLEX message.
     *
     * @return the value as it was sent
     */
    public short versionRaw() {
        return (short) (buffer.getByte(offset + VERSION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        Version version = version();
        if (version == null) {
            builder.append("version=").append(versionRaw());
        }
        else {
            builder.append("version=").append(version.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
