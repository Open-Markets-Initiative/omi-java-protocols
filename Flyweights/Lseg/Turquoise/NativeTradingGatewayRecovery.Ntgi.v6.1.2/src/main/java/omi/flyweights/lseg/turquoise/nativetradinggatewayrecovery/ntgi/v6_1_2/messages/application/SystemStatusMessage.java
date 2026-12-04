package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.AppId;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.AppStatus;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Message;

/**
 * Represents the SystemStatusMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Sent to All Native Recovery Channel Participants on the event of Order Cache Outage.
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
     * Partition ID.
     *
     * @return the value, or null when the protocol declares none for {@link #appIdRaw()}
     */
    public AppId appId() {
        return AppId.get(appIdRaw());
    }

    /**
     * Partition ID.
     *
     * @return the value as it was sent
     */
    public byte appIdRaw() {
        return buffer.getByte(offset + APP_ID_OFFSET);
    }

    /**
     * Availability of the recovery service for the partition.
     *
     * @return the value, or null when the protocol declares none for {@link #appStatusRaw()}
     */
    public AppStatus appStatus() {
        return AppStatus.get(appStatusRaw());
    }

    /**
     * Availability of the recovery service for the partition.
     *
     * @return the value as it was sent
     */
    public byte appStatusRaw() {
        return buffer.getByte(offset + APP_STATUS_OFFSET);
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
