package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.groups;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.Side;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Cross Sides Group.
 *
 * <p>
 * noSides
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class CrossSidesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 0;

    /**
     * Where {@link #account()} starts, from the entry's start.
     */
    public static final int ACCOUNT_OFFSET = 2;

    /**
     * Where {@link #enteringFirmOptional()} starts, from the entry's start.
     */
    public static final int ENTERING_FIRM_OPTIONAL_OFFSET = 6;

    /**
     * Where {@link #clOrdId()} starts, from the entry's start.
     */
    public static final int CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #tradingSubAccount()} starts, from the entry's start.
     */
    public static final int TRADING_SUB_ACCOUNT_OFFSET = 18;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public CrossSidesGroupEntry() {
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
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * account
     *
     * @return the value
     */
    public long account() {
        return Codec.getIntLE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * enteringFirm
     *
     * @return the value
     */
    public long enteringFirmOptional() {
        return Codec.getIntLE(buffer, offset + ENTERING_FIRM_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * clOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * tradingSubAccount
     *
     * @return the value
     */
    public long tradingSubAccount() {
        return Codec.getIntLE(buffer, offset + TRADING_SUB_ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        Side side = side();
        if (side == null) {
            builder.append("side=").append(sideRaw());
        }
        else {
            builder.append("side=").append(side.name());
        }
        builder.append(", account=").append(account());
        builder.append(", enteringFirmOptional=").append(enteringFirmOptional());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", tradingSubAccount=").append(tradingSubAccount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
