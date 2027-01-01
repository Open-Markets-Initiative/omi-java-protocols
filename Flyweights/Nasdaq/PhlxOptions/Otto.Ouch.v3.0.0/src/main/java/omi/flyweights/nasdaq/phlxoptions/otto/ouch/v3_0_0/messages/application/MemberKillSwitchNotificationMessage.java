package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.messages.application;

import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.KillAction;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Message;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.TextView;

/**
 * Represents the MemberKillSwitchNotificationMessage message from the Otto protocol.
 *
 * <p>
 * The Member Kill Switch Notification informs of a Member Kill Switch Request issued by this OTTO account, or a Kill Switch Action (User or System initiated) targeting Firm ID(s) associated with this OTTO account.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MemberKillSwitchNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Member Kill Switch Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 8;

    /**
     * Where {@link #clRequestId()} starts, from the message's start.
     */
    public static final int CL_REQUEST_ID_OFFSET = 12;

    /**
     * Where {@link #targetFirmId()} starts, from the message's start.
     */
    public static final int TARGET_FIRM_ID_OFFSET = 28;

    /**
     * Where {@link #killAction()} starts, from the message's start.
     */
    public static final int KILL_ACTION_OFFSET = 32;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clRequestIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView targetFirmIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MemberKillSwitchNotificationMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client identifier of the request. It is echoed back with either Mass Cancel Response or Reject
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clRequestId() {
        return clRequestIdView.wrap(buffer, offset + CL_REQUEST_ID_OFFSET);
    }

    /**
     * Firm ID being targeted by the Kill Switch Request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetFirmId() {
        return targetFirmIdView.wrap(buffer, offset + TARGET_FIRM_ID_OFFSET);
    }

    /**
     * Firm ID being targeted by the Kill Switch Request
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetFirmIdRaw() {
        return (Codec.getIntBE(buffer, offset + TARGET_FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * A=Block Entry of new requests and delete all open orders
     *
     * @return the value, or null when the protocol declares none for {@link #killActionRaw()}
     */
    public KillAction killAction() {
        return KillAction.get(killActionRaw());
    }

    /**
     * A=Block Entry of new requests and delete all open orders
     *
     * @return the value as it was sent
     */
    public char killActionRaw() {
        return (char) (buffer.getByte(offset + KILL_ACTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", firmId=").append(firmId());
        builder.append(", clRequestId=").append(clRequestId());
        builder.append(", targetFirmId=").append(targetFirmId());
        KillAction killAction = killAction();
        if (killAction == null) {
            builder.append(", killAction=").append(killActionRaw());
        }
        else {
            builder.append(", killAction=").append(killAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
