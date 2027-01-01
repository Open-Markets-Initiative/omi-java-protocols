package omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application;

import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.BookType;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.BuySell;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.InitiatedByControl;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.OpenClose;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.ReasonCode;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Codec;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Flyweight;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.TextView;

/**
 * Represents the GiveupAppConfirmTmMessage message from the DropCopy protocol.
 *
 * <p>
 * Approves a give up
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GiveupAppConfirmTmMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Giveup App Confirm Tm Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 82;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 0;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 2;

    /**
     * Where {@link #fillNumber()} starts, from the message's start.
     */
    public static final int FILL_NUMBER_OFFSET = 10;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 14;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 20;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 30;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 34;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 38;

    /**
     * Where {@link #caLevel()} starts, from the message's start.
     */
    public static final int CA_LEVEL_OFFSET = 40;

    /**
     * Where {@link #fillVolume()} starts, from the message's start.
     */
    public static final int FILL_VOLUME_OFFSET = 42;

    /**
     * Where {@link #fillPrice()} starts, from the message's start.
     */
    public static final int FILL_PRICE_OFFSET = 46;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 50;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 56;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 58;

    /**
     * Where {@link #lastModifiedDateTime()} starts, from the message's start.
     */
    public static final int LAST_MODIFIED_DATE_TIME_OFFSET = 60;

    /**
     * Where {@link #initiatedByControl()} starts, from the message's start.
     */
    public static final int INITIATED_BY_CONTROL_OFFSET = 64;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 65;

    /**
     * Where {@link #participant()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OFFSET = 67;

    /**
     * Where {@link #giveupFlag()} starts, from the message's start.
     */
    public static final int GIVEUP_FLAG_OFFSET = 79;

    /**
     * Where {@link #deleted()} starts, from the message's start.
     */
    public static final int DELETED_OFFSET = 80;

    private final TextView instrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView optionTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView participantView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GiveupAppConfirmTmMessage() {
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
     * Reason code for the give up packet
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeRaw()}
     */
    public ReasonCode reasonCode() {
        return ReasonCode.get(reasonCodeRaw());
    }

    /**
     * Reason code for the give up packet
     *
     * @return the value as it was sent
     */
    public short reasonCodeRaw() {
        return Codec.getShortBE(buffer, offset + REASON_CODE_OFFSET);
    }

    /**
     * Order number of the approved individual order
     *
     * @return the whole number the double carries, or -1 when {@link #orderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long orderNumber() {
        double carried = orderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number of the approved individual order
     *
     * @return the double as it was sent
     */
    public double orderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET));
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
     * Quantity of the contract traded
     *
     * @return the value
     */
    public int fillVolume() {
        return Codec.getIntBE(buffer, offset + FILL_VOLUME_OFFSET);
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
     * Book the order belongs to
     *
     * @return the value, or null when the protocol declares none for {@link #bookTypeRaw()}
     */
    public BookType bookType() {
        return BookType.get(bookTypeRaw());
    }

    /**
     * Book the order belongs to
     *
     * @return the value as it was sent
     */
    public short bookTypeRaw() {
        return Codec.getShortBE(buffer, offset + BOOK_TYPE_OFFSET);
    }

    /**
     * Time of the last activity on the order, which could be order entry, order modification or the last trade, in seconds from midnight 1 January 1980
     *
     * @return the value
     */
    public int lastModifiedDateTime() {
        return Codec.getIntBE(buffer, offset + LAST_MODIFIED_DATE_TIME_OFFSET);
    }

    /**
     * Y or N, whether the approval was initiated by Control; the host sends N
     *
     * @return the value, or null when the protocol declares none for {@link #initiatedByControlRaw()}
     */
    public InitiatedByControl initiatedByControl() {
        return InitiatedByControl.get(initiatedByControlRaw());
    }

    /**
     * Y or N, whether the approval was initiated by Control; the host sends N
     *
     * @return the value as it was sent
     */
    public char initiatedByControlRaw() {
        return (char) (buffer.getByte(offset + INITIATED_BY_CONTROL_OFFSET) & 0xFF);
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
     * Give up flag, A when the give up is approved
     *
     * @return the character
     */
    public char giveupFlag() {
        return (char) (buffer.getByte(offset + GIVEUP_FLAG_OFFSET) & 0xFF);
    }

    /**
     * The host sends N
     *
     * @return the character
     */
    public char deleted() {
        return (char) (buffer.getByte(offset + DELETED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ReasonCode reasonCode = reasonCode();
        if (reasonCode == null) {
            builder.append("reasonCode=").append(reasonCodeRaw());
        }
        else {
            builder.append("reasonCode=").append(reasonCode.name());
        }
        long orderNumber = orderNumber();
        if (orderNumber < 0) {
            builder.append(", orderNumber=").append(orderNumberRaw());
        }
        else {
            builder.append(", orderNumber=").append(orderNumber);
        }
        builder.append(", fillNumber=").append(fillNumber());
        builder.append(", instrumentName=").append(instrumentName());
        builder.append(", symbol=").append(symbol());
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", optionType=").append(optionType());
        builder.append(", caLevel=").append(caLevel());
        builder.append(", fillVolume=").append(fillVolume());
        builder.append(", fillPrice=").append(fillPrice());
        builder.append(", brokerId=").append(brokerId());
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        BookType bookType = bookType();
        if (bookType == null) {
            builder.append(", bookType=").append(bookTypeRaw());
        }
        else {
            builder.append(", bookType=").append(bookType.name());
        }
        builder.append(", lastModifiedDateTime=").append(lastModifiedDateTime());
        InitiatedByControl initiatedByControl = initiatedByControl();
        if (initiatedByControl == null) {
            builder.append(", initiatedByControl=").append(initiatedByControlRaw());
        }
        else {
            builder.append(", initiatedByControl=").append(initiatedByControl.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", participant=").append(participant());
        builder.append(", giveupFlag=").append(giveupFlag());
        builder.append(", deleted=").append(deleted());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
