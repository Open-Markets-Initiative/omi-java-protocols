package omi.flyweights.lme.lmeselect.drsignal.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.drsignal.lmesource.v4_18.enums.DrStatus;
import omi.flyweights.lme.lmeselect.drsignal.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.drsignal.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.drsignal.lmesource.v4_18.types.Message;

/**
 * Represents the DisasterRecoverySignalMessage message from the DrSignal protocol.
 *
 * <p>
 * Sent on a dedicated multicast channel whenever a site failover is triggered intraday, periodically within the heartbeat interval until the end of the business day. DRStatus 1 indicates the DR process has been activated, upon which clients should clear all cached market data; DRStatus 2 indicates the failover finished and clients can rebuild from the refresh service.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DisasterRecoverySignalMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Disaster Recovery Signal Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #drStatus()} starts, from the message's start.
     */
    public static final int DR_STATUS_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DisasterRecoverySignalMessage() {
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
     * Status during site failover.
     *
     * @return the value, or null when the protocol declares none for {@link #drStatusRaw()}
     */
    public DrStatus drStatus() {
        return DrStatus.get(drStatusRaw());
    }

    /**
     * Status during site failover.
     *
     * @return the value as it was sent
     */
    public long drStatusRaw() {
        return Codec.getIntLE(buffer, offset + DR_STATUS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        DrStatus drStatus = drStatus();
        if (drStatus == null) {
            builder.append("drStatus=").append(drStatusRaw());
        }
        else {
            builder.append("drStatus=").append(drStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
