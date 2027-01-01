package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.RejReason;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Message;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.TextView;

/**
 * Represents the MassCancelClearLockoutRejectMessage message from the Memo protocol.
 *
 * <p>
 * MassCancelClearLockoutRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelClearLockoutRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Clear Lockout Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 0;

    /**
     * Where {@link #underlier()} starts, from the message's start.
     */
    public static final int UNDERLIER_OFFSET = 20;

    /**
     * Where {@link #lockoutId()} starts, from the message's start.
     */
    public static final int LOCKOUT_ID_OFFSET = 26;

    /**
     * Where {@link #rejReason()} starts, from the message's start.
     */
    public static final int REJ_REASON_OFFSET = 34;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 36;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView underlierView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelClearLockoutRejectMessage() {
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
     * Unique identifier of the order as assigned by the client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * The Underlying symbol on which to cancel orders. If UnderlyingOrSeries is set to CancelAllOnSeries, cancels will be limited in scope for the OptionsSecurityID provided on this message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlier() {
        return underlierView.wrap(buffer, offset + UNDERLIER_OFFSET);
    }

    /**
     * The Underlying symbol on which to cancel orders. If UnderlyingOrSeries is set to CancelAllOnSeries, cancels will be limited in scope for the OptionsSecurityID provided on this message.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlierRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLIER_OFFSET);
    }

    /**
     * The LockoutID of a previous lockout, returned in a PendingMassCancel message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lockoutId() {
        return Codec.getLongBE(buffer, offset + LOCKOUT_ID_OFFSET);
    }

    /**
     * Code to identify reason for cancel rejection.
     *
     * @return the value, or null when the protocol declares none for {@link #rejReasonRaw()}
     */
    public RejReason rejReason() {
        return RejReason.get(rejReasonRaw());
    }

    /**
     * Code to identify reason for cancel rejection.
     *
     * @return the value as it was sent
     */
    public int rejReasonRaw() {
        return Codec.getShortBE(buffer, offset + REJ_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clordid=").append(clordid());
        builder.append(", underlier=").append(underlier());
        builder.append(", lockoutId=").append(Long.toUnsignedString(lockoutId()));
        RejReason rejReason = rejReason();
        if (rejReason == null) {
            builder.append(", rejReason=").append(rejReasonRaw());
        }
        else {
            builder.append(", rejReason=").append(rejReason.name());
        }
        builder.append(", sendingTime=").append(sendingTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
