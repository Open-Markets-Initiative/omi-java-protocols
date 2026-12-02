package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums;

/**
 * Backend error code. See System Error Messages Reference for more information.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectCode {

    /**
     * The order was rejected or has not been accepted by the exchange yet.
     */
    DE_CAN_NOT_CANCEL(-800014),

    /**
     * The token has already been used for this session.
     */
    DE_DUPLICATE_TOKEN(-800002),

    /**
     * Invalid mass cancel scope.
     */
    DE_INVALID_MASS_CANCEL_SCOPE(-800016),

    /**
     * The orderbook specified is not available.
     */
    DE_INVALID_ORDERBOOK(-800006),

    /**
     * This error-code is currently not used by the exchange.
     */
    DE_INVALID_ORDER_NUMBER(-800012),

    /**
     * The side specified is invalid.
     */
    DE_INVALID_SIDE(-800008),

    /**
     * The time in force specified is invalid.
     */
    DE_INVALID_TIF(-800010),

    /**
     * The underlying id specified is not available.
     */
    DE_INVALID_UNDERLYING(-800018),

    /**
     * Throttling limit exceeded.
     */
    DE_THROTTLING(-800015),

    /**
     * Attempt to use a token that has not been previously sent.
     */
    DE_UNKNOWN_TOKEN(-800004),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_AEX_FULL(-110210),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_ASC_FULL(-110244),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CAC_FULL(-110262),

    /**
     * The combination descriptor is not yet set up.
     */
    GEN_CDC_CBS_NOT_READY(-110235),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CBX_FULL(-110196),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CCR_FULL(-110204),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CIB_FULL(-110186),

    /**
     * The customer has not been configured by the exchange to act in this given instrument type.
     */
    GEN_CDC_CLI_NOTFOU(-110019),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_COG_FULL(-110118),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CPA_FULL(-110242),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CRF_FULL(-110194),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CRO_FULL(-110202),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CRP_FULL(-110274),

    /**
     * The current time plus the time the crossing report is in holding passes the closing time for the market.
     */
    GEN_CDC_CRSCLOSE(-110165),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CSA_FULL(-110212),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CSE_FULL(-110282),

    /**
     * The customer is suspended and given request could not be performed.
     */
    GEN_CDC_CST_SUSP(-110081),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CUP_FULL(-110218),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_CUR_FULL(-110264),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_DES_FULL(-110136),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_DGR_FULL(-110146),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_DHB_FULL(-110148),

    /**
     * Too many directed order entries in the table.
     */
    GEN_CDC_DIO_FULL(-110268),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_ECB_FULL(-110232),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_EDG_FULL(-110126),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_EDL_FULL(-110222),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_EID_FULL(-110138),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_EXC_FULL(-110142),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_FML_FULL(-110120),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_FOV_FULL(-110132),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_HSE_FULL(-110284),

    /**
     * The customer has not been configured by the exchange to act in this given underlying.
     */
    GEN_CDC_ILL_COMMODITY(-110061),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_ING_FULL(-110220),

    /**
     * The given transaction is not allowed at this given time.
     */
    GEN_CDC_INT_CLOSED(-110023),

    /**
     * The value specified is not one of Open, Close or Lock.
     */
    GEN_CDC_INVOPENCLOSE(-110167),

    /**
     * The user specified in not known by the process.
     */
    GEN_CDC_INVUSER(-110171),

    /**
     * The given block size is not allowed for this instrument type.
     */
    GEN_CDC_INV_BLOCK(-110157),

    /**
     * The open close request must be either default for the account, open, close or mandatory close.
     */
    GEN_CDC_INV_OPEN_CLOSE_REQ(-110163),

    /**
     * The premium must be aligned at the price ticks for the given instrument.
     */
    GEN_CDC_INV_PREMIUM(-110161),

    /**
     * The quantity must be in the interval 1 to 32767.
     */
    GEN_CDC_INV_QUANTITY(-110159),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_IXV_FULL(-110206),

    /**
     * The customer has not been configured by the exchange to act in this given instrument type.
     */
    GEN_CDC_LIU_NOTFOU(-110011),

    /**
     * The transaction is not valid for this instrument type.
     */
    GEN_CDC_LTT_NOTFOU(-110013),

    /**
     * The time validity given in the order is not valid at the exchange.
     */
    GEN_CDC_MATCH_VALIDITY(-110169),

    /**
     * The given quantity is higher than limit in CDB.
     */
    GEN_CDC_MAX_MEM_QUANTITY(-110201),

    /**
     * The given quantity is higher than limit in CDB.
     */
    GEN_CDC_MAX_QUANTITY(-110173),

    /**
     * Too many member entries in the Member table.
     */
    GEN_CDC_MEM_FULL(-110002),

    /**
     * The minute of silence is in progress.
     */
    GEN_CDC_MIN_OF_SIL(-110175),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_MPM_FULL(-110278),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_MPR_FULL(-110276),

    /**
     * Too many member entries in the market supervision table.
     */
    GEN_CDC_MSU_FULL(-110116),

    /**
     * Specified series in not traded.
     */
    GEN_CDC_NOT_TRADED(-110247),

    /**
     * There must be a hedge price in the hedge series.
     */
    GEN_CDC_NO_HEDGE_PRICE(-110193),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_NTD_FULL(-110190),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_OAT_FULL(-110236),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_OBK_FULL(-110122),

    /**
     * Too many member entries in the Member obligation table.
     */
    GEN_CDC_OBL_FULL(-110114),

    /**
     * Specified member does not exist in the member obligation table.
     */
    GEN_CDC_OBL_NOTFOU(-110115),

    /**
     * This instrument is valid for the user only in combos with an equity leg.
     */
    GEN_CDC_ONLY_IN_EQ_CBO(-110255),

    /**
     * Too many opening parameter entries in the table.
     */
    GEN_CDC_OPP_FULL(-110266),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_PDP_FULL(-110130),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_PID_FULL(-110252),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_POD_FULL(-110216),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_PRL_FULL(-110152),

    /**
     * Too many report entries in the table.
     */
    GEN_CDC_RPT_FULL(-110270),

    /**
     * Too many report template entries in the table.
     */
    GEN_CDC_RTM_FULL(-110272),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_SEC_FULL(-110214),

    /**
     * The underlying has been stopped from trading. The series is then also stopped.
     */
    GEN_CDC_SERIES_STOPPED(-110155),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_SID_FULL(-110188),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_SPG_FULL(-110128),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_SPL_FULL(-110224),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_SSS_FULL(-110230),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_SST_FULL(-110150),

    /**
     * Trading report class not valid for the instrument.
     */
    GEN_CDC_TRC_INS_NOTFOUND(-110257),

    /**
     * Trading report class not valid for session state.
     */
    GEN_CDC_TRC_SST_NOTFOUND(-110259),

    /**
     * Trading report class not valid for the user.
     */
    GEN_CDC_TRC_UST_NOTFOUND(-110261),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_TSE_FULL(-110134),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_TSR_FULL(-110124),

    /**
     * The user has been suspended and given action can not be performed.
     */
    GEN_CDC_USR_SUSP(-110077),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_UST_FULL(-110140),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_VBS_FULL(-110208),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_VDS_FULL(-110144),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_VSP_FULL(-110226),

    /**
     * Too many member entries in the table.
     */
    GEN_CDC_WKP_FULL(-110198),

    /**
     * Cancelled DVP cannot be cancelled.
     */
    GEN_SHR_DVPCANCELLEDNOCANCEL(-197004),

    /**
     * Completed DVP cannot be cancelled.
     */
    GEN_SHR_DVPCOMPLETEDNOCANCEL(-197000),

    /**
     * Recalled DVP cannot be cancelled.
     */
    GEN_SHR_DVPRECALLEDNOCANCEL(-197002),

    /**
     * Check the API manual for valid fixed income price types.
     */
    GEN_SHR_FIXEDINCOMEPRICETYPE(-197014),

    /**
     * Call help desk for help.
     */
    GEN_SHR_FIXEDINCOMEPRODUCT(-197012),

    /**
     * Check supplied argument one more time.
     */
    GEN_SHR_ILLEGALARGUMENT(-197008),

    /**
     * Call technical support.
     */
    GEN_SHR_INTERROR(-197022),

    /**
     * Check the API manual for valid fixed income types.
     */
    GEN_SHR_INVFIXEDINCOMETYPE(-197006),

    /**
     * Identifier cannot be blank.
     */
    GEN_SHR_INVINSID(-197026),

    /**
     * Check the API manual for valid premium units.
     */
    GEN_SHR_INVPREMIUMUNIT(-197010),

    /**
     * Check the API manual for valid series.
     */
    GEN_SHR_INVSERIES(-197016),

    /**
     * Check the API manual for valid values.
     */
    GEN_SHR_NOTTMSERIES(-197020),

    /**
     * Check the API manual for valid values.
     */
    GEN_SHR_NOTTMTEMPLATE(-197018),

    /**
     * ASCII series exists but not the binary series.
     */
    GEN_SHR_SERIESMISMATCH(-197024),

    /**
     * Some broadcast subscriptions failed.
     */
    OC_BRX_NOT_ALL(-140001),

    /**
     * Internal error.
     */
    OC_ERROR(-140006),

    /**
     * Fatal internal error.
     */
    OC_FATAL(-140008),

    /**
     * Invalid call arguments.
     */
    OC_INVARGS(-140010),

    /**
     * Invalid transport channel.
     */
    OC_INVCHN_TYPE(-140012),

    /**
     * See online explanation of RTR$_NOTSAMECLU.
     */
    OC_TX_NOTSAMCLU(-140074),

    /**
     * See online explanation of RTR$_NOTSAMENOD.
     */
    OC_TX_NOTSAMNOD(-140076),

    /**
     * See online explanation of RTR$_RTRNOTDECL.
     */
    OC_TX_NOT_OPEN(-140070),

    /**
     * See online explanation of RTR$_NRSEGSDIF.
     */
    OC_TX_NRSEGSDIF(-140078),

    /**
     * See online explanation of RTR$_OUTSTEVTSDWN.
     */
    OC_TX_OUTST_EVTSDWN(-140080),

    /**
     * See online explanation of RTR$_REQABOTX.
     */
    OC_TX_REQABORT(-140082),

    /**
     * See online explanation of RTR$_REQCALLUN.
     */
    OC_TX_REQCALLUN(-140084),

    /**
     * See online explanation of RTR$_SHUTCALL.
     */
    OC_TX_SHUTCALL(-140085),

    /**
     * See online explanation of RTR$_SHUTDOWN.
     */
    OC_TX_SHUTDOWN(-140087),

    /**
     * See online explanation of RTR$_TOOMANSHA.
     */
    OC_TX_TOOMANSHA(-140092),

    /**
     * See online explanation of RTR$_TRUNCATE.
     */
    OC_TX_TRUNCATE(-140094),

    /**
     * See online explanation of RTR$_UPPLESLOW.
     */
    OC_TX_UPPLESLOW(-140098),

    /**
     * The operation could not be completed since nothing matched the given search criteria.
     */
    INFO_ABORTNOMATCH(-510192),

    /**
     * The operation could not be completed since the data has been subject to a signal ready.
     */
    INFO_ABORTSTATEREADY(-510190),

    /**
     * The operation could not be completed since the data has been subject to an undo signal ready.
     */
    INFO_ABORTSTATEUNDO(-510228),

    /**
     * The segment specified in the query cannot have a value of zero.
     */
    INFO_BADSEG(-510080),

    /**
     * A message received could not be interpreted.
     */
    INFO_BDCSEM(-510270),

    /**
     * A message received could not be interpreted.
     */
    INFO_BDCSYN(-510268),

    /**
     * A calculation rule was given that is not applicable for underlying instruments.
     */
    INFO_CALCRULENOTAPLUND(-510224),

    /**
     * The collection of data failed because the source for data is not available.
     */
    INFO_COLFAILNOSOURCE(-510206),

    /**
     * The operation could not be completed because the data is locked due to a previous Signal Ready operation.
     */
    INFO_DATALCKBYSIGNAL(-510194),

    /**
     * Dirty price can only be sent for Collaterals.
     */
    INFO_DIRTYFUTURE(-510214),

    /**
     * The series must be defined with premium unit Money.
     */
    INFO_DIRTYMONEY(-510218),

    /**
     * Dirty price cannot be sent for When Issued series.
     */
    INFO_DIRTYWI(-510216),

    /**
     * The Emergency Settlement Price is locked and can't be updated nor recalculated.
     */
    INFO_EMERGSPLOCKED(-510348),

    /**
     * A message received had an unknown or unexpected error code.
     */
    INFO_ERRORCODE(-510272),

    /**
     * A function has been requested that is not supported.
     */
    INFO_FUNCNOTSUP(-510186),

    /**
     * The operation does not support the use of a historical date.
     */
    INFO_HISDATENOTALWD(-510284),

    /**
     * Calculation of an index failed.
     */
    INFO_INDEXCALCFAIL(-510308),

    /**
     * Write to INDICES.LOG file failed.
     */
    INFO_INDEXINDICESLOGFAIL(-510312),

    /**
     * Write/read to index journal file failed.
     */
    INFO_INDEXJOURNALFAIL(-510310),

    /**
     * Validation of the file that specifies the index failed.
     */
    INFO_INDEXVALIDFAIL(-510300),

    /**
     * Price Type must be defined as Clean or Dirty.
     */
    INFO_INDICATIVEPRICETYPE(-510220),

    /**
     * An instrument has been provided that is invalid to use in this operation.
     */
    INFO_INSNOTALLOWED(-510280),

    /**
     * A generic error has occured during the Settlement Price calculation or within a function related to the Settlement Price.
     */
    INFO_SPGENERICERROR(-510332),

    /**
     * The specified Settlement Price calculation algorithm is invalid. No new prices have been calculated or saved.
     */
    INFO_SPINVALGO(-510326),

    /**
     * The Settlement Price calculation algorithm is not valid for the product. No new prices have been calculated or saved.
     */
    INFO_SPINVALGOFORPROD(-510328),

    /**
     * The parameter to use for the given algorithm is invalid. It could not be validated against its expected syntax.
     */
    INFO_SPINVALGOPARAM(-510346),

    /**
     * At least one instrument in the request has a locked Settlement Price due to the Signal Ready. No new prices have been calculated or saved.
     */
    INFO_SPINVASLOCKED(-510330),

    /**
     * The date given in the request did not match the actual clearing date of the provided instrument. No new prices have been calculated or saved.
     */
    INFO_SPINVCLEARINGDATE(-510340),

    /**
     * At least one instrument in the request was found to be incompatible with the calculation algorithm. No new prices have been calculated or saved.
     */
    INFO_SPINVFORALG(-510322),

    /**
     * At least one instrument in the request was found to be incompatible with the theoretical calculation algorithm. No new prices have been calculated or saved.
     */
    INFO_SPINVFORTHEOALG(-510320),

    /**
     * The 'manually' flag specified in the request is out of range.
     */
    INFO_SPINVMANUALLYFLAG(-510334),

    /**
     * The 'Settlement Price Source' specified in the request is out of range or invalid in this context.
     */
    INFO_SPINVSOURCE(-510350),

    /**
     * A request was made for both derivatives and their corresponding upper level instrument. This is not allowed. No new prices have been calculated or saved.
     */
    INFO_SPMIXDERUPP(-510352),

    /**
     * A request was made for both options and the corresponding future. This is not allowed. No new prices have been calculated or saved.
     */
    INFO_SPMIXFUTOPT(-510336),

    /**
     * In the request, all call and put options sharing the same upper level instrument must be provided. At least one option was missing. No new prices have been calculated or saved.
     */
    INFO_SPNOTALLOPT(-510338),

    /**
     * A request was made for a Settlement Price calculation but the calculation failed as no Last Paid was found for an upper level instrument. No new prices have been calculated or saved.
     */
    INFO_SPNOUPPERLP(-510354),

    /**
     * An attempt was made to expand the option instruments but this exceeded the maximum number of instruments. No new prices have been calculated or saved.
     */
    INFO_SPOPTEXPANDMAXLIMIT(-510344),

    /**
     * The calculation rule of the request is out-of-range. No new prices have been calculated or saved.
     */
    INFO_SPRULEOUTOFRANGE(-510342),

    /**
     * A request was made to store a new Settlement Price, but required calculations in other products are already in progress. Retry the request later.
     */
    INFO_SPSAVECALCINPROG(-510358),

    /**
     * A request was made to store a new Settlement Price, but required products have been subject to a Signal Ready.
     */
    INFO_SPSAVELCK(-510360),

    /**
     * A request was made to store a new Settlement Price, but required products have changed their Clearing Day.
     */
    INFO_SPSAVENEWCDAY(-510362),

    /**
     * Too many instruments matched the calculation request. No new prices have been calculated or saved.
     */
    INFO_SPTOMANYMATCHES(-510324),

    /**
     * A string has been truncated as its length exceeds the maximum length allowed in the context.
     */
    INFO_STRTRUNCATED(-510317),

    /**
     * A subitem within a VIB or VIT was dropped (not handled).
     */
    INFO_SUBITEMDROPPED(-510234),

    /**
     * A query request was denied because today's information is not yet available.
     */
    INFO_TODAYNOTAVAIL(-510079),

    /**
     * The transaction included at least one instrument that was given twice. Each instrument shall only be present once.
     */
    INFO_TXDUPITEM(-510370),

    /**
     * The requested operation is out of range and could not be handled.
     */
    INFO_UNKNOWNOPER(-510144),

    /**
     * The operation requires all children to an upper level instrument to be prepared, but at least one child was in the wrong state for this.
     */
    INFO_WRONGCHILDSTATE(-510368);

    private static final RejectCode[] VALUES = values();

    private final int wire;

    RejectCode(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RejectCode get(int wire) {
        for (RejectCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
