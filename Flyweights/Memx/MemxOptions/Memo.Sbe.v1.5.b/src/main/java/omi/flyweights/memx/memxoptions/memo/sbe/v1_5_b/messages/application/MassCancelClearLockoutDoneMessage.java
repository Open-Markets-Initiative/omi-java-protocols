package omi.flyweights.memx.memxoptions.memo.sbe.v1_5_b.messages.application;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_5_b.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_5_b.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_5_b.types.Message;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_5_b.types.TextView;

/**
 * Represents the MassCancelClearLockoutDoneMessage message from the Memo protocol.
 *
 * <p>
 * MassCancelClearLockoutDoneMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelClearLockoutDoneMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Clear Lockout Done Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 0;

    /**
     * Where {@link #lockoutId()} starts, from the message's start.
     */
    public static final int LOCKOUT_ID_OFFSET = 20;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 28;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelClearLockoutDoneMessage() {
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
     * The LockoutID of a previous lockout, returned in a PendingMassCancel message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lockoutId() {
        return Codec.getLongBE(buffer, offset + LOCKOUT_ID_OFFSET);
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
        builder.append(", lockoutId=").append(Long.toUnsignedString(lockoutId()));
        builder.append(", sendingTime=").append(sendingTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
