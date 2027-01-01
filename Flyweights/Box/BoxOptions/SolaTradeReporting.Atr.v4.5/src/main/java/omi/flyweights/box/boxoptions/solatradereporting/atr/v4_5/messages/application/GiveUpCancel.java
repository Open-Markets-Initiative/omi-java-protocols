package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.messages.application;

import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums.AccountType;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums.LiquidityStatus;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums.OpenClose;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums.OppositeAccountType;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums.OptionType;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums.StrikePriceFractionIndicator;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums.TradeType;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums.TransactionType;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Codec;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Message;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.TextView;

/**
 * Represents the GiveUpCancel message from the SolaTradeReporting protocol.
 *
 * <p>
 * The guide states this message as having the same structure as message type 50, whose fields are written out here. The guide heads this message 216 bytes, while the fields it states measure 236 including the 28 byte header.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GiveUpCancel extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Give Up Cancel";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 208;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #transactionType()} starts, from the message's start.
     */
    public static final int TRANSACTION_TYPE_OFFSET = 15;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 16;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 22;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 52;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 58;

    /**
     * Where {@link #strikePriceFractionIndicator()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_FRACTION_INDICATOR_OFFSET = 66;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 67;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 68;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 76;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #cmtaBroker()} starts, from the message's start.
     */
    public static final int CMTA_BROKER_OFFSET = 84;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 88;

    /**
     * Where {@link #subTraderId()} starts, from the message's start.
     */
    public static final int SUB_TRADER_ID_OFFSET = 89;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 92;

    /**
     * Where {@link #executingBroker()} starts, from the message's start.
     */
    public static final int EXECUTING_BROKER_OFFSET = 93;

    /**
     * Where {@link #clientAccountNumber()} starts, from the message's start.
     */
    public static final int CLIENT_ACCOUNT_NUMBER_OFFSET = 97;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 109;

    /**
     * Where {@link #clientMemo()} starts, from the message's start.
     */
    public static final int CLIENT_MEMO_OFFSET = 129;

    /**
     * Where {@link #liquidityStatus()} starts, from the message's start.
     */
    public static final int LIQUIDITY_STATUS_OFFSET = 145;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 146;

    /**
     * Where {@link #oppositeAccountType()} starts, from the message's start.
     */
    public static final int OPPOSITE_ACCOUNT_TYPE_OFFSET = 147;

    /**
     * Where {@link #giveUpSource()} starts, from the message's start.
     */
    public static final int GIVE_UP_SOURCE_OFFSET = 148;

    /**
     * Where {@link #giveUpDestination()} starts, from the message's start.
     */
    public static final int GIVE_UP_DESTINATION_OFFSET = 152;

    /**
     * Where {@link #participantSessionName()} starts, from the message's start.
     */
    public static final int PARTICIPANT_SESSION_NAME_OFFSET = 156;

    /**
     * Where {@link #uniqueTransactionId()} starts, from the message's start.
     */
    public static final int UNIQUE_TRANSACTION_ID_OFFSET = 168;

    /**
     * Where {@link #parentTransactionId()} starts, from the message's start.
     */
    public static final int PARENT_TRANSACTION_ID_OFFSET = 178;

    /**
     * Where {@link #oppositeExecutingBroker()} starts, from the message's start.
     */
    public static final int OPPOSITE_EXECUTING_BROKER_OFFSET = 188;

    /**
     * Where {@link #additionalClientMemo()} starts, from the message's start.
     */
    public static final int ADDITIONAL_CLIENT_MEMO_OFFSET = 192;

    private final TextView tradeNumberView = new TextView(15, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(30, (byte) ' ', false, true);

    private final TextView subTraderIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView clientAccountNumberView = new TextView(12, (byte) ' ', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView clientMemoView = new TextView(16, (byte) ' ', false, true);

    private final TextView giveUpSourceView = new TextView(4, (byte) ' ', false, true);

    private final TextView giveUpDestinationView = new TextView(4, (byte) ' ', false, true);

    private final TextView participantSessionNameView = new TextView(12, (byte) ' ', false, true);

    private final TextView additionalClientMemoView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GiveUpCancel() {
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
     * Standard TradeId consisting of: Side field: only the first letter of the verb, i.e., "B" for Buy and "S" for Sell InstrumentId and GroupId field TradeId field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeNumber() {
        return tradeNumberView.wrap(buffer, offset + TRADE_NUMBER_OFFSET);
    }

    /**
     * Side of the trader in the present trade B: Buy S: Sell
     *
     * @return the value, or null when the protocol declares none for {@link #transactionTypeRaw()}
     */
    public TransactionType transactionType() {
        return TransactionType.get(transactionTypeRaw());
    }

    /**
     * Side of the trader in the present trade B: Buy S: Sell
     *
     * @return the value as it was sent
     */
    public char transactionTypeRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Time at which the trade occurred (Eastern Time) HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timestamp() {
        return Codec.getClock(buffer, offset + TIMESTAMP_OFFSET, 6, "hhiiss");
    }

    /**
     * Instrument symbol Left justified, Blank padded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Expiration date of the instrument YYMMDD
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expirationDate() {
        return Codec.getClock(buffer, offset + EXPIRATION_DATE_OFFSET, 6, "eeoodd");
    }

    /**
     * Option Strike Price The format is defined by the new field ‘Strike Price Fraction Indicator’. Filled with zero when the instrument is not an option Right justified, Zero padded
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long strikePrice() {
        return Codec.getDigits(buffer, offset + STRIKE_PRICE_OFFSET, 8);
    }

    /**
     * Define the number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #strikePriceFractionIndicatorRaw()}
     */
    public StrikePriceFractionIndicator strikePriceFractionIndicator() {
        return StrikePriceFractionIndicator.get(strikePriceFractionIndicatorRaw());
    }

    /**
     * Define the number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char strikePriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + STRIKE_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * C: Call P: Put Blank: If not an option
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * C: Call P: Put Blank: If not an option
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Volume of the trade Right justified, Zero padded
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long volume() {
        return Codec.getDigits(buffer, offset + VOLUME_OFFSET, 8);
    }

    /**
     * Transaction price Right justified, Zero padded
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long price() {
        return Codec.getTextDecimal(buffer, offset + PRICE_OFFSET, 8, 4, false);
    }

    /**
     * Contains the numeric portion of the Firm ID who will receive the trade in a CMTA
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long cmtaBroker() {
        return Codec.getDigits(buffer, offset + CMTA_BROKER_OFFSET, 4);
    }

    /**
     * Account type of the Executing Broker of the trade 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer V: Floor Broker Customer W: Broker Dealer cleared as Customer X: Away Market Maker Y: Floor Broker Dealer Z: Floor Market Maker FLEX Symbology: Symbol is prefixed by one of the following: ‘1’ (American FLEX Option, Physical-Settled) ‘2’ (European FLEX Option, Physical-Settled) ‘3’ (American FLEX Option, Cash-Settled) ‘4’ (European FLEX Option, Cash-Settled)
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account type of the Executing Broker of the trade 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer V: Floor Broker Customer W: Broker Dealer cleared as Customer X: Away Market Maker Y: Floor Broker Dealer Z: Floor Market Maker FLEX Symbology: Symbol is prefixed by one of the following: ‘1’ (American FLEX Option, Physical-Settled) ‘2’ (European FLEX Option, Physical-Settled) ‘3’ (American FLEX Option, Cash-Settled) ‘4’ (European FLEX Option, Cash-Settled)
     *
     * @return the value as it was sent
     */
    public char accountTypeRaw() {
        return (char) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * For Allocation (40) and Allocation Cancel (41) messages, the 'Sub-trader ID' field contains the Market Maker OCC sub-account. For Trade (30) and Trade Cancel (31) messages, the ‘Sub-trader ID’ field contains the last 2 digits of the Trader ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subTraderId() {
        return subTraderIdView.wrap(buffer, offset + SUB_TRADER_ID_OFFSET);
    }

    /**
     * For Allocation (40) and Allocation Cancel (41) messages, the 'Sub-trader ID' field contains the Market Maker OCC sub-account. For Trade (30) and Trade Cancel (31) messages, the ‘Sub-trader ID’ field contains the last 2 digits of the Trader ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long subTraderIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SUB_TRADER_ID_OFFSET);
    }

    /**
     * Position of the trade O: Open C: Close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Position of the trade O: Open C: Close
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Contains the numeric portion of the BOX Participant ID executing the trade In the [0001,9999] range Right justified, zero padded
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executingBroker() {
        return Codec.getDigits(buffer, offset + EXECUTING_BROKER_OFFSET, 4);
    }

    /**
     * Left justified, right blank filled Used with Client Order ID and Client Memo for Order Identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientAccountNumber() {
        return clientAccountNumberView.wrap(buffer, offset + CLIENT_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * Left justified, right blank filled Used with Client Account Number and Client Memo for Order Identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Left justified, right blank filled Used with Client Account Number and Client Order ID for Order Identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientMemo() {
        return clientMemoView.wrap(buffer, offset + CLIENT_MEMO_OFFSET);
    }

    /**
     * Possible values: ? : Unknown ’ ’: None M: Maker T: Taker
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityStatusRaw()}
     */
    public LiquidityStatus liquidityStatus() {
        return LiquidityStatus.get(liquidityStatusRaw());
    }

    /**
     * Possible values: ? : Unknown ’ ’: None M: Maker T: Taker
     *
     * @return the value as it was sent
     */
    public char liquidityStatusRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Possible values: N: Normal – A regular trade O: CrossedOrders – A trade with the same Firm ID on both sides T: TraderCrossedOrders – A trade with the same Trader ID on both sides M: TPR Trade – A trade done by a Third Party Router P: PIP – A trade done at the end of a PIP auction F: FirmDo – A trade resulting from a Directed Order A: AsOf – A trade entered by the BOX MOC to correct a trade executed on a previous day E: Late – A trade entered by the BOX MOC to correct a trade executed on the same day S: Solicitation – A trade done as part of a Solicitation auction I: Facilitation – A trade done as part of a Facilitation auction R: FloorTrade C: Customer Cross Orders or Qualified Contingent Cross Orders
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Possible values: N: Normal – A regular trade O: CrossedOrders – A trade with the same Firm ID on both sides T: TraderCrossedOrders – A trade with the same Trader ID on both sides M: TPR Trade – A trade done by a Third Party Router P: PIP – A trade done at the end of a PIP auction F: FirmDo – A trade resulting from a Directed Order A: AsOf – A trade entered by the BOX MOC to correct a trade executed on a previous day E: Late – A trade entered by the BOX MOC to correct a trade executed on the same day S: Solicitation – A trade done as part of a Solicitation auction I: Facilitation – A trade done as part of a Facilitation auction R: FloorTrade C: Customer Cross Orders or Qualified Contingent Cross Orders
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Account type of the opposite Executing Broker of the trade 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer V: Floor Broker Customer W: Broker Dealer cleared as Customer X: Away Market Maker Y: Floor Broker Dealer Z: Floor Market Maker
     *
     * @return the value, or null when the protocol declares none for {@link #oppositeAccountTypeRaw()}
     */
    public OppositeAccountType oppositeAccountType() {
        return OppositeAccountType.get(oppositeAccountTypeRaw());
    }

    /**
     * Account type of the opposite Executing Broker of the trade 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer V: Floor Broker Customer W: Broker Dealer cleared as Customer X: Away Market Maker Y: Floor Broker Dealer Z: Floor Market Maker
     *
     * @return the value as it was sent
     */
    public char oppositeAccountTypeRaw() {
        return (char) (buffer.getByte(offset + OPPOSITE_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Firm ID that is giving up the trade, as per the same field defined in the Give-Up Agreement.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveUpSource() {
        return giveUpSourceView.wrap(buffer, offset + GIVE_UP_SOURCE_OFFSET);
    }

    /**
     * Firm ID that is giving up the trade, as per the same field defined in the Give-Up Agreement.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long giveUpSourceRaw() {
        return (Codec.getIntBE(buffer, offset + GIVE_UP_SOURCE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Firm ID to which the trade is given up, as per the same field defined in the Give-Up Agreement.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveUpDestination() {
        return giveUpDestinationView.wrap(buffer, offset + GIVE_UP_DESTINATION_OFFSET);
    }

    /**
     * Firm ID to which the trade is given up, as per the same field defined in the Give-Up Agreement.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long giveUpDestinationRaw() {
        return (Codec.getIntBE(buffer, offset + GIVE_UP_DESTINATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Session Name of the Participant who executed the trade Filled for Regular (Trade, Trade Cancel, Allocation and Allocation Cancel) Empty for AsOf (Trade, Trade Cancel, Allocation and Allocation Cancel) when TradeType is ‘A’ (AsOf)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantSessionName() {
        return participantSessionNameView.wrap(buffer, offset + PARTICIPANT_SESSION_NAME_OFFSET);
    }

    /**
     * Unique Identification for this message. Applies to: Trade (30) Trade Cancel (31) Allocation (40) Allocation Cancel (41)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long uniqueTransactionId() {
        return Codec.getDigits(buffer, offset + UNIQUE_TRANSACTION_ID_OFFSET, 10);
    }

    /**
     * This field will be empty for Trade(30) and TradeCancel (31) Otherwise, it identifies the Parent Transaction Id of of the Trade For example: For an Allocation, the Unique Transaction Id is for the Allocation message, and the Parent Transaction Id refers to its parent Trade under which the Allocation was created
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long parentTransactionId() {
        return Codec.getDigits(buffer, offset + PARENT_TRANSACTION_ID_OFFSET, 10);
    }

    /**
     * Populated with the Counterpart Executing Firm ID when the message is sent to the Executing Broker Otherwise will be filled with ‘0000’.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long oppositeExecutingBroker() {
        return Codec.getDigits(buffer, offset + OPPOSITE_EXECUTING_BROKER_OFFSET, 4);
    }

    /**
     * Left justified, right blank filled Free text field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView additionalClientMemo() {
        return additionalClientMemoView.wrap(buffer, offset + ADDITIONAL_CLIENT_MEMO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradeNumber=").append(tradeNumber());
        TransactionType transactionType = transactionType();
        if (transactionType == null) {
            builder.append(", transactionType=").append(transactionTypeRaw());
        }
        else {
            builder.append(", transactionType=").append(transactionType.name());
        }
        builder.append(", timestamp=");
        Codec.appendText(builder, buffer, offset + TIMESTAMP_OFFSET, 6);
        builder.append(", symbol=").append(symbol());
        builder.append(", expirationDate=");
        Codec.appendText(builder, buffer, offset + EXPIRATION_DATE_OFFSET, 6);
        builder.append(", strikePrice=");
        Codec.appendText(builder, buffer, offset + STRIKE_PRICE_OFFSET, 8);
        StrikePriceFractionIndicator strikePriceFractionIndicator = strikePriceFractionIndicator();
        if (strikePriceFractionIndicator == null) {
            builder.append(", strikePriceFractionIndicator=").append(strikePriceFractionIndicatorRaw());
        }
        else {
            builder.append(", strikePriceFractionIndicator=").append(strikePriceFractionIndicator.name());
        }
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 8);
        builder.append(", price=");
        Codec.appendText(builder, buffer, offset + PRICE_OFFSET, 8);
        builder.append(", cmtaBroker=");
        Codec.appendText(builder, buffer, offset + CMTA_BROKER_OFFSET, 4);
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        builder.append(", subTraderId=").append(subTraderId());
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", executingBroker=");
        Codec.appendText(builder, buffer, offset + EXECUTING_BROKER_OFFSET, 4);
        builder.append(", clientAccountNumber=").append(clientAccountNumber());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", clientMemo=").append(clientMemo());
        LiquidityStatus liquidityStatus = liquidityStatus();
        if (liquidityStatus == null) {
            builder.append(", liquidityStatus=").append(liquidityStatusRaw());
        }
        else {
            builder.append(", liquidityStatus=").append(liquidityStatus.name());
        }
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        OppositeAccountType oppositeAccountType = oppositeAccountType();
        if (oppositeAccountType == null) {
            builder.append(", oppositeAccountType=").append(oppositeAccountTypeRaw());
        }
        else {
            builder.append(", oppositeAccountType=").append(oppositeAccountType.name());
        }
        builder.append(", giveUpSource=").append(giveUpSource());
        builder.append(", giveUpDestination=").append(giveUpDestination());
        builder.append(", participantSessionName=").append(participantSessionName());
        builder.append(", uniqueTransactionId=");
        Codec.appendText(builder, buffer, offset + UNIQUE_TRANSACTION_ID_OFFSET, 10);
        builder.append(", parentTransactionId=");
        Codec.appendText(builder, buffer, offset + PARENT_TRANSACTION_ID_OFFSET, 10);
        builder.append(", oppositeExecutingBroker=");
        Codec.appendText(builder, buffer, offset + OPPOSITE_EXECUTING_BROKER_OFFSET, 4);
        builder.append(", additionalClientMemo=").append(additionalClientMemo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
