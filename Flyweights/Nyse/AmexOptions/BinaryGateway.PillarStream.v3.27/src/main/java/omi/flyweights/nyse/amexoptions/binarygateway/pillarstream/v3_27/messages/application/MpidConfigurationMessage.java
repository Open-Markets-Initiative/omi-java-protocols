package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.MpidStatus;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.TextView;

/**
 * Represents the MpidConfigurationMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Publishes the current configuration and status of each MPID configured on a gateway session
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MpidConfigurationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mpid Configuration Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 79;

    /**
     * Where {@link #transactTimeTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #mpidStatus()} starts, from the message's start.
     */
    public static final int MPID_STATUS_OFFSET = 8;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 9;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 13;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView usernameView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MpidConfigurationMessage() {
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
     * Exchange application time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_TIMESTAMP_OFFSET);
    }

    /**
     * Status of the MPID
     *
     * @return the value, or null when the protocol declares none for {@link #mpidStatusRaw()}
     */
    public MpidStatus mpidStatus() {
        return MpidStatus.get(mpidStatusRaw());
    }

    /**
     * Status of the MPID
     *
     * @return the value as it was sent
     */
    public short mpidStatusRaw() {
        return (short) (buffer.getByte(offset + MPID_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Gateway session identifier (SenderCompID)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTimeTimestamp=").append(transactTimeTimestamp());
        MpidStatus mpidStatus = mpidStatus();
        if (mpidStatus == null) {
            builder.append(", mpidStatus=").append(mpidStatusRaw());
        }
        else {
            builder.append(", mpidStatus=").append(mpidStatus.name());
        }
        builder.append(", mpid=").append(mpid());
        builder.append(", username=").append(username());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
