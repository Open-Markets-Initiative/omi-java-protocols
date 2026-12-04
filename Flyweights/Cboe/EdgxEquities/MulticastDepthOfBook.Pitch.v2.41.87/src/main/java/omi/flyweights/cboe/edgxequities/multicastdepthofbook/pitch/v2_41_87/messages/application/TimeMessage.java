package omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_87.messages.application;

import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_87.types.Codec;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_87.types.Flyweight;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_87.types.Message;

/**
 * Represents the TimeMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * A Time message is immediately generated and sent when there is a PITCH event for a given clock second. If there is no PITCH event for a given clock second, then no Time message is sent for that second. The Time field is the number of seconds relative to midnight Eastern Time. All subsequent time offset fields for the same unit will use the new Time message value as the base until another Time message is received for the same unit. On C1 Options and BZX/EDGX Equities only, the Time message also includes the Epoch Time field. For C1 Options and BZX/EDGX Equities only, a given trading day may span multiple calendar days. Market data recipients must prepare for a crossing of the midnight ET boundary. At such time, a new Time Reference message will be sent and the Time field in subsequent Time messages will reset to reflect the number of seconds from the most recent midnight ET time.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TimeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Time Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #epochTime()} starts, from the message's start.
     */
    public static final int EPOCH_TIME_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TimeMessage() {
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
     * Number of whole seconds elapsed since the start of the current Eastern Time calendar day, derived by converting the current Eastern wall clock time (HH:MM:SS) to seconds. On Daylight Saving Time transition days, Time reflects wall clock seconds and does not adjust for the UTC offset change. On a DST spring-forward day, values between 7200 and 10799 never appear. On a DST fall-back day, values between 3,600 and 7,199 will appear twice. Recipients requiring unambiguous absolute timestamps should use Epoch Time (where available) or Midnight Reference in the Time Reference message.
     *
     * @return the value
     */
    public long time() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * C1 Options and BZX/EDGX Equities Only. Number of whole seconds since the Epoch (midnight January 1, 1970 UTC).
     *
     * @return the value
     */
    public long epochTime() {
        return Codec.getIntLE(buffer, offset + EPOCH_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", epochTime=").append(epochTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
