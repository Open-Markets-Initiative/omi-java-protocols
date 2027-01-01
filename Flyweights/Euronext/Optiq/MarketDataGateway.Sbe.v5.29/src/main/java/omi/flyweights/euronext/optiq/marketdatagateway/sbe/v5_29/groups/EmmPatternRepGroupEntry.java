package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.Anonymous;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.Emm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.InstUnitExp;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.MarketModel;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Emm Pattern Rep Group.
 *
 * <p>
 * EMMPatternRep
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class EmmPatternRepGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #emm()} starts, from the entry's start.
     */
    public static final int EMM_OFFSET = 0;

    /**
     * Where {@link #patternId()} starts, from the entry's start.
     */
    public static final int PATTERN_ID_OFFSET = 1;

    /**
     * Where {@link #tickSizeIndexId()} starts, from the entry's start.
     */
    public static final int TICK_SIZE_INDEX_ID_OFFSET = 3;

    /**
     * Where {@link #marketModel()} starts, from the entry's start.
     */
    public static final int MARKET_MODEL_OFFSET = 5;

    /**
     * Where {@link #lotSizeOptional()} starts, from the entry's start.
     */
    public static final int LOT_SIZE_OPTIONAL_OFFSET = 6;

    /**
     * Where {@link #instUnitExp()} starts, from the entry's start.
     */
    public static final int INST_UNIT_EXP_OFFSET = 14;

    /**
     * Where {@link #anonymous()} starts, from the entry's start.
     */
    public static final int ANONYMOUS_OFFSET = 15;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public EmmPatternRepGroupEntry() {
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
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * patternID
     *
     * @return the value
     */
    public int patternId() {
        return Codec.getShortLE(buffer, offset + PATTERN_ID_OFFSET) & 0xFFFF;
    }

    /**
     * tickSizeIndexID
     *
     * @return the value
     */
    public int tickSizeIndexId() {
        return Codec.getShortLE(buffer, offset + TICK_SIZE_INDEX_ID_OFFSET) & 0xFFFF;
    }

    /**
     * marketModel
     *
     * @return the value, or null when the protocol declares none for {@link #marketModelRaw()}
     */
    public MarketModel marketModel() {
        return MarketModel.get(marketModelRaw());
    }

    /**
     * marketModel
     *
     * @return the value as it was sent
     */
    public short marketModelRaw() {
        return (short) (buffer.getByte(offset + MARKET_MODEL_OFFSET) & 0xFF);
    }

    /**
     * lotSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotSizeOptional() {
        return Codec.getLongLE(buffer, offset + LOT_SIZE_OPTIONAL_OFFSET);
    }

    /**
     * instUnitExp
     *
     * @return the value, or null when the protocol declares none for {@link #instUnitExpRaw()}
     */
    public InstUnitExp instUnitExp() {
        return InstUnitExp.get(instUnitExpRaw());
    }

    /**
     * instUnitExp
     *
     * @return the value as it was sent
     */
    public short instUnitExpRaw() {
        return (short) (buffer.getByte(offset + INST_UNIT_EXP_OFFSET) & 0xFF);
    }

    /**
     * anonymous
     *
     * @return the value, or null when the protocol declares none for {@link #anonymousRaw()}
     */
    public Anonymous anonymous() {
        return Anonymous.get(anonymousRaw());
    }

    /**
     * anonymous
     *
     * @return the value as it was sent
     */
    public short anonymousRaw() {
        return (short) (buffer.getByte(offset + ANONYMOUS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        Emm emm = emm();
        if (emm == null) {
            builder.append("emm=").append(emmRaw());
        }
        else {
            builder.append("emm=").append(emm.name());
        }
        builder.append(", patternId=").append(patternId());
        builder.append(", tickSizeIndexId=").append(tickSizeIndexId());
        MarketModel marketModel = marketModel();
        if (marketModel == null) {
            builder.append(", marketModel=").append(marketModelRaw());
        }
        else {
            builder.append(", marketModel=").append(marketModel.name());
        }
        builder.append(", lotSizeOptional=").append(Long.toUnsignedString(lotSizeOptional()));
        InstUnitExp instUnitExp = instUnitExp();
        if (instUnitExp == null) {
            builder.append(", instUnitExp=").append(instUnitExpRaw());
        }
        else {
            builder.append(", instUnitExp=").append(instUnitExp.name());
        }
        Anonymous anonymous = anonymous();
        if (anonymous == null) {
            builder.append(", anonymous=").append(anonymousRaw());
        }
        else {
            builder.append(", anonymous=").append(anonymous.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
