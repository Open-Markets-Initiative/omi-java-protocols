package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_64.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_64.enums.DynamicCollarLogic;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_64.enums.EmmOptional;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_64.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_64.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Contract Emm Properties Group.
 *
 * <p>
 * ContractEMMProperties
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ContractEmmPropertiesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #emmOptional()} starts, from the entry's start.
     */
    public static final int EMM_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #tickSizeIndexId()} starts, from the entry's start.
     */
    public static final int TICK_SIZE_INDEX_ID_OFFSET = 1;

    /**
     * Where {@link #patternId()} starts, from the entry's start.
     */
    public static final int PATTERN_ID_OFFSET = 3;

    /**
     * Where {@link #lotSizeOptional()} starts, from the entry's start.
     */
    public static final int LOT_SIZE_OPTIONAL_OFFSET = 5;

    /**
     * Where {@link #strategyAuthorized()} starts, from the entry's start.
     */
    public static final int STRATEGY_AUTHORIZED_OFFSET = 13;

    /**
     * Where {@link #dynamicCollarLogic()} starts, from the entry's start.
     */
    public static final int DYNAMIC_COLLAR_LOGIC_OFFSET = 21;

    /**
     * Where {@link #collarMaxUnhaltNb()} starts, from the entry's start.
     */
    public static final int COLLAR_MAX_UNHALT_NB_OFFSET = 22;

    /**
     * Where {@link #collarUnhaltDelay()} starts, from the entry's start.
     */
    public static final int COLLAR_UNHALT_DELAY_OFFSET = 23;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ContractEmmPropertiesGroupEntry() {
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
     * @return the value, or null when the protocol declares none for {@link #emmOptionalRaw()}
     */
    public EmmOptional emmOptional() {
        return EmmOptional.get(emmOptionalRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmOptionalRaw() {
        return (short) (buffer.getByte(offset + EMM_OPTIONAL_OFFSET) & 0xFF);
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
     * patternID
     *
     * @return the value
     */
    public int patternId() {
        return Codec.getShortLE(buffer, offset + PATTERN_ID_OFFSET) & 0xFFFF;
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
     * StrategyAuthorized_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long strategyAuthorized() {
        return Codec.getLongLE(buffer, offset + STRATEGY_AUTHORIZED_OFFSET);
    }

    /**
     * JellyRoll
     *
     * @return bit 0 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedJellyRoll() {
        return (strategyAuthorized() & 1L) != 0L;
    }

    /**
     * Butterfly
     *
     * @return bit 1 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedButterfly() {
        return ((strategyAuthorized() >>> 1) & 1L) != 0L;
    }

    /**
     * CallOrPutCabinet
     *
     * @return bit 2 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCallOrPutCabinet() {
        return ((strategyAuthorized() >>> 2) & 1L) != 0L;
    }

    /**
     * Spread
     *
     * @return bit 3 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedSpread() {
        return ((strategyAuthorized() >>> 3) & 1L) != 0L;
    }

    /**
     * CalendarSpread
     *
     * @return bit 4 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCalendarSpread() {
        return ((strategyAuthorized() >>> 4) & 1L) != 0L;
    }

    /**
     * DiagonalCalendarSpread
     *
     * @return bit 5 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedDiagonalCalendarSpread() {
        return ((strategyAuthorized() >>> 5) & 1L) != 0L;
    }

    /**
     * Guts
     *
     * @return bit 6 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedGuts() {
        return ((strategyAuthorized() >>> 6) & 1L) != 0L;
    }

    /**
     * TwoByOneRatioSpread
     *
     * @return bit 7 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedTwoByOneRatioSpread() {
        return ((strategyAuthorized() >>> 7) & 1L) != 0L;
    }

    /**
     * IronButterfly
     *
     * @return bit 8 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedIronButterfly() {
        return ((strategyAuthorized() >>> 8) & 1L) != 0L;
    }

    /**
     * Combo
     *
     * @return bit 9 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCombo() {
        return ((strategyAuthorized() >>> 9) & 1L) != 0L;
    }

    /**
     * Strangle
     *
     * @return bit 10 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedStrangle() {
        return ((strategyAuthorized() >>> 10) & 1L) != 0L;
    }

    /**
     * Ladder
     *
     * @return bit 11 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedLadder() {
        return ((strategyAuthorized() >>> 11) & 1L) != 0L;
    }

    /**
     * Strip
     *
     * @return bit 12 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedStrip() {
        return ((strategyAuthorized() >>> 12) & 1L) != 0L;
    }

    /**
     * StraddleCalendarSpread
     *
     * @return bit 13 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedStraddleCalendarSpread() {
        return ((strategyAuthorized() >>> 13) & 1L) != 0L;
    }

    /**
     * Pack
     *
     * @return bit 14 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedPack() {
        return ((strategyAuthorized() >>> 14) & 1L) != 0L;
    }

    /**
     * DiagonalStraddleCalendarSpread
     *
     * @return bit 15 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedDiagonalStraddleCalendarSpread() {
        return ((strategyAuthorized() >>> 15) & 1L) != 0L;
    }

    /**
     * SimpleInterCommoditySpread
     *
     * @return bit 16 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedSimpleInterCommoditySpread() {
        return ((strategyAuthorized() >>> 16) & 1L) != 0L;
    }

    /**
     * ConversionReversal
     *
     * @return bit 17 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedConversionReversal() {
        return ((strategyAuthorized() >>> 17) & 1L) != 0L;
    }

    /**
     * Straddle
     *
     * @return bit 18 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedStraddle() {
        return ((strategyAuthorized() >>> 18) & 1L) != 0L;
    }

    /**
     * VolatilityTrade
     *
     * @return bit 19 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedVolatilityTrade() {
        return ((strategyAuthorized() >>> 19) & 1L) != 0L;
    }

    /**
     * Condor
     *
     * @return bit 20 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCondor() {
        return ((strategyAuthorized() >>> 20) & 1L) != 0L;
    }

    /**
     * Box
     *
     * @return bit 21 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedBox() {
        return ((strategyAuthorized() >>> 21) & 1L) != 0L;
    }

    /**
     * Bundle
     *
     * @return bit 22 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedBundle() {
        return ((strategyAuthorized() >>> 22) & 1L) != 0L;
    }

    /**
     * ReducedTickSpread
     *
     * @return bit 23 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedReducedTickSpread() {
        return ((strategyAuthorized() >>> 23) & 1L) != 0L;
    }

    /**
     * LadderVersusUnderlying
     *
     * @return bit 24 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedLadderVersusUnderlying() {
        return ((strategyAuthorized() >>> 24) & 1L) != 0L;
    }

    /**
     * ButterflyVersusUnderlying
     *
     * @return bit 25 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedButterflyVersusUnderlying() {
        return ((strategyAuthorized() >>> 25) & 1L) != 0L;
    }

    /**
     * CallSpreadVersusPutVersusUnderlying
     *
     * @return bit 26 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCallSpreadVersusPutVersusUnderlying() {
        return ((strategyAuthorized() >>> 26) & 1L) != 0L;
    }

    /**
     * CallOrPutSpreadVersusUnderlying
     *
     * @return bit 27 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCallOrPutSpreadVersusUnderlying() {
        return ((strategyAuthorized() >>> 27) & 1L) != 0L;
    }

    /**
     * CallOrPutCalendarSpreadVersusUnderlying
     *
     * @return bit 28 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCallOrPutCalendarSpreadVersusUnderlying() {
        return ((strategyAuthorized() >>> 28) & 1L) != 0L;
    }

    /**
     * CallPutDiagonalCalendarSpreadVersusUnderlying
     *
     * @return bit 29 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCallPutDiagonalCalendarSpreadVersusUnderlying() {
        return ((strategyAuthorized() >>> 29) & 1L) != 0L;
    }

    /**
     * GutsVersusUnderlying
     *
     * @return bit 30 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedGutsVersusUnderlying() {
        return ((strategyAuthorized() >>> 30) & 1L) != 0L;
    }

    /**
     * TwoByOneCallOrPutRatioSpreadVersusUnderlying
     *
     * @return bit 31 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedTwoByOneCallOrPutRatioSpreadVersusUnderlying() {
        return ((strategyAuthorized() >>> 31) & 1L) != 0L;
    }

    /**
     * IronButterflyVersusUnderlying
     *
     * @return bit 32 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedIronButterflyVersusUnderlying() {
        return ((strategyAuthorized() >>> 32) & 1L) != 0L;
    }

    /**
     * ComboVersusUnderlying
     *
     * @return bit 33 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedComboVersusUnderlying() {
        return ((strategyAuthorized() >>> 33) & 1L) != 0L;
    }

    /**
     * StrangleVersusUnderlying
     *
     * @return bit 34 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedStrangleVersusUnderlying() {
        return ((strategyAuthorized() >>> 34) & 1L) != 0L;
    }

    /**
     * ExchangeForPhysical
     *
     * @return bit 35 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedExchangeForPhysical() {
        return ((strategyAuthorized() >>> 35) & 1L) != 0L;
    }

    /**
     * StraddleCalendarSpreadVersusUnderlying
     *
     * @return bit 36 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedStraddleCalendarSpreadVersusUnderlying() {
        return ((strategyAuthorized() >>> 36) & 1L) != 0L;
    }

    /**
     * PutSpreadVersusCallVersusUnderlying
     *
     * @return bit 37 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedPutSpreadVersusCallVersusUnderlying() {
        return ((strategyAuthorized() >>> 37) & 1L) != 0L;
    }

    /**
     * DiagonalStraddleCalendarSpreadVersusUnderlying
     *
     * @return bit 38 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedDiagonalStraddleCalendarSpreadVersusUnderlying() {
        return ((strategyAuthorized() >>> 38) & 1L) != 0L;
    }

    /**
     * Synthetic
     *
     * @return bit 39 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedSynthetic() {
        return ((strategyAuthorized() >>> 39) & 1L) != 0L;
    }

    /**
     * StraddleVersusUnderlying
     *
     * @return bit 40 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedStraddleVersusUnderlying() {
        return ((strategyAuthorized() >>> 40) & 1L) != 0L;
    }

    /**
     * CondorVersusUnderlying
     *
     * @return bit 41 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCondorVersusUnderlying() {
        return ((strategyAuthorized() >>> 41) & 1L) != 0L;
    }

    /**
     * BuyWrite
     *
     * @return bit 42 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedBuyWrite() {
        return ((strategyAuthorized() >>> 42) & 1L) != 0L;
    }

    /**
     * IronCondorVersusUnderlying
     *
     * @return bit 43 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedIronCondorVersusUnderlying() {
        return ((strategyAuthorized() >>> 43) & 1L) != 0L;
    }

    /**
     * IronCondor
     *
     * @return bit 44 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedIronCondor() {
        return ((strategyAuthorized() >>> 44) & 1L) != 0L;
    }

    /**
     * CallSpreadVersusSellAPut
     *
     * @return bit 45 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCallSpreadVersusSellAPut() {
        return ((strategyAuthorized() >>> 45) & 1L) != 0L;
    }

    /**
     * PutSpreadVersusSellACall
     *
     * @return bit 46 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedPutSpreadVersusSellACall() {
        return ((strategyAuthorized() >>> 46) & 1L) != 0L;
    }

    /**
     * PutStraddleVersusSellACallOrAPut
     *
     * @return bit 47 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedPutStraddleVersusSellACallOrAPut() {
        return ((strategyAuthorized() >>> 47) & 1L) != 0L;
    }

    /**
     * ICSOneSidedCombinationSameExpiry
     *
     * @return bit 48 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedIcsOneSidedCombinationSameExpiry() {
        return ((strategyAuthorized() >>> 48) & 1L) != 0L;
    }

    /**
     * ICSTwoSidedCombinationSameExpiry
     *
     * @return bit 49 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedIcsTwoSidedCombinationSameExpiry() {
        return ((strategyAuthorized() >>> 49) & 1L) != 0L;
    }

    /**
     * RatioInterContractSpread
     *
     * @return bit 50 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedRatioInterContractSpread() {
        return ((strategyAuthorized() >>> 50) & 1L) != 0L;
    }

    /**
     * CallSpreadVersusPutOrPutSpreadVersusCall
     *
     * @return bit 51 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedCallSpreadVersusPutOrPutSpreadVersusCall() {
        return ((strategyAuthorized() >>> 51) & 1L) != 0L;
    }

    /**
     * RatioSpreadOption
     *
     * @return bit 52 of {@link #strategyAuthorized()}
     */
    public boolean strategyAuthorizedRatioSpreadOption() {
        return ((strategyAuthorized() >>> 52) & 1L) != 0L;
    }

    /**
     * 11 reserved bits
     *
     * @return bits 53 through 63 of {@link #strategyAuthorized()}
     */
    public int strategyAuthorizedReserved54To() {
        return (int) ((strategyAuthorized() >>> 53) & 0x7FFL);
    }

    /**
     * dynamicCollarLogic
     *
     * @return the value, or null when the protocol declares none for {@link #dynamicCollarLogicRaw()}
     */
    public DynamicCollarLogic dynamicCollarLogic() {
        return DynamicCollarLogic.get(dynamicCollarLogicRaw());
    }

    /**
     * dynamicCollarLogic
     *
     * @return the value as it was sent
     */
    public short dynamicCollarLogicRaw() {
        return (short) (buffer.getByte(offset + DYNAMIC_COLLAR_LOGIC_OFFSET) & 0xFF);
    }

    /**
     * collarMaxUnhaltNb
     *
     * @return the value
     */
    public short collarMaxUnhaltNb() {
        return (short) (buffer.getByte(offset + COLLAR_MAX_UNHALT_NB_OFFSET) & 0xFF);
    }

    /**
     * collarUnhaltDelay
     *
     * @return the value
     */
    public long collarUnhaltDelay() {
        return Codec.getIntLE(buffer, offset + COLLAR_UNHALT_DELAY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        EmmOptional emmOptional = emmOptional();
        if (emmOptional == null) {
            builder.append("emmOptional=").append(emmOptionalRaw());
        }
        else {
            builder.append("emmOptional=").append(emmOptional.name());
        }
        builder.append(", tickSizeIndexId=").append(tickSizeIndexId());
        builder.append(", patternId=").append(patternId());
        builder.append(", lotSizeOptional=").append(Long.toUnsignedString(lotSizeOptional()));
        builder.append(", strategyAuthorized=").append(strategyAuthorized());
        DynamicCollarLogic dynamicCollarLogic = dynamicCollarLogic();
        if (dynamicCollarLogic == null) {
            builder.append(", dynamicCollarLogic=").append(dynamicCollarLogicRaw());
        }
        else {
            builder.append(", dynamicCollarLogic=").append(dynamicCollarLogic.name());
        }
        builder.append(", collarMaxUnhaltNb=").append(collarMaxUnhaltNb());
        builder.append(", collarUnhaltDelay=").append(collarUnhaltDelay());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
