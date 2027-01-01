package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums.LegPutOrCall;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums.LegSecurityType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums.LegSideOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Wholesale Legs Group.
 *
 * <p>
 * WholesaleLegsRep
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class WholesaleLegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #legSymbolIndex()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #legPrice()} starts, from the entry's start.
     */
    public static final int LEG_PRICE_OFFSET = 4;

    /**
     * Where {@link #bidQuantity()} starts, from the entry's start.
     */
    public static final int BID_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #offerQuantity()} starts, from the entry's start.
     */
    public static final int OFFER_QUANTITY_OFFSET = 20;

    /**
     * Where {@link #legSideOptional()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #legStrikePrice()} starts, from the entry's start.
     */
    public static final int LEG_STRIKE_PRICE_OFFSET = 29;

    /**
     * Where {@link #legRatioOptional()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OPTIONAL_OFFSET = 37;

    /**
     * Where {@link #legPutOrCall()} starts, from the entry's start.
     */
    public static final int LEG_PUT_OR_CALL_OFFSET = 41;

    /**
     * Where {@link #legSecurityType()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_TYPE_OFFSET = 42;

    /**
     * Where {@link #legLastTradingDate()} starts, from the entry's start.
     */
    public static final int LEG_LAST_TRADING_DATE_OFFSET = 43;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public WholesaleLegsGroupEntry() {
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
     * legSymbolIndex
     *
     * @return the value
     */
    public long legSymbolIndex() {
        return Codec.getIntLE(buffer, offset + LEG_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * legPrice
     *
     * @return the value
     */
    public long legPrice() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_OFFSET);
    }

    /**
     * bidQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidQuantity() {
        return Codec.getLongLE(buffer, offset + BID_QUANTITY_OFFSET);
    }

    /**
     * offerQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long offerQuantity() {
        return Codec.getLongLE(buffer, offset + OFFER_QUANTITY_OFFSET);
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
     * legStrikePrice
     *
     * @return the value
     */
    public long legStrikePrice() {
        return Codec.getLongLE(buffer, offset + LEG_STRIKE_PRICE_OFFSET);
    }

    /**
     * legRatio
     *
     * @return the value
     */
    public long legRatioOptional() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * legPutOrCall
     *
     * @return the value, or null when the protocol declares none for {@link #legPutOrCallRaw()}
     */
    public LegPutOrCall legPutOrCall() {
        return LegPutOrCall.get(legPutOrCallRaw());
    }

    /**
     * legPutOrCall
     *
     * @return the value as it was sent
     */
    public short legPutOrCallRaw() {
        return (short) (buffer.getByte(offset + LEG_PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * legSecurityType
     *
     * @return the value, or null when the protocol declares none for {@link #legSecurityTypeRaw()}
     */
    public LegSecurityType legSecurityType() {
        return LegSecurityType.get(legSecurityTypeRaw());
    }

    /**
     * legSecurityType
     *
     * @return the value as it was sent
     */
    public short legSecurityTypeRaw() {
        return (short) (buffer.getByte(offset + LEG_SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * legLastTradingDate
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long legLastTradingDate() {
        return Codec.getClock(buffer, offset + LEG_LAST_TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legSymbolIndex=").append(legSymbolIndex());
        builder.append(", legPrice=").append(legPrice());
        builder.append(", bidQuantity=").append(Long.toUnsignedString(bidQuantity()));
        builder.append(", offerQuantity=").append(Long.toUnsignedString(offerQuantity()));
        LegSideOptional legSideOptional = legSideOptional();
        if (legSideOptional == null) {
            builder.append(", legSideOptional=").append(legSideOptionalRaw());
        }
        else {
            builder.append(", legSideOptional=").append(legSideOptional.name());
        }
        builder.append(", legStrikePrice=").append(legStrikePrice());
        builder.append(", legRatioOptional=").append(legRatioOptional());
        LegPutOrCall legPutOrCall = legPutOrCall();
        if (legPutOrCall == null) {
            builder.append(", legPutOrCall=").append(legPutOrCallRaw());
        }
        else {
            builder.append(", legPutOrCall=").append(legPutOrCall.name());
        }
        LegSecurityType legSecurityType = legSecurityType();
        if (legSecurityType == null) {
            builder.append(", legSecurityType=").append(legSecurityTypeRaw());
        }
        else {
            builder.append(", legSecurityType=").append(legSecurityType.name());
        }
        builder.append(", legLastTradingDate=");
        Codec.appendText(builder, buffer, offset + LEG_LAST_TRADING_DATE_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
