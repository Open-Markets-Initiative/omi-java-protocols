package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.AccountIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.AllocationIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.BulkLiquidityIndexField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.CallOrPutField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ClassFeeTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ClearingMpidField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ClearingNumberField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ClientMessageIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ClientOrderIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.CmtaField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ContraClearingNumberField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ContraCmtaField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ContraFixLiquidityRoleField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ContraLiquidityTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ContraMemberTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ContraOrderCapacityField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ContraOriginField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ContraTimeInForceField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.CorrectionNumberField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.CorrectionTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ExecutingMpidField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ExecutionExchangeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ExecutionIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ExpirationDateField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.FixLiquidityRoleField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.FixOrderIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.FreeTradingConditionField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.LegReferenceIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.LiquidityIndicatorField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.LiquidityTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.MarketStateField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.MemberTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.MpidField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.MultiAccountField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.OpenCloseIndicatorField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.OrderCapacityField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.OrderDateField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.OriginField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.PriceField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ProcessingTimeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ProductIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ReferenceCorrectionNumberField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ReferenceTradeIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.ReferenceTradeTimeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.RoutedOrderQuantityField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.SapphireBboPostingIncrementIndicatorField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.SecuritySymbolField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.SideField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.SizeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.StockExecutionDestinationField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.StockShortSellIndicatorField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.StrategyIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.StrikePriceField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.SupplementaryIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.TimeInForceField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.TradeActionField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.TradeAsOfDateField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.TradeConditionField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.TradeIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.TradeTimeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.TradeTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.TransactionIdField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.UnderlyingSymbolField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.fields.UnderlyingTypeField;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Field;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Message;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.PrintOptions;

/**
 * Represents the TradeMessage message from the ClearingTradeDrop protocol.
 *
 * <p>This is the message format that will be used to disseminate all Sapphire trade related content for entitled parties. Sapphire sends trades, trade corrections and trade cancels using this message. This is a sequenced message.</p>
 */
