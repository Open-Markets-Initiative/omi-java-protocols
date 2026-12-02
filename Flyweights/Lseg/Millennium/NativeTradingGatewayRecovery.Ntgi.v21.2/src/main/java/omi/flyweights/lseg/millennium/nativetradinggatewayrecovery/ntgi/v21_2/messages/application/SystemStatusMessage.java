package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.AppId;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.AppStatus;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Message;

/**
 * Represents the SystemStatusMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Indicates service non availability of a partition, disseminated on the recovery and realtime channels.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #appId()} starts, from the message's start.
     */
    public static final int APP_ID_OFFSET = 0;

    /**
     * Where {@link #appStatus()} starts, from the message's start.
     */
    public static final int APP_STATUS_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemStatusMessage() {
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
     * App ID this message relates to.
     *
     * @return the value, or null when the protocol declares none for {@link #appIdRaw()}
     */
    public AppId appId() {
        return AppId.get(appIdRaw());
    }

    /**
     * App ID this message relates to.
     *
     * @return the value as it was sent
     */
    public short appIdRaw() {
        return (short) (buffer.getByte(offset + APP_ID_OFFSET) & 0xFF);
    }

    /**
     * App Status
     *
     * @return the value, or null when the protocol declares none for {@link #appStatusRaw()}
     */
    public AppStatus appStatus() {
        return AppStatus.get(appStatusRaw());
    }

    /**
     * App Status
     *
     * @return the value as it was sent
     */
    public short appStatusRaw() {
        return (short) (buffer.getByte(offset + APP_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        AppId appId = appId();
        if (appId == null) {
            builder.append("appId=").append(appIdRaw());
        }
        else {
            builder.append("appId=").append(appId.name());
        }
        AppStatus appStatus = appStatus();
        if (appStatus == null) {
            builder.append(", appStatus=").append(appStatusRaw());
        }
        else {
            builder.append(", appStatus=").append(appStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
