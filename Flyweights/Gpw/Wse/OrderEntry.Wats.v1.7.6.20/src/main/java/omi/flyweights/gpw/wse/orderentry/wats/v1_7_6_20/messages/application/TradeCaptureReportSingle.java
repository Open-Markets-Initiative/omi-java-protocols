package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.AccountType;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.AlgorithmicTradeIndicator;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.ClearingMemberClearingIdentifier;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.ExecType;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.OrderCapacity;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.Qualifier;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.Side;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.TradeReportTransType;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.TradeReportType;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.TradeType;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.TextView;

/**
 * Represents the TradeCaptureReportSingle message from the OrderEntry protocol.
 *
 * <p>
 * Trade Capture Report - single side
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCaptureReportSingle extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Capture Report Single";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 182;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 4;

    /**
     * Where {@link #secondaryTradeReportId()} starts, from the message's start.
     */
    public static final int SECONDARY_TRADE_REPORT_ID_OFFSET = 25;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 33;

    /**
     * Where {@link #tradeReportTransType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TRANS_TYPE_OFFSET = 37;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 38;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 39;

    /**
     * Where {@link #algorithmicTradeIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_INDICATOR_OFFSET = 40;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 41;

    /**
     * Where {@link #tradeReportRefId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_REF_ID_OFFSET = 42;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 63;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 71;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 79;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 83;

    /**
     * Where {@link #counterpartyCode()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_CODE_OFFSET = 84;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 100;

    /**
     * Where {@link #clientShortCode()} starts, from the message's start.
     */
    public static final int CLIENT_SHORT_CODE_OFFSET = 101;

    /**
     * Where {@link #clientQualifier()} starts, from the message's start.
     */
    public static final int CLIENT_QUALIFIER_OFFSET = 105;

    /**
     * Where {@link #executingTraderShortCode()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_SHORT_CODE_OFFSET = 106;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 110;

    /**
     * Where {@link #investmentDecisionMakerShortCode()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_SHORT_CODE_OFFSET = 111;

    /**
     * Where {@link #investmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 115;

    /**
     * Where {@link #clearingMemberCode()} starts, from the message's start.
     */
    public static final int CLEARING_MEMBER_CODE_OFFSET = 116;

    /**
     * Where {@link #clearingMemberClearingIdentifier()} starts, from the message's start.
     */
    public static final int CLEARING_MEMBER_CLEARING_IDENTIFIER_OFFSET = 136;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 137;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 153;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 154;

    /**
     * Where {@link #feeStructureId()} starts, from the message's start.
     */
    public static final int FEE_STRUCTURE_ID_OFFSET = 155;

    /**
     * Where {@link #interestedParty()} starts, from the message's start.
     */
    public static final int INTERESTED_PARTY_OFFSET = 156;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 164;

    private final TextView tradeReportIdView = new TextView(21, (byte) ' ', false, true);

    private final TextView tradeReportRefIdView = new TextView(21, (byte) ' ', false, true);

    private final TextView counterpartyCodeView = new TextView(16, (byte) ' ', false, true);

    private final TextView clearingMemberCodeView = new TextView(20, (byte) ' ', false, true);

    private final TextView accountView = new TextView(16, (byte) ' ', false, true);

    private final TextView interestedPartyView = new TextView(8, (byte) ' ', false, true);

    private final TextView memoView = new TextView(18, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCaptureReportSingle() {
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
     * ID of the instrument being traded
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the trade capture report
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long secondaryTradeReportId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_TRADE_REPORT_ID_OFFSET);
    }

    /**
     * A sequence number of the OrderAdd message
     *
     * @return bits 0 through 27 of {@link #secondaryTradeReportId()}
     */
    public int secondaryTradeReportIdSeqNum() {
        return (int) (secondaryTradeReportId() & 0xFFFFFFFL);
    }

    /**
     * Zero for single orders, for example Market and Limit, and the value of subsequent orders for messages carrying several orders or quotes, for example MassQuote
     *
     * @return bits 28 through 35 of {@link #secondaryTradeReportId()}
     */
    public int secondaryTradeReportIdBulkSeqNum() {
        return (int) ((secondaryTradeReportId() >>> 28) & 0xFFL);
    }

    /**
     * A session number received during the login process
     *
     * @return bits 36 through 49 of {@link #secondaryTradeReportId()}
     */
    public int secondaryTradeReportIdSessionIdOrderId() {
        return (int) ((secondaryTradeReportId() >>> 36) & 0x3FFFL);
    }

    /**
     * A connection number, a connectivity parameter provided by GPW
     *
     * @return bits 50 through 63 of {@link #secondaryTradeReportId()}
     */
    public int secondaryTradeReportIdConnectionIdOrderId() {
        return (int) ((secondaryTradeReportId() >>> 50) & 0x3FFFL);
    }

    /**
     * ID of the trade
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies Trade Report message transaction type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTransTypeRaw()}
     */
    public TradeReportTransType tradeReportTransType() {
        return TradeReportTransType.get(tradeReportTransTypeRaw());
    }

    /**
     * Identifies Trade Report message transaction type
     *
     * @return the value as it was sent
     */
    public short tradeReportTransTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_REPORT_TRANS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Type of Trade Report
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTypeRaw()}
     */
    public TradeReportType tradeReportType() {
        return TradeReportType.get(tradeReportTypeRaw());
    }

    /**
     * Type of Trade Report
     *
     * @return the value as it was sent
     */
    public short tradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Type of trade
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Type of trade
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates algorithmic trader
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicTradeIndicatorRaw()}
     */
    public AlgorithmicTradeIndicator algorithmicTradeIndicator() {
        return AlgorithmicTradeIndicator.get(algorithmicTradeIndicatorRaw());
    }

    /**
     * Indicates algorithmic trader
     *
     * @return the value as it was sent
     */
    public short algorithmicTradeIndicatorRaw() {
        return (short) (buffer.getByte(offset + ALGORITHMIC_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Type of execution being reported. Uses subset of ExecType for trade capture reports
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * Type of execution being reported. Uses subset of ExecType for trade capture reports
     *
     * @return the value as it was sent
     */
    public short execTypeRaw() {
        return (short) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Reference identifier used with Cancel and Replace transaction types. The TradeReportID that is being referenced for trade correction or cancelation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportRefId() {
        return tradeReportRefIdView.wrap(buffer, offset + TRADE_REPORT_REF_ID_OFFSET);
    }

    /**
     * Quantity (e.g. shares) bought/sold on this (last) fill
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Price of this (last) fill
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Settlement date of the trade is equal to current date plus actual settlement offset calendar days
     *
     * @return the value
     */
    public long settlementDate() {
        return Codec.getIntLE(buffer, offset + SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the order's side (buy or sell)
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Indicates the order's side (buy or sell)
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Participant code of the counterparty
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterpartyCode() {
        return counterpartyCodeView.wrap(buffer, offset + COUNTERPARTY_CODE_OFFSET);
    }

    /**
     * Order related flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flags() {
        return buffer.getByte(offset + FLAGS_OFFSET);
    }

    /**
     * Order submitted by any firm providing liquidity to the market
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsLiquidityProvisionActivity() {
        return (flags() & 1L) != 0L;
    }

    /**
     * Order submitted by Sponsored client using Sponsored Access connectivity
     *
     * @return bit 1 of {@link #flags()}
     */
    public boolean flagsDirectOrSponsoredAccess() {
        return ((flags() >>> 1) & 1L) != 0L;
    }

    /**
     * Order submitted as part of Liquidity Provision Activity by firm which have an agreement with Market
     *
     * @return bit 2 of {@link #flags()}
     */
    public boolean flagsMarketMakerOrSpecialist() {
        return ((flags() >>> 2) & 1L) != 0L;
    }

    /**
     * Bits the schema assigns no meaning to
     *
     * @return bits 3 through 7 of {@link #flags()}
     */
    public int flagsReserved3To() {
        return (int) ((flags() >>> 3) & 0x1FL);
    }

    /**
     * Short code of MiFID participant
     *
     * @return the value
     */
    public long clientShortCode() {
        return Codec.getIntLE(buffer, offset + CLIENT_SHORT_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value, or null when the protocol declares none for {@link #clientQualifierRaw()}
     */
    public Qualifier clientQualifier() {
        return Qualifier.get(clientQualifierRaw());
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value as it was sent
     */
    public short clientQualifierRaw() {
        return (short) (buffer.getByte(offset + CLIENT_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Short code of MiFID participant
     *
     * @return the value
     */
    public long executingTraderShortCode() {
        return Codec.getIntLE(buffer, offset + EXECUTING_TRADER_SHORT_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value, or null when the protocol declares none for {@link #executingTraderQualifierRaw()}
     */
    public Qualifier executingTraderQualifier() {
        return Qualifier.get(executingTraderQualifierRaw());
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value as it was sent
     */
    public short executingTraderQualifierRaw() {
        return (short) (buffer.getByte(offset + EXECUTING_TRADER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Short code of MiFID participant
     *
     * @return the value
     */
    public long investmentDecisionMakerShortCode() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_MAKER_SHORT_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value, or null when the protocol declares none for {@link #investmentDecisionMakerQualifierRaw()}
     */
    public Qualifier investmentDecisionMakerQualifier() {
        return Qualifier.get(investmentDecisionMakerQualifierRaw());
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value as it was sent
     */
    public short investmentDecisionMakerQualifierRaw() {
        return (short) (buffer.getByte(offset + INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Clearing member code. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingMemberCode() {
        return clearingMemberCodeView.wrap(buffer, offset + CLEARING_MEMBER_CODE_OFFSET);
    }

    /**
     * Clearing member's clearing identifier
     *
     * @return the value, or null when the protocol declares none for {@link #clearingMemberClearingIdentifierRaw()}
     */
    public ClearingMemberClearingIdentifier clearingMemberClearingIdentifier() {
        return ClearingMemberClearingIdentifier.get(clearingMemberClearingIdentifierRaw());
    }

    /**
     * Clearing member's clearing identifier
     *
     * @return the value as it was sent
     */
    public short clearingMemberClearingIdentifierRaw() {
        return (short) (buffer.getByte(offset + CLEARING_MEMBER_CLEARING_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Account number. Optional: Required for AccountType different than Missing, otherwise filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Type of account associated with the order
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Type of account associated with the order
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Designates the capacity of the firm placing the order
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Designates the capacity of the firm placing the order
     *
     * @return the value as it was sent
     */
    public short orderCapacityRaw() {
        return (short) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Optional identifier of a fee scheme for billing purposes. Optional: Never required, if unused 0
     *
     * @return the value
     */
    public short feeStructureId() {
        return (short) (buffer.getByte(offset + FEE_STRUCTURE_ID_OFFSET) & 0xFF);
    }

    /**
     * 3rd party interested in this order or trade. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView interestedParty() {
        return interestedPartyView.wrap(buffer, offset + INTERESTED_PARTY_OFFSET);
    }

    /**
     * 3rd party interested in this order or trade. Optional: Never required, if unused filled with 0x0
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long interestedPartyRaw() {
        return Codec.getLongBE(buffer, offset + INTERESTED_PARTY_OFFSET);
    }

    /**
     * Free text. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", secondaryTradeReportId=").append(secondaryTradeReportId());
        builder.append(", tradeId=").append(tradeId());
        TradeReportTransType tradeReportTransType = tradeReportTransType();
        if (tradeReportTransType == null) {
            builder.append(", tradeReportTransType=").append(tradeReportTransTypeRaw());
        }
        else {
            builder.append(", tradeReportTransType=").append(tradeReportTransType.name());
        }
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        AlgorithmicTradeIndicator algorithmicTradeIndicator = algorithmicTradeIndicator();
        if (algorithmicTradeIndicator == null) {
            builder.append(", algorithmicTradeIndicator=").append(algorithmicTradeIndicatorRaw());
        }
        else {
            builder.append(", algorithmicTradeIndicator=").append(algorithmicTradeIndicator.name());
        }
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        builder.append(", tradeReportRefId=").append(tradeReportRefId());
        builder.append(", lastQty=").append(Long.toUnsignedString(lastQty()));
        builder.append(", lastPx=").append(lastPx());
        builder.append(", settlementDate=").append(settlementDate());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", counterpartyCode=").append(counterpartyCode());
        builder.append(", flags=").append(flags());
        builder.append(", clientShortCode=").append(clientShortCode());
        Qualifier clientQualifier = clientQualifier();
        if (clientQualifier == null) {
            builder.append(", clientQualifier=").append(clientQualifierRaw());
        }
        else {
            builder.append(", clientQualifier=").append(clientQualifier.name());
        }
        builder.append(", executingTraderShortCode=").append(executingTraderShortCode());
        Qualifier executingTraderQualifier = executingTraderQualifier();
        if (executingTraderQualifier == null) {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifierRaw());
        }
        else {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifier.name());
        }
        builder.append(", investmentDecisionMakerShortCode=").append(investmentDecisionMakerShortCode());
        Qualifier investmentDecisionMakerQualifier = investmentDecisionMakerQualifier();
        if (investmentDecisionMakerQualifier == null) {
            builder.append(", investmentDecisionMakerQualifier=").append(investmentDecisionMakerQualifierRaw());
        }
        else {
            builder.append(", investmentDecisionMakerQualifier=").append(investmentDecisionMakerQualifier.name());
        }
        builder.append(", clearingMemberCode=").append(clearingMemberCode());
        ClearingMemberClearingIdentifier clearingMemberClearingIdentifier = clearingMemberClearingIdentifier();
        if (clearingMemberClearingIdentifier == null) {
            builder.append(", clearingMemberClearingIdentifier=").append(clearingMemberClearingIdentifierRaw());
        }
        else {
            builder.append(", clearingMemberClearingIdentifier=").append(clearingMemberClearingIdentifier.name());
        }
        builder.append(", account=").append(account());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        builder.append(", feeStructureId=").append(feeStructureId());
        builder.append(", interestedParty=").append(interestedParty());
        builder.append(", memo=").append(memo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
