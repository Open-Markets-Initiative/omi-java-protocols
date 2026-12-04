package omi.flyweights.eurex.t7.edci.fbe.v14_1.messages.application;

import omi.flyweights.eurex.t7.edci.fbe.v14_1.groups.SessionsGrpCompEntry;
import omi.flyweights.eurex.t7.edci.fbe.v14_1.groups.SessionsGrpCompList;
import omi.flyweights.eurex.t7.edci.fbe.v14_1.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v14_1.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v14_1.types.Message;

/**
 * Represents the SessionListNotification message from the Edci protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SessionListNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Session List Notification";

    /**
     * The least length of the message in bytes, with no Sessions Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 18;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #noSessions()} starts, from the message's start.
     */
    public static final int NO_SESSIONS_OFFSET = 10;

    /**
     * Where {@link #sessionsGrpComp()} starts, from the message's start.
     */
    public static final int SESSIONS_GRP_COMP_OFFSET = 18;

    private final SessionsGrpCompList sessionsGrpCompList = new SessionsGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SessionListNotification() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Sessions Grp Comp entries as {@link #noSessions()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SESSIONS_GRP_COMP_OFFSET + (long) noSessions() * SessionsGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * No Sessions
     *
     * @return the value
     */
    public int noSessions() {
        return Codec.getShortLE(buffer, offset + NO_SESSIONS_OFFSET) & 0xFFFF;
    }

    /**
     * Sessions Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noSessions()} counts
     */
    public SessionsGrpCompList sessionsGrpComp() {
        return sessionsGrpCompList.wrap(buffer, offset + SESSIONS_GRP_COMP_OFFSET, noSessions());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", noSessions=").append(noSessions());
        builder.append(", sessionsGrpComp=[");
        SessionsGrpCompList entries = sessionsGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
