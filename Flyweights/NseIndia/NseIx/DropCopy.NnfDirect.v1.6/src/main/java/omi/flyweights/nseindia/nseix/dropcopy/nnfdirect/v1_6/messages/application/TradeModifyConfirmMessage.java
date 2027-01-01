package omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application;

import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.BuySell;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.OpenClose;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Codec;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Flyweight;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.TextView;

/**
 * Represents the TradeModifyConfirmMessage message from the DropCopy protocol.
 *
 * <p>
 * Confirms a trade modification and carries the new trade data; Log Time holds the activity time, the latest modified time
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeModifyConfirmMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Modify Confirm Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 256;

    /**
     * Where {@link #responseOrderNumber()} starts, from the message's start.
     */
    public static final int RESPONSE_ORDER_NUMBER_OFFSET = 0;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 8;

    /**
     * Where {@link #traderNum()} starts, from the message's start.
     */
    public static final int TRADER_NUM_OFFSET = 14;

    /**
     * Where {@link #accountNum()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUM_OFFSET = 18;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 28;

    /**
     * Where {@link #originalVol()} starts, from the message's start.
     */
    public static final int ORIGINAL_VOL_OFFSET = 30;

    /**
     * Where {@link #disclosedVol()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_OFFSET = 34;

    /**
     * Where {@link #remainingVol()} starts, from the message's start.
     */
    public static final int REMAINING_VOL_OFFSET = 38;

    /**
     * Where {@link #disclosedVolRemaining()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_REMAINING_OFFSET = 42;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 46;

    /**
     * Where {@link #stOrderFlags()} starts, from the message's start.
     */
    public static final int ST_ORDER_FLAGS_OFFSET = 50;

    /**
     * Where {@link #gtd()} starts, from the message's start.
     */
    public static final int GTD_OFFSET = 52;

    /**
     * Where {@link #fillNumber()} starts, from the message's start.
     */
    public static final int FILL_NUMBER_OFFSET = 56;

    /**
     * Where {@link #fillQty()} starts, from the message's start.
     */
    public static final int FILL_QTY_OFFSET = 60;

    /**
     * Where {@link #fillPrice()} starts, from the message's start.
     */
    public static final int FILL_PRICE_OFFSET = 64;

    /**
     * Where {@link #volFilledToday()} starts, from the message's start.
     */
    public static final int VOL_FILLED_TODAY_OFFSET = 68;

    /**
     * Where {@link #activityType()} starts, from the message's start.
     */
    public static final int ACTIVITY_TYPE_OFFSET = 72;

    /**
     * Where {@link #activityTime()} starts, from the message's start.
     */
    public static final int ACTIVITY_TIME_OFFSET = 74;

    /**
     * Where {@link #opOrderNumber()} starts, from the message's start.
     */
    public static final int OP_ORDER_NUMBER_OFFSET = 78;

    /**
     * Where {@link #opBrokerId()} starts, from the message's start.
     */
    public static final int OP_BROKER_ID_OFFSET = 86;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 92;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 96;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 102;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 112;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 116;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 120;

    /**
     * Where {@link #caLevel()} starts, from the message's start.
     */
    public static final int CA_LEVEL_OFFSET = 122;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 124;

    /**
     * Where {@link #oldOpenClose()} starts, from the message's start.
     */
    public static final int OLD_OPEN_CLOSE_OFFSET = 125;

    /**
     * Where {@link #tradeBookType()} starts, from the message's start.
     */
    public static final int TRADE_BOOK_TYPE_OFFSET = 126;

    /**
     * Where {@link #newVolume()} starts, from the message's start.
     */
    public static final int NEW_VOLUME_OFFSET = 128;

    /**
     * Where {@link #oldAccountNumber()} starts, from the message's start.
     */
    public static final int OLD_ACCOUNT_NUMBER_OFFSET = 132;

    /**
     * Where {@link #participant()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OFFSET = 142;

    /**
     * Where {@link #oldParticipant()} starts, from the message's start.
     */
    public static final int OLD_PARTICIPANT_OFFSET = 154;

    /**
     * Where {@link #additionalOrderFlags()} starts, from the message's start.
     */
    public static final int ADDITIONAL_ORDER_FLAGS_OFFSET = 166;

    /**
     * Where {@link #giveUpTrade()} starts, from the message's start.
     */
    public static final int GIVE_UP_TRADE_OFFSET = 168;

    /**
     * Where {@link #echoBack()} starts, from the message's start.
     */
    public static final int ECHO_BACK_OFFSET = 180;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView accountNumView = new TextView(10, (byte) ' ', false, true);

    private final TextView activityTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView opBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView instrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView optionTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView oldAccountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView participantView = new TextView(12, (byte) ' ', false, true);

    private final TextView oldParticipantView = new TextView(12, (byte) ' ', false, true);

    private final TextView echoBackView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeModifyConfirmMessage() {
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
     * Order number of the trader's order taking part in the trade
     *
     * @return the whole number the double carries, or -1 when {@link #responseOrderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long responseOrderNumber() {
        double carried = responseOrderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number of the trader's order taking part in the trade
     *
     * @return the double as it was sent
     */
    public double responseOrderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + RESPONSE_ORDER_NUMBER_OFFSET));
    }

    /**
     * Trading member Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Trader or user Id
     *
     * @return the value
     */
    public int traderNum() {
        return Codec.getIntBE(buffer, offset + TRADER_NUM_OFFSET);
    }

    /**
     * Account number or client code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNum() {
        return accountNumView.wrap(buffer, offset + ACCOUNT_NUM_OFFSET);
    }

    /**
     * Whether the order taking part is a buy or a sell
     *
     * @return the value, or null when the protocol declares none for {@link #buySellRaw()}
     */
    public BuySell buySell() {
        return BuySell.get(buySellRaw());
    }

    /**
     * Whether the order taking part is a buy or a sell
     *
     * @return the value as it was sent
     */
    public short buySellRaw() {
        return Codec.getShortBE(buffer, offset + BUY_SELL_OFFSET);
    }

    /**
     * Original traded volume
     *
     * @return the value
     */
    public int originalVol() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_VOL_OFFSET);
    }

    /**
     * Quantity to be disclosed to the market
     *
     * @return the value
     */
    public int disclosedVol() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_OFFSET);
    }

    /**
     * Volume remaining after the trades
     *
     * @return the value
     */
    public int remainingVol() {
        return Codec.getIntBE(buffer, offset + REMAINING_VOL_OFFSET);
    }

    /**
     * Disclosed volume remaining after the trades
     *
     * @return the value
     */
    public int disclosedVolRemaining() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_REMAINING_OFFSET);
    }

    /**
     * Order price
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Attributes of the order
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short stOrderFlags() {
        return Codec.getShortBE(buffer, offset + ST_ORDER_FLAGS_OFFSET);
    }

    /**
     * Order entered in the preopen session, or a preopen order modification response; zero for orders entered in other sessions
     *
     * @return bit 0 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsPreopen() {
        return (stOrderFlags() & 1L) != 0L;
    }

    /**
     * Order entered or modified in the preclose session; zero for orders entered in other sessions
     *
     * @return bit 1 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsPreclose() {
        return ((stOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * The order is an NLT order
     *
     * @return bit 2 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsNltIndc() {
        return ((stOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * The order has gone for a freeze
     *
     * @return bit 3 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFrozen() {
        return ((stOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * The order has to be modified
     *
     * @return bit 4 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsModified() {
        return ((stOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * The order has traded partially or fully
     *
     * @return bit 5 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsTraded() {
        return ((stOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * A negotiated trade order has found a matching order
     *
     * @return bit 6 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMatchedInd() {
        return ((stOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Minimum fill
     *
     * @return bit 7 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMf() {
        return ((stOrderFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * All or none
     *
     * @return bit 8 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAon() {
        return ((stOrderFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * Immediate or cancel
     *
     * @return bit 9 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsIoc() {
        return ((stOrderFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Good till cancel
     *
     * @return bit 10 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsGtc() {
        return ((stOrderFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Day order, the default attribute
     *
     * @return bit 11 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsDay() {
        return ((stOrderFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Market if touched
     *
     * @return bit 12 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMit() {
        return ((stOrderFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Stop loss
     *
     * @return bit 13 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsSl() {
        return ((stOrderFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * Market order
     *
     * @return bit 14 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMarket() {
        return ((stOrderFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * Market order in preopen
     *
     * @return bit 15 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAto() {
        return ((stOrderFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * Number of days for a GTD order
     *
     * @return the value
     */
    public int gtd() {
        return Codec.getIntBE(buffer, offset + GTD_OFFSET);
    }

    /**
     * Trade number
     *
     * @return the value
     */
    public int fillNumber() {
        return Codec.getIntBE(buffer, offset + FILL_NUMBER_OFFSET);
    }

    /**
     * Traded volume
     *
     * @return the value
     */
    public int fillQty() {
        return Codec.getIntBE(buffer, offset + FILL_QTY_OFFSET);
    }

    /**
     * Price at which the order traded, to be divided by 10000 for a contract traded in USD or by 100 for a contract traded in cents to get the actual price
     *
     * @return the value
     */
    public int fillPrice() {
        return Codec.getIntBE(buffer, offset + FILL_PRICE_OFFSET);
    }

    /**
     * Quantity traded today
     *
     * @return the value
     */
    public int volFilledToday() {
        return Codec.getIntBE(buffer, offset + VOL_FILLED_TODAY_OFFSET);
    }

    /**
     * Type of activity being confirmed
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView activityType() {
        return activityTypeView.wrap(buffer, offset + ACTIVITY_TYPE_OFFSET);
    }

    /**
     * Type of activity being confirmed
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long activityTypeRaw() {
        return (Codec.getShortBE(buffer, offset + ACTIVITY_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Time the activity took place
     *
     * @return the value
     */
    public int activityTime() {
        return Codec.getIntBE(buffer, offset + ACTIVITY_TIME_OFFSET);
    }

    /**
     * Order number of the counter order taking part in the trade
     *
     * @return the whole number the double carries, or -1 when {@link #opOrderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long opOrderNumber() {
        double carried = opOrderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number of the counter order taking part in the trade
     *
     * @return the double as it was sent
     */
    public double opOrderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + OP_ORDER_NUMBER_OFFSET));
    }

    /**
     * Trading member Id of the counter party taking part in the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView opBrokerId() {
        return opBrokerIdView.wrap(buffer, offset + OP_BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id of the counter party taking part in the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long opBrokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + OP_BROKER_ID_OFFSET);
    }

    /**
     * Token number of the contract
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Instrument name of the contract
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Instrument name of the contract
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentNameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Contract name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Expiry date of the contract
     *
     * @return the value
     */
    public int expiryDate() {
        return Codec.getIntBE(buffer, offset + EXPIRY_DATE_OFFSET);
    }

    /**
     * Valid strike for an options contract, and -1 for a futures contract
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Option type identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionType() {
        return optionTypeView.wrap(buffer, offset + OPTION_TYPE_OFFSET);
    }

    /**
     * Option type identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionTypeRaw() {
        return (Codec.getShortBE(buffer, offset + OPTION_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Corporate action level, which should be zero
     *
     * @return the value
     */
    public short caLevel() {
        return Codec.getShortBE(buffer, offset + CA_LEVEL_OFFSET);
    }

    /**
     * Whether the trade opens or closes a position
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Whether the trade opens or closes a position
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Previous open or close indicator, the same as Open Close for a trade confirmation
     *
     * @return the character
     */
    public char oldOpenClose() {
        return (char) (buffer.getByte(offset + OLD_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Book the order belongs to
     *
     * @return the character
     */
    public char tradeBookType() {
        return (char) (buffer.getByte(offset + TRADE_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Always zero for a trade confirmation; the modified trade quantity on a trade modification approval
     *
     * @return the value
     */
    public int newVolume() {
        return Codec.getIntBE(buffer, offset + NEW_VOLUME_OFFSET);
    }

    /**
     * Previous account number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oldAccountNumber() {
        return oldAccountNumberView.wrap(buffer, offset + OLD_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * Participant name, the same as Old Participant for a trade confirmation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participant() {
        return participantView.wrap(buffer, offset + PARTICIPANT_OFFSET);
    }

    /**
     * Old participant name when an order modification changes the participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oldParticipant() {
        return oldParticipantView.wrap(buffer, offset + OLD_PARTICIPANT_OFFSET);
    }

    /**
     * Further attributes of the order
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte additionalOrderFlags() {
        return buffer.getByte(offset + ADDITIONAL_ORDER_FLAGS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bit 0 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsAdditionalOrderFlagsReserved1() {
        return (additionalOrderFlags() & 1L) != 0L;
    }

    /**
     * Cancel on logoff
     *
     * @return bit 1 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsCol() {
        return ((additionalOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 2 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsAdditionalOrderFlagsReserved3() {
        return ((additionalOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 3 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsAdditionalOrderFlagsReserved4() {
        return ((additionalOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Self trade prevention: zero cancels the order resulting in a self trade as per the exchange's default action, one cancels the active order resulting in the self trade
     *
     * @return bit 4 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsStpc() {
        return ((additionalOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Zero for a session 1 trade, one for a session 2 trade
     *
     * @return bit 5 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsSessionInd() {
        return ((additionalOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 6 through 7 of {@link #additionalOrderFlags()}
     */
    public int additionalOrderFlagsAdditionalOrderFlagsReserved78() {
        return (int) ((additionalOrderFlags() >>> 6) & 0x3L);
    }

    /**
     * Whether the trade is a give up
     *
     * @return the character
     */
    public char giveUpTrade() {
        return (char) (buffer.getByte(offset + GIVE_UP_TRADE_OFFSET) & 0xFF);
    }

    /**
     * Sixteen character echo back field for members, which should carry the Algo Id issued by the exchange; blank for a non algo order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView echoBack() {
        return echoBackView.wrap(buffer, offset + ECHO_BACK_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        long responseOrderNumber = responseOrderNumber();
        if (responseOrderNumber < 0) {
            builder.append("responseOrderNumber=").append(responseOrderNumberRaw());
        }
        else {
            builder.append("responseOrderNumber=").append(responseOrderNumber);
        }
        builder.append(", brokerId=").append(brokerId());
        builder.append(", traderNum=").append(traderNum());
        builder.append(", accountNum=").append(accountNum());
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        builder.append(", originalVol=").append(originalVol());
        builder.append(", disclosedVol=").append(disclosedVol());
        builder.append(", remainingVol=").append(remainingVol());
        builder.append(", disclosedVolRemaining=").append(disclosedVolRemaining());
        builder.append(", price=").append(price());
        builder.append(", stOrderFlags=").append(stOrderFlags());
        builder.append(", gtd=").append(gtd());
        builder.append(", fillNumber=").append(fillNumber());
        builder.append(", fillQty=").append(fillQty());
        builder.append(", fillPrice=").append(fillPrice());
        builder.append(", volFilledToday=").append(volFilledToday());
        builder.append(", activityType=").append(activityType());
        builder.append(", activityTime=").append(activityTime());
        long opOrderNumber = opOrderNumber();
        if (opOrderNumber < 0) {
            builder.append(", opOrderNumber=").append(opOrderNumberRaw());
        }
        else {
            builder.append(", opOrderNumber=").append(opOrderNumber);
        }
        builder.append(", opBrokerId=").append(opBrokerId());
        builder.append(", token=").append(token());
        builder.append(", instrumentName=").append(instrumentName());
        builder.append(", symbol=").append(symbol());
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", optionType=").append(optionType());
        builder.append(", caLevel=").append(caLevel());
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", oldOpenClose=").append(oldOpenClose());
        builder.append(", tradeBookType=").append(tradeBookType());
        builder.append(", newVolume=").append(newVolume());
        builder.append(", oldAccountNumber=").append(oldAccountNumber());
        builder.append(", participant=").append(participant());
        builder.append(", oldParticipant=").append(oldParticipant());
        builder.append(", additionalOrderFlags=").append(additionalOrderFlags());
        builder.append(", giveUpTrade=").append(giveUpTrade());
        builder.append(", echoBack=").append(echoBack());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
