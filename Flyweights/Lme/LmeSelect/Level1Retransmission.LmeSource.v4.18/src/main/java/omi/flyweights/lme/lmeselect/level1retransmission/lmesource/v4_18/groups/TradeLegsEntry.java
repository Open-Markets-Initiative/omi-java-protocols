package omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.groups;

import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.enums.LegTradeAtReferencePrice;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Trade Legs.
 *
 * <p>
 * One leg record of a strategy trade, counted by RecordCount rather than by StrategyLegCount, which states the total legs of the strategy
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class TradeLegsEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #legPrice()} starts, from the entry's start.
     */
    public static final int LEG_PRICE_OFFSET = 0;

    /**
     * The decimal places of {@link #legPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_DECIMALS = 6;

    /**
     * Where {@link #legVolume()} starts, from the entry's start.
     */
    public static final int LEG_VOLUME_OFFSET = 8;

    /**
     * Where {@link #legMatchId()} starts, from the entry's start.
     */
    public static final int LEG_MATCH_ID_OFFSET = 12;

    /**
     * Where {@link #legTradeAtReferencePrice()} starts, from the entry's start.
     */
    public static final int LEG_TRADE_AT_REFERENCE_PRICE_OFFSET = 20;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public TradeLegsEntry() {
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
     * Price allocated to this leg of the strategy, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_DECIMALS
     */
    public long legPrice() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_OFFSET);
    }

    /**
     * Quantity allocated to this leg of the strategy.
     *
     * @return the value
     */
    public long legVolume() {
        return Codec.getIntLE(buffer, offset + LEG_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg Match ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long legMatchId() {
        return Codec.getLongLE(buffer, offset + LEG_MATCH_ID_OFFSET);
    }

    /**
     * Indicates whether the leg price is differential or substituted.
     *
     * @return the value, or null when the protocol declares none for {@link #legTradeAtReferencePriceRaw()}
     */
    public LegTradeAtReferencePrice legTradeAtReferencePrice() {
        return LegTradeAtReferencePrice.get(legTradeAtReferencePriceRaw());
    }

    /**
     * Indicates whether the leg price is differential or substituted.
     *
     * @return the value as it was sent
     */
    public char legTradeAtReferencePriceRaw() {
        return (char) (buffer.getByte(offset + LEG_TRADE_AT_REFERENCE_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legPrice=").append(legPrice());
        builder.append(", legVolume=").append(legVolume());
        builder.append(", legMatchId=").append(Long.toUnsignedString(legMatchId()));
        LegTradeAtReferencePrice legTradeAtReferencePrice = legTradeAtReferencePrice();
        if (legTradeAtReferencePrice == null) {
            builder.append(", legTradeAtReferencePrice=").append(legTradeAtReferencePriceRaw());
        }
        else {
            builder.append(", legTradeAtReferencePrice=").append(legTradeAtReferencePrice.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
