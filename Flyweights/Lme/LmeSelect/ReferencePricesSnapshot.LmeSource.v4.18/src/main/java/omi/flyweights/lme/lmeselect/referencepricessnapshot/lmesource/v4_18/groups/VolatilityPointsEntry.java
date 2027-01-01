package omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.groups;

import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.enums.Atm;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.enums.SurfaceDomain;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Volatility Points.
 *
 * <p>
 * One point of the reference volatility curve. The specification's length formula names the repeat NumVolatilityRecords, a field no table of this message declares; RecordCount is the count it gives, as the number of reference volatility points in this message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class VolatilityPointsEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #surfaceDomain()} starts, from the entry's start.
     */
    public static final int SURFACE_DOMAIN_OFFSET = 0;

    /**
     * Where {@link #delta()} starts, from the entry's start.
     */
    public static final int DELTA_OFFSET = 1;

    /**
     * The decimal places of {@link #delta()}: its raw integer is the value times ten to this power.
     */
    public static final int DELTA_DECIMALS = 6;

    /**
     * Where {@link #strikePrice()} starts, from the entry's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 9;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #atm()} starts, from the entry's start.
     */
    public static final int ATM_OFFSET = 17;

    /**
     * Where {@link #callVolatility()} starts, from the entry's start.
     */
    public static final int CALL_VOLATILITY_OFFSET = 18;

    /**
     * The decimal places of {@link #callVolatility()}: its raw integer is the value times ten to this power.
     */
    public static final int CALL_VOLATILITY_DECIMALS = 6;

    /**
     * Where {@link #putVolatility()} starts, from the entry's start.
     */
    public static final int PUT_VOLATILITY_OFFSET = 26;

    /**
     * The decimal places of {@link #putVolatility()}: its raw integer is the value times ten to this power.
     */
    public static final int PUT_VOLATILITY_DECIMALS = 6;

    /**
     * Where {@link #callPremium()} starts, from the entry's start.
     */
    public static final int CALL_PREMIUM_OFFSET = 34;

    /**
     * The decimal places of {@link #callPremium()}: its raw integer is the value times ten to this power.
     */
    public static final int CALL_PREMIUM_DECIMALS = 6;

    /**
     * Where {@link #putPremium()} starts, from the entry's start.
     */
    public static final int PUT_PREMIUM_OFFSET = 42;

    /**
     * The decimal places of {@link #putPremium()}: its raw integer is the value times ten to this power.
     */
    public static final int PUT_PREMIUM_DECIMALS = 6;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public VolatilityPointsEntry() {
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
     * Indicates whether the reference volatility was created in Delta or Strike space.
     *
     * @return the value, or null when the protocol declares none for {@link #surfaceDomainRaw()}
     */
    public SurfaceDomain surfaceDomain() {
        return SurfaceDomain.get(surfaceDomainRaw());
    }

    /**
     * Indicates whether the reference volatility was created in Delta or Strike space.
     *
     * @return the value as it was sent
     */
    public char surfaceDomainRaw() {
        return (char) (buffer.getByte(offset + SURFACE_DOMAIN_OFFSET) & 0xFF);
    }

    /**
     * Option delta for the volatility point, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of DELTA_DECIMALS
     */
    public long delta() {
        return Codec.getLongLE(buffer, offset + DELTA_OFFSET);
    }

    /**
     * Strike price for the volatility point, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Identifies the ATM strike, one, or delta point, zero.
     *
     * @return the value, or null when the protocol declares none for {@link #atmRaw()}
     */
    public Atm atm() {
        return Atm.get(atmRaw());
    }

    /**
     * Identifies the ATM strike, one, or delta point, zero.
     *
     * @return the value as it was sent
     */
    public short atmRaw() {
        return (short) (buffer.getByte(offset + ATM_OFFSET) & 0xFF);
    }

    /**
     * Call volatility, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of CALL_VOLATILITY_DECIMALS
     */
    public long callVolatility() {
        return Codec.getLongLE(buffer, offset + CALL_VOLATILITY_OFFSET);
    }

    /**
     * Put volatility, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of PUT_VOLATILITY_DECIMALS
     */
    public long putVolatility() {
        return Codec.getLongLE(buffer, offset + PUT_VOLATILITY_OFFSET);
    }

    /**
     * Call premium, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of CALL_PREMIUM_DECIMALS
     */
    public long callPremium() {
        return Codec.getLongLE(buffer, offset + CALL_PREMIUM_OFFSET);
    }

    /**
     * Put premium, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of PUT_PREMIUM_DECIMALS
     */
    public long putPremium() {
        return Codec.getLongLE(buffer, offset + PUT_PREMIUM_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        SurfaceDomain surfaceDomain = surfaceDomain();
        if (surfaceDomain == null) {
            builder.append("surfaceDomain=").append(surfaceDomainRaw());
        }
        else {
            builder.append("surfaceDomain=").append(surfaceDomain.name());
        }
        builder.append(", delta=").append(delta());
        builder.append(", strikePrice=").append(strikePrice());
        Atm atm = atm();
        if (atm == null) {
            builder.append(", atm=").append(atmRaw());
        }
        else {
            builder.append(", atm=").append(atm.name());
        }
        builder.append(", callVolatility=").append(callVolatility());
        builder.append(", putVolatility=").append(putVolatility());
        builder.append(", callPremium=").append(callPremium());
        builder.append(", putPremium=").append(putPremium());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
