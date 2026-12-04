package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.AutoCancel;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.Capacity;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.ClearingAccount;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.ClientId;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.ExecutingTrader;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.InvestmentDecisionMaker;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums.NewQuotePeggedExecInst;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.types.TextView;

/**
 * Represents the NewQuoteMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Allows the client to submit and update a quote.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 77;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 20;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 31;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 32;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 36;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 44;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 8;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 56;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 60;

    /**
     * Where {@link #autoCancel()} starts, from the message's start.
     */
    public static final int AUTO_CANCEL_OFFSET = 61;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 62;

    /**
     * Where {@link #investmentDecisionMaker()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_OFFSET = 66;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 70;

    /**
     * Where {@link #miFidFlags()} starts, from the message's start.
     */
    public static final int MI_FID_FLAGS_OFFSET = 74;

    /**
     * Where {@link #partyRoleQualifiers()} starts, from the message's start.
     */
    public static final int PARTY_ROLE_QUALIFIERS_OFFSET = 75;

    /**
     * Where {@link #newQuotePeggedExecInst()} starts, from the message's start.
     */
    public static final int NEW_QUOTE_PEGGED_EXEC_INST_OFFSET = 76;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView traderIdView = new TextView(11, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewQuoteMessage() {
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
     * Bid price
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Bid quantity
     *
     * @return the value
     */
    public int bidSize() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_OFFSET);
    }

    /**
     * Offer price
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public long askPrice() {
        return Codec.getLongLE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Offer quantity
     *
     * @return the value
     */
    public int askSize() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_OFFSET);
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
     * The instruction for permissioning to trade against mid-priced pegged orders.
     *
     * @return the value, or null when the protocol declares none for {@link #newQuotePeggedExecInstRaw()}
     */
    public NewQuotePeggedExecInst newQuotePeggedExecInst() {
        return NewQuotePeggedExecInst.get(newQuotePeggedExecInstRaw());
    }

    /**
     * The instruction for permissioning to trade against mid-priced pegged orders.
     *
     * @return the value as it was sent
     */
    public short newQuotePeggedExecInstRaw() {
        return (short) (buffer.getByte(offset + NEW_QUOTE_PEGGED_EXEC_INST_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", traderId=").append(traderId());
        ClearingAccount clearingAccount = clearingAccount();
        if (clearingAccount == null) {
            builder.append(", clearingAccount=").append(clearingAccountRaw());
        }
        else {
            builder.append(", clearingAccount=").append(clearingAccount.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askSize=").append(askSize());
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
        ExecutingTrader executingTrader = executingTrader();
        if (executingTrader == null) {
            builder.append(", executingTrader=").append(executingTraderRaw());
        }
        else {
            builder.append(", executingTrader=").append(executingTrader.name());
        }
        builder.append(", miFidFlags=").append(miFidFlags());
        builder.append(", partyRoleQualifiers=").append(partyRoleQualifiers());
        NewQuotePeggedExecInst newQuotePeggedExecInst = newQuotePeggedExecInst();
        if (newQuotePeggedExecInst == null) {
            builder.append(", newQuotePeggedExecInst=").append(newQuotePeggedExecInstRaw());
        }
        else {
            builder.append(", newQuotePeggedExecInst=").append(newQuotePeggedExecInst.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
