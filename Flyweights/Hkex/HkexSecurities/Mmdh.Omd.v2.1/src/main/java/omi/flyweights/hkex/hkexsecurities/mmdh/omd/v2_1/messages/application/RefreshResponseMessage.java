package omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.messages.application;

import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.enums.RefreshStatus;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Message;

/**
 * Represents the RefreshResponseMessage message from the Mmdh protocol.
 *
 * <p>
 * Server acknowledgement of a client Refresh Request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RefreshResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Refresh Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #refreshStatus()} starts, from the message's start.
     */
    public static final int REFRESH_STATUS_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RefreshResponseMessage() {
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
     * Status of the refresh response.
     *
     * @return the value, or null when the protocol declares none for {@link #refreshStatusRaw()}
     */
    public RefreshStatus refreshStatus() {
        return RefreshStatus.get(refreshStatusRaw());
    }

    /**
     * Status of the refresh response.
     *
     * @return the value as it was sent
     */
    public short refreshStatusRaw() {
        return (short) (buffer.getByte(offset + REFRESH_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        RefreshStatus refreshStatus = refreshStatus();
        if (refreshStatus == null) {
            builder.append("refreshStatus=").append(refreshStatusRaw());
        }
        else {
            builder.append("refreshStatus=").append(refreshStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