public final class TradeMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'T';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 318;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 57, 16, 104, 8, 122, 8, 143, 16, 216, 14, 277, 11, 304, 14 };

    /**
     * Time at which Sapphire system (Matching Engine) processed this trade.
     */
    private final ProcessingTimeField processingTime = new ProcessingTimeField();

    /**
     * Automatic Trades: Time at which the Matching Engine created this trade. Will be same as Processing Time. Manual Trades: Trade Time of the new manual trade. Trades cancels, corrections: Trade Time of the original trade.
     */
    private final TradeTimeField tradeTime = new TradeTimeField();

    /**
     * As-of Date for As-of Trades. Format: YYYYMMDD. Zero for non As-of Trades.
     */
    private final TradeAsOfDateField tradeAsOfDate = new TradeAsOfDateField();

    /**
     * Note that New trades and Trade Cancel messages can also be generated due to a Clearing changing correction. See Correction Type field for details.
     */
    private final TradeActionField tradeAction = new TradeActionField();

    /**
     * Trade Type
     */
    private final TradeTypeField tradeType = new TradeTypeField();

    /**
     * Sapphire assigned unique Trade ID for the day. For corrections and cancels, this is the trade ID of the original trade. When used in conjunction with Correction Number, Side and Trade Action, this is a unique identifier for each clearing trade.
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * Sapphire assigned unique Execution ID. Each side of the Clearing trade will have a unique Execution ID.
     */
    private final ExecutionIdField executionId = new ExecutionIdField();

    /**
     * Trade correction number. Used to identify version of the trade being corrected or canceled. Increments by 1 for each subsequent correction. While this is 0 for new trades, new trades resulting from corrections may have a non-zero number.
     */
    private final CorrectionNumberField correctionNumber = new CorrectionNumberField();

    /**
     * All clearing trades generated from a single Engine transaction will have the same transaction ID
     */
    private final TransactionIdField transactionId = new TransactionIdField();

    /**
     * Time of the parent trade (version of this trade that was active prior to this correction) in case of a correction or a new trade generated due to correction. 0 otherwise.
     */
    private final ReferenceTradeTimeField referenceTradeTime = new ReferenceTradeTimeField();

    /**
     * Trade ID of the parent trade in case of a correction or a new trade generated due to correction. 0 otherwise.
     */
    private final ReferenceTradeIdField referenceTradeId = new ReferenceTradeIdField();

    /**
     * Correction Number of the parent trade in case of a correction or a new trade generated due to correction. 0 otherwise.
     */
    private final ReferenceCorrectionNumberField referenceCorrectionNumber = new ReferenceCorrectionNumberField();

    /**
     * Gives more information to the user when this is a correction.
     */
    private final CorrectionTypeField correctionType = new CorrectionTypeField();

    /**
     * Sapphire assigned unique Complex Strategy ID for the day. Populated only for complex trades, otherwise set to zero.
     */
    private final StrategyIdField strategyId = new StrategyIdField();

    /**
     * Option leg: Sapphire Product ID mapped to a given option. It is assigned per trading session and is valid for that session. Stock leg: 0 (zero)
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Underlying Symbol for the option or stock leg. Format for Stock Leg: OCC Options Underlying Symbol (default) or Stock Ticker Symbol (configurable)
     */
    private final UnderlyingSymbolField underlyingSymbol = new UnderlyingSymbolField();

    /**
     * Underlying Type
     */
    private final UnderlyingTypeField underlyingType = new UnderlyingTypeField();

    /**
     * Option leg: Option Security Symbol. Stock leg: Filled with spaces = N/A (Not Applicable)
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Option leg: Expiration date of the option in YYYYMMDD format. Stock leg: 0 (zero)
     */
    private final ExpirationDateField expirationDate = new ExpirationDateField();

    /**
     * Option leg: Explicit strike price of the option. Refer to data types for field processing notes. Stock leg: 0 (zero)
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Option leg: Option Type
     */
    private final CallOrPutField callOrPut = new CallOrPutField();

    /**
     * The side of the trade on which this receiver was involved in.
     */
    private final SideField side = new SideField();

    /**
     * Trade price. This is the corrected trade price if that price changed in a trade correction.
     */
    private final PriceField price = new PriceField();

    /**
     * Number of option contracts or stock shares traded in this clearing trade. This is the corrected trade size if that size changed in a trade correction.
     */
    private final SizeField size = new SizeField();

    /**
     * See Appendix A for list of possible values. This is the corrected trade condition if that condition changed in a trade correction.
     */
    private final TradeConditionField tradeCondition = new TradeConditionField();

    /**
     * Class Fee Type
     */
    private final ClassFeeTypeField classFeeType = new ClassFeeTypeField();

    /**
     * Option leg: This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Sapphire
     */
    private final SapphireBboPostingIncrementIndicatorField sapphireBboPostingIncrementIndicator = new SapphireBboPostingIncrementIndicatorField();

    /**
     * Option leg: Market where a customer order was traded after routing from Sapphire
     */
    private final ExecutionExchangeField executionExchange = new ExecutionExchangeField();

    /**
     * This contains 0 (zero) for trades at Sapphire. For trades resulting from Orders routed to other exchanges, this contains total routed quantity that will be useful in calculating away-exchange block size billing rate.
     */
    private final RoutedOrderQuantityField routedOrderQuantity = new RoutedOrderQuantityField();

    /**
     * Market State
     */
    private final MarketStateField marketState = new MarketStateField();

    /**
     * Free Trading Condition
     */
    private final FreeTradingConditionField freeTradingCondition = new FreeTradingConditionField();

    /**
     * Stock leg: Stock trading/reporting venue that will report and clear the stock leg trade.
     */
    private final StockExecutionDestinationField stockExecutionDestination = new StockExecutionDestinationField();

    /**
     * FIX Liquidity Role
     */
    private final FixLiquidityRoleField fixLiquidityRole = new FixLiquidityRoleField();

    /**
     * Contra Liquidity Type
     */
    private final ContraLiquidityTypeField contraLiquidityType = new ContraLiquidityTypeField();

    /**
     * Contra FIX Liquidity Role
     */
    private final ContraFixLiquidityRoleField contraFixLiquidityRole = new ContraFixLiquidityRoleField();

    /**
     * For Trades due to FIX Orders: MPID of the EEM/OFP (SenderSubID field in FIX order; Note that this will be different than Clearing MPID for MM FIX orders). For Trades due to Binary Orders: MM MPID.
     */
    private final ExecutingMpidField executingMpid = new ExecutingMpidField();

    /**
     * For Trades due to FIX Orders: Format: YYYYMMDD. For Binary orders: zero.
     */
    private final OrderDateField orderDate = new OrderDateField();

    /**
     * For Trades due to FIX Orders: Firm assigned Order ID sent via the ClOrdID FIX field. For Trades due to Binary Orders: Spaces.
     */
    private final FixOrderIdField fixOrderId = new FixOrderIdField();

    /**
     * For Trades due to Binary Orders: Firm assigned Client Order ID. For Trades due to FIX Orders: zero.
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * For Trades due to Binary Orders: Firm assigned Client Message ID of the bulk liquidity message. For Trades due to FIX Orders: zero.
     */
    private final ClientMessageIdField clientMessageId = new ClientMessageIdField();

    /**
     * For Trades due to Binary orders: Index assigned by Sapphire to each liquidity unit in bulk liquidity message (Index = liquidity unit position in the bulk liquidity message). For Trades due to FIX Orders: zero.
     */
    private final BulkLiquidityIndexField bulkLiquidityIndex = new BulkLiquidityIndexField();

    /**
     * Option leg: Open/Close Indicator
     */
    private final OpenCloseIndicatorField openCloseIndicator = new OpenCloseIndicatorField();

    /**
     * Pertains to this side.
     */
    private final LiquidityTypeField liquidityType = new LiquidityTypeField();

    /**
     * Pertains to this side.
     */
    private final LiquidityIndicatorField liquidityIndicator = new LiquidityIndicatorField();

    /**
     * TimeInForce
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Client specified ID in FIX Complex order for the leg corresponding to the option in this trade.
     */
    private final LegReferenceIdField legReferenceId = new LegReferenceIdField();

    /**
     * Stock Short Sell indicator
     */
    private final StockShortSellIndicatorField stockShortSellIndicator = new StockShortSellIndicatorField();

    /**
     * Option leg: MPID of the member. Stock leg: Underlying MPID or the DTC Account number
     */
    private final ClearingMpidField clearingMpid = new ClearingMpidField();

    /**
     * Member Type
     */
    private final MemberTypeField memberType = new MemberTypeField();

    /**
     * Origin
     */
    private final OriginField origin = new OriginField();

    /**
     * Option leg: OCC Clearing number. Stock leg: 0 (zero)
     */
    private final ClearingNumberField clearingNumber = new ClearingNumberField();

    /**
     * Option leg: CMTA in case of a give-up trade. Stock leg: 0 (zero)
     */
    private final CmtaField cmta = new CmtaField();

    /**
     * Sub or multi account ID specified in order
     */
    private final MultiAccountField multiAccount = new MultiAccountField();

    /**
     * Account ID that is supplied in the order
     */
    private final AccountIdField accountId = new AccountIdField();

    /**
     * Supplementary ID supplied in the Text field of the FIX order and Additional Text field of MEO orders
     */
    private final SupplementaryIdField supplementaryId = new SupplementaryIdField();

    /**
     * Individual Allocation ID (Tag 467) for each Cross Order participant supplied in the FIX New Order Cross or New Order Cross - Multileg. If not applicable, filled with spaces
     */
    private final AllocationIdField allocationId = new AllocationIdField();

    /**
     * Order Capacity
     */
    private final OrderCapacityField orderCapacity = new OrderCapacityField();

    /**
     * Contra side: Option leg: MPID of the member. Stock leg: Underlying MPID or the DTC Account number
     */
    private final MpidField mpid = new MpidField();

    /**
     * Member Type
     */
    private final ContraMemberTypeField contraMemberType = new ContraMemberTypeField();

    /**
     * Origin
     */
    private final ContraOriginField contraOrigin = new ContraOriginField();

    /**
     * Option leg: OCC Clearing number. Stock leg: 0 (zero)
     */
    private final ContraClearingNumberField contraClearingNumber = new ContraClearingNumberField();

    /**
     * Option leg: CMTA in case of a give-up trade. Stock leg: 0 (zero)
     */
    private final ContraCmtaField contraCmta = new ContraCmtaField();

    /**
     * ContraTimeInForce
     */
    private final ContraTimeInForceField contraTimeInForce = new ContraTimeInForceField();

    /**
     * Order Capacity
     */
    private final ContraOrderCapacityField contraOrderCapacity = new ContraOrderCapacityField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(processingTime, tradeTime, tradeAsOfDate, tradeAction, tradeType, tradeId, executionId, correctionNumber, transactionId, referenceTradeTime, referenceTradeId, referenceCorrectionNumber, correctionType, strategyId, productId, underlyingSymbol, underlyingType, securitySymbol, expirationDate, strikePrice, callOrPut, side, price, size, tradeCondition, classFeeType, sapphireBboPostingIncrementIndicator, executionExchange, routedOrderQuantity, marketState, freeTradingCondition, stockExecutionDestination, fixLiquidityRole, contraLiquidityType, contraFixLiquidityRole, executingMpid, orderDate, fixOrderId, clientOrderId, clientMessageId, bulkLiquidityIndex, openCloseIndicator, liquidityType, liquidityIndicator, timeInForce, legReferenceId, stockShortSellIndicator, clearingMpid, memberType, origin, clearingNumber, cmta, multiAccount, accountId, supplementaryId, allocationId, orderCapacity, mpid, contraMemberType, contraOrigin, contraClearingNumber, contraCmta, contraTimeInForce, contraOrderCapacity);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time at which Sapphire system (Matching Engine) processed this trade.
     *
     * @return the ProcessingTime field
     */
    public ProcessingTimeField processingTime() {
        return processingTime;
    }

    /**
     * Automatic Trades: Time at which the Matching Engine created this trade. Will be same as Processing Time. Manual Trades: Trade Time of the new manual trade. Trades cancels, corrections: Trade Time of the original trade.
     *
     * @return the TradeTime field
     */
    public TradeTimeField tradeTime() {
        return tradeTime;
    }

    /**
     * As-of Date for As-of Trades. Format: YYYYMMDD. Zero for non As-of Trades.
     *
     * @return the TradeAsOfDate field
     */
    public TradeAsOfDateField tradeAsOfDate() {
        return tradeAsOfDate;
    }

    /**
     * Note that New trades and Trade Cancel messages can also be generated due to a Clearing changing correction. See Correction Type field for details.
     *
     * @return the TradeAction field
     */
    public TradeActionField tradeAction() {
        return tradeAction;
    }

    /**
     * Trade Type
     *
     * @return the TradeType field
     */
    public TradeTypeField tradeType() {
        return tradeType;
    }

    /**
     * Sapphire assigned unique Trade ID for the day. For corrections and cancels, this is the trade ID of the original trade. When used in conjunction with Correction Number, Side and Trade Action, this is a unique identifier for each clearing trade.
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * Sapphire assigned unique Execution ID. Each side of the Clearing trade will have a unique Execution ID.
     *
     * @return the ExecutionId field
     */
    public ExecutionIdField executionId() {
        return executionId;
    }

    /**
     * Trade correction number. Used to identify version of the trade being corrected or canceled. Increments by 1 for each subsequent correction. While this is 0 for new trades, new trades resulting from corrections may have a non-zero number.
     *
     * @return the CorrectionNumber field
     */
    public CorrectionNumberField correctionNumber() {
        return correctionNumber;
    }

    /**
     * All clearing trades generated from a single Engine transaction will have the same transaction ID
     *
     * @return the TransactionId field
     */
    public TransactionIdField transactionId() {
        return transactionId;
    }

    /**
     * Time of the parent trade (version of this trade that was active prior to this correction) in case of a correction or a new trade generated due to correction. 0 otherwise.
     *
     * @return the ReferenceTradeTime field
     */
    public ReferenceTradeTimeField referenceTradeTime() {
        return referenceTradeTime;
    }

    /**
     * Trade ID of the parent trade in case of a correction or a new trade generated due to correction. 0 otherwise.
     *
     * @return the ReferenceTradeId field
     */
    public ReferenceTradeIdField referenceTradeId() {
        return referenceTradeId;
    }

    /**
     * Correction Number of the parent trade in case of a correction or a new trade generated due to correction. 0 otherwise.
     *
     * @return the ReferenceCorrectionNumber field
     */
    public ReferenceCorrectionNumberField referenceCorrectionNumber() {
        return referenceCorrectionNumber;
    }

    /**
     * Gives more information to the user when this is a correction.
     *
     * @return the CorrectionType field
     */
    public CorrectionTypeField correctionType() {
        return correctionType;
    }

    /**
     * Sapphire assigned unique Complex Strategy ID for the day. Populated only for complex trades, otherwise set to zero.
     *
     * @return the StrategyId field
     */
    public StrategyIdField strategyId() {
        return strategyId;
    }

    /**
     * Option leg: Sapphire Product ID mapped to a given option. It is assigned per trading session and is valid for that session. Stock leg: 0 (zero)
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * Underlying Symbol for the option or stock leg. Format for Stock Leg: OCC Options Underlying Symbol (default) or Stock Ticker Symbol (configurable)
     *
     * @return the UnderlyingSymbol field
     */
    public UnderlyingSymbolField underlyingSymbol() {
        return underlyingSymbol;
    }

    /**
     * Underlying Type
     *
     * @return the UnderlyingType field
     */
    public UnderlyingTypeField underlyingType() {
        return underlyingType;
    }

    /**
     * Option leg: Option Security Symbol. Stock leg: Filled with spaces = N/A (Not Applicable)
     *
     * @return the SecuritySymbol field
     */
    public SecuritySymbolField securitySymbol() {
        return securitySymbol;
    }

    /**
     * Option leg: Expiration date of the option in YYYYMMDD format. Stock leg: 0 (zero)
     *
     * @return the ExpirationDate field
     */
    public ExpirationDateField expirationDate() {
        return expirationDate;
    }

    /**
     * Option leg: Explicit strike price of the option. Refer to data types for field processing notes. Stock leg: 0 (zero)
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Option leg: Option Type
     *
     * @return the CallOrPut field
     */
    public CallOrPutField callOrPut() {
        return callOrPut;
    }

    /**
     * The side of the trade on which this receiver was involved in.
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Trade price. This is the corrected trade price if that price changed in a trade correction.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Number of option contracts or stock shares traded in this clearing trade. This is the corrected trade size if that size changed in a trade correction.
     *
     * @return the Size field
     */
    public SizeField size() {
        return size;
    }

    /**
     * See Appendix A for list of possible values. This is the corrected trade condition if that condition changed in a trade correction.
     *
     * @return the TradeCondition field
     */
    public TradeConditionField tradeCondition() {
        return tradeCondition;
    }

    /**
     * Class Fee Type
     *
     * @return the ClassFeeType field
     */
    public ClassFeeTypeField classFeeType() {
        return classFeeType;
    }

    /**
     * Option leg: This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Sapphire
     *
     * @return the SapphireBboPostingIncrementIndicator field
     */
    public SapphireBboPostingIncrementIndicatorField sapphireBboPostingIncrementIndicator() {
        return sapphireBboPostingIncrementIndicator;
    }

    /**
     * Option leg: Market where a customer order was traded after routing from Sapphire
     *
     * @return the ExecutionExchange field
     */
    public ExecutionExchangeField executionExchange() {
        return executionExchange;
    }

    /**
     * This contains 0 (zero) for trades at Sapphire. For trades resulting from Orders routed to other exchanges, this contains total routed quantity that will be useful in calculating away-exchange block size billing rate.
     *
     * @return the RoutedOrderQuantity field
     */
    public RoutedOrderQuantityField routedOrderQuantity() {
        return routedOrderQuantity;
    }

    /**
     * Market State
     *
     * @return the MarketState field
     */
    public MarketStateField marketState() {
        return marketState;
    }

    /**
     * Free Trading Condition
     *
     * @return the FreeTradingCondition field
     */
    public FreeTradingConditionField freeTradingCondition() {
        return freeTradingCondition;
    }

    /**
     * Stock leg: Stock trading/reporting venue that will report and clear the stock leg trade.
     *
     * @return the StockExecutionDestination field
     */
    public StockExecutionDestinationField stockExecutionDestination() {
        return stockExecutionDestination;
    }

    /**
     * FIX Liquidity Role
     *
     * @return the FixLiquidityRole field
     */
    public FixLiquidityRoleField fixLiquidityRole() {
        return fixLiquidityRole;
    }

    /**
     * Contra Liquidity Type
     *
     * @return the ContraLiquidityType field
     */
    public ContraLiquidityTypeField contraLiquidityType() {
        return contraLiquidityType;
    }

    /**
     * Contra FIX Liquidity Role
     *
     * @return the ContraFixLiquidityRole field
     */
    public ContraFixLiquidityRoleField contraFixLiquidityRole() {
        return contraFixLiquidityRole;
    }

    /**
     * For Trades due to FIX Orders: MPID of the EEM/OFP (SenderSubID field in FIX order; Note that this will be different than Clearing MPID for MM FIX orders). For Trades due to Binary Orders: MM MPID.
     *
     * @return the ExecutingMpid field
     */
    public ExecutingMpidField executingMpid() {
        return executingMpid;
    }

    /**
     * For Trades due to FIX Orders: Format: YYYYMMDD. For Binary orders: zero.
     *
     * @return the OrderDate field
     */
    public OrderDateField orderDate() {
        return orderDate;
    }

    /**
     * For Trades due to FIX Orders: Firm assigned Order ID sent via the ClOrdID FIX field. For Trades due to Binary Orders: Spaces.
     *
     * @return the FixOrderId field
     */
    public FixOrderIdField fixOrderId() {
        return fixOrderId;
    }

    /**
     * For Trades due to Binary Orders: Firm assigned Client Order ID. For Trades due to FIX Orders: zero.
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * For Trades due to Binary Orders: Firm assigned Client Message ID of the bulk liquidity message. For Trades due to FIX Orders: zero.
     *
     * @return the ClientMessageId field
     */
    public ClientMessageIdField clientMessageId() {
        return clientMessageId;
    }

    /**
     * For Trades due to Binary orders: Index assigned by Sapphire to each liquidity unit in bulk liquidity message (Index = liquidity unit position in the bulk liquidity message). For Trades due to FIX Orders: zero.
     *
     * @return the BulkLiquidityIndex field
     */
    public BulkLiquidityIndexField bulkLiquidityIndex() {
        return bulkLiquidityIndex;
    }

    /**
     * Option leg: Open/Close Indicator
     *
     * @return the OpenCloseIndicator field
     */
    public OpenCloseIndicatorField openCloseIndicator() {
        return openCloseIndicator;
    }

    /**
     * Pertains to this side.
     *
     * @return the LiquidityType field
     */
    public LiquidityTypeField liquidityType() {
        return liquidityType;
    }

    /**
     * Pertains to this side.
     *
     * @return the LiquidityIndicator field
     */
    public LiquidityIndicatorField liquidityIndicator() {
        return liquidityIndicator;
    }

    /**
     * TimeInForce
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * Client specified ID in FIX Complex order for the leg corresponding to the option in this trade.
     *
     * @return the LegReferenceId field
     */
    public LegReferenceIdField legReferenceId() {
        return legReferenceId;
    }

    /**
     * Stock Short Sell indicator
     *
     * @return the StockShortSellIndicator field
     */
    public StockShortSellIndicatorField stockShortSellIndicator() {
        return stockShortSellIndicator;
    }

    /**
     * Option leg: MPID of the member. Stock leg: Underlying MPID or the DTC Account number
     *
     * @return the ClearingMpid field
     */
    public ClearingMpidField clearingMpid() {
        return clearingMpid;
    }

    /**
     * Member Type
     *
     * @return the MemberType field
     */
    public MemberTypeField memberType() {
        return memberType;
    }

    /**
     * Origin
     *
     * @return the Origin field
     */
    public OriginField origin() {
        return origin;
    }

    /**
     * Option leg: OCC Clearing number. Stock leg: 0 (zero)
     *
     * @return the ClearingNumber field
     */
    public ClearingNumberField clearingNumber() {
        return clearingNumber;
    }

    /**
     * Option leg: CMTA in case of a give-up trade. Stock leg: 0 (zero)
     *
     * @return the Cmta field
     */
    public CmtaField cmta() {
        return cmta;
    }

    /**
     * Sub or multi account ID specified in order
     *
     * @return the MultiAccount field
     */
    public MultiAccountField multiAccount() {
        return multiAccount;
    }

    /**
     * Account ID that is supplied in the order
     *
     * @return the AccountId field
     */
    public AccountIdField accountId() {
        return accountId;
    }

    /**
     * Supplementary ID supplied in the Text field of the FIX order and Additional Text field of MEO orders
     *
     * @return the SupplementaryId field
     */
    public SupplementaryIdField supplementaryId() {
        return supplementaryId;
    }

    /**
     * Individual Allocation ID (Tag 467) for each Cross Order participant supplied in the FIX New Order Cross or New Order Cross - Multileg. If not applicable, filled with spaces
     *
     * @return the AllocationId field
     */
    public AllocationIdField allocationId() {
        return allocationId;
    }

    /**
     * Order Capacity
     *
     * @return the OrderCapacity field
     */
    public OrderCapacityField orderCapacity() {
        return orderCapacity;
    }

    /**
     * Contra side: Option leg: MPID of the member. Stock leg: Underlying MPID or the DTC Account number
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Member Type
     *
     * @return the ContraMemberType field
     */
    public ContraMemberTypeField contraMemberType() {
        return contraMemberType;
    }

    /**
     * Origin
     *
     * @return the ContraOrigin field
     */
    public ContraOriginField contraOrigin() {
        return contraOrigin;
    }

    /**
     * Option leg: OCC Clearing number. Stock leg: 0 (zero)
     *
     * @return the ContraClearingNumber field
     */
    public ContraClearingNumberField contraClearingNumber() {
        return contraClearingNumber;
    }

    /**
     * Option leg: CMTA in case of a give-up trade. Stock leg: 0 (zero)
     *
     * @return the ContraCmta field
     */
    public ContraCmtaField contraCmta() {
        return contraCmta;
    }

    /**
     * ContraTimeInForce
     *
     * @return the ContraTimeInForce field
     */
    public ContraTimeInForceField contraTimeInForce() {
        return contraTimeInForce;
    }

    /**
     * Order Capacity
     *
     * @return the ContraOrderCapacity field
     */
    public ContraOrderCapacityField contraOrderCapacity() {
        return contraOrderCapacity;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!processingTime.parse(data, cursor)) {
            return false;
        }
        cursor += ProcessingTimeField.BYTE_LENGTH;
        if (!tradeTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTimeField.BYTE_LENGTH;
        if (!tradeAsOfDate.parse(data, cursor)) {
            return false;
        }
        cursor += TradeAsOfDateField.BYTE_LENGTH;
        if (!tradeAction.parse(data, cursor)) {
            return false;
        }
        cursor += TradeActionField.BYTE_LENGTH;
        if (!tradeType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTypeField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
        if (!executionId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionIdField.BYTE_LENGTH;
        if (!correctionNumber.parse(data, cursor)) {
            return false;
        }
        cursor += CorrectionNumberField.BYTE_LENGTH;
        if (!transactionId.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionIdField.BYTE_LENGTH;
        if (!referenceTradeTime.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceTradeTimeField.BYTE_LENGTH;
        if (!referenceTradeId.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceTradeIdField.BYTE_LENGTH;
        if (!referenceCorrectionNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceCorrectionNumberField.BYTE_LENGTH;
        if (!correctionType.parse(data, cursor)) {
            return false;
        }
        cursor += CorrectionTypeField.BYTE_LENGTH;
        if (!strategyId.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyIdField.BYTE_LENGTH;
        cursor += 16; // padding
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!underlyingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolField.BYTE_LENGTH;
        if (!underlyingType.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingTypeField.BYTE_LENGTH;
        if (!securitySymbol.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolField.BYTE_LENGTH;
        if (!expirationDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationDateField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!callOrPut.parse(data, cursor)) {
            return false;
        }
        cursor += CallOrPutField.BYTE_LENGTH;
        cursor += 8; // padding
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!size.parse(data, cursor)) {
            return false;
        }
        cursor += SizeField.BYTE_LENGTH;
        if (!tradeCondition.parse(data, cursor)) {
            return false;
        }
        cursor += TradeConditionField.BYTE_LENGTH;
        cursor += 8; // padding
        if (!classFeeType.parse(data, cursor)) {
            return false;
        }
        cursor += ClassFeeTypeField.BYTE_LENGTH;
        if (!sapphireBboPostingIncrementIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += SapphireBboPostingIncrementIndicatorField.BYTE_LENGTH;
        if (!executionExchange.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionExchangeField.BYTE_LENGTH;
        if (!routedOrderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += RoutedOrderQuantityField.BYTE_LENGTH;
        if (!marketState.parse(data, cursor)) {
            return false;
        }
        cursor += MarketStateField.BYTE_LENGTH;
        if (!freeTradingCondition.parse(data, cursor)) {
            return false;
        }
        cursor += FreeTradingConditionField.BYTE_LENGTH;
        if (!stockExecutionDestination.parse(data, cursor)) {
            return false;
        }
        cursor += StockExecutionDestinationField.BYTE_LENGTH;
        if (!fixLiquidityRole.parse(data, cursor)) {
            return false;
        }
        cursor += FixLiquidityRoleField.BYTE_LENGTH;
        if (!contraLiquidityType.parse(data, cursor)) {
            return false;
        }
        cursor += ContraLiquidityTypeField.BYTE_LENGTH;
        if (!contraFixLiquidityRole.parse(data, cursor)) {
            return false;
        }
        cursor += ContraFixLiquidityRoleField.BYTE_LENGTH;
        cursor += 16; // padding
        if (!executingMpid.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutingMpidField.BYTE_LENGTH;
        if (!orderDate.parse(data, cursor)) {
            return false;
        }
        cursor += OrderDateField.BYTE_LENGTH;
        if (!fixOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += FixOrderIdField.BYTE_LENGTH;
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!clientMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientMessageIdField.BYTE_LENGTH;
        if (!bulkLiquidityIndex.parse(data, cursor)) {
            return false;
        }
        cursor += BulkLiquidityIndexField.BYTE_LENGTH;
        if (!openCloseIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseIndicatorField.BYTE_LENGTH;
        if (!liquidityType.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityTypeField.BYTE_LENGTH;
        if (!liquidityIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityIndicatorField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!legReferenceId.parse(data, cursor)) {
            return false;
        }
        cursor += LegReferenceIdField.BYTE_LENGTH;
        if (!stockShortSellIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += StockShortSellIndicatorField.BYTE_LENGTH;
        cursor += 14; // padding
        if (!clearingMpid.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingMpidField.BYTE_LENGTH;
        if (!memberType.parse(data, cursor)) {
            return false;
        }
        cursor += MemberTypeField.BYTE_LENGTH;
        if (!origin.parse(data, cursor)) {
            return false;
        }
        cursor += OriginField.BYTE_LENGTH;
        if (!clearingNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingNumberField.BYTE_LENGTH;
        if (!cmta.parse(data, cursor)) {
            return false;
        }
        cursor += CmtaField.BYTE_LENGTH;
        if (!multiAccount.parse(data, cursor)) {
            return false;
        }
        cursor += MultiAccountField.BYTE_LENGTH;
        if (!accountId.parse(data, cursor)) {
            return false;
        }
        cursor += AccountIdField.BYTE_LENGTH;
        if (!supplementaryId.parse(data, cursor)) {
            return false;
        }
        cursor += SupplementaryIdField.BYTE_LENGTH;
        if (!allocationId.parse(data, cursor)) {
            return false;
        }
        cursor += AllocationIdField.BYTE_LENGTH;
        if (!orderCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += OrderCapacityField.BYTE_LENGTH;
        cursor += 11; // padding
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!contraMemberType.parse(data, cursor)) {
            return false;
        }
        cursor += ContraMemberTypeField.BYTE_LENGTH;
        if (!contraOrigin.parse(data, cursor)) {
            return false;
        }
        cursor += ContraOriginField.BYTE_LENGTH;
        if (!contraClearingNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ContraClearingNumberField.BYTE_LENGTH;
        if (!contraCmta.parse(data, cursor)) {
            return false;
        }
        cursor += ContraCmtaField.BYTE_LENGTH;
        if (!contraTimeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += ContraTimeInForceField.BYTE_LENGTH;
        if (!contraOrderCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += ContraOrderCapacityField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = processingTime.encode(data, cursor);
        cursor = tradeTime.encode(data, cursor);
        cursor = tradeAsOfDate.encode(data, cursor);
        cursor = tradeAction.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = executionId.encode(data, cursor);
        cursor = correctionNumber.encode(data, cursor);
        cursor = transactionId.encode(data, cursor);
        cursor = referenceTradeTime.encode(data, cursor);
        cursor = referenceTradeId.encode(data, cursor);
        cursor = referenceCorrectionNumber.encode(data, cursor);
        cursor = correctionType.encode(data, cursor);
        cursor = strategyId.encode(data, cursor);
        if (buffer != null && buffer.length >= 73) {
            System.arraycopy(buffer, 57, data, cursor, 16); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 16, (byte) 0); // padding
        }
        cursor += 16;
        cursor = productId.encode(data, cursor);
        cursor = underlyingSymbol.encode(data, cursor);
        cursor = underlyingType.encode(data, cursor);
        cursor = securitySymbol.encode(data, cursor);
        cursor = expirationDate.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = callOrPut.encode(data, cursor);
        if (buffer != null && buffer.length >= 112) {
            System.arraycopy(buffer, 104, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = side.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = size.encode(data, cursor);
        cursor = tradeCondition.encode(data, cursor);
        if (buffer != null && buffer.length >= 130) {
            System.arraycopy(buffer, 122, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = classFeeType.encode(data, cursor);
        cursor = sapphireBboPostingIncrementIndicator.encode(data, cursor);
        cursor = executionExchange.encode(data, cursor);
        cursor = routedOrderQuantity.encode(data, cursor);
        cursor = marketState.encode(data, cursor);
        cursor = freeTradingCondition.encode(data, cursor);
        cursor = stockExecutionDestination.encode(data, cursor);
        cursor = fixLiquidityRole.encode(data, cursor);
        cursor = contraLiquidityType.encode(data, cursor);
        cursor = contraFixLiquidityRole.encode(data, cursor);
        if (buffer != null && buffer.length >= 159) {
            System.arraycopy(buffer, 143, data, cursor, 16); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 16, (byte) 0); // padding
        }
        cursor += 16;
        cursor = executingMpid.encode(data, cursor);
        cursor = orderDate.encode(data, cursor);
        cursor = fixOrderId.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
        cursor = clientMessageId.encode(data, cursor);
        cursor = bulkLiquidityIndex.encode(data, cursor);
        cursor = openCloseIndicator.encode(data, cursor);
        cursor = liquidityType.encode(data, cursor);
        cursor = liquidityIndicator.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = legReferenceId.encode(data, cursor);
        cursor = stockShortSellIndicator.encode(data, cursor);
        if (buffer != null && buffer.length >= 230) {
            System.arraycopy(buffer, 216, data, cursor, 14); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 14, (byte) 0); // padding
        }
        cursor += 14;
        cursor = clearingMpid.encode(data, cursor);
        cursor = memberType.encode(data, cursor);
        cursor = origin.encode(data, cursor);
        cursor = clearingNumber.encode(data, cursor);
        cursor = cmta.encode(data, cursor);
        cursor = multiAccount.encode(data, cursor);
        cursor = accountId.encode(data, cursor);
        cursor = supplementaryId.encode(data, cursor);
        cursor = allocationId.encode(data, cursor);
        cursor = orderCapacity.encode(data, cursor);
        if (buffer != null && buffer.length >= 288) {
            System.arraycopy(buffer, 277, data, cursor, 11); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 11, (byte) 0); // padding
        }
        cursor += 11;
        cursor = mpid.encode(data, cursor);
        cursor = contraMemberType.encode(data, cursor);
        cursor = contraOrigin.encode(data, cursor);
        cursor = contraClearingNumber.encode(data, cursor);
        cursor = contraCmta.encode(data, cursor);
        cursor = contraTimeInForce.encode(data, cursor);
        cursor = contraOrderCapacity.encode(data, cursor);
        if (buffer != null && buffer.length >= 318) {
            System.arraycopy(buffer, 304, data, cursor, 14); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 14, (byte) 0); // padding
        }
        cursor += 14;
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "ProcessingTime" -> Optional.of(processingTime);
            case "TradeTime" -> Optional.of(tradeTime);
            case "TradeAsOfDate" -> Optional.of(tradeAsOfDate);
            case "TradeAction" -> Optional.of(tradeAction);
            case "TradeType" -> Optional.of(tradeType);
            case "TradeId" -> Optional.of(tradeId);
            case "ExecutionId" -> Optional.of(executionId);
            case "CorrectionNumber" -> Optional.of(correctionNumber);
            case "TransactionId" -> Optional.of(transactionId);
            case "ReferenceTradeTime" -> Optional.of(referenceTradeTime);
            case "ReferenceTradeId" -> Optional.of(referenceTradeId);
            case "ReferenceCorrectionNumber" -> Optional.of(referenceCorrectionNumber);
            case "CorrectionType" -> Optional.of(correctionType);
            case "StrategyId" -> Optional.of(strategyId);
            case "ProductId" -> Optional.of(productId);
            case "UnderlyingSymbol" -> Optional.of(underlyingSymbol);
            case "UnderlyingType" -> Optional.of(underlyingType);
            case "SecuritySymbol" -> Optional.of(securitySymbol);
            case "ExpirationDate" -> Optional.of(expirationDate);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "CallOrPut" -> Optional.of(callOrPut);
            case "Side" -> Optional.of(side);
            case "Price" -> Optional.of(price);
            case "Size" -> Optional.of(size);
            case "TradeCondition" -> Optional.of(tradeCondition);
            case "ClassFeeType" -> Optional.of(classFeeType);
            case "SapphireBboPostingIncrementIndicator" -> Optional.of(sapphireBboPostingIncrementIndicator);
            case "ExecutionExchange" -> Optional.of(executionExchange);
            case "RoutedOrderQuantity" -> Optional.of(routedOrderQuantity);
            case "MarketState" -> Optional.of(marketState);
            case "FreeTradingCondition" -> Optional.of(freeTradingCondition);
            case "StockExecutionDestination" -> Optional.of(stockExecutionDestination);
            case "FixLiquidityRole" -> Optional.of(fixLiquidityRole);
            case "ContraLiquidityType" -> Optional.of(contraLiquidityType);
            case "ContraFixLiquidityRole" -> Optional.of(contraFixLiquidityRole);
            case "ExecutingMpid" -> Optional.of(executingMpid);
            case "OrderDate" -> Optional.of(orderDate);
            case "FixOrderId" -> Optional.of(fixOrderId);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "ClientMessageId" -> Optional.of(clientMessageId);
            case "BulkLiquidityIndex" -> Optional.of(bulkLiquidityIndex);
            case "OpenCloseIndicator" -> Optional.of(openCloseIndicator);
            case "LiquidityType" -> Optional.of(liquidityType);
            case "LiquidityIndicator" -> Optional.of(liquidityIndicator);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "LegReferenceId" -> Optional.of(legReferenceId);
            case "StockShortSellIndicator" -> Optional.of(stockShortSellIndicator);
            case "ClearingMpid" -> Optional.of(clearingMpid);
            case "MemberType" -> Optional.of(memberType);
            case "Origin" -> Optional.of(origin);
            case "ClearingNumber" -> Optional.of(clearingNumber);
            case "Cmta" -> Optional.of(cmta);
            case "MultiAccount" -> Optional.of(multiAccount);
            case "AccountId" -> Optional.of(accountId);
            case "SupplementaryId" -> Optional.of(supplementaryId);
            case "AllocationId" -> Optional.of(allocationId);
            case "OrderCapacity" -> Optional.of(orderCapacity);
            case "Mpid" -> Optional.of(mpid);
            case "ContraMemberType" -> Optional.of(contraMemberType);
            case "ContraOrigin" -> Optional.of(contraOrigin);
            case "ContraClearingNumber" -> Optional.of(contraClearingNumber);
            case "ContraCmta" -> Optional.of(contraCmta);
            case "ContraTimeInForce" -> Optional.of(contraTimeInForce);
            case "ContraOrderCapacity" -> Optional.of(contraOrderCapacity);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
