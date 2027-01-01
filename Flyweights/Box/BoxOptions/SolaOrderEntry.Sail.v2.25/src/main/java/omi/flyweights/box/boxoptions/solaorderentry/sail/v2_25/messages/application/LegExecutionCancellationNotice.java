package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.AccountType;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.ClearingOperationMode;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.CounterpartAccountType;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.HedgeSpec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.LiquidityStatus;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.OpenClose;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.PriceType;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.SpecialTradeIndicator;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.StrategyVerbSide;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.TradeType;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.VerbSide;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the LegExecutionCancellationNotice message from the SolaOrderEntry protocol.
 *
 * <p>
 * Stated by the guide as having the same number of bytes and format as NL, whose fields are written out here.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LegExecutionCancellationNotice extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Leg Execution Cancellation Notice";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 257;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #instrumentOptional()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OPTIONAL_OFFSET = 2;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 6;

    /**
     * Where {@link #referenceId()} starts, from the message's start.
     */
    public static final int REFERENCE_ID_OFFSET = 14;

    /**
     * Where {@link #verbSide()} starts, from the message's start.
     */
    public static final int VERB_SIDE_OFFSET = 22;

    /**
     * Where {@link #quantityTraded()} starts, from the message's start.
     */
    public static final int QUANTITY_TRADED_OFFSET = 23;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 31;

    /**
     * Where {@link #timeTradeHhmmss()} starts, from the message's start.
     */
    public static final int TIME_TRADE_HHMMSS_OFFSET = 41;

    /**
     * Where {@link #clearingInstruction()} starts, from the message's start.
     */
    public static final int CLEARING_INSTRUCTION_OFFSET = 47;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 59;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 60;

    /**
     * Where {@link #hedgeSpec()} starts, from the message's start.
     */
    public static final int HEDGE_SPEC_OFFSET = 61;

    /**
     * Where {@link #clearingOperationMode()} starts, from the message's start.
     */
    public static final int CLEARING_OPERATION_MODE_OFFSET = 62;

    /**
     * Where {@link #clearingDestination()} starts, from the message's start.
     */
    public static final int CLEARING_DESTINATION_OFFSET = 63;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 67;

    /**
     * Where {@link #poundSign()} starts, from the message's start.
     */
    public static final int POUND_SIGN_OFFSET = 87;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 88;

    /**
     * Where {@link #specialTradeIndicator()} starts, from the message's start.
     */
    public static final int SPECIAL_TRADE_INDICATOR_OFFSET = 138;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 139;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 140;

    /**
     * Where {@link #auctionIdOptional()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OPTIONAL_OFFSET = 141;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 147;

    /**
     * Where {@link #tradeMemo()} starts, from the message's start.
     */
    public static final int TRADE_MEMO_OFFSET = 155;

    /**
     * Where {@link #originalReferenceId()} starts, from the message's start.
     */
    public static final int ORIGINAL_REFERENCE_ID_OFFSET = 205;

    /**
     * Where {@link #idCodeForTheCounterpartParticipant()} starts, from the message's start.
     */
    public static final int ID_CODE_FOR_THE_COUNTERPART_PARTICIPANT_OFFSET = 213;

    /**
     * Where {@link #liquidityStatus()} starts, from the message's start.
     */
    public static final int LIQUIDITY_STATUS_OFFSET = 217;

    /**
     * Where {@link #strategyGroup()} starts, from the message's start.
     */
    public static final int STRATEGY_GROUP_OFFSET = 218;

    /**
     * Where {@link #strategyInstrumentId()} starts, from the message's start.
     */
    public static final int STRATEGY_INSTRUMENT_ID_OFFSET = 220;

    /**
     * Where {@link #strategyVerbSide()} starts, from the message's start.
     */
    public static final int STRATEGY_VERB_SIDE_OFFSET = 224;

    /**
     * Where {@link #strategyTradeNumber()} starts, from the message's start.
     */
    public static final int STRATEGY_TRADE_NUMBER_OFFSET = 225;

    /**
     * Where {@link #legNumber()} starts, from the message's start.
     */
    public static final int LEG_NUMBER_OFFSET = 233;

    /**
     * Where {@link #counterpartAccountType()} starts, from the message's start.
     */
    public static final int COUNTERPART_ACCOUNT_TYPE_OFFSET = 235;

    /**
     * Where {@link #additionalClientMemo()} starts, from the message's start.
     */
    public static final int ADDITIONAL_CLIENT_MEMO_OFFSET = 236;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentOptionalView = new TextView(4, (byte) '0', true, false);

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView referenceIdView = new TextView(8, (byte) '0', true, false);

    private final TextView tradePriceView = new TextView(10, (byte) '0', true, false);

    private final TextView clearingInstructionView = new TextView(12, (byte) '0', true, false);

    private final TextView clearingDestinationView = new TextView(4, (byte) '0', true, false);

    private final TextView clientOrderIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView memoView = new TextView(50, (byte) ' ', false, true);

    private final TextView tradeMemoView = new TextView(50, (byte) ' ', false, true);

    private final TextView originalReferenceIdView = new TextView(8, (byte) '0', true, false);

    private final TextView idCodeForTheCounterpartParticipantView = new TextView(4, (byte) '0', true, false);

    private final TextView strategyGroupView = new TextView(2, (byte) '0', true, false);

    private final TextView strategyInstrumentIdView = new TextView(4, (byte) '0', true, false);

    private final TextView additionalClientMemoView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LegExecutionCancellationNotice() {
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
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentOptional() {
        return instrumentOptionalView.wrap(buffer, offset + INSTRUMENT_OPTIONAL_OFFSET);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderIdRaw() {
        return Codec.getLongBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceId() {
        return referenceIdView.wrap(buffer, offset + REFERENCE_ID_OFFSET);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long referenceIdRaw() {
        return Codec.getLongBE(buffer, offset + REFERENCE_ID_OFFSET);
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value, or null when the protocol declares none for {@link #verbSideRaw()}
     */
    public VerbSide verbSide() {
        return VerbSide.get(verbSideRaw());
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value as it was sent
     */
    public char verbSideRaw() {
        return (char) (buffer.getByte(offset + VERB_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long quantityTraded() {
        return Codec.getDigits(buffer, offset + QUANTITY_TRADED_OFFSET, 8);
    }

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradePrice() {
        return tradePriceView.wrap(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeTradeHhmmss() {
        return Codec.getClock(buffer, offset + TIME_TRADE_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Client Account Number Following characters are accepted but are not transferred to OCC on trade submissions: &gt; (greater than), &lt; (less than), ‘ (single quote), “ (double quote), &amp; (ampersand)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingInstruction() {
        return clearingInstructionView.wrap(buffer, offset + CLEARING_INSTRUCTION_OFFSET);
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the value as it was sent
     */
    public char accountTypeRaw() {
        return (char) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system. Valid Values for options and individual leg of a Complex Order instrument: C: Close (all legs or single instrument) O: Open (all legs or single instrument) For Complex Orders, ' ' must be used. It indicates that the OpenClose positions are specified in the Post Trading Instruction field. For Legacy support, the following values are still supported for Complex Orders: 1: 1st leg Open, 2nd leg Close 2: 1st leg Close, 2nd leg Open 3: 1st leg Open, 2nd leg Open, 3rd leg Close 4: 1st leg Open, 2nd leg Close, 3rd leg Open 5: 1st leg Open, 2nd leg Close, 3rd leg Close 6: 1st leg Close, 2nd leg Open, 3rd leg Open 7: 1st leg Close, 2nd leg Open, 3rd leg Close 8: 1st leg Close, 2nd leg Close, 3rd leg Open A: 1st leg Open, 2nd leg Open, 3rd leg Open, 4th leg Close B: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Open D: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Close E: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Open F: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Close G: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Open H: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Close I: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Open J: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Close K: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Open L: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Close M: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Open N: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Close P: 1st leg Close, 2nd leg Close, 3rd leg Close, 4th leg Open
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system. Valid Values for options and individual leg of a Complex Order instrument: C: Close (all legs or single instrument) O: Open (all legs or single instrument) For Complex Orders, ' ' must be used. It indicates that the OpenClose positions are specified in the Post Trading Instruction field. For Legacy support, the following values are still supported for Complex Orders: 1: 1st leg Open, 2nd leg Close 2: 1st leg Close, 2nd leg Open 3: 1st leg Open, 2nd leg Open, 3rd leg Close 4: 1st leg Open, 2nd leg Close, 3rd leg Open 5: 1st leg Open, 2nd leg Close, 3rd leg Close 6: 1st leg Close, 2nd leg Open, 3rd leg Open 7: 1st leg Close, 2nd leg Open, 3rd leg Close 8: 1st leg Close, 2nd leg Close, 3rd leg Open A: 1st leg Open, 2nd leg Open, 3rd leg Open, 4th leg Close B: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Open D: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Close E: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Open F: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Close G: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Open H: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Close I: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Open J: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Close K: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Open L: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Close M: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Open N: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Close P: 1st leg Close, 2nd leg Close, 3rd leg Close, 4th leg Open
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * H: Hedger S: Speculator
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeSpecRaw()}
     */
    public HedgeSpec hedgeSpec() {
        return HedgeSpec.get(hedgeSpecRaw());
    }

    /**
     * H: Hedger S: Speculator
     *
     * @return the value as it was sent
     */
    public char hedgeSpecRaw() {
        return (char) (buffer.getByte(offset + HEDGE_SPEC_OFFSET) & 0xFF);
    }

    /**
     * Indicates the pre-posting action to be taken by the clearing system when a trade has occurred. When this field is filled, the field 'Clearing Destination' must also be filled. Space: No clearing operation C: CMTA (Clearing Member Trading Agreement), firm will be defined in the Clearing Destination field G: Give-Up Firm will be defined in the Clearing Destination field I: Both CMTA and Give-Up firms will be defined in the Post Trading Instruction field
     *
     * @return the value, or null when the protocol declares none for {@link #clearingOperationModeRaw()}
     */
    public ClearingOperationMode clearingOperationMode() {
        return ClearingOperationMode.get(clearingOperationModeRaw());
    }

    /**
     * Indicates the pre-posting action to be taken by the clearing system when a trade has occurred. When this field is filled, the field 'Clearing Destination' must also be filled. Space: No clearing operation C: CMTA (Clearing Member Trading Agreement), firm will be defined in the Clearing Destination field G: Give-Up Firm will be defined in the Clearing Destination field I: Both CMTA and Give-Up firms will be defined in the Post Trading Instruction field
     *
     * @return the value as it was sent
     */
    public char clearingOperationModeRaw() {
        return (char) (buffer.getByte(offset + CLEARING_OPERATION_MODE_OFFSET) & 0xFF);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingDestination() {
        return clearingDestinationView.wrap(buffer, offset + CLEARING_DESTINATION_OFFSET);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingDestinationRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_DESTINATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client Order Id Unique identifier for orders as assigned by participants. Trailing blanks are not significant.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Printed by the guide as a field named #. Separates the ClientOrderId from the Memo within Owner Data: anything before it is the ClientOrderId, anything after it the Memo. # Pound sign
     *
     * @return the character
     */
    public char poundSign() {
        return (char) (buffer.getByte(offset + POUND_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Free text zone can be used to transmit additional information for processing. No validations are carried out on this field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * Defines the type of trade A: As-Of-Trade B: Block Trade L: Late Trade O: Hidden Trade S: Size Adjustment Trade R: Floor Trade D: Customer Cross Order or Qualified Contingent Cross Order Applies to Solicitation, Facilitation and Floor Trade only: g: Contingent Trade (trade was not controlled against the NBBO)
     *
     * @return the value, or null when the protocol declares none for {@link #specialTradeIndicatorRaw()}
     */
    public SpecialTradeIndicator specialTradeIndicator() {
        return SpecialTradeIndicator.get(specialTradeIndicatorRaw());
    }

    /**
     * Defines the type of trade A: As-Of-Trade B: Block Trade L: Late Trade O: Hidden Trade S: Size Adjustment Trade R: Floor Trade D: Customer Cross Order or Qualified Contingent Cross Order Applies to Solicitation, Facilitation and Floor Trade only: g: Contingent Trade (trade was not controlled against the NBBO)
     *
     * @return the value as it was sent
     */
    public char specialTradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * For regular order: L: Limit (price set in message) O: At Opening price W: At any price (Market Order)
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * For regular order: L: Limit (price set in message) O: At Opening price W: At any price (Market Order)
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the origin of the trade A: Traded during a Guaranteed Auction B: Solicitation Auction C: Facilitation Auction F: Traded during Continuous Trading following FIFO algorithm M: Trade entered by Market Operations O: Traded during Opening
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Identifies the origin of the trade A: Traded during a Guaranteed Auction B: Solicitation Auction C: Facilitation Auction F: Traded during Continuous Trading following FIFO algorithm M: Trade entered by Market Operations O: Traded during Opening
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the number of an auction (Improvement Phase). It is a sequential number which is unique per Instrument and per Trading Day. Current Auction identifier if the trade occurred during an auction.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long auctionIdOptional() {
        return Codec.getDigits(buffer, offset + AUCTION_ID_OPTIONAL_OFFSET, 6);
    }

    /**
     * Identifies the trade number for an instrument and one day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradeNumber() {
        return Codec.getDigits(buffer, offset + TRADE_NUMBER_OFFSET, 8);
    }

    /**
     * Stated inline as String (50)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeMemo() {
        return tradeMemoView.wrap(buffer, offset + TRADE_MEMO_OFFSET);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalReferenceId() {
        return originalReferenceIdView.wrap(buffer, offset + ORIGINAL_REFERENCE_ID_OFFSET);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long originalReferenceIdRaw() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_REFERENCE_ID_OFFSET);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView idCodeForTheCounterpartParticipant() {
        return idCodeForTheCounterpartParticipantView.wrap(buffer, offset + ID_CODE_FOR_THE_COUNTERPART_PARTICIPANT_OFFSET);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long idCodeForTheCounterpartParticipantRaw() {
        return (Codec.getIntBE(buffer, offset + ID_CODE_FOR_THE_COUNTERPART_PARTICIPANT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates if the trade adds or removes liquidity M: Maker T: Taker [ ]: Trade is not eligible for Make or Take fee pricing structure
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityStatusRaw()}
     */
    public LiquidityStatus liquidityStatus() {
        return LiquidityStatus.get(liquidityStatusRaw());
    }

    /**
     * Indicates if the trade adds or removes liquidity M: Maker T: Taker [ ]: Trade is not eligible for Make or Take fee pricing structure
     *
     * @return the value as it was sent
     */
    public char liquidityStatusRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategyGroup() {
        return strategyGroupView.wrap(buffer, offset + STRATEGY_GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strategyGroupRaw() {
        return (Codec.getShortBE(buffer, offset + STRATEGY_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategyInstrumentId() {
        return strategyInstrumentIdView.wrap(buffer, offset + STRATEGY_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strategyInstrumentIdRaw() {
        return (Codec.getIntBE(buffer, offset + STRATEGY_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value, or null when the protocol declares none for {@link #strategyVerbSideRaw()}
     */
    public StrategyVerbSide strategyVerbSide() {
        return StrategyVerbSide.get(strategyVerbSideRaw());
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value as it was sent
     */
    public char strategyVerbSideRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_VERB_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the trade number for an instrument and one day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long strategyTradeNumber() {
        return Codec.getDigits(buffer, offset + STRATEGY_TRADE_NUMBER_OFFSET, 8);
    }

    /**
     * ID of the leg of the Complex Order Instrument. Maximum value of 16.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long legNumber() {
        return Codec.getDigits(buffer, offset + LEG_NUMBER_OFFSET, 2);
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the value, or null when the protocol declares none for {@link #counterpartAccountTypeRaw()}
     */
    public CounterpartAccountType counterpartAccountType() {
        return CounterpartAccountType.get(counterpartAccountTypeRaw());
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the value as it was sent
     */
    public char counterpartAccountTypeRaw() {
        return (char) (buffer.getByte(offset + COUNTERPART_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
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
        builder.append("group=").append(group());
        builder.append(", instrumentOptional=").append(instrumentOptional());
        builder.append(", traderId=").append(traderId());
        builder.append(", referenceId=").append(referenceId());
        VerbSide verbSide = verbSide();
        if (verbSide == null) {
            builder.append(", verbSide=").append(verbSideRaw());
        }
        else {
            builder.append(", verbSide=").append(verbSide.name());
        }
        builder.append(", quantityTraded=");
        Codec.appendText(builder, buffer, offset + QUANTITY_TRADED_OFFSET, 8);
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", timeTradeHhmmss=");
        Codec.appendText(builder, buffer, offset + TIME_TRADE_HHMMSS_OFFSET, 6);
        builder.append(", clearingInstruction=").append(clearingInstruction());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        HedgeSpec hedgeSpec = hedgeSpec();
        if (hedgeSpec == null) {
            builder.append(", hedgeSpec=").append(hedgeSpecRaw());
        }
        else {
            builder.append(", hedgeSpec=").append(hedgeSpec.name());
        }
        ClearingOperationMode clearingOperationMode = clearingOperationMode();
        if (clearingOperationMode == null) {
            builder.append(", clearingOperationMode=").append(clearingOperationModeRaw());
        }
        else {
            builder.append(", clearingOperationMode=").append(clearingOperationMode.name());
        }
        builder.append(", clearingDestination=").append(clearingDestination());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", poundSign=").append(poundSign());
        builder.append(", memo=").append(memo());
        SpecialTradeIndicator specialTradeIndicator = specialTradeIndicator();
        if (specialTradeIndicator == null) {
            builder.append(", specialTradeIndicator=").append(specialTradeIndicatorRaw());
        }
        else {
            builder.append(", specialTradeIndicator=").append(specialTradeIndicator.name());
        }
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", auctionIdOptional=");
        Codec.appendText(builder, buffer, offset + AUCTION_ID_OPTIONAL_OFFSET, 6);
        builder.append(", tradeNumber=");
        Codec.appendText(builder, buffer, offset + TRADE_NUMBER_OFFSET, 8);
        builder.append(", tradeMemo=").append(tradeMemo());
        builder.append(", originalReferenceId=").append(originalReferenceId());
        builder.append(", idCodeForTheCounterpartParticipant=").append(idCodeForTheCounterpartParticipant());
        LiquidityStatus liquidityStatus = liquidityStatus();
        if (liquidityStatus == null) {
            builder.append(", liquidityStatus=").append(liquidityStatusRaw());
        }
        else {
            builder.append(", liquidityStatus=").append(liquidityStatus.name());
        }
        builder.append(", strategyGroup=").append(strategyGroup());
        builder.append(", strategyInstrumentId=").append(strategyInstrumentId());
        StrategyVerbSide strategyVerbSide = strategyVerbSide();
        if (strategyVerbSide == null) {
            builder.append(", strategyVerbSide=").append(strategyVerbSideRaw());
        }
        else {
            builder.append(", strategyVerbSide=").append(strategyVerbSide.name());
        }
        builder.append(", strategyTradeNumber=");
        Codec.appendText(builder, buffer, offset + STRATEGY_TRADE_NUMBER_OFFSET, 8);
        builder.append(", legNumber=");
        Codec.appendText(builder, buffer, offset + LEG_NUMBER_OFFSET, 2);
        CounterpartAccountType counterpartAccountType = counterpartAccountType();
        if (counterpartAccountType == null) {
            builder.append(", counterpartAccountType=").append(counterpartAccountTypeRaw());
        }
        else {
            builder.append(", counterpartAccountType=").append(counterpartAccountType.name());
        }
        builder.append(", additionalClientMemo=").append(additionalClientMemo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
