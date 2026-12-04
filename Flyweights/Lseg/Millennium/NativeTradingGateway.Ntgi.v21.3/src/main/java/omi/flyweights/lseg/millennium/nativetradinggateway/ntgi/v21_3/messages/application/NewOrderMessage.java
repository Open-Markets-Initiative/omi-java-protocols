package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.Anonymity;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.AutoCancel;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.Capacity;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.ClearingAccount;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.ClientId;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.ExecutingTrader;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.InvestmentDecisionMaker;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.NewOrderOrderSubType;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.NewOrderPeggedExecInst;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.OrderType;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.OwnerType;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.PassiveOnlyOrder;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.Side;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.Tif;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.types.TextView;

/**
 * Represents the NewOrderMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Allows the client to submit a new order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 121;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 20;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 31;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 41;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 42;

    /**
     * Where {@link #miFidFlags()} starts, from the message's start.
     */
    public static final int MI_FID_FLAGS_OFFSET = 46;

    /**
     * Where {@link #partyRoleQualifiers()} starts, from the message's start.
     */
    public static final int PARTY_ROLE_QUALIFIERS_OFFSET = 47;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 48;

    /**
     * Where {@link #tif()} starts, from the message's start.
     */
    public static final int TIF_OFFSET = 49;

    /**
     * Where {@link #expireDateTime()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_TIME_OFFSET = 50;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 54;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 55;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 59;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 63;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 71;

    /**
     * Where {@link #autoCancel()} starts, from the message's start.
     */
    public static final int AUTO_CANCEL_OFFSET = 72;

    /**
     * Where {@link #newOrderOrderSubType()} starts, from the message's start.
     */
    public static final int NEW_ORDER_ORDER_SUB_TYPE_OFFSET = 73;

    /**
     * Where {@link #anonymity()} starts, from the message's start.
     */
    public static final int ANONYMITY_OFFSET = 74;

    /**
     * Where {@link #stopPrice()} starts, from the message's start.
     */
    public static final int STOP_PRICE_OFFSET = 75;

    /**
     * The decimal places of {@link #stopPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PRICE_DECIMALS = 8;

    /**
     * Where {@link #passiveOnlyOrder()} starts, from the message's start.
     */
    public static final int PASSIVE_ONLY_ORDER_OFFSET = 83;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 84;

    /**
     * Where {@link #investmentDecisionMaker()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_OFFSET = 88;

    /**
     * Where {@link #groupId()} starts, from the message's start.
     */
    public static final int GROUP_ID_OFFSET = 92;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 93;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 97;

    /**
     * Where {@link #offsetField()} starts, from the message's start.
     */
    public static final int OFFSET_OFFSET = 101;

    /**
     * Where {@link #newOrderPeggedExecInst()} starts, from the message's start.
     */
    public static final int NEW_ORDER_PEGGED_EXEC_INST_OFFSET = 105;

    /**
     * Where {@link #ownerType()} starts, from the message's start.
     */
    public static final int OWNER_TYPE_OFFSET = 106;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView traderIdView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Client specified identifier of the rejected message if it is available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Optional Trader ID that clients may submit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Optional reference of the investor the order is submitted for
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Clearing Account Type.
     *
     * @return the value, or null when the protocol declares none for {@link #clearingAccountRaw()}
     */
    public ClearingAccount clearingAccount() {
        return ClearingAccount.get(clearingAccountRaw());
    }

    /**
     * Clearing Account Type.
     *
     * @return the value as it was sent
     */
    public short clearingAccountRaw() {
        return (short) (buffer.getByte(offset + CLEARING_ACCOUNT_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the instrument for which the order is submitted.
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Flags identifying Dea involvement, Algo and liquidity provision activity
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte miFidFlags() {
        return buffer.getByte(offset + MI_FID_FLAGS_OFFSET);
    }

    /**
     * Direct electronic access involvement
     *
     * @return bit 0 of {@link #miFidFlags()}
     */
    public boolean miFidFlagsDeaFlag() {
        return (miFidFlags() & 1L) != 0L;
    }

    /**
     * Liquidity provision activity
     *
     * @return bit 1 of {@link #miFidFlags()}
     */
    public boolean miFidFlagsLiquidityProvision() {
        return ((miFidFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Algorithmic trading activity
     *
     * @return bit 2 of {@link #miFidFlags()}
     */
    public boolean miFidFlagsAlgo() {
        return ((miFidFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 3 through 7 of {@link #miFidFlags()}
     */
    public int miFidFlagsReserved() {
        return (int) ((miFidFlags() >>> 3) & 0x1FL);
    }

    /**
     * Further qualification for the Client Id, Investment Decision Maker and Executing Trader identifiers
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte partyRoleQualifiers() {
        return buffer.getByte(offset + PARTY_ROLE_QUALIFIERS_OFFSET);
    }

    /**
     * Qualifies the Client Id short code
     *
     * @return bits 0 through 1 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersClientIdQualifier() {
        return (int) (partyRoleQualifiers() & 0x3L);
    }

    /**
     * Qualifies the Investment Decision Maker short code
     *
     * @return bits 2 through 3 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersInvestorInformationQualifier() {
        return (int) ((partyRoleQualifiers() >>> 2) & 0x3L);
    }

    /**
     * Qualifies the Executing Trader short code
     *
     * @return bits 4 through 5 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersExecutingTraderQualifier() {
        return (int) ((partyRoleQualifiers() >>> 4) & 0x3L);
    }

    /**
     * Reserved for future use
     *
     * @return bits 6 through 7 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersReserved() {
        return (int) ((partyRoleQualifiers() >>> 6) & 0x3L);
    }

    /**
     * Type of order.
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Type of order.
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Time qualifier of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #tifRaw()}
     */
    public Tif tif() {
        return Tif.get(tifRaw());
    }

    /**
     * Time qualifier of the order.
     *
     * @return the value as it was sent
     */
    public short tifRaw() {
        return (short) (buffer.getByte(offset + TIF_OFFSET) & 0xFF);
    }

    /**
     * This field will indicate the date or the time the order expires on.
     *
     * @return the value
     */
    public long expireDateTime() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Total order quantity.
     *
     * @return the value
     */
    public int orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Maximum quantity that may be displayed.
     *
     * @return the value
     */
    public int displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * Limit Price.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public long limitPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_PRICE_OFFSET);
    }

    /**
     * Capacity of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity of the order.
     *
     * @return the value as it was sent
     */
    public short capacityRaw() {
        return (short) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Cancel orders on logout/disconnection of session
     *
     * @return the value, or null when the protocol declares none for {@link #autoCancelRaw()}
     */
    public AutoCancel autoCancel() {
        return AutoCancel.get(autoCancelRaw());
    }

    /**
     * Cancel orders on logout/disconnection of session
     *
     * @return the value as it was sent
     */
    public short autoCancelRaw() {
        return (short) (buffer.getByte(offset + AUTO_CANCEL_OFFSET) & 0xFF);
    }

    /**
     * Whether the order is a pegged order.
     *
     * @return the value, or null when the protocol declares none for {@link #newOrderOrderSubTypeRaw()}
     */
    public NewOrderOrderSubType newOrderOrderSubType() {
        return NewOrderOrderSubType.get(newOrderOrderSubTypeRaw());
    }

    /**
     * Whether the order is a pegged order.
     *
     * @return the value as it was sent
     */
    public short newOrderOrderSubTypeRaw() {
        return (short) (buffer.getByte(offset + NEW_ORDER_ORDER_SUB_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Whether the order is a named or anonymous order
     *
     * @return the value, or null when the protocol declares none for {@link #anonymityRaw()}
     */
    public Anonymity anonymity() {
        return Anonymity.get(anonymityRaw());
    }

    /**
     * Whether the order is a named or anonymous order
     *
     * @return the value as it was sent
     */
    public short anonymityRaw() {
        return (short) (buffer.getByte(offset + ANONYMITY_OFFSET) & 0xFF);
    }

    /**
     * Stop price.
     *
     * @return the raw integer, the value times ten to the power of STOP_PRICE_DECIMALS
     */
    public long stopPrice() {
        return Codec.getLongLE(buffer, offset + STOP_PRICE_OFFSET);
    }

    /**
     * Order level parameter to allow clients to specify that they would like their order to rest prior to execution, with flexibility for visible orders to rest at a specified price level on the book.
     *
     * @return the value, or null when the protocol declares none for {@link #passiveOnlyOrderRaw()}
     */
    public PassiveOnlyOrder passiveOnlyOrder() {
        return PassiveOnlyOrder.get(passiveOnlyOrderRaw());
    }

    /**
     * Order level parameter to allow clients to specify that they would like their order to rest prior to execution, with flexibility for visible orders to rest at a specified price level on the book.
     *
     * @return the value as it was sent
     */
    public short passiveOnlyOrderRaw() {
        return (short) (buffer.getByte(offset + PASSIVE_ONLY_ORDER_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the client.
     *
     * @return the value, or null when the protocol declares none for {@link #clientIdRaw()}
     */
    public ClientId clientId() {
        return ClientId.get(clientIdRaw());
    }

    /**
     * Identifier of the client.
     *
     * @return the value as it was sent
     */
    public long clientIdRaw() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the value, or null when the protocol declares none for {@link #investmentDecisionMakerRaw()}
     */
    public InvestmentDecisionMaker investmentDecisionMaker() {
        return InvestmentDecisionMaker.get(investmentDecisionMakerRaw());
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the value as it was sent
     */
    public long investmentDecisionMakerRaw() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_MAKER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Specified by the user as order submission.
     *
     * @return the value
     */
    public short groupId() {
        return (short) (buffer.getByte(offset + GROUP_ID_OFFSET) & 0xFF);
    }

    /**
     * Minimum Execution Size (MES) of an order.
     *
     * @return the value
     */
    public int minimumQuantity() {
        return Codec.getIntLE(buffer, offset + MINIMUM_QUANTITY_OFFSET);
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the value, or null when the protocol declares none for {@link #executingTraderRaw()}
     */
    public ExecutingTrader executingTrader() {
        return ExecutingTrader.get(executingTraderRaw());
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the value as it was sent
     */
    public long executingTraderRaw() {
        return Codec.getIntLE(buffer, offset + EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Offset to the Dynamic Reference Price (in basis points) for ATC TIF orders.
     *
     * @return the value
     */
    public int offsetField() {
        return Codec.getIntLE(buffer, offset + OFFSET_OFFSET);
    }

    /**
     * The instruction for permissioning for any incoming order to trade against mid-priced pegged orders. Value 1 entered for hidden orders is converted to 2.
     *
     * @return the value, or null when the protocol declares none for {@link #newOrderPeggedExecInstRaw()}
     */
    public NewOrderPeggedExecInst newOrderPeggedExecInst() {
        return NewOrderPeggedExecInst.get(newOrderPeggedExecInstRaw());
    }

    /**
     * The instruction for permissioning for any incoming order to trade against mid-priced pegged orders. Value 1 entered for hidden orders is converted to 2.
     *
     * @return the value as it was sent
     */
    public short newOrderPeggedExecInstRaw() {
        return (short) (buffer.getByte(offset + NEW_ORDER_PEGGED_EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Optional identification (non-public).
     *
     * @return the value, or null when the protocol declares none for {@link #ownerTypeRaw()}
     */
    public OwnerType ownerType() {
        return OwnerType.get(ownerTypeRaw());
    }

    /**
     * Optional identification (non-public).
     *
     * @return the value as it was sent
     */
    public short ownerTypeRaw() {
        return (short) (buffer.getByte(offset + OWNER_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", traderId=").append(traderId());
        builder.append(", account=").append(account());
        ClearingAccount clearingAccount = clearingAccount();
        if (clearingAccount == null) {
            builder.append(", clearingAccount=").append(clearingAccountRaw());
        }
        else {
            builder.append(", clearingAccount=").append(clearingAccount.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", miFidFlags=").append(miFidFlags());
        builder.append(", partyRoleQualifiers=").append(partyRoleQualifiers());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        Tif tif = tif();
        if (tif == null) {
            builder.append(", tif=").append(tifRaw());
        }
        else {
            builder.append(", tif=").append(tif.name());
        }
        builder.append(", expireDateTime=").append(expireDateTime());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQty=").append(orderQty());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", limitPrice=").append(limitPrice());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        AutoCancel autoCancel = autoCancel();
        if (autoCancel == null) {
            builder.append(", autoCancel=").append(autoCancelRaw());
        }
        else {
            builder.append(", autoCancel=").append(autoCancel.name());
        }
        NewOrderOrderSubType newOrderOrderSubType = newOrderOrderSubType();
        if (newOrderOrderSubType == null) {
            builder.append(", newOrderOrderSubType=").append(newOrderOrderSubTypeRaw());
        }
        else {
            builder.append(", newOrderOrderSubType=").append(newOrderOrderSubType.name());
        }
        Anonymity anonymity = anonymity();
        if (anonymity == null) {
            builder.append(", anonymity=").append(anonymityRaw());
        }
        else {
            builder.append(", anonymity=").append(anonymity.name());
        }
        builder.append(", stopPrice=").append(stopPrice());
        PassiveOnlyOrder passiveOnlyOrder = passiveOnlyOrder();
        if (passiveOnlyOrder == null) {
            builder.append(", passiveOnlyOrder=").append(passiveOnlyOrderRaw());
        }
        else {
            builder.append(", passiveOnlyOrder=").append(passiveOnlyOrder.name());
        }
        ClientId clientId = clientId();
        if (clientId == null) {
            builder.append(", clientId=").append(clientIdRaw());
        }
        else {
            builder.append(", clientId=").append(clientId.name());
        }
        InvestmentDecisionMaker investmentDecisionMaker = investmentDecisionMaker();
        if (investmentDecisionMaker == null) {
            builder.append(", investmentDecisionMaker=").append(investmentDecisionMakerRaw());
        }
        else {
            builder.append(", investmentDecisionMaker=").append(investmentDecisionMaker.name());
        }
        builder.append(", groupId=").append(groupId());
        builder.append(", minimumQuantity=").append(minimumQuantity());
        ExecutingTrader executingTrader = executingTrader();
        if (executingTrader == null) {
            builder.append(", executingTrader=").append(executingTraderRaw());
        }
        else {
            builder.append(", executingTrader=").append(executingTrader.name());
        }
        builder.append(", offsetField=").append(offsetField());
        NewOrderPeggedExecInst newOrderPeggedExecInst = newOrderPeggedExecInst();
        if (newOrderPeggedExecInst == null) {
            builder.append(", newOrderPeggedExecInst=").append(newOrderPeggedExecInstRaw());
        }
        else {
            builder.append(", newOrderPeggedExecInst=").append(newOrderPeggedExecInst.name());
        }
        OwnerType ownerType = ownerType();
        if (ownerType == null) {
            builder.append(", ownerType=").append(ownerTypeRaw());
        }
        else {
            builder.append(", ownerType=").append(ownerType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
