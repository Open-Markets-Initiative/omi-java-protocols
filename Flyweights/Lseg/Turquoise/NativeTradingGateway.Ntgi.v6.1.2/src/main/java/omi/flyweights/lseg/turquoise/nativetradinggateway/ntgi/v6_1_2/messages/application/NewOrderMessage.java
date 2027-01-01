package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.AutoCancel;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.Capacity;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.ClearingAccount;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.ClientId;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.ExecInstruction;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.ExecutingWithinFirm;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.InvestmentDecisionMaker;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.OrderSubType;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.OrderType;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.OwnerType;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.PassiveOnlyOrder;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.PegPriceType;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.Side;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.TargetBook;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.Tif;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Codec;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.TextView;

/**
 * Represents the NewOrderMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Allows the Participant to submit a new order.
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
     * Where {@link #mtfCommonSymbol()} starts, from the message's start.
     */
    public static final int MTF_COMMON_SYMBOL_OFFSET = 42;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 50;

    /**
     * Where {@link #tif()} starts, from the message's start.
     */
    public static final int TIF_OFFSET = 51;

    /**
     * Where {@link #expireDateTime()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_TIME_OFFSET = 52;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 56;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 57;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 61;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 65;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 73;

    /**
     * Where {@link #autoCancel()} starts, from the message's start.
     */
    public static final int AUTO_CANCEL_OFFSET = 74;

    /**
     * Where {@link #orderSubType()} starts, from the message's start.
     */
    public static final int ORDER_SUB_TYPE_OFFSET = 75;

    /**
     * Where {@link #ownerType()} starts, from the message's start.
     */
    public static final int OWNER_TYPE_OFFSET = 76;

    /**
     * Where {@link #targetBook()} starts, from the message's start.
     */
    public static final int TARGET_BOOK_OFFSET = 85;

    /**
     * Where {@link #execInstruction()} starts, from the message's start.
     */
    public static final int EXEC_INSTRUCTION_OFFSET = 86;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 87;

    /**
     * Where {@link #pegPriceType()} starts, from the message's start.
     */
    public static final int PEG_PRICE_TYPE_OFFSET = 93;

    /**
     * Where {@link #passiveOnlyOrder()} starts, from the message's start.
     */
    public static final int PASSIVE_ONLY_ORDER_OFFSET = 94;

    /**
     * Where {@link #clOrdLinkId()} starts, from the message's start.
     */
    public static final int CL_ORD_LINK_ID_OFFSET = 95;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 107;

    /**
     * Where {@link #investmentDecisionMaker()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_OFFSET = 111;

    /**
     * Where {@link #executingWithinFirm()} starts, from the message's start.
     */
    public static final int EXECUTING_WITHIN_FIRM_OFFSET = 115;

    /**
     * Where {@link #miFidFlags()} starts, from the message's start.
     */
    public static final int MI_FID_FLAGS_OFFSET = 119;

    /**
     * Where {@link #partyRoleQualifiers()} starts, from the message's start.
     */
    public static final int PARTY_ROLE_QUALIFIERS_OFFSET = 120;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView traderIdView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView mtfCommonSymbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clOrdLinkIdView = new TextView(12, (byte) '\u0000', false, true);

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
     * Participant specified identifier of the rejected message if it is available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Optional Trader ID that Participants may submit.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Optional reference of the desk the order is submitted for.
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
     * MTF Common Symbol of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mtfCommonSymbol() {
        return mtfCommonSymbolView.wrap(buffer, offset + MTF_COMMON_SYMBOL_OFFSET);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mtfCommonSymbolRaw() {
        return Codec.getLongBE(buffer, offset + MTF_COMMON_SYMBOL_OFFSET);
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
     * Time the order expires on, in Unix (Posix) time: seconds since midnight 1 January 1970 UTC, not counting leap seconds. Ignored if the TIF is not GTT.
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
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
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
     * Limit Price. Required if OrderType is Limit. Else this field will be ignored.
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
    public byte capacityRaw() {
        return buffer.getByte(offset + CAPACITY_OFFSET);
    }

    /**
     * Checks Participant preferences on logout/disconnection of session.
     *
     * @return the value, or null when the protocol declares none for {@link #autoCancelRaw()}
     */
    public AutoCancel autoCancel() {
        return AutoCancel.get(autoCancelRaw());
    }

    /**
     * Checks Participant preferences on logout/disconnection of session.
     *
     * @return the value as it was sent
     */
    public byte autoCancelRaw() {
        return buffer.getByte(offset + AUTO_CANCEL_OFFSET);
    }

    /**
     * Used to specify the order sub type.
     *
     * @return the value, or null when the protocol declares none for {@link #orderSubTypeRaw()}
     */
    public OrderSubType orderSubType() {
        return OrderSubType.get(orderSubTypeRaw());
    }

    /**
     * Used to specify the order sub type.
     *
     * @return the value as it was sent
     */
    public byte orderSubTypeRaw() {
        return buffer.getByte(offset + ORDER_SUB_TYPE_OFFSET);
    }

    /**
     * Denotes whether the order is Retail, from a Retail Liquidity Provider (LP) or neither.
     *
     * @return the value, or null when the protocol declares none for {@link #ownerTypeRaw()}
     */
    public OwnerType ownerType() {
        return OwnerType.get(ownerTypeRaw());
    }

    /**
     * Denotes whether the order is Retail, from a Retail Liquidity Provider (LP) or neither.
     *
     * @return the value as it was sent
     */
    public short ownerTypeRaw() {
        return (short) (buffer.getByte(offset + OWNER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the target book for the order.
     *
     * @return the value, or null when the protocol declares none for {@link #targetBookRaw()}
     */
    public TargetBook targetBook() {
        return TargetBook.get(targetBookRaw());
    }

    /**
     * Indicates the target book for the order.
     *
     * @return the value as it was sent
     */
    public short targetBookRaw() {
        return (short) (buffer.getByte(offset + TARGET_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the order should participate only in Turquoise Dark Uncross events, or in continuous trading as well.
     *
     * @return the value, or null when the protocol declares none for {@link #execInstructionRaw()}
     */
    public ExecInstruction execInstruction() {
        return ExecInstruction.get(execInstructionRaw());
    }

    /**
     * Indicates if the order should participate only in Turquoise Dark Uncross events, or in continuous trading as well.
     *
     * @return the value as it was sent
     */
    public byte execInstructionRaw() {
        return buffer.getByte(offset + EXEC_INSTRUCTION_OFFSET);
    }

    /**
     * Minimum Fill size. Set to zero if there is no minimum fill size.
     *
     * @return the value
     */
    public int minimumQuantity() {
        return Codec.getIntLE(buffer, offset + MINIMUM_QUANTITY_OFFSET);
    }

    /**
     * Pegged Price Type of the Order.
     *
     * @return the value, or null when the protocol declares none for {@link #pegPriceTypeRaw()}
     */
    public PegPriceType pegPriceType() {
        return PegPriceType.get(pegPriceTypeRaw());
    }

    /**
     * Pegged Price Type of the Order.
     *
     * @return the value as it was sent
     */
    public short pegPriceTypeRaw() {
        return (short) (buffer.getByte(offset + PEG_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Whether an order will rest prior to execution, and for a BI whether it matches with CBIs.
     *
     * @return the value, or null when the protocol declares none for {@link #passiveOnlyOrderRaw()}
     */
    public PassiveOnlyOrder passiveOnlyOrder() {
        return PassiveOnlyOrder.get(passiveOnlyOrderRaw());
    }

    /**
     * Whether an order will rest prior to execution, and for a BI whether it matches with CBIs.
     *
     * @return the value as it was sent
     */
    public byte passiveOnlyOrderRaw() {
        return buffer.getByte(offset + PASSIVE_ONLY_ORDER_OFFSET);
    }

    /**
     * Identifier linking the Order to the OSR. Must be populated with the Order ID of the OSR.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdLinkId() {
        return clOrdLinkIdView.wrap(buffer, offset + CL_ORD_LINK_ID_OFFSET);
    }

    /**
     * Identifier of the client. Short codes 4 - 4,294,967,295.
     *
     * @return the value, or null when the protocol declares none for {@link #clientIdRaw()}
     */
    public ClientId clientId() {
        return ClientId.get(clientIdRaw());
    }

    /**
     * Identifier of the client. Short codes 4 - 4,294,967,295.
     *
     * @return the value as it was sent
     */
    public long clientIdRaw() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made investment decision. Short codes 4 - 4,294,967,295.
     *
     * @return the value, or null when the protocol declares none for {@link #investmentDecisionMakerRaw()}
     */
    public InvestmentDecisionMaker investmentDecisionMaker() {
        return InvestmentDecisionMaker.get(investmentDecisionMakerRaw());
    }

    /**
     * Identifier of the trading member/participant who made investment decision. Short codes 4 - 4,294,967,295.
     *
     * @return the value as it was sent
     */
    public long investmentDecisionMakerRaw() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_MAKER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made the execution decision. Short codes 4 - 4,294,967,295.
     *
     * @return the value, or null when the protocol declares none for {@link #executingWithinFirmRaw()}
     */
    public ExecutingWithinFirm executingWithinFirm() {
        return ExecutingWithinFirm.get(executingWithinFirmRaw());
    }

    /**
     * Identifier of the trading member/participant who made the execution decision. Short codes 4 - 4,294,967,295.
     *
     * @return the value as it was sent
     */
    public long executingWithinFirmRaw() {
        return Codec.getIntLE(buffer, offset + EXECUTING_WITHIN_FIRM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Flags identifying DEA involvement, Algo and liquidity provision activity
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
     * Further qualification for the Client ID, Investment Decision Maker and Executing Trader identifiers
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte partyRoleQualifiers() {
        return buffer.getByte(offset + PARTY_ROLE_QUALIFIERS_OFFSET);
    }

    /**
     * Qualifies the Client ID
     *
     * @return bits 0 through 1 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersClientIdQualifier() {
        return (int) (partyRoleQualifiers() & 0x3L);
    }

    /**
     * Qualifies the Investment Decision Maker
     *
     * @return bits 2 through 3 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersInvestorInformationQualifier() {
        return (int) ((partyRoleQualifiers() >>> 2) & 0x3L);
    }

    /**
     * Qualifies the Executing Trader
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
        builder.append(", mtfCommonSymbol=").append(mtfCommonSymbol());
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
        OrderSubType orderSubType = orderSubType();
        if (orderSubType == null) {
            builder.append(", orderSubType=").append(orderSubTypeRaw());
        }
        else {
            builder.append(", orderSubType=").append(orderSubType.name());
        }
        OwnerType ownerType = ownerType();
        if (ownerType == null) {
            builder.append(", ownerType=").append(ownerTypeRaw());
        }
        else {
            builder.append(", ownerType=").append(ownerType.name());
        }
        TargetBook targetBook = targetBook();
        if (targetBook == null) {
            builder.append(", targetBook=").append(targetBookRaw());
        }
        else {
            builder.append(", targetBook=").append(targetBook.name());
        }
        ExecInstruction execInstruction = execInstruction();
        if (execInstruction == null) {
            builder.append(", execInstruction=").append(execInstructionRaw());
        }
        else {
            builder.append(", execInstruction=").append(execInstruction.name());
        }
        builder.append(", minimumQuantity=").append(minimumQuantity());
        PegPriceType pegPriceType = pegPriceType();
        if (pegPriceType == null) {
            builder.append(", pegPriceType=").append(pegPriceTypeRaw());
        }
        else {
            builder.append(", pegPriceType=").append(pegPriceType.name());
        }
        PassiveOnlyOrder passiveOnlyOrder = passiveOnlyOrder();
        if (passiveOnlyOrder == null) {
            builder.append(", passiveOnlyOrder=").append(passiveOnlyOrderRaw());
        }
        else {
            builder.append(", passiveOnlyOrder=").append(passiveOnlyOrder.name());
        }
        builder.append(", clOrdLinkId=").append(clOrdLinkId());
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
        ExecutingWithinFirm executingWithinFirm = executingWithinFirm();
        if (executingWithinFirm == null) {
            builder.append(", executingWithinFirm=").append(executingWithinFirmRaw());
        }
        else {
            builder.append(", executingWithinFirm=").append(executingWithinFirm.name());
        }
        builder.append(", miFidFlags=").append(miFidFlags());
        builder.append(", partyRoleQualifiers=").append(partyRoleQualifiers());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
