package omi.flyweights.memx.memxoptions.memo.sbe.v1_6_b.messages.application;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_6_b.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_6_b.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_6_b.types.Message;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_6_b.types.TextView;

/**
 * Represents the MassCancelClearLockoutRequestMessage message from the Memo protocol.
 *
 * <p>
 * MassCancelClearLockoutRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelClearLockoutRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Clear Lockout Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 8;

    /**
     * Where {@link #lockoutId()} starts, from the message's start.
     */
    public static final int LOCKOUT_ID_OFFSET = 28;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelClearLockoutRequestMessage() {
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
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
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
     * The LockoutID of a previous lockout, returned in a PendingMassCancel message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lockoutId() {
        return Codec.getLongBE(buffer, offset + LOCKOUT_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", clordid=").append(clordid());
        builder.append(", lockoutId=").append(Long.toUnsignedString(lockoutId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
