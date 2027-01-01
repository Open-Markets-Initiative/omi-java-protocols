package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.AccountType;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.HedgeSpec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.OpenClose;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.PriceType;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.SpecialTradeIndicator;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.TradeType;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.VerbSide;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the LegExecutionCancellationNotice message from the SolaOrderEntry protocol.
 *
 * <p>
 * This message is sent by the Exchange to report the execution of a cancellation by the MOD for a leg of the strategy trade. This message has the same number of bytes and format as the NL: Leg Execution Notice message.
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
    public static final int BYTE_LENGTH = 235;

    /**
     * Where {@link #tradingEngineTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 0;

    /**
     * Where {@link #userSequenceId()} starts, from the message's start.
     */
    public static final int USER_SEQUENCE_ID_OFFSET = 6;

    /**
     * Where {@link #exchangeMessageId()} starts, from the message's start.
     */
    public static final int EXCHANGE_MESSAGE_ID_OFFSET = 14;

    /**
     * Where {@link #gapSequenceId()} starts, from the message's start.
     */
    public static final int GAP_SEQUENCE_ID_OFFSET = 20;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 22;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 24;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 28;

    /**
     * Where {@link #referenceIdOrderIdOrQuoteId()} starts, from the message's start.
     */
    public static final int REFERENCE_ID_ORDER_ID_OR_QUOTE_ID_OFFSET = 36;

    /**
     * Where {@link #verbSide()} starts, from the message's start.
     */
    public static final int VERB_SIDE_OFFSET = 44;

    /**
     * Where {@link #quantityTraded()} starts, from the message's start.
     */
    public static final int QUANTITY_TRADED_OFFSET = 45;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 53;

    /**
     * Where {@link #tradingEngineTimestampOfTheTradeLocalHhmmss()} starts, from the message's start.
     */
    public static final int TRADING_ENGINE_TIMESTAMP_OF_THE_TRADE_LOCAL_HHMMSS_OFFSET = 63;

    /**
     * Where {@link #clearingInstruction()} starts, from the message's start.
     */
    public static final int CLEARING_INSTRUCTION_OFFSET = 69;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 81;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 82;

    /**
     * Where {@link #hedgeSpec()} starts, from the message's start.
     */
    public static final int HEDGE_SPEC_OFFSET = 83;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 89;

    /**
     * Where {@link #specialTradeIndicator()} starts, from the message's start.
     */
    public static final int SPECIAL_TRADE_INDICATOR_OFFSET = 139;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 140;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 141;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 148;

    /**
     * Where {@link #tradeMemo()} starts, from the message's start.
     */
    public static final int TRADE_MEMO_OFFSET = 156;

    /**
     * Where {@link #originalReferenceId()} starts, from the message's start.
     */
    public static final int ORIGINAL_REFERENCE_ID_OFFSET = 206;

    /**
     * Where {@link #idCodeForTheCounterpartParticipant()} starts, from the message's start.
     */
    public static final int ID_CODE_FOR_THE_COUNTERPART_PARTICIPANT_OFFSET = 214;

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

    private final TextView exchangeMessageIdView = new TextView(6, (byte) '0', true, false);

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentView = new TextView(4, (byte) '0', true, false);

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView referenceIdOrderIdOrQuoteIdView = new TextView(8, (byte) '0', true, false);

    private final TextView tradePriceView = new TextView(10, (byte) ' ', true, true);

    private final TextView clearingInstructionView = new TextView(12, (byte) '0', true, false);

    private final TextView memoView = new TextView(50, (byte) ' ', false, true);

    private final TextView tradeMemoView = new TextView(50, (byte) ' ', false, true);

    private final TextView originalReferenceIdView = new TextView(8, (byte) '0', true, false);

    private final TextView idCodeForTheCounterpartParticipantView = new TextView(4, (byte) '0', true, false);

    private final TextView strategyGroupView = new TextView(2, (byte) '0', true, false);

    private final TextView strategyInstrumentIdView = new TextView(4, (byte) '0', true, false);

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
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long tradingEngineTimestampLocalHhmmss() {
        return Codec.getClock(buffer, offset + TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long userSequenceId() {
        return Codec.getDigits(buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a connection message as a retransmission starting point. • Zeroes = start from 1st message of the session • Blanks = start from next message for Participant • Valid Exchange Message ID = start at this message ID or the next message for the Participant • Contains spaces = it means that this field is not subject to re-transmission
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeMessageId() {
        return exchangeMessageIdView.wrap(buffer, offset + EXCHANGE_MESSAGE_ID_OFFSET);
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a connection message as a retransmission starting point. • Zeroes = start from 1st message of the session • Blanks = start from next message for Participant • Valid Exchange Message ID = start at this message ID or the next message for the Participant • Contains spaces = it means that this field is not subject to re-transmission
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeMessageIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + EXCHANGE_MESSAGE_ID_OFFSET);
    }

    /**
     * A numeric sequence (base 10) used to track gaps, running from 0 to 99 over and over. If the Participant detects a gap, they must reconnect with a Trader Connection message.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long gapSequenceId() {
        return Codec.getDigits(buffer, offset + GAP_SEQUENCE_ID_OFFSET, 2);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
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
     * Instrument identification within a group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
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
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceIdOrderIdOrQuoteId() {
        return referenceIdOrderIdOrQuoteIdView.wrap(buffer, offset + REFERENCE_ID_ORDER_ID_OR_QUOTE_ID_OFFSET);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long referenceIdOrderIdOrQuoteIdRaw() {
        return Codec.getLongBE(buffer, offset + REFERENCE_ID_ORDER_ID_OR_QUOTE_ID_OFFSET);
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #verbSideRaw()}
     */
    public VerbSide verbSide() {
        return VerbSide.get(verbSideRaw());
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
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
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradePrice() {
        return tradePriceView.wrap(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long tradingEngineTimestampOfTheTradeLocalHhmmss() {
        return Codec.getClock(buffer, offset + TRADING_ENGINE_TIMESTAMP_OF_THE_TRADE_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Client account number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingInstruction() {
        return clearingInstructionView.wrap(buffer, offset + CLEARING_INSTRUCTION_OFFSET);
    }

    /**
     * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
     *
     * @return the value as it was sent
     */
    public char accountTypeRaw() {
        return (char) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system:
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system:
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * • H = Hedger • S = Speculator
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeSpecRaw()}
     */
    public HedgeSpec hedgeSpec() {
        return HedgeSpec.get(hedgeSpecRaw());
    }

    /**
     * • H = Hedger • S = Speculator
     *
     * @return the value as it was sent
     */
    public char hedgeSpecRaw() {
        return (char) (buffer.getByte(offset + HEDGE_SPEC_OFFSET) & 0xFF);
    }

    /**
     * Free text zone, which can be used to transmit additional information for processing. No validations are carried out on this field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * Identifies a particular TradeType: ‘ ’ = Normal Trade A = As Of Trade B = Block Trade C = Contingent Trade D = Cross E = Exchange For Physical H = Hidden Trade I = Implied J = Delta Trade K = Committed Block L = Late Trade M = For future use N = For future use O = For future use P = For future use Q = For future use T = Committed U = Basis On Close V = Trade Correction Z = Price/Volume Adjustment Trade
     *
     * @return the value, or null when the protocol declares none for {@link #specialTradeIndicatorRaw()}
     */
    public SpecialTradeIndicator specialTradeIndicator() {
        return SpecialTradeIndicator.get(specialTradeIndicatorRaw());
    }

    /**
     * Identifies a particular TradeType: ‘ ’ = Normal Trade A = As Of Trade B = Block Trade C = Contingent Trade D = Cross E = Exchange For Physical H = Hidden Trade I = Implied J = Delta Trade K = Committed Block L = Late Trade M = For future use N = For future use O = For future use P = For future use Q = For future use T = Committed U = Basis On Close V = Trade Correction Z = Price/Volume Adjustment Trade
     *
     * @return the value as it was sent
     */
    public char specialTradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Must contain one of the following Price Types: C = Committed L = Limit (price set in message) O = At opening price M = At best opposite price (Top Order)
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Must contain one of the following Price Types: C = Committed L = Limit (price set in message) O = At opening price M = At best opposite price (Top Order)
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the origin of the Trade: F = Traded during continuous trading following FIFO algorithm M = Trade entered by MOD O = Traded during opening
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Identifies the origin of the Trade: F = Traded during continuous trading following FIFO algorithm M = Trade entered by MOD O = Traded during opening
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the trade number for an Instrument and one day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradeNumber() {
        return Codec.getDigits(buffer, offset + TRADE_NUMBER_OFFSET, 8);
    }

    /**
     * Text entered by the MOD when it is a manual trade entry
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeMemo() {
        return tradeMemoView.wrap(buffer, offset + TRADE_MEMO_OFFSET);
    }

    /**
     * References either the Original Order ID of the traded order, or the Quote ID of the quote that has traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalReferenceId() {
        return originalReferenceIdView.wrap(buffer, offset + ORIGINAL_REFERENCE_ID_OFFSET);
    }

    /**
     * References either the Original Order ID of the traded order, or the Quote ID of the quote that has traded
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
     * Blank, except for cross trades. For cross trades, it will be Firm ID unless Participant requests it to be hidden.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView idCodeForTheCounterpartParticipant() {
        return idCodeForTheCounterpartParticipantView.wrap(buffer, offset + ID_CODE_FOR_THE_COUNTERPART_PARTICIPANT_OFFSET);
    }

    /**
     * Blank, except for cross trades. For cross trades, it will be Firm ID unless Participant requests it to be hidden.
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
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategyGroup() {
        return strategyGroupView.wrap(buffer, offset + STRATEGY_GROUP_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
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
     * Identifies the strategy Instrument ID that has traded in the system
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategyInstrumentId() {
        return strategyInstrumentIdView.wrap(buffer, offset + STRATEGY_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Identifies the strategy Instrument ID that has traded in the system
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
     * Verb of the strategy order as specified in the NT: Execution Notice message of the strategy
     *
     * @return the character
     */
    public char strategyVerbSide() {
        return (char) (buffer.getByte(offset + STRATEGY_VERB_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Trade number of the strategy order as specified in the NT message of the strategy
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long strategyTradeNumber() {
        return Codec.getDigits(buffer, offset + STRATEGY_TRADE_NUMBER_OFFSET, 8);
    }

    /**
     * ID of the leg of the strategy instrument. Maximum value of 40.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long legNumber() {
        return Codec.getDigits(buffer, offset + LEG_NUMBER_OFFSET, 2);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingEngineTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        builder.append(", userSequenceId=");
        Codec.appendText(builder, buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", exchangeMessageId=").append(exchangeMessageId());
        builder.append(", gapSequenceId=");
        Codec.appendText(builder, buffer, offset + GAP_SEQUENCE_ID_OFFSET, 2);
        builder.append(", group=").append(group());
        builder.append(", instrument=").append(instrument());
        builder.append(", traderId=").append(traderId());
        builder.append(", referenceIdOrderIdOrQuoteId=").append(referenceIdOrderIdOrQuoteId());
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
        builder.append(", tradingEngineTimestampOfTheTradeLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + TRADING_ENGINE_TIMESTAMP_OF_THE_TRADE_LOCAL_HHMMSS_OFFSET, 6);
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
        builder.append(", tradeNumber=");
        Codec.appendText(builder, buffer, offset + TRADE_NUMBER_OFFSET, 8);
        builder.append(", tradeMemo=").append(tradeMemo());
        builder.append(", originalReferenceId=").append(originalReferenceId());
        builder.append(", idCodeForTheCounterpartParticipant=").append(idCodeForTheCounterpartParticipant());
        builder.append(", strategyGroup=").append(strategyGroup());
        builder.append(", strategyInstrumentId=").append(strategyInstrumentId());
        builder.append(", strategyVerbSide=").append(strategyVerbSide());
        builder.append(", strategyTradeNumber=");
        Codec.appendText(builder, buffer, offset + STRATEGY_TRADE_NUMBER_OFFSET, 8);
        builder.append(", legNumber=");
        Codec.appendText(builder, buffer, offset + LEG_NUMBER_OFFSET, 2);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
