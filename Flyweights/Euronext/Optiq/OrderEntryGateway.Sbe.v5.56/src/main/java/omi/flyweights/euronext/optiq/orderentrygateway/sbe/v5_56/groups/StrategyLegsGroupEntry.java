package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.enums.LegPutOrCall;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.enums.LegSecurityType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.enums.LegSide;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Strategy Legs Group.
 *
 * <p>
 * StrategyLegs
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class StrategyLegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #legSymbolIndex()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 4;

    /**
     * Where {@link #legSecurityType()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_TYPE_OFFSET = 8;

    /**
     * Where {@link #legPutOrCall()} starts, from the entry's start.
     */
    public static final int LEG_PUT_OR_CALL_OFFSET = 9;

    /**
     * Where {@link #legPriceOptional()} starts, from the entry's start.
     */
    public static final int LEG_PRICE_OPTIONAL_OFFSET = 10;

    /**
     * Where {@link #legStrikePrice()} starts, from the entry's start.
     */
    public static final int LEG_STRIKE_PRICE_OFFSET = 18;

    /**
     * Where {@link #legLastTradingDate()} starts, from the entry's start.
     */
    public static final int LEG_LAST_TRADING_DATE_OFFSET = 26;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 34;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public StrategyLegsGroupEntry() {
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
     * legRatio
     *
     * @return the value
     */
    public long legRatio() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_OFFSET) & 0xFFFFFFFFL;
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
     * legPrice
     *
     * @return the value
     */
    public long legPriceOptional() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_OPTIONAL_OFFSET);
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
     * legLastTradingDate
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long legLastTradingDate() {
        return Codec.getClock(buffer, offset + LEG_LAST_TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * legSide
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * legSide
     *
     * @return the value as it was sent
     */
    public short legSideRaw() {
        return (short) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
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
        builder.append(", legRatio=").append(legRatio());
        LegSecurityType legSecurityType = legSecurityType();
        if (legSecurityType == null) {
            builder.append(", legSecurityType=").append(legSecurityTypeRaw());
        }
        else {
            builder.append(", legSecurityType=").append(legSecurityType.name());
        }
        LegPutOrCall legPutOrCall = legPutOrCall();
        if (legPutOrCall == null) {
            builder.append(", legPutOrCall=").append(legPutOrCallRaw());
        }
        else {
            builder.append(", legPutOrCall=").append(legPutOrCall.name());
        }
        builder.append(", legPriceOptional=").append(legPriceOptional());
        builder.append(", legStrikePrice=").append(legStrikePrice());
        builder.append(", legLastTradingDate=");
        Codec.appendText(builder, buffer, offset + LEG_LAST_TRADING_DATE_OFFSET, 8);
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
