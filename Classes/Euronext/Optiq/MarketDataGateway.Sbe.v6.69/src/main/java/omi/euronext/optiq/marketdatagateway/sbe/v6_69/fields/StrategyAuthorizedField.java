package omi.euronext.optiq.marketdatagateway.sbe.v6_69.fields;

import java.util.Objects;
import omi.euronext.optiq.marketdatagateway.sbe.v6_69.types.ByteOps;
import omi.euronext.optiq.marketdatagateway.sbe.v6_69.types.Field;
import omi.euronext.optiq.marketdatagateway.sbe.v6_69.types.FieldKind;
import omi.euronext.optiq.marketdatagateway.sbe.v6_69.types.PrintOptions;

/**
 * StrategyAuthorized_set bit set
 *
 * <p>A 8-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class StrategyAuthorizedField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * This field's declared name.
     */
    public static final String NAME = "StrategyAuthorized";

    /**
     * Whether the container is stored least significant byte first.
     *
     * <p>A bitfield container carries an endianness trait only when the model states one; absent that, the bitfield convention of least significant byte first applies.</p>
     */
    public static final boolean LITTLE_ENDIAN = true;

    private long value;

    /**
     * Returns the whole bitfield container. Prefer the named accessors below.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public long value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode
     */
    public void value(long value) {
        this.value = value;
        markSet(true);
    }

    /**
     * JellyRoll
     *
     * @return bit 0 of the container
     */
    public boolean jellyRoll() {
        return (value & 1L) != 0L;
    }

    /**
     * Butterfly
     *
     * @return bit 1 of the container
     */
    public boolean butterfly() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * CallOrPutCabinet
     *
     * @return bit 2 of the container
     */
    public boolean callOrPutCabinet() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * Spread
     *
     * @return bit 3 of the container
     */
    public boolean spread() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * CalendarSpread
     *
     * @return bit 4 of the container
     */
    public boolean calendarSpread() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * DiagonalCalendarSpread
     *
     * @return bit 5 of the container
     */
    public boolean diagonalCalendarSpread() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * Guts
     *
     * @return bit 6 of the container
     */
    public boolean guts() {
        return ((value >>> 6) & 1L) != 0L;
    }

    /**
     * TwoByOneRatioSpread
     *
     * @return bit 7 of the container
     */
    public boolean twoByOneRatioSpread() {
        return ((value >>> 7) & 1L) != 0L;
    }

    /**
     * IronButterfly
     *
     * @return bit 8 of the container
     */
    public boolean ironButterfly() {
        return ((value >>> 8) & 1L) != 0L;
    }

    /**
     * Combo
     *
     * @return bit 9 of the container
     */
    public boolean combo() {
        return ((value >>> 9) & 1L) != 0L;
    }

    /**
     * Strangle
     *
     * @return bit 10 of the container
     */
    public boolean strangle() {
        return ((value >>> 10) & 1L) != 0L;
    }

    /**
     * Ladder
     *
     * @return bit 11 of the container
     */
    public boolean ladder() {
        return ((value >>> 11) & 1L) != 0L;
    }

    /**
     * Strip
     *
     * @return bit 12 of the container
     */
    public boolean strip() {
        return ((value >>> 12) & 1L) != 0L;
    }

    /**
     * StraddleCalendarSpread
     *
     * @return bit 13 of the container
     */
    public boolean straddleCalendarSpread() {
        return ((value >>> 13) & 1L) != 0L;
    }

    /**
     * Pack
     *
     * @return bit 14 of the container
     */
    public boolean pack() {
        return ((value >>> 14) & 1L) != 0L;
    }

    /**
     * DiagonalStraddleCalendarSpread
     *
     * @return bit 15 of the container
     */
    public boolean diagonalStraddleCalendarSpread() {
        return ((value >>> 15) & 1L) != 0L;
    }

    /**
     * SimpleInterCommoditySpread
     *
     * @return bit 16 of the container
     */
    public boolean simpleInterCommoditySpread() {
        return ((value >>> 16) & 1L) != 0L;
    }

    /**
     * ConversionReversal
     *
     * @return bit 17 of the container
     */
    public boolean conversionReversal() {
        return ((value >>> 17) & 1L) != 0L;
    }

    /**
     * Straddle
     *
     * @return bit 18 of the container
     */
    public boolean straddle() {
        return ((value >>> 18) & 1L) != 0L;
    }

    /**
     * VolatilityTrade
     *
     * @return bit 19 of the container
     */
    public boolean volatilityTrade() {
        return ((value >>> 19) & 1L) != 0L;
    }

    /**
     * Condor
     *
     * @return bit 20 of the container
     */
    public boolean condor() {
        return ((value >>> 20) & 1L) != 0L;
    }

    /**
     * Box
     *
     * @return bit 21 of the container
     */
    public boolean box() {
        return ((value >>> 21) & 1L) != 0L;
    }

    /**
     * Bundle
     *
     * @return bit 22 of the container
     */
    public boolean bundle() {
        return ((value >>> 22) & 1L) != 0L;
    }

    /**
     * ReducedTickSpread
     *
     * @return bit 23 of the container
     */
    public boolean reducedTickSpread() {
        return ((value >>> 23) & 1L) != 0L;
    }

    /**
     * LadderVersusUnderlying
     *
     * @return bit 24 of the container
     */
    public boolean ladderVersusUnderlying() {
        return ((value >>> 24) & 1L) != 0L;
    }

    /**
     * ButterflyVersusUnderlying
     *
     * @return bit 25 of the container
     */
    public boolean butterflyVersusUnderlying() {
        return ((value >>> 25) & 1L) != 0L;
    }

    /**
     * CallSpreadVersusPutVersusUnderlying
     *
     * @return bit 26 of the container
     */
    public boolean callSpreadVersusPutVersusUnderlying() {
        return ((value >>> 26) & 1L) != 0L;
    }

    /**
     * CallOrPutSpreadVersusUnderlying
     *
     * @return bit 27 of the container
     */
    public boolean callOrPutSpreadVersusUnderlying() {
        return ((value >>> 27) & 1L) != 0L;
    }

    /**
     * CallOrPutCalendarSpreadVersusUnderlying
     *
     * @return bit 28 of the container
     */
    public boolean callOrPutCalendarSpreadVersusUnderlying() {
        return ((value >>> 28) & 1L) != 0L;
    }

    /**
     * CallPutDiagonalCalendarSpreadVersusUnderlying
     *
     * @return bit 29 of the container
     */
    public boolean callPutDiagonalCalendarSpreadVersusUnderlying() {
        return ((value >>> 29) & 1L) != 0L;
    }

    /**
     * GutsVersusUnderlying
     *
     * @return bit 30 of the container
     */
    public boolean gutsVersusUnderlying() {
        return ((value >>> 30) & 1L) != 0L;
    }

    /**
     * TwoByOneCallOrPutRatioSpreadVersusUnderlying
     *
     * @return bit 31 of the container
     */
    public boolean twoByOneCallOrPutRatioSpreadVersusUnderlying() {
        return ((value >>> 31) & 1L) != 0L;
    }

    /**
     * IronButterflyVersusUnderlying
     *
     * @return bit 32 of the container
     */
    public boolean ironButterflyVersusUnderlying() {
        return ((value >>> 32) & 1L) != 0L;
    }

    /**
     * ComboVersusUnderlying
     *
     * @return bit 33 of the container
     */
    public boolean comboVersusUnderlying() {
        return ((value >>> 33) & 1L) != 0L;
    }

    /**
     * StrangleVersusUnderlying
     *
     * @return bit 34 of the container
     */
    public boolean strangleVersusUnderlying() {
        return ((value >>> 34) & 1L) != 0L;
    }

    /**
     * ExchangeForPhysical
     *
     * @return bit 35 of the container
     */
    public boolean exchangeForPhysical() {
        return ((value >>> 35) & 1L) != 0L;
    }

    /**
     * StraddleCalendarSpreadVersusUnderlying
     *
     * @return bit 36 of the container
     */
    public boolean straddleCalendarSpreadVersusUnderlying() {
        return ((value >>> 36) & 1L) != 0L;
    }

    /**
     * PutSpreadVersusCallVersusUnderlying
     *
     * @return bit 37 of the container
     */
    public boolean putSpreadVersusCallVersusUnderlying() {
        return ((value >>> 37) & 1L) != 0L;
    }

    /**
     * DiagonalStraddleCalendarSpreadVersusUnderlying
     *
     * @return bit 38 of the container
     */
    public boolean diagonalStraddleCalendarSpreadVersusUnderlying() {
        return ((value >>> 38) & 1L) != 0L;
    }

    /**
     * Synthetic
     *
     * @return bit 39 of the container
     */
    public boolean synthetic() {
        return ((value >>> 39) & 1L) != 0L;
    }

    /**
     * StraddleVersusUnderlying
     *
     * @return bit 40 of the container
     */
    public boolean straddleVersusUnderlying() {
        return ((value >>> 40) & 1L) != 0L;
    }

    /**
     * CondorVersusUnderlying
     *
     * @return bit 41 of the container
     */
    public boolean condorVersusUnderlying() {
        return ((value >>> 41) & 1L) != 0L;
    }

    /**
     * BuyWrite
     *
     * @return bit 42 of the container
     */
    public boolean buyWrite() {
        return ((value >>> 42) & 1L) != 0L;
    }

    /**
     * IronCondorVersusUnderlying
     *
     * @return bit 43 of the container
     */
    public boolean ironCondorVersusUnderlying() {
        return ((value >>> 43) & 1L) != 0L;
    }

    /**
     * IronCondor
     *
     * @return bit 44 of the container
     */
    public boolean ironCondor() {
        return ((value >>> 44) & 1L) != 0L;
    }

    /**
     * CallSpreadVersusSellAPut
     *
     * @return bit 45 of the container
     */
    public boolean callSpreadVersusSellAPut() {
        return ((value >>> 45) & 1L) != 0L;
    }

    /**
     * PutSpreadVersusSellACall
     *
     * @return bit 46 of the container
     */
    public boolean putSpreadVersusSellACall() {
        return ((value >>> 46) & 1L) != 0L;
    }

    /**
     * PutStraddleVersusSellACallOrAPut
     *
     * @return bit 47 of the container
     */
    public boolean putStraddleVersusSellACallOrAPut() {
        return ((value >>> 47) & 1L) != 0L;
    }

    /**
     * ICSOneSidedCombinationSameExpiry
     *
     * @return bit 48 of the container
     */
    public boolean icsOneSidedCombinationSameExpiry() {
        return ((value >>> 48) & 1L) != 0L;
    }

    /**
     * ICSTwoSidedCombinationSameExpiry
     *
     * @return bit 49 of the container
     */
    public boolean icsTwoSidedCombinationSameExpiry() {
        return ((value >>> 49) & 1L) != 0L;
    }

    /**
     * RatioInterContractSpread
     *
     * @return bit 50 of the container
     */
    public boolean ratioInterContractSpread() {
        return ((value >>> 50) & 1L) != 0L;
    }

    /**
     * CallSpreadVersusPutOrPutSpreadVersusCall
     *
     * @return bit 51 of the container
     */
    public boolean callSpreadVersusPutOrPutSpreadVersusCall() {
        return ((value >>> 51) & 1L) != 0L;
    }

    /**
     * RatioSpreadOption
     *
     * @return bit 52 of the container
     */
    public boolean ratioSpreadOption() {
        return ((value >>> 52) & 1L) != 0L;
    }

    /**
     * 11 reserved bits
     *
     * @return bits 53 through 63 of the container
     */
    public int reserved54To() {
        return (int) ((value >>> 53) & 0x7FFL);
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.BITFIELD;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    @Override
    public boolean parse(byte[] data, int offset) {
        if (offset < 0 || offset + BYTE_LENGTH > data.length) {
            return false;
        }

        this.value = ByteOps.unsigned(data, offset, BYTE_LENGTH, LITTLE_ENDIAN);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.put(data, offset, BYTE_LENGTH, value, LITTLE_ENDIAN);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = 0L;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append("0x").append(Long.toHexString(value));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrategyAuthorizedField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
