package omi.flyweights.eurex.t7.edci.fbe.v13_1.groups;

import omi.flyweights.eurex.t7.edci.fbe.v13_1.enums.ExecType;
import omi.flyweights.eurex.t7.edci.fbe.v13_1.enums.OrdStatus;
import omi.flyweights.eurex.t7.edci.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v13_1.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Affected Ord Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class AffectedOrdGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * Where {@link #affectedOrderId()} starts, from the entry's start.
     */
    public static final int AFFECTED_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #affectedClOrdId()} starts, from the entry's start.
     */
    public static final int AFFECTED_CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #affectedOrigClOrdId()} starts, from the entry's start.
     */
    public static final int AFFECTED_ORIG_CL_ORD_ID_OFFSET = 16;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #partyIdSessionId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SESSION_ID_OFFSET = 32;

    /**
     * Where {@link #partyIdExecutingTrader()} starts, from the entry's start.
     */
    public static final int PARTY_ID_EXECUTING_TRADER_OFFSET = 36;

    /**
     * Where {@link #ordStatus()} starts, from the entry's start.
     */
    public static final int ORD_STATUS_OFFSET = 40;

    /**
     * Where {@link #execType()} starts, from the entry's start.
     */
    public static final int EXEC_TYPE_OFFSET = 41;

    /**
     * Where {@link #affectedFixClOrdId()} starts, from the entry's start.
     */
    public static final int AFFECTED_FIX_CL_ORD_ID_OFFSET = 42;

    /**
     * Where {@link #affectedFixOrigClOrdId()} starts, from the entry's start.
     */
    public static final int AFFECTED_FIX_ORIG_CL_ORD_ID_OFFSET = 62;

    private final TextView affectedFixClOrdIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView affectedFixOrigClOrdIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public AffectedOrdGrpCompEntry() {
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
     * Affected Order Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long affectedOrderId() {
        return Codec.getLongLE(buffer, offset + AFFECTED_ORDER_ID_OFFSET);
    }

    /**
     * Affected Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long affectedClOrdId() {
        return Codec.getLongLE(buffer, offset + AFFECTED_CL_ORD_ID_OFFSET);
    }

    /**
     * Affected Orig Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long affectedOrigClOrdId() {
        return Codec.getLongLE(buffer, offset + AFFECTED_ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Party Id Session Id
     *
     * @return the value
     */
    public long partyIdSessionId() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Executing Trader
     *
     * @return the value
     */
    public long partyIdExecutingTrader() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ord Status
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * Ord Status
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Exec Type
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * Exec Type
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Affected Fix Cl Ord Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView affectedFixClOrdId() {
        return affectedFixClOrdIdView.wrap(buffer, offset + AFFECTED_FIX_CL_ORD_ID_OFFSET);
    }

    /**
     * Affected Fix Orig Cl Ord Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView affectedFixOrigClOrdId() {
        return affectedFixOrigClOrdIdView.wrap(buffer, offset + AFFECTED_FIX_ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("affectedOrderId=").append(Long.toUnsignedString(affectedOrderId()));
        builder.append(", affectedClOrdId=").append(Long.toUnsignedString(affectedClOrdId()));
        builder.append(", affectedOrigClOrdId=").append(Long.toUnsignedString(affectedOrigClOrdId()));
        builder.append(", securityId=").append(securityId());
        builder.append(", partyIdSessionId=").append(partyIdSessionId());
        builder.append(", partyIdExecutingTrader=").append(partyIdExecutingTrader());
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        builder.append(", affectedFixClOrdId=").append(affectedFixClOrdId());
        builder.append(", affectedFixOrigClOrdId=").append(affectedFixOrigClOrdId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
