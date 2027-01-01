package omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application;

import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums.BookType;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums.BuySell;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums.GiveupFlag;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums.OpenClose;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums.ProClient;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums.Segment;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Codec;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Flyweight;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Message;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.TextView;

/**
 * Represents the TradeModifyConfirmMessage message from the DropCopy protocol.
 *
 * <p>
 * Confirms the modification of a trade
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
    public static final int BYTE_LENGTH = 132;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 0;

    /**
     * Where {@link #traderNumber()} starts, from the message's start.
     */
    public static final int TRADER_NUMBER_OFFSET = 8;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 12;

    /**
     * Where {@link #originalVolume()} starts, from the message's start.
     */
    public static final int ORIGINAL_VOLUME_OFFSET = 14;

    /**
     * Where {@link #disclosedVolume()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOLUME_OFFSET = 18;

    /**
     * Where {@link #remainingVolume()} starts, from the message's start.
     */
    public static final int REMAINING_VOLUME_OFFSET = 22;

    /**
     * Where {@link #disclosedVolRemaining()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_REMAINING_OFFSET = 26;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Where {@link #stOrderFlags()} starts, from the message's start.
     */
    public static final int ST_ORDER_FLAGS_OFFSET = 34;

    /**
     * Where {@link #fillNumber()} starts, from the message's start.
     */
    public static final int FILL_NUMBER_OFFSET = 36;

    /**
     * Where {@link #fillQty()} starts, from the message's start.
     */
    public static final int FILL_QTY_OFFSET = 40;

    /**
     * Where {@link #fillPrice()} starts, from the message's start.
     */
    public static final int FILL_PRICE_OFFSET = 44;

    /**
     * The decimal places of {@link #fillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PRICE_DECIMALS = 2;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 48;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 52;

    /**
     * Where {@link #proClient()} starts, from the message's start.
     */
    public static final int PRO_CLIENT_OFFSET = 54;

    /**
     * Where {@link #algoId()} starts, from the message's start.
     */
    public static final int ALGO_ID_OFFSET = 56;

    /**
     * Where {@link #activityTimeInNanos()} starts, from the message's start.
     */
    public static final int ACTIVITY_TIME_IN_NANOS_OFFSET = 60;

    /**
     * Where {@link #nnfField()} starts, from the message's start.
     */
    public static final int NNF_FIELD_OFFSET = 68;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 76;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 78;

    /**
     * Where {@link #pan()} starts, from the message's start.
     */
    public static final int PAN_OFFSET = 84;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 94;

    /**
     * Where {@link #settlor()} starts, from the message's start.
     */
    public static final int SETTLOR_OFFSET = 104;

    /**
     * Where {@link #giveupFlag()} starts, from the message's start.
     */
    public static final int GIVEUP_FLAG_OFFSET = 116;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 117;

    /**
     * Where {@link #participant()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OFFSET = 118;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 130;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView panView = new TextView(10, (byte) ' ', false, true);

    private final TextView accountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView settlorView = new TextView(12, (byte) ' ', false, true);

    private final TextView participantView = new TextView(12, (byte) ' ', false, true);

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
     * Trader or user Id
     *
     * @return the value
     */
    public int traderNumber() {
        return Codec.getIntBE(buffer, offset + TRADER_NUMBER_OFFSET);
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
    public int originalVolume() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_VOLUME_OFFSET);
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
     * Volume remaining after the trade
     *
     * @return the value
     */
    public int remainingVolume() {
        return Codec.getIntBE(buffer, offset + REMAINING_VOLUME_OFFSET);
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
     * Order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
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
     * Set for a trade in the call auction 2 market, and zero for a normal market trade or a pre open carried forward order. Applicable for the Capital Market segment only
     *
     * @return bit 4 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsPreopen() {
        return ((stOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Book or cancel order
     *
     * @return bit 5 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsBoc() {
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
     * Reserved. Named by its position in the container, and qualified by that container: a bare Reserved bit collapses onto the one byte Reserved field the order and spread bodies carry, which is bytes rather than bits
     *
     * @return bit 7 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReserved() {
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
     * Price at which the order traded
     *
     * @return the raw integer, the value times ten to the power of FILL_PRICE_DECIMALS
     */
    public int fillPrice() {
        return Codec.getIntBE(buffer, offset + FILL_PRICE_OFFSET);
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
     * Whether the order is a client, broker or warehousing order
     *
     * @return the value, or null when the protocol declares none for {@link #proClientRaw()}
     */
    public ProClient proClient() {
        return ProClient.get(proClientRaw());
    }

    /**
     * Whether the order is a client, broker or warehousing order
     *
     * @return the value as it was sent
     */
    public short proClientRaw() {
        return Codec.getShortBE(buffer, offset + PRO_CLIENT_OFFSET);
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
     * Business segment the trade belongs to
     *
     * @return the value, or null when the protocol declares none for {@link #segmentRaw()}
     */
    public Segment segment() {
        return Segment.get(segmentRaw());
    }

    /**
     * Business segment the trade belongs to
     *
     * @return the value as it was sent
     */
    public short segmentRaw() {
        return Codec.getShortBE(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Trading Member Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Trading Member Id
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
     * Participant responsible for settling the trade through the custodian, defaulting to the Broker Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlor() {
        return settlorView.wrap(buffer, offset + SETTLOR_OFFSET);
    }

    /**
     * Give up flag, carried on the give up confirmations and blank otherwise
     *
     * @return the value, or null when the protocol declares none for {@link #giveupFlagRaw()}
     */
    public GiveupFlag giveupFlag() {
        return GiveupFlag.get(giveupFlagRaw());
    }

    /**
     * Give up flag, carried on the give up confirmations and blank otherwise
     *
     * @return the value as it was sent
     */
    public char giveupFlagRaw() {
        return (char) (buffer.getByte(offset + GIVEUP_FLAG_OFFSET) & 0xFF);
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
     * Participant's name for the trade confirmation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participant() {
        return participantView.wrap(buffer, offset + PARTICIPANT_OFFSET);
    }

    /**
     * Reason code for the give up packets
     *
     * @return the value
     */
    public short reasonCode() {
        return Codec.getShortBE(buffer, offset + REASON_CODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        long orderNumber = orderNumber();
        if (orderNumber < 0) {
            builder.append("orderNumber=").append(orderNumberRaw());
        }
        else {
            builder.append("orderNumber=").append(orderNumber);
        }
        builder.append(", traderNumber=").append(traderNumber());
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        builder.append(", originalVolume=").append(originalVolume());
        builder.append(", disclosedVolume=").append(disclosedVolume());
        builder.append(", remainingVolume=").append(remainingVolume());
        builder.append(", disclosedVolRemaining=").append(disclosedVolRemaining());
        builder.append(", price=").append(price());
        builder.append(", stOrderFlags=").append(stOrderFlags());
        builder.append(", fillNumber=").append(fillNumber());
        builder.append(", fillQty=").append(fillQty());
        builder.append(", fillPrice=").append(fillPrice());
        builder.append(", token=").append(token());
        BookType bookType = bookType();
        if (bookType == null) {
            builder.append(", bookType=").append(bookTypeRaw());
        }
        else {
            builder.append(", bookType=").append(bookType.name());
        }
        ProClient proClient = proClient();
        if (proClient == null) {
            builder.append(", proClient=").append(proClientRaw());
        }
        else {
            builder.append(", proClient=").append(proClient.name());
        }
        builder.append(", algoId=").append(algoId());
        builder.append(", activityTimeInNanos=").append(activityTimeInNanos());
        long nnfField = nnfField();
        if (nnfField < 0) {
            builder.append(", nnfField=").append(nnfFieldRaw());
        }
        else {
            builder.append(", nnfField=").append(nnfField);
        }
        Segment segment = segment();
        if (segment == null) {
            builder.append(", segment=").append(segmentRaw());
        }
        else {
            builder.append(", segment=").append(segment.name());
        }
        builder.append(", brokerId=").append(brokerId());
        builder.append(", pan=").append(pan());
        builder.append(", accountNumber=").append(accountNumber());
        builder.append(", settlor=").append(settlor());
        GiveupFlag giveupFlag = giveupFlag();
        if (giveupFlag == null) {
            builder.append(", giveupFlag=").append(giveupFlagRaw());
        }
        else {
            builder.append(", giveupFlag=").append(giveupFlag.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", participant=").append(participant());
        builder.append(", reasonCode=").append(reasonCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
