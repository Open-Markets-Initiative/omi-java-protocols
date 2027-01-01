package omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application;

import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums.BookType;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums.BuySell;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums.ParticipantType;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums.SettlementType;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Codec;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Flyweight;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Message;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.TextView;

/**
 * Represents the OnStopNotificationMessage message from the DropCopy protocol.
 *
 * <p>
 * Reports a stop loss order triggered and brought to the market
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OnStopNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "On Stop Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 112;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 0;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 2;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 6;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 14;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 16;

    /**
     * Where {@link #disclosedVolume()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOLUME_OFFSET = 18;

    /**
     * Where {@link #disclosedVolRemaining()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_REMAINING_OFFSET = 22;

    /**
     * Where {@link #totalVolRemaining()} starts, from the message's start.
     */
    public static final int TOTAL_VOL_REMAINING_OFFSET = 26;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 30;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Where {@link #triggerPrice()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #triggerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRIGGER_PRICE_DECIMALS = 2;

    /**
     * Where {@link #stOrderFlags()} starts, from the message's start.
     */
    public static final int ST_ORDER_FLAGS_OFFSET = 42;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 44;

    /**
     * Where {@link #nnfField()} starts, from the message's start.
     */
    public static final int NNF_FIELD_OFFSET = 48;

    /**
     * Where {@link #algoId()} starts, from the message's start.
     */
    public static final int ALGO_ID_OFFSET = 56;

    /**
     * Where {@link #activityTimeInNanos()} starts, from the message's start.
     */
    public static final int ACTIVITY_TIME_IN_NANOS_OFFSET = 60;

    /**
     * Where {@link #competitorPeriod()} starts, from the message's start.
     */
    public static final int COMPETITOR_PERIOD_OFFSET = 68;

    /**
     * Where {@link #solicitorPeriod()} starts, from the message's start.
     */
    public static final int SOLICITOR_PERIOD_OFFSET = 70;

    /**
     * Where {@link #auctionNumber()} starts, from the message's start.
     */
    public static final int AUCTION_NUMBER_OFFSET = 72;

    /**
     * Where {@link #suspended()} starts, from the message's start.
     */
    public static final int SUSPENDED_OFFSET = 74;

    /**
     * Where {@link #pan()} starts, from the message's start.
     */
    public static final int PAN_OFFSET = 76;

    /**
     * Where {@link #segmentChar()} starts, from the message's start.
     */
    public static final int SEGMENT_CHAR_OFFSET = 86;

    /**
     * Where {@link #participantType()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TYPE_OFFSET = 87;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 88;

    /**
     * Where {@link #proClientChar()} starts, from the message's start.
     */
    public static final int PRO_CLIENT_CHAR_OFFSET = 98;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 99;

    /**
     * Where {@link #settlor()} starts, from the message's start.
     */
    public static final int SETTLOR_OFFSET = 100;

    private final TextView panView = new TextView(10, (byte) ' ', false, true);

    private final TextView accountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView settlorView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OnStopNotificationMessage() {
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
     * Reason code for the order request rejection or the order being frozen
     *
     * @return the value
     */
    public short reasonCode() {
        return Codec.getShortBE(buffer, offset + REASON_CODE_OFFSET);
    }

    /**
     * Security identifier
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Order number of the trader's order taking part in the trade
     *
     * @return the whole number the double carries, or -1 when {@link #orderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long orderNumber() {
        double carried = orderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number of the trader's order taking part in the trade
     *
     * @return the double as it was sent
     */
    public double orderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET));
    }

    /**
     * Book type the order belongs to
     *
     * @return the value, or null when the protocol declares none for {@link #bookTypeRaw()}
     */
    public BookType bookType() {
        return BookType.get(bookTypeRaw());
    }

    /**
     * Book type the order belongs to
     *
     * @return the value as it was sent
     */
    public short bookTypeRaw() {
        return Codec.getShortBE(buffer, offset + BOOK_TYPE_OFFSET);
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
     * Quantity to be disclosed to the market
     *
     * @return the value
     */
    public int disclosedVolume() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOLUME_OFFSET);
    }

    /**
     * Disclosed volume remaining after the trade
     *
     * @return the value
     */
    public int disclosedVolRemaining() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_REMAINING_OFFSET);
    }

    /**
     * Total quantity remaining from the original quantity after trades
     *
     * @return the value
     */
    public int totalVolRemaining() {
        return Codec.getIntBE(buffer, offset + TOTAL_VOL_REMAINING_OFFSET);
    }

    /**
     * Quantity of the order placed
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Price at which a stop loss order is triggered and brought to the market
     *
     * @return the raw integer, the value times ten to the power of TRIGGER_PRICE_DECIMALS
     */
    public int triggerPrice() {
        return Codec.getIntBE(buffer, offset + TRIGGER_PRICE_OFFSET);
    }

    /**
     * Terms attached to the order
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short stOrderFlags() {
        return Codec.getShortBE(buffer, offset + ST_ORDER_FLAGS_OFFSET);
    }

    /**
     * Order has been matched
     *
     * @return bit 0 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMatchedInd() {
        return (stOrderFlags() & 1L) != 0L;
    }

    /**
     * Order has traded
     *
     * @return bit 1 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsTraded() {
        return ((stOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Order has been modified
     *
     * @return bit 2 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsModified() {
        return ((stOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Order is frozen for Nse Control to release
     *
     * @return bit 3 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFrozen() {
        return ((stOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Set for a trade in the call auction 2 market, and zero for a normal market trade or a pre open carried forward order
     *
     * @return bit 4 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsPreopen() {
        return ((stOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Reserved. Named by its position in the container because this structure carries two Reserved bits that are not adjacent
     *
     * @return bit 5 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReserved5() {
        return ((stOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Self trade prevention check
     *
     * @return bit 6 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsStpc() {
        return ((stOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved. Named by its position in the container because this structure carries two Reserved bits that are not adjacent
     *
     * @return bit 7 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReserved7() {
        return ((stOrderFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * At the opening order
     *
     * @return bit 8 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAto() {
        return ((stOrderFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * Market order
     *
     * @return bit 9 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMkt() {
        return ((stOrderFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Stop loss order, triggered on its trigger price
     *
     * @return bit 10 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOnStop() {
        return ((stOrderFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Day order
     *
     * @return bit 11 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsDay() {
        return ((stOrderFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Good till cancelled order
     *
     * @return bit 12 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsGtc() {
        return ((stOrderFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Immediate or cancel order
     *
     * @return bit 13 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsIoc() {
        return ((stOrderFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * All or none order
     *
     * @return bit 14 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAon() {
        return ((stOrderFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * Minimum fill order
     *
     * @return bit 15 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMf() {
        return ((stOrderFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * Id of the user on whose behalf the order is modified or cancelled
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Fifteen digit unique identifier for the product, populated only on Trade Confirmation
     *
     * @return the whole number the double carries, or -1 when {@link #nnfFieldRaw()} is no whole number from 0 to 2^53
     */
    public long nnfField() {
        double carried = nnfFieldRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Fifteen digit unique identifier for the product, populated only on Trade Confirmation
     *
     * @return the double as it was sent
     */
    public double nnfFieldRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + NNF_FIELD_OFFSET));
    }

    /**
     * Algo Id issued by the exchange, zero for a non algo order
     *
     * @return the value
     */
    public int algoId() {
        return Codec.getIntBE(buffer, offset + ALGO_ID_OFFSET);
    }

    /**
     * Activity time in nanoseconds
     *
     * @return the value
     */
    public long activityTimeInNanos() {
        return Codec.getLongBE(buffer, offset + ACTIVITY_TIME_IN_NANOS_OFFSET);
    }

    /**
     * Competitor time set by the exchange at the time of initiation
     *
     * @return the value
     */
    public short competitorPeriod() {
        return Codec.getShortBE(buffer, offset + COMPETITOR_PERIOD_OFFSET);
    }

    /**
     * Solicitor time set by the exchange at the time of initiation
     *
     * @return the value
     */
    public short solicitorPeriod() {
        return Codec.getShortBE(buffer, offset + SOLICITOR_PERIOD_OFFSET);
    }

    /**
     * Auction number, available when the initiation of an auction is broadcast and zero for other books
     *
     * @return the value
     */
    public short auctionNumber() {
        return Codec.getShortBE(buffer, offset + AUCTION_NUMBER_OFFSET);
    }

    /**
     * Whether the security is suspended
     *
     * @return the character
     */
    public char suspended() {
        return (char) (buffer.getByte(offset + SUSPENDED_OFFSET) & 0xFF);
    }

    /**
     * Permanent Account Number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView pan() {
        return panView.wrap(buffer, offset + PAN_OFFSET);
    }

    /**
     * Business segment the order belongs to
     *
     * @return the character
     */
    public char segmentChar() {
        return (char) (buffer.getByte(offset + SEGMENT_CHAR_OFFSET) & 0xFF);
    }

    /**
     * Initiator, competitor or solicitor order
     *
     * @return the value, or null when the protocol declares none for {@link #participantTypeRaw()}
     */
    public ParticipantType participantType() {
        return ParticipantType.get(participantTypeRaw());
    }

    /**
     * Initiator, competitor or solicitor order
     *
     * @return the value as it was sent
     */
    public char participantTypeRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Account Number or client code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNumber() {
        return accountNumberView.wrap(buffer, offset + ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * Whether the order is a client, broker or warehousing order
     *
     * @return the character
     */
    public char proClientChar() {
        return (char) (buffer.getByte(offset + PRO_CLIENT_CHAR_OFFSET) & 0xFF);
    }

    /**
     * Settlement type of the order
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Settlement type of the order
     *
     * @return the value as it was sent
     */
    public char settlementTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Participant responsible for settling the trade through the custodian, defaulting to the Broker Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlor() {
        return settlorView.wrap(buffer, offset + SETTLOR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reasonCode=").append(reasonCode());
        builder.append(", token=").append(token());
        long orderNumber = orderNumber();
        if (orderNumber < 0) {
            builder.append(", orderNumber=").append(orderNumberRaw());
        }
        else {
            builder.append(", orderNumber=").append(orderNumber);
        }
        BookType bookType = bookType();
        if (bookType == null) {
            builder.append(", bookType=").append(bookTypeRaw());
        }
        else {
            builder.append(", bookType=").append(bookType.name());
        }
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        builder.append(", disclosedVolume=").append(disclosedVolume());
        builder.append(", disclosedVolRemaining=").append(disclosedVolRemaining());
        builder.append(", totalVolRemaining=").append(totalVolRemaining());
        builder.append(", volume=").append(volume());
        builder.append(", price=").append(price());
        builder.append(", triggerPrice=").append(triggerPrice());
        builder.append(", stOrderFlags=").append(stOrderFlags());
        builder.append(", traderId=").append(traderId());
        long nnfField = nnfField();
        if (nnfField < 0) {
            builder.append(", nnfField=").append(nnfFieldRaw());
        }
        else {
            builder.append(", nnfField=").append(nnfField);
        }
        builder.append(", algoId=").append(algoId());
        builder.append(", activityTimeInNanos=").append(activityTimeInNanos());
        builder.append(", competitorPeriod=").append(competitorPeriod());
        builder.append(", solicitorPeriod=").append(solicitorPeriod());
        builder.append(", auctionNumber=").append(auctionNumber());
        builder.append(", suspended=").append(suspended());
        builder.append(", pan=").append(pan());
        builder.append(", segmentChar=").append(segmentChar());
        ParticipantType participantType = participantType();
        if (participantType == null) {
            builder.append(", participantType=").append(participantTypeRaw());
        }
        else {
            builder.append(", participantType=").append(participantType.name());
        }
        builder.append(", accountNumber=").append(accountNumber());
        builder.append(", proClientChar=").append(proClientChar());
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        builder.append(", settlor=").append(settlor());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
