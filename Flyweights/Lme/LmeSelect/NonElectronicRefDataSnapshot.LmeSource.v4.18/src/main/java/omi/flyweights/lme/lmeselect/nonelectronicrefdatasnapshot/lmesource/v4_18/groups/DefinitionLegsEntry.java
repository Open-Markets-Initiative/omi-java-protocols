package omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.groups;

import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.enums.LegBuySell;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Definition Legs.
 *
 * <p>
 * One strategy leg record of a tradable instrument definition, counted by RecordCount rather than by StrategyLegCount: the specification's length formula gives the repeat as the value of Record Count, StrategyLegCount being the number of legs the whole strategy has
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class DefinitionLegsEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #legNumber()} starts, from the entry's start.
     */
    public static final int LEG_NUMBER_OFFSET = 0;

    /**
     * Where {@link #legBuySell()} starts, from the entry's start.
     */
    public static final int LEG_BUY_SELL_OFFSET = 4;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 5;

    /**
     * The decimal places of {@link #legRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_RATIO_DECIMALS = 3;

    /**
     * Where {@link #legDeltaHedgePrice()} starts, from the entry's start.
     */
    public static final int LEG_DELTA_HEDGE_PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #legDeltaHedgePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_DELTA_HEDGE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #legTradableInstrumentId()} starts, from the entry's start.
     */
    public static final int LEG_TRADABLE_INSTRUMENT_ID_OFFSET = 21;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public DefinitionLegsEntry() {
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
     * An identifier for each leg in the strategy, starting from one and incrementing by one for each leg.
     *
     * @return the value
     */
    public long legNumber() {
        return Codec.getIntLE(buffer, offset + LEG_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg direction.
     *
     * @return the value, or null when the protocol declares none for {@link #legBuySellRaw()}
     */
    public LegBuySell legBuySell() {
        return LegBuySell.get(legBuySellRaw());
    }

    /**
     * Leg direction.
     *
     * @return the value as it was sent
     */
    public char legBuySellRaw() {
        return (char) (buffer.getByte(offset + LEG_BUY_SELL_OFFSET) & 0xFF);
    }

    /**
     * Leg ratio of the strategy leg, in implicit three decimal place format. Where the strategy type code is nine it represents the delta value for each delta hedge leg.
     *
     * @return the raw integer, the value times ten to the power of LEG_RATIO_DECIMALS
     */
    public long legRatio() {
        return Codec.getLongLE(buffer, offset + LEG_RATIO_OFFSET);
    }

    /**
     * Underlying price for a futures leg in a delta hedge custom strategy, null otherwise. Implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of LEG_DELTA_HEDGE_PRICE_DECIMALS
     */
    public long legDeltaHedgePrice() {
        return Codec.getLongLE(buffer, offset + LEG_DELTA_HEDGE_PRICE_OFFSET);
    }

    /**
     * TradableInstrumentID of the strategy leg.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long legTradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + LEG_TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legNumber=").append(legNumber());
        LegBuySell legBuySell = legBuySell();
        if (legBuySell == null) {
            builder.append(", legBuySell=").append(legBuySellRaw());
        }
        else {
            builder.append(", legBuySell=").append(legBuySell.name());
        }
        builder.append(", legRatio=").append(Long.toUnsignedString(legRatio()));
        builder.append(", legDeltaHedgePrice=").append(legDeltaHedgePrice());
        builder.append(", legTradableInstrumentId=").append(Long.toUnsignedString(legTradableInstrumentId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
