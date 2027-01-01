package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Message;

/**
 * Represents the PollingDataMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>
 * Polling data transmitted at one-minute intervals on every market data feed. Carries Current Time as a heartbeat.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PollingDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Polling Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #currentTime()} starts, from the message's start.
     */
    public static final int CURRENT_TIME_OFFSET = 0;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PollingDataMessage() {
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
     * Current time in HHMM format, transmitted at one-minute intervals.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long currentTime() {
        return Codec.getClock(buffer, offset + CURRENT_TIME_OFFSET, 4, "hhii");
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("currentTime=");
        Codec.appendText(builder, buffer, offset + CURRENT_TIME_OFFSET, 4);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
