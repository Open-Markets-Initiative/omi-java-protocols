package omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.Account2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AccountBolsa2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AccountBolsaField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AccountField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AccountMember2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AccountMemberField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AccruedInterestAmtField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AccruedInterestRatePField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AggressorIndicator2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AggressorIndicatorField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AlgoFlagField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AlgorithmicTradeIndicator2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AlgorithmicTradeIndicatorField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AltLastPxField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AltPrice2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AltPriceField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AmendedTradeDateField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AmendedTradeTypeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.BencRfptFlagField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.BrokerTextField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.BrokerTraderField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.CcpCode2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.CcpCodeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ClientDataId2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ClientDataIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ClientId2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ClientIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.CrossId2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.CrossIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.DeaFlag2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.DeaFlagField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.DecisorId2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.DecisorIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.DeferralWaiverField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.DesignationField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.DisplayQty2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.DisplayQtyField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.EndCashField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.EntryDate2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.EntryDateField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ExecRefIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ExecutorId2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ExecutorIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.GrossTradeAmtField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.LastCapacity2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.LastCapacityField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.LastChangeFlagField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.LastPxField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.LastQtyField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.LiquidityProvisionActivity2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.LiquidityProvisionActivityField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.MarketMechanismField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.MarketSegmentIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.Member2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.MemberField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.OrdStatus2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.OrdStatusField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.OrderId2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.OrderIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.OrderQty2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.OrderQtyField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.OrderSecurityCode2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.OrderSecurityCodeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.Persistence2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.PersistenceField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.PostDeferralPublicationTypeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.PreTradeTransparencyWaiverField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.Price2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.PriceField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.Priority2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.PriorityField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.PublishDateAndTimeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ReceivedDeptId2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ReceivedDeptIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.RequestId2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.RequestIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SecondaryExecId2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SecondaryExecIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SecondaryOrderId2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SecondaryOrderIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SecurityCodeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SequenceNumberField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SettlDate2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SettlDateField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SubMember2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SubMemberField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.TradeDateField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.TradePriceConditionField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.TradeSessionDateField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.TradeTypeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.Trader2Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.TraderField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.TradingSessionIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.TransactionCategoryField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.TransactionDateAndTimeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.TrdMatchIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.PrintOptions;

/**
 * Represents the TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage message from the MarketAndOrder protocol.
 *
 * <p>Sent by the server to inform about a trade produced due to any reason other than order matching, also to inform about trades produced due to order matching in a Dark pool. The user is involved in the trade both as Buyer and Seller</p>
 */
