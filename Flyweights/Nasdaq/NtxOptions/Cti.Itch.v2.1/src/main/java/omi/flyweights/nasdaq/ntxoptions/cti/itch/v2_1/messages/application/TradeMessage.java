package omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.AuctionType;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.Capacity;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.ContraCapacity;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.ExecutionMarket;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.ExecutionType;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.Liquidity;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.OptionKind;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.OriginMarket;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.OriginType;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.PrincipalAgent;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.SendType;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.ShortSell;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.SideChanged;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.Tif;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.TradeSide;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.TransactionType;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.types.Message;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.types.TextView;

/**
 * Represents the TradeMessage message from the Cti protocol.
 *
 * <p>
 * Clearing trades and trade corrections, with contra side clearing information (trade cancels too when a firm and connection block is configured for extended cancels, Transaction Type Z). 330 bytes. Contra side clearing fields carry a Contra prefix.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 329;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #version()} starts, from the message's start.
     */
    public static final int VERSION_OFFSET = 8;

    /**
     * Where {@link #sendType()} starts, from the message's start.
     */
    public static final int SEND_TYPE_OFFSET = 9;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 10;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 14;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 27;

    /**
     * Where {@link #expiration()} starts, from the message's start.
     */
    public static final int EXPIRATION_OFFSET = 32;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionKind()} starts, from the message's start.
     */
    public static final int OPTION_KIND_OFFSET = 38;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 39;

    /**
     * Where {@link #transactionType()} starts, from the message's start.
     */
    public static final int TRANSACTION_TYPE_OFFSET = 41;

    /**
     * Where {@link #liquidity()} starts, from the message's start.
     */
    public static final int LIQUIDITY_OFFSET = 42;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 43;

    /**
     * Where {@link #correctionNumber()} starts, from the message's start.
     */
    public static final int CORRECTION_NUMBER_OFFSET = 47;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 49;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 53;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 57;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 61;

    /**
     * Where {@link #refTradeId()} starts, from the message's start.
     */
    public static final int REF_TRADE_ID_OFFSET = 62;

    /**
     * Where {@link #refCorrectionNumber()} starts, from the message's start.
     */
    public static final int REF_CORRECTION_NUMBER_OFFSET = 66;

    /**
     * Where {@link #refMatchId()} starts, from the message's start.
     */
    public static final int REF_MATCH_ID_OFFSET = 68;

    /**
     * Where {@link #executionType()} starts, from the message's start.
     */
    public static final int EXECUTION_TYPE_OFFSET = 72;

    /**
     * Where {@link #executionMarket()} starts, from the message's start.
     */
    public static final int EXECUTION_MARKET_OFFSET = 73;

    /**
     * Where {@link #tradeSide()} starts, from the message's start.
     */
    public static final int TRADE_SIDE_OFFSET = 74;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 75;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #tradeContracts()} starts, from the message's start.
     */
    public static final int TRADE_CONTRACTS_OFFSET = 83;

    /**
     * Where {@link #sideChanged()} starts, from the message's start.
     */
    public static final int SIDE_CHANGED_OFFSET = 87;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 88;

    /**
     * Where {@link #strategyLeg()} starts, from the message's start.
     */
    public static final int STRATEGY_LEG_OFFSET = 92;

    /**
     * Where {@link #occClearingNumber()} starts, from the message's start.
     */
    public static final int OCC_CLEARING_NUMBER_OFFSET = 102;

    /**
     * Where {@link #giveUpOccClearingNumber()} starts, from the message's start.
     */
    public static final int GIVE_UP_OCC_CLEARING_NUMBER_OFFSET = 106;

    /**
     * Where {@link #exchangeClearingNumber()} starts, from the message's start.
     */
    public static final int EXCHANGE_CLEARING_NUMBER_OFFSET = 110;

    /**
     * Where {@link #exchangeHouse()} starts, from the message's start.
     */
    public static final int EXCHANGE_HOUSE_OFFSET = 114;

    /**
     * Where {@link #exchangeSuffix()} starts, from the message's start.
     */
    public static final int EXCHANGE_SUFFIX_OFFSET = 118;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 119;

    /**
     * Where {@link #multiAccount()} starts, from the message's start.
     */
    public static final int MULTI_ACCOUNT_OFFSET = 120;

    /**
     * Where {@link #broker()} starts, from the message's start.
     */
    public static final int BROKER_OFFSET = 125;

    /**
     * Where {@link #secondBroker()} starts, from the message's start.
     */
    public static final int SECOND_BROKER_OFFSET = 129;

    /**
     * Where {@link #originMarket()} starts, from the message's start.
     */
    public static final int ORIGIN_MARKET_OFFSET = 133;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 134;

    /**
     * Where {@link #nscc()} starts, from the message's start.
     */
    public static final int NSCC_OFFSET = 166;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 170;

    /**
     * Where {@link #clearingFlags()} starts, from the message's start.
     */
    public static final int CLEARING_FLAGS_OFFSET = 175;

    /**
     * Where {@link #executingBroker()} starts, from the message's start.
     */
    public static final int EXECUTING_BROKER_OFFSET = 177;

    /**
     * Where {@link #contraOccClearingNumber()} starts, from the message's start.
     */
    public static final int CONTRA_OCC_CLEARING_NUMBER_OFFSET = 187;

    /**
     * Where {@link #contraGiveUpOccClearingNumber()} starts, from the message's start.
     */
    public static final int CONTRA_GIVE_UP_OCC_CLEARING_NUMBER_OFFSET = 191;

    /**
     * Where {@link #contraExchangeClearingNumber()} starts, from the message's start.
     */
    public static final int CONTRA_EXCHANGE_CLEARING_NUMBER_OFFSET = 195;

    /**
     * Where {@link #contraExchangeHouse()} starts, from the message's start.
     */
    public static final int CONTRA_EXCHANGE_HOUSE_OFFSET = 199;

    /**
     * Where {@link #contraCapacity()} starts, from the message's start.
     */
    public static final int CONTRA_CAPACITY_OFFSET = 203;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 204;

    /**
     * Where {@link #contraSecondBroker()} starts, from the message's start.
     */
    public static final int CONTRA_SECOND_BROKER_OFFSET = 208;

    /**
     * Where {@link #contraNscc()} starts, from the message's start.
     */
    public static final int CONTRA_NSCC_OFFSET = 212;

    /**
     * Where {@link #contraMpid()} starts, from the message's start.
     */
    public static final int CONTRA_MPID_OFFSET = 216;

    /**
     * Where {@link #firm()} starts, from the message's start.
     */
    public static final int FIRM_OFFSET = 229;

    /**
     * Where {@link #orderDate()} starts, from the message's start.
     */
    public static final int ORDER_DATE_OFFSET = 233;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 235;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 265;

    /**
     * Where {@link #sqfSweepId()} starts, from the message's start.
     */
    public static final int SQF_SWEEP_ID_OFFSET = 273;

    /**
     * Where {@link #openCloseIndicator()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_INDICATOR_OFFSET = 281;

    /**
     * Where {@link #customerStrategyLeg()} starts, from the message's start.
     */
    public static final int CUSTOMER_STRATEGY_LEG_OFFSET = 282;

    /**
     * Where {@link #shortSell()} starts, from the message's start.
     */
    public static final int SHORT_SELL_OFFSET = 292;

    /**
     * Where {@link #principalAgent()} starts, from the message's start.
     */
    public static final int PRINCIPAL_AGENT_OFFSET = 293;

    /**
     * Where {@link #supplementaryId()} starts, from the message's start.
     */
    public static final int SUPPLEMENTARY_ID_OFFSET = 294;

    /**
     * Where {@link #orderIndicators()} starts, from the message's start.
     */
    public static final int ORDER_INDICATORS_OFFSET = 309;

    /**
     * Where {@link #originType()} starts, from the message's start.
     */
    public static final int ORIGIN_TYPE_OFFSET = 311;

    /**
     * Where {@link #orderSize()} starts, from the message's start.
     */
    public static final int ORDER_SIZE_OFFSET = 312;

    /**
     * Where {@link #orderPrice()} starts, from the message's start.
     */
    public static final int ORDER_PRICE_OFFSET = 316;

    /**
     * The decimal places of {@link #orderPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_PRICE_DECIMALS = 4;

    /**
     * Where {@link #tif()} starts, from the message's start.
     */
    public static final int TIF_OFFSET = 320;

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

    private final TextView multiAccountView = new TextView(5, (byte) ' ', false, true);

    private final TextView brokerView = new TextView(4, (byte) ' ', false, true);

    private final TextView accountView = new TextView(32, (byte) ' ', false, true);

    private final TextView mpidView = new TextView(5, (byte) ' ', false, true);

    private final TextView executingBrokerView = new TextView(4, (byte) ' ', false, true);

    private final TextView contraMpidView = new TextView(5, (byte) ' ', false, true);

    private final TextView firmView = new TextView(4, (byte) ' ', false, true);

    private final TextView orderIdView = new TextView(30, (byte) ' ', false, true);

    private final TextView customerStrategyLegView = new TextView(10, (byte) ' ', false, true);

    private final TextView supplementaryIdView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Seconds portion of timestamp: whole seconds after midnight US Eastern Time (0 to 86400)
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of timestamp (0 to 999999999)
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CTI version, decoded as Mn (major, minor): currently set to 21
     *
     * @return the value
     */
    public short version() {
        return (short) (buffer.getByte(offset + VERSION_OFFSET) & 0xFF);
    }

    /**
     * S = Send (original transmission), P = Possible duplicate (unsolicited retransmission)
     *
     * @return the value, or null when the protocol declares none for {@link #sendTypeRaw()}
     */
    public SendType sendType() {
        return SendType.get(sendTypeRaw());
    }

    /**
     * S = Send (original transmission), P = Possible duplicate (unsolicited retransmission)
     *
     * @return the value as it was sent
     */
    public char sendTypeRaw() {
        return (char) (buffer.getByte(offset + SEND_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Option id assigned by exchange daily
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying stock symbol (left justified, space filled)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Option root symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Option root symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Expiration date of the option packed into 2 bytes: Bits 0-6 = Year (0-99), Bits 7-10 = Month (1-12), Bits 11-15 = Day (1-31); bit 15 is the least significant bit
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short expiration() {
        return Codec.getShortBE(buffer, offset + EXPIRATION_OFFSET);
    }

    /**
     * Day (1-31): document bits 11-15
     *
     * @return bits 0 through 4 of {@link #expiration()}
     */
    public int expirationExpirationDay() {
        return (int) (expiration() & 0x1FL);
    }

    /**
     * Month (1-12): document bits 7-10
     *
     * @return bits 5 through 8 of {@link #expiration()}
     */
    public int expirationExpirationMonth() {
        return (int) ((expiration() >>> 5) & 0xFL);
    }

    /**
     * Year (0-99): document bits 0-6
     *
     * @return bits 9 through 15 of {@link #expiration()}
     */
    public int expirationExpirationYear() {
        return (int) ((expiration() >>> 9) & 0x7FL);
    }

    /**
     * Strike price of the option: fixed point with 4 decimal digits
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * C = Call, P = Put
     *
     * @return the value, or null when the protocol declares none for {@link #optionKindRaw()}
     */
    public OptionKind optionKind() {
        return OptionKind.get(optionKindRaw());
    }

    /**
     * C = Call, P = Put
     *
     * @return the value as it was sent
     */
    public char optionKindRaw() {
        return (char) (buffer.getByte(offset + OPTION_KIND_OFFSET) & 0xFF);
    }

    /**
     * Trade message symbol flags (2 bytes); bit 15 is the least significant bit. When available, only one of Bits 3, 4 and 5 will be set to 1 for an option.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short tradeFlags() {
        return Codec.getShortBE(buffer, offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * Bits 6-15: Not Used
     *
     * @return bits 0 through 9 of {@link #tradeFlags()}
     */
    public int tradeFlagsReservedTradeFlags() {
        return (int) (tradeFlags() & 0x3FFL);
    }

    /**
     * Bit 5: Quarterly Expiration (0=no, 1=yes). Will be available at a future date.
     *
     * @return bit 10 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsQuarterlyExpiration() {
        return ((tradeFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Bit 4: Monthly Expiration (0=no, 1=yes). Will be available at a future date.
     *
     * @return bit 11 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsMonthlyExpiration() {
        return ((tradeFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Bit 3: Weekly Expiration (0=no, 1=yes). Will be available at a future date.
     *
     * @return bit 12 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsWeeklyExpiration() {
        return ((tradeFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Bit 2: Single Listed (0=no, 1=yes). Will be available at a future date.
     *
     * @return bit 13 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsSingleListed() {
        return ((tradeFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * Bit 1: Symbol In Make/Take Program (0=no, 1=yes)
     *
     * @return bit 14 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsMakeTakeProgram() {
        return ((tradeFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * Bit 0: Symbol in Penny Pilot (0=no, 1=yes)
     *
     * @return bit 15 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsPennyPilot() {
        return ((tradeFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * X = new trade, Y = trade correction, Z = trade cancel (if trade cancel messages are to be sent using this message)
     *
     * @return the value, or null when the protocol declares none for {@link #transactionTypeRaw()}
     */
    public TransactionType transactionType() {
        return TransactionType.get(transactionTypeRaw());
    }

    /**
     * X = new trade, Y = trade correction, Z = trade cancel (if trade cancel messages are to be sent using this message)
     *
     * @return the value as it was sent
     */
    public char transactionTypeRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * See Liquidity Codes
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityRaw()}
     */
    public Liquidity liquidity() {
        return Liquidity.get(liquidityRaw());
    }

    /**
     * See Liquidity Codes
     *
     * @return the value as it was sent
     */
    public short liquidityRaw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_OFFSET) & 0xFF);
    }

    /**
     * Clearing trade Id. Coupled with correction number and trade side uniquely identifies a clearing trade for a given day.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntBE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade correction number. 0 for new trades. Used to identify version of the trade being corrected; increments by 1 for each subsequent correction.
     *
     * @return the value
     */
    public int correctionNumber() {
        return Codec.getShortBE(buffer, offset + CORRECTION_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Trade Group Id. Ties together all clearing trades of a given atomic transaction in the matching engine. 0 if cross id is not available.
     *
     * @return the value
     */
    public long crossId() {
        return Codec.getIntBE(buffer, offset + CROSS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Execution Id for this side of the trade. Uniquely identifies an execution for a given day; can be used to match executions sent on other feeds.
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getIntBE(buffer, offset + MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Auction id for trades resulting from an auction (e.g. Complex Order Live Auction (Exposure/COLA), PIXL/PRISM/PIM Auction) or 0 if none
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntBE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Auction Type for trades resulting from an auction. Blank for Manual Trades.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Auction Type for trades resulting from an auction. Blank for Manual Trades.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * For corrected trades, trade id of prior trade. 0 if never corrected.
     *
     * @return the value
     */
    public long refTradeId() {
        return Codec.getIntBE(buffer, offset + REF_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For corrected trades, correction number of prior trade. 0 if never corrected.
     *
     * @return the value
     */
    public int refCorrectionNumber() {
        return Codec.getShortBE(buffer, offset + REF_CORRECTION_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * For corrected trades, Execution Id of the prior trade
     *
     * @return the value
     */
    public long refMatchId() {
        return Codec.getIntBE(buffer, offset + REF_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A = automatic, M = manual. A trade is automatic when it is assigned by the electronic matching engine.
     *
     * @return the value, or null when the protocol declares none for {@link #executionTypeRaw()}
     */
    public ExecutionType executionType() {
        return ExecutionType.get(executionTypeRaw());
    }

    /**
     * A = automatic, M = manual. A trade is automatic when it is assigned by the electronic matching engine.
     *
     * @return the value as it was sent
     */
    public char executionTypeRaw() {
        return (char) (buffer.getByte(offset + EXECUTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Away execution market id for options, space for trades that are not away. The document types this field Integer; its option market values are characters.
     *
     * @return the value, or null when the protocol declares none for {@link #executionMarketRaw()}
     */
    public ExecutionMarket executionMarket() {
        return ExecutionMarket.get(executionMarketRaw());
    }

    /**
     * Away execution market id for options, space for trades that are not away. The document types this field Integer; its option market values are characters.
     *
     * @return the value as it was sent
     */
    public char executionMarketRaw() {
        return (char) (buffer.getByte(offset + EXECUTION_MARKET_OFFSET) & 0xFF);
    }

    /**
     * B = Buy, S = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #tradeSideRaw()}
     */
    public TradeSide tradeSide() {
        return TradeSide.get(tradeSideRaw());
    }

    /**
     * B = Buy, S = Sell
     *
     * @return the value as it was sent
     */
    public char tradeSideRaw() {
        return (char) (buffer.getByte(offset + TRADE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Trade price: long, fixed point with 6 decimal digits
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Trade contracts
     *
     * @return the value
     */
    public long tradeContracts() {
        return Codec.getIntBE(buffer, offset + TRADE_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Y = new trades and corrections that affected this side of the trade, N = corrections that affected only contra side
     *
     * @return the value, or null when the protocol declares none for {@link #sideChangedRaw()}
     */
    public SideChanged sideChanged() {
        return SideChanged.get(sideChangedRaw());
    }

    /**
     * Y = new trades and corrections that affected this side of the trade, N = corrections that affected only contra side
     *
     * @return the value as it was sent
     */
    public char sideChangedRaw() {
        return (char) (buffer.getByte(offset + SIDE_CHANGED_OFFSET) & 0xFF);
    }

    /**
     * Complex order strategy id which this trade is associated with. Populated if either side of the trade involves a Complex Order, otherwise 0.
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg reference (leg index starting from 0 in the Complex Order Strategy message) if either side of the trade involves a complex order or sweep
     *
     * @return the value
     */
    public int strategyLeg() {
        return Codec.getShortBE(buffer, offset + STRATEGY_LEG_OFFSET) & 0xFFFF;
    }

    /**
     * Same side: OCC clearing number or CMTA provided by firm
     *
     * @return the value
     */
    public long occClearingNumber() {
        return Codec.getIntBE(buffer, offset + OCC_CLEARING_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Same side: OCC clearing number of the giving-up firm if OCC clearing number above is CMTA, otherwise 0
     *
     * @return the value
     */
    public long giveUpOccClearingNumber() {
        return Codec.getIntBE(buffer, offset + GIVE_UP_OCC_CLEARING_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Same side: Exchange assigned clearing number
     *
     * @return the value
     */
    public long exchangeClearingNumber() {
        return Codec.getIntBE(buffer, offset + EXCHANGE_CLEARING_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Same side: Exchange assigned house number
     *
     * @return the value
     */
    public long exchangeHouse() {
        return Codec.getIntBE(buffer, offset + EXCHANGE_HOUSE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Same side: Exchange assigned house suffix for market makers (badge suffix)
     *
     * @return the character
     */
    public char exchangeSuffix() {
        return (char) (buffer.getByte(offset + EXCHANGE_SUFFIX_OFFSET) & 0xFF);
    }

    /**
     * Same side capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Same side capacity
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Same side: Sub or multi account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView multiAccount() {
        return multiAccountView.wrap(buffer, offset + MULTI_ACCOUNT_OFFSET);
    }

    /**
     * Same side: Sub or multi account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long multiAccountRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MULTI_ACCOUNT_OFFSET);
    }

    /**
     * Same side: Floor broker number/Executing Broker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView broker() {
        return brokerView.wrap(buffer, offset + BROKER_OFFSET);
    }

    /**
     * Same side: Floor broker number/Executing Broker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerRaw() {
        return (Codec.getIntBE(buffer, offset + BROKER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Same side: 2nd floor broker number
     *
     * @return the value
     */
    public long secondBroker() {
        return Codec.getIntBE(buffer, offset + SECOND_BROKER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Originating market of the order for market makers (FIX tag 207 Security Exchange); space when the capacity of this side of the trade is not O
     *
     * @return the value, or null when the protocol declares none for {@link #originMarketRaw()}
     */
    public OriginMarket originMarket() {
        return OriginMarket.get(originMarketRaw());
    }

    /**
     * Originating market of the order for market makers (FIX tag 207 Security Exchange); space when the capacity of this side of the trade is not O
     *
     * @return the value as it was sent
     */
    public char originMarketRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Account as specified in the order (FIX tag 1 Account)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Same side: NSCC clearing number for a stock leg
     *
     * @return the value
     */
    public long nscc() {
        return Codec.getIntBE(buffer, offset + NSCC_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Same side: for PHLX, NASDAQ assigned MPID number for a stock leg; for ISE, MPID of the firm at the stock executing venue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Same side: for PHLX, NASDAQ assigned MPID number for a stock leg; for ISE, MPID of the firm at the stock executing venue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MPID_OFFSET);
    }

    /**
     * Same side clearing flags (2 bytes). Only Bit 0 is defined; numbered, as in the other 2 byte flag fields of this message, with bit 15 the least significant bit.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short clearingFlags() {
        return Codec.getShortBE(buffer, offset + CLEARING_FLAGS_OFFSET);
    }

    /**
     * Bits 1-15: Not Used
     *
     * @return bits 0 through 14 of {@link #clearingFlags()}
     */
    public int clearingFlagsReservedClearingFlags() {
        return (int) (clearingFlags() & 0x7FFFL);
    }

    /**
     * Bit 0: Priority Market Maker (0=no, 1=yes)
     *
     * @return bit 15 of {@link #clearingFlags()}
     */
    public boolean clearingFlagsPriorityMarketMaker() {
        return ((clearingFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * Executing Broker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executingBroker() {
        return executingBrokerView.wrap(buffer, offset + EXECUTING_BROKER_OFFSET);
    }

    /**
     * Executing Broker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executingBrokerRaw() {
        return (Codec.getIntBE(buffer, offset + EXECUTING_BROKER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Contra side: OCC clearing number or CMTA provided by firm
     *
     * @return the value
     */
    public long contraOccClearingNumber() {
        return Codec.getIntBE(buffer, offset + CONTRA_OCC_CLEARING_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contra side: OCC clearing number of the giving-up firm if OCC clearing number above is CMTA, otherwise 0
     *
     * @return the value
     */
    public long contraGiveUpOccClearingNumber() {
        return Codec.getIntBE(buffer, offset + CONTRA_GIVE_UP_OCC_CLEARING_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contra side: Exchange assigned clearing number
     *
     * @return the value
     */
    public long contraExchangeClearingNumber() {
        return Codec.getIntBE(buffer, offset + CONTRA_EXCHANGE_CLEARING_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contra side: Exchange assigned house number
     *
     * @return the value
     */
    public long contraExchangeHouse() {
        return Codec.getIntBE(buffer, offset + CONTRA_EXCHANGE_HOUSE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contra side capacity
     *
     * @return the value, or null when the protocol declares none for {@link #contraCapacityRaw()}
     */
    public ContraCapacity contraCapacity() {
        return ContraCapacity.get(contraCapacityRaw());
    }

    /**
     * Contra side capacity
     *
     * @return the value as it was sent
     */
    public char contraCapacityRaw() {
        return (char) (buffer.getByte(offset + CONTRA_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Contra side: Floor broker number
     *
     * @return the value
     */
    public long contraBroker() {
        return Codec.getIntBE(buffer, offset + CONTRA_BROKER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contra side: 2nd floor broker number
     *
     * @return the value
     */
    public long contraSecondBroker() {
        return Codec.getIntBE(buffer, offset + CONTRA_SECOND_BROKER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contra side: NSCC clearing number for a stock leg
     *
     * @return the value
     */
    public long contraNscc() {
        return Codec.getIntBE(buffer, offset + CONTRA_NSCC_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contra side: for PHLX, NASDAQ assigned MPID number for a stock leg; for ISE, MPID of the firm at the stock executing venue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraMpid() {
        return contraMpidView.wrap(buffer, offset + CONTRA_MPID_OFFSET);
    }

    /**
     * Contra side: for PHLX, NASDAQ assigned MPID number for a stock leg; for ISE, MPID of the firm at the stock executing venue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraMpidRaw() {
        return Codec.getUnsigned5BE(buffer, offset + CONTRA_MPID_OFFSET);
    }

    /**
     * Firm Identifier for the order or Quote
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firm() {
        return firmView.wrap(buffer, offset + FIRM_OFFSET);
    }

    /**
     * Firm Identifier for the order or Quote
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Date when a FIX order is received, packed into 2 bytes: Bits 0-6 = Year (0-99), Bits 7-10 = Month (1-12), Bits 11-15 = Day (1-31); bit 15 is the least significant bit. 0 if the order is not a GTC or GTD order.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderDate() {
        return Codec.getShortBE(buffer, offset + ORDER_DATE_OFFSET);
    }

    /**
     * Day (1-31): document bits 11-15
     *
     * @return bits 0 through 4 of {@link #orderDate()}
     */
    public int orderDateOrderDateDay() {
        return (int) (orderDate() & 0x1FL);
    }

    /**
     * Month (1-12): document bits 7-10
     *
     * @return bits 5 through 8 of {@link #orderDate()}
     */
    public int orderDateOrderDateMonth() {
        return (int) ((orderDate() >>> 5) & 0xFL);
    }

    /**
     * Year (0-99): document bits 0-6
     *
     * @return bits 9 through 15 of {@link #orderDate()}
     */
    public int orderDateOrderDateYear() {
        return (int) ((orderDate() >>> 9) & 0x7FL);
    }

    /**
     * Right padded FIX/OTTO order id or spaces. Populated with CLOrderID (or BranchSeqnbr if provided, for FIX Orders only).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Quote id for quotes with ids (from SQF feed v6 and higher). Right padded 1 for quotes without ids, spaces if this side of the trade is not a quote. Binary.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongBE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Sweep id for order sweeps with ids (from SQF feed v6 and higher). Right padded 1 for sweeps without ids, spaces if this side of the trade is not a sweep. Binary.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sqfSweepId() {
        return Codec.getLongBE(buffer, offset + SQF_SWEEP_ID_OFFSET);
    }

    /**
     * Open/Close indicator from FIX/OTTO orders. Space for stock leg.
     *
     * @return the character
     */
    public char openCloseIndicator() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Leg reference id of a complex order as sent by the customer or spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView customerStrategyLeg() {
        return customerStrategyLegView.wrap(buffer, offset + CUSTOMER_STRATEGY_LEG_OFFSET);
    }

    /**
     * Short sell for a stock leg: Y = Short Sale, N = Not a Short Sale, E = Short Sale Exempt, space = Not Applicable (Not a Stock Leg)
     *
     * @return the value, or null when the protocol declares none for {@link #shortSellRaw()}
     */
    public ShortSell shortSell() {
        return ShortSell.get(shortSellRaw());
    }

    /**
     * Short sell for a stock leg: Y = Short Sale, N = Not a Short Sale, E = Short Sale Exempt, space = Not Applicable (Not a Stock Leg)
     *
     * @return the value as it was sent
     */
    public char shortSellRaw() {
        return (char) (buffer.getByte(offset + SHORT_SELL_OFFSET) & 0xFF);
    }

    /**
     * Capacity for a stock leg: A = Agency Order, P = Principle, R = Riskless Principle, space = Not a stock leg
     *
     * @return the value, or null when the protocol declares none for {@link #principalAgentRaw()}
     */
    public PrincipalAgent principalAgent() {
        return PrincipalAgent.get(principalAgentRaw());
    }

    /**
     * Capacity for a stock leg: A = Agency Order, P = Principle, R = Riskless Principle, space = Not a stock leg
     *
     * @return the value as it was sent
     */
    public char principalAgentRaw() {
        return (char) (buffer.getByte(offset + PRINCIPAL_AGENT_OFFSET) & 0xFF);
    }

    /**
     * Supplementary Id from FIX orders (FIX tag 58 Text)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView supplementaryId() {
        return supplementaryIdView.wrap(buffer, offset + SUPPLEMENTARY_ID_OFFSET);
    }

    /**
     * Same side order indicators (2 bytes); bit 15 is the least significant bit. Directed/Preferenced, Post Only, ISE Directed and MKT Order indicators are not available for Manual Trades, Trade Correction and Cancels.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderIndicators() {
        return Codec.getShortBE(buffer, offset + ORDER_INDICATORS_OFFSET);
    }

    /**
     * Bits 5-15: not used
     *
     * @return bits 0 through 10 of {@link #orderIndicators()}
     */
    public int orderIndicatorsReservedOrderIndicators() {
        return (int) (orderIndicators() & 0x7FFL);
    }

    /**
     * Bit 4: ISE Directed Order
     *
     * @return bit 11 of {@link #orderIndicators()}
     */
    public boolean orderIndicatorsIseDirectedOrder() {
        return ((orderIndicators() >>> 11) & 1L) != 0L;
    }

    /**
     * Bit 3: MKT Order (0-no, 1-yes)
     *
     * @return bit 12 of {@link #orderIndicators()}
     */
    public boolean orderIndicatorsMktOrder() {
        return ((orderIndicators() >>> 12) & 1L) != 0L;
    }

    /**
     * Bit 2: Post Only/ALO (0-no, 1-yes)
     *
     * @return bit 13 of {@link #orderIndicators()}
     */
    public boolean orderIndicatorsPostOnlyAlo() {
        return ((orderIndicators() >>> 13) & 1L) != 0L;
    }

    /**
     * Bit 1: Directed/Preferenced (0-no, 1-yes)
     *
     * @return bit 14 of {@link #orderIndicators()}
     */
    public boolean orderIndicatorsDirectedPreferenced() {
        return ((orderIndicators() >>> 14) & 1L) != 0L;
    }

    /**
     * Bit 0: FBMS order (0-no, 1-yes)
     *
     * @return bit 15 of {@link #orderIndicators()}
     */
    public boolean orderIndicatorsFbmsOrder() {
        return ((orderIndicators() >>> 15) & 1L) != 0L;
    }

    /**
     * Origin of this side of the trade
     *
     * @return the value, or null when the protocol declares none for {@link #originTypeRaw()}
     */
    public OriginType originType() {
        return OriginType.get(originTypeRaw());
    }

    /**
     * Origin of this side of the trade
     *
     * @return the value as it was sent
     */
    public char originTypeRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Size of the order/quote/sweep or 0 for manual trades
     *
     * @return the value
     */
    public long orderSize() {
        return Codec.getIntBE(buffer, offset + ORDER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the order/quote/sweep: fixed point with 4 decimal digits. 0 for MKT Orders (indicated by the MKT bit in Order Indicators) and for manual trades.
     *
     * @return the raw integer, the value times ten to the power of ORDER_PRICE_DECIMALS
     */
    public long orderPrice() {
        return Codec.getIntBE(buffer, offset + ORDER_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time In Force for the order/quote/sweep. FOK orders are returned with TIF = IOC.
     *
     * @return the value, or null when the protocol declares none for {@link #tifRaw()}
     */
    public Tif tif() {
        return Tif.get(tifRaw());
    }

    /**
     * Time In Force for the order/quote/sweep. FOK orders are returned with TIF = IOC.
     *
     * @return the value as it was sent
     */
    public char tifRaw() {
        return (char) (buffer.getByte(offset + TIF_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", version=").append(version());
        SendType sendType = sendType();
        if (sendType == null) {
            builder.append(", sendType=").append(sendTypeRaw());
        }
        else {
            builder.append(", sendType=").append(sendType.name());
        }
        builder.append(", optionId=").append(optionId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expiration=").append(expiration());
        builder.append(", strikePrice=").append(strikePrice());
        OptionKind optionKind = optionKind();
        if (optionKind == null) {
            builder.append(", optionKind=").append(optionKindRaw());
        }
        else {
            builder.append(", optionKind=").append(optionKind.name());
        }
        builder.append(", tradeFlags=").append(tradeFlags());
        TransactionType transactionType = transactionType();
        if (transactionType == null) {
            builder.append(", transactionType=").append(transactionTypeRaw());
        }
        else {
            builder.append(", transactionType=").append(transactionType.name());
        }
        Liquidity liquidity = liquidity();
        if (liquidity == null) {
            builder.append(", liquidity=").append(liquidityRaw());
        }
        else {
            builder.append(", liquidity=").append(liquidity.name());
        }
        builder.append(", tradeId=").append(tradeId());
        builder.append(", correctionNumber=").append(correctionNumber());
        builder.append(", crossId=").append(crossId());
        builder.append(", matchId=").append(matchId());
        builder.append(", auctionId=").append(auctionId());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", refTradeId=").append(refTradeId());
        builder.append(", refCorrectionNumber=").append(refCorrectionNumber());
        builder.append(", refMatchId=").append(refMatchId());
        ExecutionType executionType = executionType();
        if (executionType == null) {
            builder.append(", executionType=").append(executionTypeRaw());
        }
        else {
            builder.append(", executionType=").append(executionType.name());
        }
        ExecutionMarket executionMarket = executionMarket();
        if (executionMarket == null) {
            builder.append(", executionMarket=").append(executionMarketRaw());
        }
        else {
            builder.append(", executionMarket=").append(executionMarket.name());
        }
        TradeSide tradeSide = tradeSide();
        if (tradeSide == null) {
            builder.append(", tradeSide=").append(tradeSideRaw());
        }
        else {
            builder.append(", tradeSide=").append(tradeSide.name());
        }
        builder.append(", tradePrice=").append(Long.toUnsignedString(tradePrice()));
        builder.append(", tradeContracts=").append(tradeContracts());
        SideChanged sideChanged = sideChanged();
        if (sideChanged == null) {
            builder.append(", sideChanged=").append(sideChangedRaw());
        }
        else {
            builder.append(", sideChanged=").append(sideChanged.name());
        }
        builder.append(", strategyId=").append(strategyId());
        builder.append(", strategyLeg=").append(strategyLeg());
        builder.append(", occClearingNumber=").append(occClearingNumber());
        builder.append(", giveUpOccClearingNumber=").append(giveUpOccClearingNumber());
        builder.append(", exchangeClearingNumber=").append(exchangeClearingNumber());
        builder.append(", exchangeHouse=").append(exchangeHouse());
        builder.append(", exchangeSuffix=").append(exchangeSuffix());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        builder.append(", multiAccount=").append(multiAccount());
        builder.append(", broker=").append(broker());
        builder.append(", secondBroker=").append(secondBroker());
        OriginMarket originMarket = originMarket();
        if (originMarket == null) {
            builder.append(", originMarket=").append(originMarketRaw());
        }
        else {
            builder.append(", originMarket=").append(originMarket.name());
        }
        builder.append(", account=").append(account());
        builder.append(", nscc=").append(nscc());
        builder.append(", mpid=").append(mpid());
        builder.append(", clearingFlags=").append(clearingFlags());
        builder.append(", executingBroker=").append(executingBroker());
        builder.append(", contraOccClearingNumber=").append(contraOccClearingNumber());
        builder.append(", contraGiveUpOccClearingNumber=").append(contraGiveUpOccClearingNumber());
        builder.append(", contraExchangeClearingNumber=").append(contraExchangeClearingNumber());
        builder.append(", contraExchangeHouse=").append(contraExchangeHouse());
        ContraCapacity contraCapacity = contraCapacity();
        if (contraCapacity == null) {
            builder.append(", contraCapacity=").append(contraCapacityRaw());
        }
        else {
            builder.append(", contraCapacity=").append(contraCapacity.name());
        }
        builder.append(", contraBroker=").append(contraBroker());
        builder.append(", contraSecondBroker=").append(contraSecondBroker());
        builder.append(", contraNscc=").append(contraNscc());
        builder.append(", contraMpid=").append(contraMpid());
        builder.append(", firm=").append(firm());
        builder.append(", orderDate=").append(orderDate());
        builder.append(", orderId=").append(orderId());
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", sqfSweepId=").append(Long.toUnsignedString(sqfSweepId()));
        builder.append(", openCloseIndicator=").append(openCloseIndicator());
        builder.append(", customerStrategyLeg=").append(customerStrategyLeg());
        ShortSell shortSell = shortSell();
        if (shortSell == null) {
            builder.append(", shortSell=").append(shortSellRaw());
        }
        else {
            builder.append(", shortSell=").append(shortSell.name());
        }
        PrincipalAgent principalAgent = principalAgent();
        if (principalAgent == null) {
            builder.append(", principalAgent=").append(principalAgentRaw());
        }
        else {
            builder.append(", principalAgent=").append(principalAgent.name());
        }
        builder.append(", supplementaryId=").append(supplementaryId());
        builder.append(", orderIndicators=").append(orderIndicators());
        OriginType originType = originType();
        if (originType == null) {
            builder.append(", originType=").append(originTypeRaw());
        }
        else {
            builder.append(", originType=").append(originType.name());
        }
        builder.append(", orderSize=").append(orderSize());
        builder.append(", orderPrice=").append(orderPrice());
        Tif tif = tif();
        if (tif == null) {
            builder.append(", tif=").append(tifRaw());
        }
        else {
            builder.append(", tif=").append(tif.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
