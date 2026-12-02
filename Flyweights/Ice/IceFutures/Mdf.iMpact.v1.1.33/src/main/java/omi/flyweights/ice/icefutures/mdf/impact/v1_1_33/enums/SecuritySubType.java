package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.enums;

/**
 * Contains the Strategy Code for defined market where applicable. See Appendix E for list of codes.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecuritySubType {

    /**
     * Na
     */
    NONE((short) 0),

    /**
     * Call
     */
    CALL((short) 1),

    /**
     * Put
     */
    PUT((short) 2),

    /**
     * Ffly
     */
    FUTURES_BUTTERFLY((short) 3),

    /**
     * Callfly
     */
    CALL_BUTTERFLY((short) 4),

    /**
     * Putfly
     */
    PUT_BUTTERFLY((short) 5),

    /**
     * Callspr
     */
    CALL_SPREAD((short) 6),

    /**
     * Putspr
     */
    PUT_SPREAD((short) 7),

    /**
     * Calldiagsp
     */
    DIAGONAL_CALL_SPREAD((short) 9),

    /**
     * Putdiagsp
     */
    DIAGONAL_PUT_SPREAD((short) 10),

    /**
     * Gut
     */
    GUT_STRANGLE((short) 11),

    /**
     * Ratiocspr
     */
    ONE_BY_TWO_CALL_SPREAD_TO_THE_TWO((short) 12),

    /**
     * Ratiopspr
     */
    ONE_BY_TWO_PUT_SPREAD_TO_THE_TWO((short) 13),

    /**
     * Ifly
     */
    IRON_BUTTERFLY((short) 14),

    /**
     * Strangle
     */
    STRANGLE((short) 16),

    /**
     * Callladr
     */
    CALL_LADDER_TREE((short) 17),

    /**
     * Putladr
     */
    PUT_LADDER_TREE((short) 18),

    /**
     * Calstrd
     */
    STRADDLE_SPREAD((short) 19),

    /**
     * Revcon
     */
    REVERSAL_CONVERSION((short) 21),

    /**
     * Straddle
     */
    STRADDLE((short) 22),

    /**
     * Fcondr
     */
    FUTURES_CONDOR((short) 23),

    /**
     * Callcondr
     */
    CALL_CONDOR((short) 24),

    /**
     * Putcondr
     */
    PUT_CONDOR((short) 25),

    /**
     * Box
     */
    BOX((short) 26),

    /**
     * Syn
     */
    SYNTHETIC_UNDERLYING((short) 33),

    /**
     * Callsprp
     */
    CALL_SPREAD_VS_PUT_3_WAY((short) 34),

    /**
     * Putsprc
     */
    PUT_SPREAD_VS_CALL_3_WAY((short) 35),

    /**
     * Call 3 Way
     */
    STRADDLE_VS_CALL_3_WAY((short) 36),

    /**
     * Put 3 Way
     */
    STRADDLE_VS_PUT_3_WAY((short) 37),

    /**
     * Callcalspr
     */
    CALL_CALENDAR_SPREAD((short) 38),

    /**
     * Putcalspr
     */
    PUT_CALENDAR_SPREAD((short) 39),

    /**
     * Icondr
     */
    IRON_CONDOR((short) 40),

    /**
     * Jroll
     */
    JELLY_ROLL((short) 41),

    /**
     * Ratiocsprx
     */
    HEDGED_ONE_BY_TWO_CALL_SPREAD_TO_THE_TWO((short) 42),

    /**
     * Ratiopsprx
     */
    HEDGED_ONE_BY_TWO_PUT_SPREAD_TO_THE_TWO((short) 43),

    /**
     * Sprvspx
     */
    CALL_SPREAD_VERSUS_SELL_PUT_HEDGE((short) 44),

    /**
     * Sprvscx
     */
    PUT_SPREAD_VERSUS_SELL_CALL_HEDGE((short) 45),

    /**
     * Callcalx
     */
    HEDGED_CALL_CALENDAR((short) 46),

    /**
     * Putcalx
     */
    HEDGED_PUT_CALENDAR((short) 47),

    /**
     * Callladrx
     */
    HEDGED_CALL_LADDER_TREE((short) 48),

    /**
     * Putladrx
     */
    HEDGED_PUT_LADDER_TREE((short) 49),

    /**
     * Callsprx
     */
    HEDGED_CALL_SPREAD((short) 50),

    /**
     * Putsprx
     */
    HEDGED_PUT_SPREAD((short) 51),

    /**
     * Strdx
     */
    HEDGED_STRADDLE((short) 53),

    /**
     * Strgx
     */
    HEDGED_STRANGLE((short) 54),

    /**
     * Callx
     */
    HEDGED_CALL((short) 55),

    /**
     * Putx
     */
    HEDGED_PUT((short) 56),

    /**
     * Cust
     */
    CUSTOM((short) 58),

    /**
     * Calstrdx
     */
    HEDGED_STRADDLE_SPREAD((short) 59),

    /**
     * Ccondrx
     */
    HEDGED_CALL_CONDOR((short) 60),

    /**
     * Pcondrx
     */
    HEDGED_PUT_CONDOR((short) 61),

    /**
     * Cdiagx
     */
    HEDGED_DIAGONAL_CALL_SPREAD((short) 63),

    /**
     * Pdiagx
     */
    HEDGED_DIAGONAL_PUT_SPREAD((short) 64),

    /**
     * Cflyx
     */
    HEDGED_CALL_BUTTERLFY((short) 65),

    /**
     * Pflyx
     */
    HEDGED_PUT_BUTTERLFY((short) 66),

    /**
     * Gutx
     */
    HEDGED_GUTS_STRANGLE((short) 67),

    /**
     * Icondrx
     */
    HEDGED_IRON_CONDOR((short) 68),

    /**
     * Iflyx
     */
    HEDGED_IRON_BUTTERFLY((short) 69),

    /**
     * Fencecall
     */
    FENCE_TO_THE_CALL((short) 70),

    /**
     * Fenceput
     */
    FENCE_TO_THE_PUT((short) 71),

    /**
     * Fencecallx
     */
    HEDGED_FENCE_TO_THE_CALL((short) 72),

    /**
     * Fenceputx
     */
    HEDGED_FENCE_TO_THE_PUT((short) 73),

    /**
     * Ratio C Spr 1
     */
    ONE_BY_TWO_CALL_SPREAD_TO_THE_ONE((short) 74),

    /**
     * Ratio P Spr 1
     */
    ONE_BY_TWO_PUT_SPREAD_TO_THE_ONE((short) 75),

    /**
     * Ratio C Spr 1x
     */
    HEDGED_ONE_BY_TWO_CALL_SPREAD_TO_THE_ONE((short) 76),

    /**
     * Ratio P Spr 1x
     */
    HEDGED_ONE_BY_TWO_PUT_SPREAD_TO_THE_ONE((short) 77),

    /**
     * Discspr
     */
    DISCOUNT_SPREADS((short) 88),

    /**
     * Locspr
     */
    LOCATION_SPREADS((short) 89),

    /**
     * Platdifspr
     */
    PLATTS_DIFF_SPREAD((short) 90),

    /**
     * Plattspr
     */
    PLATTS_SPREAD((short) 91),

    /**
     * Oilcrack
     */
    OTC_GAS_OIL_CRACK((short) 92),

    /**
     * Balmospr
     */
    BALMO_OVER_MONTH((short) 93),

    /**
     * Ratiospr
     */
    RATIO_SPREAD((short) 94),

    /**
     * Volspr
     */
    VOLUMETRIC_SPREAD((short) 95),

    /**
     * Heatrate
     */
    HEAT_RATE((short) 96),

    /**
     * Crack
     */
    CRACK_SPREAD((short) 97),

    /**
     * Combospr
     */
    COMBO_SPREAD((short) 98),

    /**
     * Spr
     */
    SPREAD_S((short) 99),

    /**
     * Pack
     */
    PACKNO_COLOR((short) 100),

    /**
     * Whtpack
     */
    PACK_WHITE((short) 101),

    /**
     * Redpack
     */
    PACK_RED((short) 102),

    /**
     * Grnpack
     */
    PACK_GREEN((short) 103),

    /**
     * Blupack
     */
    PACK_BLUE((short) 104),

    /**
     * Gldpack
     */
    PACK_GOLD((short) 105),

    /**
     * Purpack
     */
    PACK_PURPLE((short) 106),

    /**
     * Ornpack
     */
    PACK_ORANGE((short) 107),

    /**
     * Pnkpack
     */
    PACK_PINK((short) 108),

    /**
     * Silpack
     */
    PACK_SILVER((short) 109),

    /**
     * Coppack
     */
    PACK_COPPER((short) 110),

    /**
     * Bndl
     */
    BUNDLE_NO_COLOR((short) 200),

    /**
     * Bndly 2
     */
    BUNDLE_2_YR((short) 201),

    /**
     * Bndly 3
     */
    BUNDLE_3_YR((short) 202),

    /**
     * Bndly 4
     */
    BUNDLE_4_YR((short) 203),

    /**
     * Bndly 5
     */
    BUNDLE_5_YR((short) 204),

    /**
     * Bndly 6
     */
    BUNDLE_6_YR((short) 205),

    /**
     * Bndly 7
     */
    BUNDLE_7_YR((short) 206),

    /**
     * Bndly 8
     */
    BUNDLE_8_YR((short) 207),

    /**
     * Bndly 9
     */
    BUNDLE_9_YR((short) 208),

    /**
     * Bndly 10
     */
    BUNDLE_10_YR((short) 209),

    /**
     * Balmo
     */
    BALMO((short) 400),

    /**
     * Nextday
     */
    NEXT_DAY((short) 410),

    /**
     * Cfd
     */
    CFD((short) 411),

    /**
     * Wknd
     */
    WEEKEND((short) 412),

    /**
     * Singleday
     */
    SINGLE_DAY((short) 413),

    /**
     * Custdaily
     */
    CUSTOM_DAILY((short) 414),

    /**
     * Hourly
     */
    HOURLY((short) 415),

    /**
     * Month
     */
    MONTH((short) 416),

    /**
     * Balwk
     */
    BALWEEK((short) 450),

    /**
     * Kyoto
     */
    BASKET((short) 500),

    /**
     * Custmonthly
     */
    CUSTOM_MONTHLY((short) 550),

    /**
     * Nextwk
     */
    NEXT_WEEK((short) 600),

    /**
     * Period
     */
    PERIOD((short) 700),

    /**
     * Cust Daily Cfd
     */
    CUSTOM_DAILY_CFD((short) 711),

    /**
     * Cust Daily 7x 8
     */
    CUSTOM_DAILY_7X8((short) 712),

    /**
     * Cust Daily 7x 16
     */
    CUSTOM_DAILY_7X16((short) 713),

    /**
     * Cust Daily 7x 6
     */
    CUSTOM_DAILY_7X6((short) 714),

    /**
     * Cust Daily Opx 16
     */
    CUSTOM_DAILY_OFF_PEAK_X16((short) 715),

    /**
     * Qtr
     */
    QUARTER((short) 800),

    /**
     * Year
     */
    YEAR((short) 900);

    private static final SecuritySubType[] VALUES = values();

    private final short wire;

    SecuritySubType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SecuritySubType get(short wire) {
        for (SecuritySubType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
