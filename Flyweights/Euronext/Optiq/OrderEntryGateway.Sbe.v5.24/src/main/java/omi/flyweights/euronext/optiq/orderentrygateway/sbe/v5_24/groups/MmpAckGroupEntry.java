package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.enums.BreachAction;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.enums.ProtectionTypeOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Mmp Ack Group.
 *
 * <p>
 * MMPSection2
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MmpAckGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #protectionTypeOptional()} starts, from the entry's start.
     */
    public static final int PROTECTION_TYPE_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #protectionThreshold()} starts, from the entry's start.
     */
    public static final int PROTECTION_THRESHOLD_OFFSET = 1;

    /**
     * Where {@link #breachAction()} starts, from the entry's start.
     */
    public static final int BREACH_ACTION_OFFSET = 9;

    /**
     * Where {@link #currentMmpPosition()} starts, from the entry's start.
     */
    public static final int CURRENT_MMP_POSITION_OFFSET = 10;

    /**
     * Where {@link #breachStatus()} starts, from the entry's start.
     */
    public static final int BREACH_STATUS_OFFSET = 18;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MmpAckGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * protectionType
     *
     * @return the value, or null when the protocol declares none for {@link #protectionTypeOptionalRaw()}
     */
    public ProtectionTypeOptional protectionTypeOptional() {
        return ProtectionTypeOptional.get(protectionTypeOptionalRaw());
    }

    /**
     * protectionType
     *
     * @return the value as it was sent
     */
    public short protectionTypeOptionalRaw() {
        return (short) (buffer.getByte(offset + PROTECTION_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * protectionThreshold
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long protectionThreshold() {
        return Codec.getLongLE(buffer, offset + PROTECTION_THRESHOLD_OFFSET);
    }

    /**
     * breachAction
     *
     * @return the value, or null when the protocol declares none for {@link #breachActionRaw()}
     */
    public BreachAction breachAction() {
        return BreachAction.get(breachActionRaw());
    }

    /**
     * breachAction
     *
     * @return the value as it was sent
     */
    public short breachActionRaw() {
        return (short) (buffer.getByte(offset + BREACH_ACTION_OFFSET) & 0xFF);
    }

    /**
     * currentMMPPosition
     *
     * @return the value
     */
    public long currentMmpPosition() {
        return Codec.getLongLE(buffer, offset + CURRENT_MMP_POSITION_OFFSET);
    }

    /**
     * breachStatus
     *
     * @return the value
     */
    public short breachStatus() {
        return (short) (buffer.getByte(offset + BREACH_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        ProtectionTypeOptional protectionTypeOptional = protectionTypeOptional();
        if (protectionTypeOptional == null) {
            builder.append("protectionTypeOptional=").append(protectionTypeOptionalRaw());
        }
        else {
            builder.append("protectionTypeOptional=").append(protectionTypeOptional.name());
        }
        builder.append(", protectionThreshold=").append(Long.toUnsignedString(protectionThreshold()));
        BreachAction breachAction = breachAction();
        if (breachAction == null) {
            builder.append(", breachAction=").append(breachActionRaw());
        }
        else {
            builder.append(", breachAction=").append(breachAction.name());
        }
        builder.append(", currentMmpPosition=").append(currentMmpPosition());
        builder.append(", breachStatus=").append(breachStatus());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