public final class TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 367;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Trade Amendment Or Cancellation 2 Legs Private Information Message";

    /**
     * Message sequence number
     */
    private final SequenceNumberField sequenceNumber = new SequenceNumberField();

    /**
     * Instrument (or Book) code
     */
    private final SecurityCodeField securityCode = new SecurityCodeField();

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     */
    private final TransactionDateAndTimeField transactionDateAndTime = new TransactionDateAndTimeField();

    /**
     * Segment MIC Code
     */
    private final MarketSegmentIdField marketSegmentId = new MarketSegmentIdField();

    /**
     * Trading mode
     */
    private final TradingSessionIdField tradingSessionId = new TradingSessionIdField();

    /**
     * System Trade Number
     */
    private final TrdMatchIdField trdMatchId = new TrdMatchIdField();

    /**
     * Trade type
     */
    private final TradeTypeField tradeType = new TradeTypeField();

    /**
     * Trade price
     */
    private final LastPxField lastPx = new LastPxField();

    /**
     * Current trade volume
     */
    private final LastQtyField lastQty = new LastQtyField();

    /**
     * Premium / Trade amount
     */
    private final GrossTradeAmtField grossTradeAmt = new GrossTradeAmtField();

    /**
     * Trade situation
     */
    private final DesignationField designation = new DesignationField();

    /**
     * Market Mechanism
     */
    private final MarketMechanismField marketMechanism = new MarketMechanismField();

    /**
     * Algorithmic flag indicator
     */
    private final AlgoFlagField algoFlag = new AlgoFlagField();

    /**
     * Trade yield or percent of par
     */
    private final AltLastPxField altLastPx = new AltLastPxField();

    /**
     * Accrued Interest amount
     */
    private final AccruedInterestAmtField accruedInterestAmt = new AccruedInterestAmtField();

    /**
     * Interest rate of coupon
     */
    private final AccruedInterestRatePField accruedInterestRateP = new AccruedInterestRatePField();

    /**
     * Settlement date
     */
    private final SettlDateField settlDate = new SettlDateField();

    /**
     * Transaction Category
     */
    private final TransactionCategoryField transactionCategory = new TransactionCategoryField();

    /**
     * Indicates if this trade changes the instrument Last price
     */
    private final LastChangeFlagField lastChangeFlag = new LastChangeFlagField();

    /**
     * Benchmark or Reference Price Indicator MMT
     */
    private final BencRfptFlagField bencRfptFlag = new BencRfptFlagField();

    /**
     * MMT 3.8
     */
    private final TradePriceConditionField tradePriceCondition = new TradePriceConditionField();

    /**
     * Pre-trade transparency waiver
     */
    private final PreTradeTransparencyWaiverField preTradeTransparencyWaiver = new PreTradeTransparencyWaiverField();

    /**
     * Deferral Waiver
     */
    private final DeferralWaiverField deferralWaiver = new DeferralWaiverField();

    /**
     * Post-deferral publication type
     */
    private final PostDeferralPublicationTypeField postDeferralPublicationType = new PostDeferralPublicationTypeField();

    /**
     * Publication Date and Time in nanoseconds since 1-jan-1970 UTC
     */
    private final PublishDateAndTimeField publishDateAndTime = new PublishDateAndTimeField();

    /**
     * Trade date and time
     */
    private final TradeDateField tradeDate = new TradeDateField();

    /**
     * Trade Session Date
     */
    private final TradeSessionDateField tradeSessionDate = new TradeSessionDateField();

    /**
     * Settlement date of the second leg
     */
    private final SettlDate2Field settlDate2 = new SettlDate2Field();

    /**
     * Amount to be settled at the end of the Repo Trade
     */
    private final EndCashField endCash = new EndCashField();

    /**
     * Trade type of the amended/cancelled trade
     */
    private final AmendedTradeTypeField amendedTradeType = new AmendedTradeTypeField();

    /**
     * System Trade Number of the amended/cancelled trade
     */
    private final ExecRefIdField execRefId = new ExecRefIdField();

    /**
     * Date of the amended/cancelled trade
     */
    private final AmendedTradeDateField amendedTradeDate = new AmendedTradeDateField();

    /**
     * Broker Trader
     */
    private final BrokerTraderField brokerTrader = new BrokerTraderField();

    /**
     * Broker Text
     */
    private final BrokerTextField brokerText = new BrokerTextField();

    /**
     * System Order Number
     */
    private final SecondaryOrderIdField secondaryOrderId = new SecondaryOrderIdField();

    /**
     * System order entry date (when System Order Number was assigned)
     */
    private final EntryDateField entryDate = new EntryDateField();

    /**
     * Priority
     */
    private final PriorityField priority = new PriorityField();

    /**
     * Limit price
     */
    private final PriceField price = new PriceField();

    /**
     * Visible pending volume
     */
    private final DisplayQtyField displayQty = new DisplayQtyField();

    /**
     * Yield or percent of par
     */
    private final AltPriceField altPrice = new AltPriceField();

    /**
     * Application Order ID (unique at security level)
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * History number
     */
    private final SecondaryExecIdField secondaryExecId = new SecondaryExecIdField();

    /**
     * Total order volume
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Order Status
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * CCP Code
     */
    private final CcpCodeField ccpCode = new CcpCodeField();

    /**
     * Passive or aggressive indicator
     */
    private final AggressorIndicatorField aggressorIndicator = new AggressorIndicatorField();

    /**
     * Request ID (for application feedback)
     */
    private final RequestIdField requestId = new RequestIdField();

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     */
    private final ClientDataIdField clientDataId = new ClientDataIdField();

    /**
     * Algorithmic flag indicator
     */
    private final AlgorithmicTradeIndicatorField algorithmicTradeIndicator = new AlgorithmicTradeIndicatorField();

    /**
     * Mifid II ClientID
     */
    private final ClientIdField clientId = new ClientIdField();

    /**
     * Client code
     */
    private final AccountBolsaField accountBolsa = new AccountBolsaField();

    /**
     * Account
     */
    private final AccountField account = new AccountField();

    /**
     * Direct Electronic Access indicator
     */
    private final DeaFlagField deaFlag = new DeaFlagField();

    /**
     * MIFID II DecisorID
     */
    private final DecisorIdField decisorId = new DecisorIdField();

    /**
     * Mifid II ExecutorID
     */
    private final ExecutorIdField executorId = new ExecutorIdField();

    /**
     * Liquidity Provision Activity Flag
     */
    private final LiquidityProvisionActivityField liquidityProvisionActivity = new LiquidityProvisionActivityField();

    /**
     * Account Member
     */
    private final AccountMemberField accountMember = new AccountMemberField();

    /**
     * Last Capacity
     */
    private final LastCapacityField lastCapacity = new LastCapacityField();

    /**
     * Received Dept Id
     */
    private final ReceivedDeptIdField receivedDeptId = new ReceivedDeptIdField();

    /**
     * Persistence type
     */
    private final PersistenceField persistence = new PersistenceField();

    /**
     * Member
     */
    private final MemberField member = new MemberField();

    /**
     * Trader
     */
    private final TraderField trader = new TraderField();

    /**
     * Submember code
     */
    private final SubMemberField subMember = new SubMemberField();

    /**
     * Cross Trade Unique Identifier
     */
    private final CrossIdField crossId = new CrossIdField();

    /**
     * Order instrument (or Book) code
     */
    private final OrderSecurityCodeField orderSecurityCode = new OrderSecurityCodeField();

    /**
     * System Order Number
     */
    private final SecondaryOrderId2Field secondaryOrderId2 = new SecondaryOrderId2Field();

    /**
     * System order entry date (when System Order Number was assigned)
     */
    private final EntryDate2Field entryDate2 = new EntryDate2Field();

    /**
     * Priority
     */
    private final Priority2Field priority2 = new Priority2Field();

    /**
     * Limit price
     */
    private final Price2Field price2 = new Price2Field();

    /**
     * Visible pending volume
     */
    private final DisplayQty2Field displayQty2 = new DisplayQty2Field();

    /**
     * Yield or percent of par
     */
    private final AltPrice2Field altPrice2 = new AltPrice2Field();

    /**
     * Application Order ID (unique at security level)
     */
    private final OrderId2Field orderId2 = new OrderId2Field();

    /**
     * History number
     */
    private final SecondaryExecId2Field secondaryExecId2 = new SecondaryExecId2Field();

    /**
     * Total order volume
     */
    private final OrderQty2Field orderQty2 = new OrderQty2Field();

    /**
     * Order Status
     */
    private final OrdStatus2Field ordStatus2 = new OrdStatus2Field();

    /**
     * CCP Code
     */
    private final CcpCode2Field ccpCode2 = new CcpCode2Field();

    /**
     * Passive or aggressive indicator
     */
    private final AggressorIndicator2Field aggressorIndicator2 = new AggressorIndicator2Field();

    /**
     * Request ID (for application feedback)
     */
    private final RequestId2Field requestId2 = new RequestId2Field();

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     */
    private final ClientDataId2Field clientDataId2 = new ClientDataId2Field();

    /**
     * Algorithmic flag indicator
     */
    private final AlgorithmicTradeIndicator2Field algorithmicTradeIndicator2 = new AlgorithmicTradeIndicator2Field();

    /**
     * Mifid II ClientID
     */
    private final ClientId2Field clientId2 = new ClientId2Field();

    /**
     * Client code
     */
    private final AccountBolsa2Field accountBolsa2 = new AccountBolsa2Field();

    /**
     * Account
     */
    private final Account2Field account2 = new Account2Field();

    /**
     * Direct Electronic Access indicator
     */
    private final DeaFlag2Field deaFlag2 = new DeaFlag2Field();

    /**
     * MIFID II DecisorID
     */
    private final DecisorId2Field decisorId2 = new DecisorId2Field();

    /**
     * Mifid II ExecutorID
     */
    private final ExecutorId2Field executorId2 = new ExecutorId2Field();

    /**
     * Liquidity Provision Activity Flag
     */
    private final LiquidityProvisionActivity2Field liquidityProvisionActivity2 = new LiquidityProvisionActivity2Field();

    /**
     * Account Member 2
     */
    private final AccountMember2Field accountMember2 = new AccountMember2Field();

    /**
     * Last Capacity 2
     */
    private final LastCapacity2Field lastCapacity2 = new LastCapacity2Field();

    /**
     * Received Dept Id 2
     */
    private final ReceivedDeptId2Field receivedDeptId2 = new ReceivedDeptId2Field();

    /**
     * Persistence type
     */
    private final Persistence2Field persistence2 = new Persistence2Field();

    /**
     * Member
     */
    private final Member2Field member2 = new Member2Field();

    /**
     * Trader
     */
    private final Trader2Field trader2 = new Trader2Field();

    /**
     * Submember code
     */
    private final SubMember2Field subMember2 = new SubMember2Field();

    /**
     * Cross Trade Unique Identifier
     */
    private final CrossId2Field crossId2 = new CrossId2Field();

    /**
     * Order instrument (or Book) code
     */
    private final OrderSecurityCode2Field orderSecurityCode2 = new OrderSecurityCode2Field();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sequenceNumber, securityCode, transactionDateAndTime, marketSegmentId, tradingSessionId, trdMatchId, tradeType, lastPx, lastQty, grossTradeAmt, designation, marketMechanism, algoFlag, altLastPx, accruedInterestAmt, accruedInterestRateP, settlDate, transactionCategory, lastChangeFlag, bencRfptFlag, tradePriceCondition, preTradeTransparencyWaiver, deferralWaiver, postDeferralPublicationType, publishDateAndTime, tradeDate, tradeSessionDate, settlDate2, endCash, amendedTradeType, execRefId, amendedTradeDate, brokerTrader, brokerText, secondaryOrderId, entryDate, priority, price, displayQty, altPrice, orderId, secondaryExecId, orderQty, ordStatus, ccpCode, aggressorIndicator, requestId, clientDataId, algorithmicTradeIndicator, clientId, accountBolsa, account, deaFlag, decisorId, executorId, liquidityProvisionActivity, accountMember, lastCapacity, receivedDeptId, persistence, member, trader, subMember, crossId, orderSecurityCode, secondaryOrderId2, entryDate2, priority2, price2, displayQty2, altPrice2, orderId2, secondaryExecId2, orderQty2, ordStatus2, ccpCode2, aggressorIndicator2, requestId2, clientDataId2, algorithmicTradeIndicator2, clientId2, accountBolsa2, account2, deaFlag2, decisorId2, executorId2, liquidityProvisionActivity2, accountMember2, lastCapacity2, receivedDeptId2, persistence2, member2, trader2, subMember2, crossId2, orderSecurityCode2);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Message sequence number
     *
     * @return the SequenceNumber field
     */
    public SequenceNumberField sequenceNumber() {
        return sequenceNumber;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the SecurityCode field
     */
    public SecurityCodeField securityCode() {
        return securityCode;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return the TransactionDateAndTime field
     */
    public TransactionDateAndTimeField transactionDateAndTime() {
        return transactionDateAndTime;
    }

    /**
     * Segment MIC Code
     *
     * @return the MarketSegmentId field
     */
    public MarketSegmentIdField marketSegmentId() {
        return marketSegmentId;
    }

    /**
     * Trading mode
     *
     * @return the TradingSessionId field
     */
    public TradingSessionIdField tradingSessionId() {
        return tradingSessionId;
    }

    /**
     * System Trade Number
     *
     * @return the TrdMatchId field
     */
    public TrdMatchIdField trdMatchId() {
        return trdMatchId;
    }

    /**
     * Trade type
     *
     * @return the TradeType field
     */
    public TradeTypeField tradeType() {
        return tradeType;
    }

    /**
     * Trade price
     *
     * @return the LastPx field
     */
    public LastPxField lastPx() {
        return lastPx;
    }

    /**
     * Current trade volume
     *
     * @return the LastQty field
     */
    public LastQtyField lastQty() {
        return lastQty;
    }

    /**
     * Premium / Trade amount
     *
     * @return the GrossTradeAmt field
     */
    public GrossTradeAmtField grossTradeAmt() {
        return grossTradeAmt;
    }

    /**
     * Trade situation
     *
     * @return the Designation field
     */
    public DesignationField designation() {
        return designation;
    }

    /**
     * Market Mechanism
     *
     * @return the MarketMechanism field
     */
    public MarketMechanismField marketMechanism() {
        return marketMechanism;
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the AlgoFlag field
     */
    public AlgoFlagField algoFlag() {
        return algoFlag;
    }

    /**
     * Trade yield or percent of par
     *
     * @return the AltLastPx field
     */
    public AltLastPxField altLastPx() {
        return altLastPx;
    }

    /**
     * Accrued Interest amount
     *
     * @return the AccruedInterestAmt field
     */
    public AccruedInterestAmtField accruedInterestAmt() {
        return accruedInterestAmt;
    }

    /**
     * Interest rate of coupon
     *
     * @return the AccruedInterestRateP field
     */
    public AccruedInterestRatePField accruedInterestRateP() {
        return accruedInterestRateP;
    }

    /**
     * Settlement date
     *
     * @return the SettlDate field
     */
    public SettlDateField settlDate() {
        return settlDate;
    }

    /**
     * Transaction Category
     *
     * @return the TransactionCategory field
     */
    public TransactionCategoryField transactionCategory() {
        return transactionCategory;
    }

    /**
     * Indicates if this trade changes the instrument Last price
     *
     * @return the LastChangeFlag field
     */
    public LastChangeFlagField lastChangeFlag() {
        return lastChangeFlag;
    }

    /**
     * Benchmark or Reference Price Indicator MMT
     *
     * @return the BencRfptFlag field
     */
    public BencRfptFlagField bencRfptFlag() {
        return bencRfptFlag;
    }

    /**
     * MMT 3.8
     *
     * @return the TradePriceCondition field
     */
    public TradePriceConditionField tradePriceCondition() {
        return tradePriceCondition;
    }

    /**
     * Pre-trade transparency waiver
     *
     * @return the PreTradeTransparencyWaiver field
     */
    public PreTradeTransparencyWaiverField preTradeTransparencyWaiver() {
        return preTradeTransparencyWaiver;
    }

    /**
     * Deferral Waiver
     *
     * @return the DeferralWaiver field
     */
    public DeferralWaiverField deferralWaiver() {
        return deferralWaiver;
    }

    /**
     * Post-deferral publication type
     *
     * @return the PostDeferralPublicationType field
     */
    public PostDeferralPublicationTypeField postDeferralPublicationType() {
        return postDeferralPublicationType;
    }

    /**
     * Publication Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return the PublishDateAndTime field
     */
    public PublishDateAndTimeField publishDateAndTime() {
        return publishDateAndTime;
    }

    /**
     * Trade date and time
     *
     * @return the TradeDate field
     */
    public TradeDateField tradeDate() {
        return tradeDate;
    }

    /**
     * Trade Session Date
     *
     * @return the TradeSessionDate field
     */
    public TradeSessionDateField tradeSessionDate() {
        return tradeSessionDate;
    }

    /**
     * Settlement date of the second leg
     *
     * @return the SettlDate2 field
     */
    public SettlDate2Field settlDate2() {
        return settlDate2;
    }

    /**
     * Amount to be settled at the end of the Repo Trade
     *
     * @return the EndCash field
     */
    public EndCashField endCash() {
        return endCash;
    }

    /**
     * Trade type of the amended/cancelled trade
     *
     * @return the AmendedTradeType field
     */
    public AmendedTradeTypeField amendedTradeType() {
        return amendedTradeType;
    }

    /**
     * System Trade Number of the amended/cancelled trade
     *
     * @return the ExecRefId field
     */
    public ExecRefIdField execRefId() {
        return execRefId;
    }

    /**
     * Date of the amended/cancelled trade
     *
     * @return the AmendedTradeDate field
     */
    public AmendedTradeDateField amendedTradeDate() {
        return amendedTradeDate;
    }

    /**
     * Broker Trader
     *
     * @return the BrokerTrader field
     */
    public BrokerTraderField brokerTrader() {
        return brokerTrader;
    }

    /**
     * Broker Text
     *
     * @return the BrokerText field
     */
    public BrokerTextField brokerText() {
        return brokerText;
    }

    /**
     * System Order Number
     *
     * @return the SecondaryOrderId field
     */
    public SecondaryOrderIdField secondaryOrderId() {
        return secondaryOrderId;
    }

    /**
     * System order entry date (when System Order Number was assigned)
     *
     * @return the EntryDate field
     */
    public EntryDateField entryDate() {
        return entryDate;
    }

    /**
     * Priority
     *
     * @return the Priority field
     */
    public PriorityField priority() {
        return priority;
    }

    /**
     * Limit price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Visible pending volume
     *
     * @return the DisplayQty field
     */
    public DisplayQtyField displayQty() {
        return displayQty;
    }

    /**
     * Yield or percent of par
     *
     * @return the AltPrice field
     */
    public AltPriceField altPrice() {
        return altPrice;
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * History number
     *
     * @return the SecondaryExecId field
     */
    public SecondaryExecIdField secondaryExecId() {
        return secondaryExecId;
    }

    /**
     * Total order volume
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * Order Status
     *
     * @return the OrdStatus field
     */
    public OrdStatusField ordStatus() {
        return ordStatus;
    }

    /**
     * CCP Code
     *
     * @return the CcpCode field
     */
    public CcpCodeField ccpCode() {
        return ccpCode;
    }

    /**
     * Passive or aggressive indicator
     *
     * @return the AggressorIndicator field
     */
    public AggressorIndicatorField aggressorIndicator() {
        return aggressorIndicator;
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the RequestId field
     */
    public RequestIdField requestId() {
        return requestId;
    }

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     *
     * @return the ClientDataId field
     */
    public ClientDataIdField clientDataId() {
        return clientDataId;
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the AlgorithmicTradeIndicator field
     */
    public AlgorithmicTradeIndicatorField algorithmicTradeIndicator() {
        return algorithmicTradeIndicator;
    }

    /**
     * Mifid II ClientID
     *
     * @return the ClientId field
     */
    public ClientIdField clientId() {
        return clientId;
    }

    /**
     * Client code
     *
     * @return the AccountBolsa field
     */
    public AccountBolsaField accountBolsa() {
        return accountBolsa;
    }

    /**
     * Account
     *
     * @return the Account field
     */
    public AccountField account() {
        return account;
    }

    /**
     * Direct Electronic Access indicator
     *
     * @return the DeaFlag field
     */
    public DeaFlagField deaFlag() {
        return deaFlag;
    }

    /**
     * MIFID II DecisorID
     *
     * @return the DecisorId field
     */
    public DecisorIdField decisorId() {
        return decisorId;
    }

    /**
     * Mifid II ExecutorID
     *
     * @return the ExecutorId field
     */
    public ExecutorIdField executorId() {
        return executorId;
    }

    /**
     * Liquidity Provision Activity Flag
     *
     * @return the LiquidityProvisionActivity field
     */
    public LiquidityProvisionActivityField liquidityProvisionActivity() {
        return liquidityProvisionActivity;
    }

    /**
     * Account Member
     *
     * @return the AccountMember field
     */
    public AccountMemberField accountMember() {
        return accountMember;
    }

    /**
     * Last Capacity
     *
     * @return the LastCapacity field
     */
    public LastCapacityField lastCapacity() {
        return lastCapacity;
    }

    /**
     * Received Dept Id
     *
     * @return the ReceivedDeptId field
     */
    public ReceivedDeptIdField receivedDeptId() {
        return receivedDeptId;
    }

    /**
     * Persistence type
     *
     * @return the Persistence field
     */
    public PersistenceField persistence() {
        return persistence;
    }

    /**
     * Member
     *
     * @return the Member field
     */
    public MemberField member() {
        return member;
    }

    /**
     * Trader
     *
     * @return the Trader field
     */
    public TraderField trader() {
        return trader;
    }

    /**
     * Submember code
     *
     * @return the SubMember field
     */
    public SubMemberField subMember() {
        return subMember;
    }

    /**
     * Cross Trade Unique Identifier
     *
     * @return the CrossId field
     */
    public CrossIdField crossId() {
        return crossId;
    }

    /**
     * Order instrument (or Book) code
     *
     * @return the OrderSecurityCode field
     */
    public OrderSecurityCodeField orderSecurityCode() {
        return orderSecurityCode;
    }

    /**
     * System Order Number
     *
     * @return the SecondaryOrderId2 field
     */
    public SecondaryOrderId2Field secondaryOrderId2() {
        return secondaryOrderId2;
    }

    /**
     * System order entry date (when System Order Number was assigned)
     *
     * @return the EntryDate2 field
     */
    public EntryDate2Field entryDate2() {
        return entryDate2;
    }

    /**
     * Priority
     *
     * @return the Priority2 field
     */
    public Priority2Field priority2() {
        return priority2;
    }

    /**
     * Limit price
     *
     * @return the Price2 field
     */
    public Price2Field price2() {
        return price2;
    }

    /**
     * Visible pending volume
     *
     * @return the DisplayQty2 field
     */
    public DisplayQty2Field displayQty2() {
        return displayQty2;
    }

    /**
     * Yield or percent of par
     *
     * @return the AltPrice2 field
     */
    public AltPrice2Field altPrice2() {
        return altPrice2;
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the OrderId2 field
     */
    public OrderId2Field orderId2() {
        return orderId2;
    }

    /**
     * History number
     *
     * @return the SecondaryExecId2 field
     */
    public SecondaryExecId2Field secondaryExecId2() {
        return secondaryExecId2;
    }

    /**
     * Total order volume
     *
     * @return the OrderQty2 field
     */
    public OrderQty2Field orderQty2() {
        return orderQty2;
    }

    /**
     * Order Status
     *
     * @return the OrdStatus2 field
     */
    public OrdStatus2Field ordStatus2() {
        return ordStatus2;
    }

    /**
     * CCP Code
     *
     * @return the CcpCode2 field
     */
    public CcpCode2Field ccpCode2() {
        return ccpCode2;
    }

    /**
     * Passive or aggressive indicator
     *
     * @return the AggressorIndicator2 field
     */
    public AggressorIndicator2Field aggressorIndicator2() {
        return aggressorIndicator2;
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the RequestId2 field
     */
    public RequestId2Field requestId2() {
        return requestId2;
    }

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     *
     * @return the ClientDataId2 field
     */
    public ClientDataId2Field clientDataId2() {
        return clientDataId2;
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the AlgorithmicTradeIndicator2 field
     */
    public AlgorithmicTradeIndicator2Field algorithmicTradeIndicator2() {
        return algorithmicTradeIndicator2;
    }

    /**
     * Mifid II ClientID
     *
     * @return the ClientId2 field
     */
    public ClientId2Field clientId2() {
        return clientId2;
    }

    /**
     * Client code
     *
     * @return the AccountBolsa2 field
     */
    public AccountBolsa2Field accountBolsa2() {
        return accountBolsa2;
    }

    /**
     * Account
     *
     * @return the Account2 field
     */
    public Account2Field account2() {
        return account2;
    }

    /**
     * Direct Electronic Access indicator
     *
     * @return the DeaFlag2 field
     */
    public DeaFlag2Field deaFlag2() {
        return deaFlag2;
    }

    /**
     * MIFID II DecisorID
     *
     * @return the DecisorId2 field
     */
    public DecisorId2Field decisorId2() {
        return decisorId2;
    }

    /**
     * Mifid II ExecutorID
     *
     * @return the ExecutorId2 field
     */
    public ExecutorId2Field executorId2() {
        return executorId2;
    }

    /**
     * Liquidity Provision Activity Flag
     *
     * @return the LiquidityProvisionActivity2 field
     */
    public LiquidityProvisionActivity2Field liquidityProvisionActivity2() {
        return liquidityProvisionActivity2;
    }

    /**
     * Account Member 2
     *
     * @return the AccountMember2 field
     */
    public AccountMember2Field accountMember2() {
        return accountMember2;
    }

    /**
     * Last Capacity 2
     *
     * @return the LastCapacity2 field
     */
    public LastCapacity2Field lastCapacity2() {
        return lastCapacity2;
    }

    /**
     * Received Dept Id 2
     *
     * @return the ReceivedDeptId2 field
     */
    public ReceivedDeptId2Field receivedDeptId2() {
        return receivedDeptId2;
    }

    /**
     * Persistence type
     *
     * @return the Persistence2 field
     */
    public Persistence2Field persistence2() {
        return persistence2;
    }

    /**
     * Member
     *
     * @return the Member2 field
     */
    public Member2Field member2() {
        return member2;
    }

    /**
     * Trader
     *
     * @return the Trader2 field
     */
    public Trader2Field trader2() {
        return trader2;
    }

    /**
     * Submember code
     *
     * @return the SubMember2 field
     */
    public SubMember2Field subMember2() {
        return subMember2;
    }

    /**
     * Cross Trade Unique Identifier
     *
     * @return the CrossId2 field
     */
    public CrossId2Field crossId2() {
        return crossId2;
    }

    /**
     * Order instrument (or Book) code
     *
     * @return the OrderSecurityCode2 field
     */
    public OrderSecurityCode2Field orderSecurityCode2() {
        return orderSecurityCode2;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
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
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(transactionDateAndTime.value());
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
        if (!sequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SequenceNumberField.BYTE_LENGTH;
        if (!securityCode.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityCodeField.BYTE_LENGTH;
        if (!transactionDateAndTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionDateAndTimeField.BYTE_LENGTH;
        if (!marketSegmentId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketSegmentIdField.BYTE_LENGTH;
        if (!tradingSessionId.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSessionIdField.BYTE_LENGTH;
        if (!trdMatchId.parse(data, cursor)) {
            return false;
        }
        cursor += TrdMatchIdField.BYTE_LENGTH;
        if (!tradeType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTypeField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!lastQty.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyField.BYTE_LENGTH;
        if (!grossTradeAmt.parse(data, cursor)) {
            return false;
        }
        cursor += GrossTradeAmtField.BYTE_LENGTH;
        if (!designation.parse(data, cursor)) {
            return false;
        }
        cursor += DesignationField.BYTE_LENGTH;
        if (!marketMechanism.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMechanismField.BYTE_LENGTH;
        if (!algoFlag.parse(data, cursor)) {
            return false;
        }
        cursor += AlgoFlagField.BYTE_LENGTH;
        if (!altLastPx.parse(data, cursor)) {
            return false;
        }
        cursor += AltLastPxField.BYTE_LENGTH;
        if (!accruedInterestAmt.parse(data, cursor)) {
            return false;
        }
        cursor += AccruedInterestAmtField.BYTE_LENGTH;
        if (!accruedInterestRateP.parse(data, cursor)) {
            return false;
        }
        cursor += AccruedInterestRatePField.BYTE_LENGTH;
        if (!settlDate.parse(data, cursor)) {
            return false;
        }
        cursor += SettlDateField.BYTE_LENGTH;
        if (!transactionCategory.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionCategoryField.BYTE_LENGTH;
        if (!lastChangeFlag.parse(data, cursor)) {
            return false;
        }
        cursor += LastChangeFlagField.BYTE_LENGTH;
        if (!bencRfptFlag.parse(data, cursor)) {
            return false;
        }
        cursor += BencRfptFlagField.BYTE_LENGTH;
        if (!tradePriceCondition.parse(data, cursor)) {
            return false;
        }
        cursor += TradePriceConditionField.BYTE_LENGTH;
        if (!preTradeTransparencyWaiver.parse(data, cursor)) {
            return false;
        }
        cursor += PreTradeTransparencyWaiverField.BYTE_LENGTH;
        if (!deferralWaiver.parse(data, cursor)) {
            return false;
        }
        cursor += DeferralWaiverField.BYTE_LENGTH;
        if (!postDeferralPublicationType.parse(data, cursor)) {
            return false;
        }
        cursor += PostDeferralPublicationTypeField.BYTE_LENGTH;
        if (!publishDateAndTime.parse(data, cursor)) {
            return false;
        }
        cursor += PublishDateAndTimeField.BYTE_LENGTH;
        if (!tradeDate.parse(data, cursor)) {
            return false;
        }
        cursor += TradeDateField.BYTE_LENGTH;
        if (!tradeSessionDate.parse(data, cursor)) {
            return false;
        }
        cursor += TradeSessionDateField.BYTE_LENGTH;
        if (!settlDate2.parse(data, cursor)) {
            return false;
        }
        cursor += SettlDate2Field.BYTE_LENGTH;
        if (!endCash.parse(data, cursor)) {
            return false;
        }
        cursor += EndCashField.BYTE_LENGTH;
        if (!amendedTradeType.parse(data, cursor)) {
            return false;
        }
        cursor += AmendedTradeTypeField.BYTE_LENGTH;
        if (!execRefId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecRefIdField.BYTE_LENGTH;
        if (!amendedTradeDate.parse(data, cursor)) {
            return false;
        }
        cursor += AmendedTradeDateField.BYTE_LENGTH;
        if (!brokerTrader.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerTraderField.BYTE_LENGTH;
        if (!brokerText.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerTextField.BYTE_LENGTH;
        if (!secondaryOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryOrderIdField.BYTE_LENGTH;
        if (!entryDate.parse(data, cursor)) {
            return false;
        }
        cursor += EntryDateField.BYTE_LENGTH;
        if (!priority.parse(data, cursor)) {
            return false;
        }
        cursor += PriorityField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!displayQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQtyField.BYTE_LENGTH;
        if (!altPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AltPriceField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!secondaryExecId.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryExecIdField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!ordStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatusField.BYTE_LENGTH;
        if (!ccpCode.parse(data, cursor)) {
            return false;
        }
        cursor += CcpCodeField.BYTE_LENGTH;
        if (!aggressorIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += AggressorIndicatorField.BYTE_LENGTH;
        if (!requestId.parse(data, cursor)) {
            return false;
        }
        cursor += RequestIdField.BYTE_LENGTH;
        if (!clientDataId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientDataIdField.BYTE_LENGTH;
        if (!algorithmicTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += AlgorithmicTradeIndicatorField.BYTE_LENGTH;
        if (!clientId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientIdField.BYTE_LENGTH;
        if (!accountBolsa.parse(data, cursor)) {
            return false;
        }
        cursor += AccountBolsaField.BYTE_LENGTH;
        if (!account.parse(data, cursor)) {
            return false;
        }
        cursor += AccountField.BYTE_LENGTH;
        if (!deaFlag.parse(data, cursor)) {
            return false;
        }
        cursor += DeaFlagField.BYTE_LENGTH;
        if (!decisorId.parse(data, cursor)) {
            return false;
        }
        cursor += DecisorIdField.BYTE_LENGTH;
        if (!executorId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutorIdField.BYTE_LENGTH;
        if (!liquidityProvisionActivity.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityProvisionActivityField.BYTE_LENGTH;
        if (!accountMember.parse(data, cursor)) {
            return false;
        }
        cursor += AccountMemberField.BYTE_LENGTH;
        if (!lastCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += LastCapacityField.BYTE_LENGTH;
        if (!receivedDeptId.parse(data, cursor)) {
            return false;
        }
        cursor += ReceivedDeptIdField.BYTE_LENGTH;
        if (!persistence.parse(data, cursor)) {
            return false;
        }
        cursor += PersistenceField.BYTE_LENGTH;
        if (!member.parse(data, cursor)) {
            return false;
        }
        cursor += MemberField.BYTE_LENGTH;
        if (!trader.parse(data, cursor)) {
            return false;
        }
        cursor += TraderField.BYTE_LENGTH;
        if (!subMember.parse(data, cursor)) {
            return false;
        }
        cursor += SubMemberField.BYTE_LENGTH;
        if (!crossId.parse(data, cursor)) {
            return false;
        }
        cursor += CrossIdField.BYTE_LENGTH;
        if (!orderSecurityCode.parse(data, cursor)) {
            return false;
        }
        cursor += OrderSecurityCodeField.BYTE_LENGTH;
        if (!secondaryOrderId2.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryOrderId2Field.BYTE_LENGTH;
        if (!entryDate2.parse(data, cursor)) {
            return false;
        }
        cursor += EntryDate2Field.BYTE_LENGTH;
        if (!priority2.parse(data, cursor)) {
            return false;
        }
        cursor += Priority2Field.BYTE_LENGTH;
        if (!price2.parse(data, cursor)) {
            return false;
        }
        cursor += Price2Field.BYTE_LENGTH;
        if (!displayQty2.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQty2Field.BYTE_LENGTH;
        if (!altPrice2.parse(data, cursor)) {
            return false;
        }
        cursor += AltPrice2Field.BYTE_LENGTH;
        if (!orderId2.parse(data, cursor)) {
            return false;
        }
        cursor += OrderId2Field.BYTE_LENGTH;
        if (!secondaryExecId2.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryExecId2Field.BYTE_LENGTH;
        if (!orderQty2.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQty2Field.BYTE_LENGTH;
        if (!ordStatus2.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatus2Field.BYTE_LENGTH;
        if (!ccpCode2.parse(data, cursor)) {
            return false;
        }
        cursor += CcpCode2Field.BYTE_LENGTH;
        if (!aggressorIndicator2.parse(data, cursor)) {
            return false;
        }
        cursor += AggressorIndicator2Field.BYTE_LENGTH;
        if (!requestId2.parse(data, cursor)) {
            return false;
        }
        cursor += RequestId2Field.BYTE_LENGTH;
        if (!clientDataId2.parse(data, cursor)) {
            return false;
        }
        cursor += ClientDataId2Field.BYTE_LENGTH;
        if (!algorithmicTradeIndicator2.parse(data, cursor)) {
            return false;
        }
        cursor += AlgorithmicTradeIndicator2Field.BYTE_LENGTH;
        if (!clientId2.parse(data, cursor)) {
            return false;
        }
        cursor += ClientId2Field.BYTE_LENGTH;
        if (!accountBolsa2.parse(data, cursor)) {
            return false;
        }
        cursor += AccountBolsa2Field.BYTE_LENGTH;
        if (!account2.parse(data, cursor)) {
            return false;
        }
        cursor += Account2Field.BYTE_LENGTH;
        if (!deaFlag2.parse(data, cursor)) {
            return false;
        }
        cursor += DeaFlag2Field.BYTE_LENGTH;
        if (!decisorId2.parse(data, cursor)) {
            return false;
        }
        cursor += DecisorId2Field.BYTE_LENGTH;
        if (!executorId2.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutorId2Field.BYTE_LENGTH;
        if (!liquidityProvisionActivity2.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityProvisionActivity2Field.BYTE_LENGTH;
        if (!accountMember2.parse(data, cursor)) {
            return false;
        }
        cursor += AccountMember2Field.BYTE_LENGTH;
        if (!lastCapacity2.parse(data, cursor)) {
            return false;
        }
        cursor += LastCapacity2Field.BYTE_LENGTH;
        if (!receivedDeptId2.parse(data, cursor)) {
            return false;
        }
        cursor += ReceivedDeptId2Field.BYTE_LENGTH;
        if (!persistence2.parse(data, cursor)) {
            return false;
        }
        cursor += Persistence2Field.BYTE_LENGTH;
        if (!member2.parse(data, cursor)) {
            return false;
        }
        cursor += Member2Field.BYTE_LENGTH;
        if (!trader2.parse(data, cursor)) {
            return false;
        }
        cursor += Trader2Field.BYTE_LENGTH;
        if (!subMember2.parse(data, cursor)) {
            return false;
        }
        cursor += SubMember2Field.BYTE_LENGTH;
        if (!crossId2.parse(data, cursor)) {
            return false;
        }
        cursor += CrossId2Field.BYTE_LENGTH;
        return orderSecurityCode2.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sequenceNumber.encode(data, cursor);
        cursor = securityCode.encode(data, cursor);
        cursor = transactionDateAndTime.encode(data, cursor);
        cursor = marketSegmentId.encode(data, cursor);
        cursor = tradingSessionId.encode(data, cursor);
        cursor = trdMatchId.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = lastQty.encode(data, cursor);
        cursor = grossTradeAmt.encode(data, cursor);
        cursor = designation.encode(data, cursor);
        cursor = marketMechanism.encode(data, cursor);
        cursor = algoFlag.encode(data, cursor);
        cursor = altLastPx.encode(data, cursor);
        cursor = accruedInterestAmt.encode(data, cursor);
        cursor = accruedInterestRateP.encode(data, cursor);
        cursor = settlDate.encode(data, cursor);
        cursor = transactionCategory.encode(data, cursor);
        cursor = lastChangeFlag.encode(data, cursor);
        cursor = bencRfptFlag.encode(data, cursor);
        cursor = tradePriceCondition.encode(data, cursor);
        cursor = preTradeTransparencyWaiver.encode(data, cursor);
        cursor = deferralWaiver.encode(data, cursor);
        cursor = postDeferralPublicationType.encode(data, cursor);
        cursor = publishDateAndTime.encode(data, cursor);
        cursor = tradeDate.encode(data, cursor);
        cursor = tradeSessionDate.encode(data, cursor);
        cursor = settlDate2.encode(data, cursor);
        cursor = endCash.encode(data, cursor);
        cursor = amendedTradeType.encode(data, cursor);
        cursor = execRefId.encode(data, cursor);
        cursor = amendedTradeDate.encode(data, cursor);
        cursor = brokerTrader.encode(data, cursor);
        cursor = brokerText.encode(data, cursor);
        cursor = secondaryOrderId.encode(data, cursor);
        cursor = entryDate.encode(data, cursor);
        cursor = priority.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = displayQty.encode(data, cursor);
        cursor = altPrice.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = secondaryExecId.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = ccpCode.encode(data, cursor);
        cursor = aggressorIndicator.encode(data, cursor);
        cursor = requestId.encode(data, cursor);
        cursor = clientDataId.encode(data, cursor);
        cursor = algorithmicTradeIndicator.encode(data, cursor);
        cursor = clientId.encode(data, cursor);
        cursor = accountBolsa.encode(data, cursor);
        cursor = account.encode(data, cursor);
        cursor = deaFlag.encode(data, cursor);
        cursor = decisorId.encode(data, cursor);
        cursor = executorId.encode(data, cursor);
        cursor = liquidityProvisionActivity.encode(data, cursor);
        cursor = accountMember.encode(data, cursor);
        cursor = lastCapacity.encode(data, cursor);
        cursor = receivedDeptId.encode(data, cursor);
        cursor = persistence.encode(data, cursor);
        cursor = member.encode(data, cursor);
        cursor = trader.encode(data, cursor);
        cursor = subMember.encode(data, cursor);
        cursor = crossId.encode(data, cursor);
        cursor = orderSecurityCode.encode(data, cursor);
        cursor = secondaryOrderId2.encode(data, cursor);
        cursor = entryDate2.encode(data, cursor);
        cursor = priority2.encode(data, cursor);
        cursor = price2.encode(data, cursor);
        cursor = displayQty2.encode(data, cursor);
        cursor = altPrice2.encode(data, cursor);
        cursor = orderId2.encode(data, cursor);
        cursor = secondaryExecId2.encode(data, cursor);
        cursor = orderQty2.encode(data, cursor);
        cursor = ordStatus2.encode(data, cursor);
        cursor = ccpCode2.encode(data, cursor);
        cursor = aggressorIndicator2.encode(data, cursor);
        cursor = requestId2.encode(data, cursor);
        cursor = clientDataId2.encode(data, cursor);
        cursor = algorithmicTradeIndicator2.encode(data, cursor);
        cursor = clientId2.encode(data, cursor);
        cursor = accountBolsa2.encode(data, cursor);
        cursor = account2.encode(data, cursor);
        cursor = deaFlag2.encode(data, cursor);
        cursor = decisorId2.encode(data, cursor);
        cursor = executorId2.encode(data, cursor);
        cursor = liquidityProvisionActivity2.encode(data, cursor);
        cursor = accountMember2.encode(data, cursor);
        cursor = lastCapacity2.encode(data, cursor);
        cursor = receivedDeptId2.encode(data, cursor);
        cursor = persistence2.encode(data, cursor);
        cursor = member2.encode(data, cursor);
        cursor = trader2.encode(data, cursor);
        cursor = subMember2.encode(data, cursor);
        cursor = crossId2.encode(data, cursor);
        cursor = orderSecurityCode2.encode(data, cursor);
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
            case "SequenceNumber" -> Optional.of(sequenceNumber);
            case "SecurityCode" -> Optional.of(securityCode);
            case "TransactionDateAndTime" -> Optional.of(transactionDateAndTime);
            case "MarketSegmentId" -> Optional.of(marketSegmentId);
            case "TradingSessionId" -> Optional.of(tradingSessionId);
            case "TrdMatchId" -> Optional.of(trdMatchId);
            case "TradeType" -> Optional.of(tradeType);
            case "LastPx" -> Optional.of(lastPx);
            case "LastQty" -> Optional.of(lastQty);
            case "GrossTradeAmt" -> Optional.of(grossTradeAmt);
            case "Designation" -> Optional.of(designation);
            case "MarketMechanism" -> Optional.of(marketMechanism);
            case "AlgoFlag" -> Optional.of(algoFlag);
            case "AltLastPx" -> Optional.of(altLastPx);
            case "AccruedInterestAmt" -> Optional.of(accruedInterestAmt);
            case "AccruedInterestRateP" -> Optional.of(accruedInterestRateP);
            case "SettlDate" -> Optional.of(settlDate);
            case "TransactionCategory" -> Optional.of(transactionCategory);
            case "LastChangeFlag" -> Optional.of(lastChangeFlag);
            case "BencRfptFlag" -> Optional.of(bencRfptFlag);
            case "TradePriceCondition" -> Optional.of(tradePriceCondition);
            case "PreTradeTransparencyWaiver" -> Optional.of(preTradeTransparencyWaiver);
            case "DeferralWaiver" -> Optional.of(deferralWaiver);
            case "PostDeferralPublicationType" -> Optional.of(postDeferralPublicationType);
            case "PublishDateAndTime" -> Optional.of(publishDateAndTime);
            case "TradeDate" -> Optional.of(tradeDate);
            case "TradeSessionDate" -> Optional.of(tradeSessionDate);
            case "SettlDate2" -> Optional.of(settlDate2);
            case "EndCash" -> Optional.of(endCash);
            case "AmendedTradeType" -> Optional.of(amendedTradeType);
            case "ExecRefId" -> Optional.of(execRefId);
            case "AmendedTradeDate" -> Optional.of(amendedTradeDate);
            case "BrokerTrader" -> Optional.of(brokerTrader);
            case "BrokerText" -> Optional.of(brokerText);
            case "SecondaryOrderId" -> Optional.of(secondaryOrderId);
            case "EntryDate" -> Optional.of(entryDate);
            case "Priority" -> Optional.of(priority);
            case "Price" -> Optional.of(price);
            case "DisplayQty" -> Optional.of(displayQty);
            case "AltPrice" -> Optional.of(altPrice);
            case "OrderId" -> Optional.of(orderId);
            case "SecondaryExecId" -> Optional.of(secondaryExecId);
            case "OrderQty" -> Optional.of(orderQty);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "CcpCode" -> Optional.of(ccpCode);
            case "AggressorIndicator" -> Optional.of(aggressorIndicator);
            case "RequestId" -> Optional.of(requestId);
            case "ClientDataId" -> Optional.of(clientDataId);
            case "AlgorithmicTradeIndicator" -> Optional.of(algorithmicTradeIndicator);
            case "ClientId" -> Optional.of(clientId);
            case "AccountBolsa" -> Optional.of(accountBolsa);
            case "Account" -> Optional.of(account);
            case "DeaFlag" -> Optional.of(deaFlag);
            case "DecisorId" -> Optional.of(decisorId);
            case "ExecutorId" -> Optional.of(executorId);
            case "LiquidityProvisionActivity" -> Optional.of(liquidityProvisionActivity);
            case "AccountMember" -> Optional.of(accountMember);
            case "LastCapacity" -> Optional.of(lastCapacity);
            case "ReceivedDeptId" -> Optional.of(receivedDeptId);
            case "Persistence" -> Optional.of(persistence);
            case "Member" -> Optional.of(member);
            case "Trader" -> Optional.of(trader);
            case "SubMember" -> Optional.of(subMember);
            case "CrossId" -> Optional.of(crossId);
            case "OrderSecurityCode" -> Optional.of(orderSecurityCode);
            case "SecondaryOrderId2" -> Optional.of(secondaryOrderId2);
            case "EntryDate2" -> Optional.of(entryDate2);
            case "Priority2" -> Optional.of(priority2);
            case "Price2" -> Optional.of(price2);
            case "DisplayQty2" -> Optional.of(displayQty2);
            case "AltPrice2" -> Optional.of(altPrice2);
            case "OrderId2" -> Optional.of(orderId2);
            case "SecondaryExecId2" -> Optional.of(secondaryExecId2);
            case "OrderQty2" -> Optional.of(orderQty2);
            case "OrdStatus2" -> Optional.of(ordStatus2);
            case "CcpCode2" -> Optional.of(ccpCode2);
            case "AggressorIndicator2" -> Optional.of(aggressorIndicator2);
            case "RequestId2" -> Optional.of(requestId2);
            case "ClientDataId2" -> Optional.of(clientDataId2);
            case "AlgorithmicTradeIndicator2" -> Optional.of(algorithmicTradeIndicator2);
            case "ClientId2" -> Optional.of(clientId2);
            case "AccountBolsa2" -> Optional.of(accountBolsa2);
            case "Account2" -> Optional.of(account2);
            case "DeaFlag2" -> Optional.of(deaFlag2);
            case "DecisorId2" -> Optional.of(decisorId2);
            case "ExecutorId2" -> Optional.of(executorId2);
            case "LiquidityProvisionActivity2" -> Optional.of(liquidityProvisionActivity2);
            case "AccountMember2" -> Optional.of(accountMember2);
            case "LastCapacity2" -> Optional.of(lastCapacity2);
            case "ReceivedDeptId2" -> Optional.of(receivedDeptId2);
            case "Persistence2" -> Optional.of(persistence2);
            case "Member2" -> Optional.of(member2);
            case "Trader2" -> Optional.of(trader2);
            case "SubMember2" -> Optional.of(subMember2);
            case "CrossId2" -> Optional.of(crossId2);
            case "OrderSecurityCode2" -> Optional.of(orderSecurityCode2);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage message)) {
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
        if (!(other instanceof TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
