package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_28.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_28.enums.LegSideOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_28.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_28.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_28.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Fill Strategy Field Group.
 *
 * <p>
 * StrategyFields
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class FillStrategyFieldGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #legLastPx()} starts, from the entry's start.
     */
    public static final int LEG_LAST_PX_OFFSET = 0;

    /**
     * Where {@link #legLastQty()} starts, from the entry's start.
     */
    public static final int LEG_LAST_QTY_OFFSET = 8;

    /**
     * Where {@link #legInstrumentId()} starts, from the entry's start.
     */
    public static final int LEG_INSTRUMENT_ID_OFFSET = 16;

    /**
     * Where {@link #legSideOptional()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #executionIdOptional()} starts, from the entry's start.
     */
    public static final int EXECUTION_ID_OPTIONAL_OFFSET = 21;

    /**
     * Where {@link #tradeUniqueIdentifier()} starts, from the entry's start.
     */
    public static final int TRADE_UNIQUE_IDENTIFIER_OFFSET = 25;

    private final TextView tradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public FillStrategyFieldGroupEntry() {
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
     * legLastPx
     *
     * @return the value
     */
    public long legLastPx() {
        return Codec.getLongLE(buffer, offset + LEG_LAST_PX_OFFSET);
    }

    /**
     * legLastQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long legLastQty() {
        return Codec.getLongLE(buffer, offset + LEG_LAST_QTY_OFFSET);
    }

    /**
     * legInstrumentID
     *
     * @return the value
     */
    public long legInstrumentId() {
        return Codec.getIntLE(buffer, offset + LEG_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * legSide
     *
     * @return the value, or null when the protocol declares none for {@link #legSideOptionalRaw()}
     */
    public LegSideOptional legSideOptional() {
        return LegSideOptional.get(legSideOptionalRaw());
    }

    /**
     * legSide
     *
     * @return the value as it was sent
     */
    public short legSideOptionalRaw() {
        return (short) (buffer.getByte(offset + LEG_SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * executionID
     *
     * @return the value
     */
    public long executionIdOptional() {
        return Codec.getIntLE(buffer, offset + EXECUTION_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tradeUniqueIdentifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeUniqueIdentifier() {
        return tradeUniqueIdentifierView.wrap(buffer, offset + TRADE_UNIQUE_IDENTIFIER_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legLastPx=").append(legLastPx());
        builder.append(", legLastQty=").append(Long.toUnsignedString(legLastQty()));
        builder.append(", legInstrumentId=").append(legInstrumentId());
        LegSideOptional legSideOptional = legSideOptional();
        if (legSideOptional == null) {
            builder.append(", legSideOptional=").append(legSideOptionalRaw());
        }
        else {
            builder.append(", legSideOptional=").append(legSideOptional.name());
        }
        builder.append(", executionIdOptional=").append(executionIdOptional());
        builder.append(", tradeUniqueIdentifier=").append(tradeUniqueIdentifier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
