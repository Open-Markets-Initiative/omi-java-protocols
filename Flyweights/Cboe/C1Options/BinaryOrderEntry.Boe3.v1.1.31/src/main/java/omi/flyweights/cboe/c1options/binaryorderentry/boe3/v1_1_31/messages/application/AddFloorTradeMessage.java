package omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.messages.application;

import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.ComboOrder;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.MultilegReportingType;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.OpenClose;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.PriceType;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.PutOrCall;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.Side;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.Codec;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.Flyweight;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.Message;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.TextView;

/**
 * Represents the AddFloorTradeMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * TPHs having in-person Market Makers on the Cboe trading floor can enter their version of a floor trade using the Add Floor Trade message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddFloorTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Floor Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 123;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 20;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 28;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 37;

    /**
     * Where {@link #multilegReportingType()} starts, from the message's start.
     */
    public static final int MULTILEG_REPORTING_TYPE_OFFSET = 41;

    /**
     * Where {@link #comboOrder()} starts, from the message's start.
     */
    public static final int COMBO_ORDER_OFFSET = 42;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 43;

    /**
     * Where {@link #clearingOptionalData()} starts, from the message's start.
     */
    public static final int CLEARING_OPTIONAL_DATA_OFFSET = 59;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 75;

    /**
     * Where {@link #cmtaNumber()} starts, from the message's start.
     */
    public static final int CMTA_NUMBER_OFFSET = 79;

    /**
     * Where {@link #floorTraderAcronym()} starts, from the message's start.
     */
    public static final int FLOOR_TRADER_ACRONYM_OFFSET = 83;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 86;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 87;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 91;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #reportTime()} starts, from the message's start.
     */
    public static final int REPORT_TIME_OFFSET = 99;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 107;

    /**
     * Where {@link #floorTradeTime()} starts, from the message's start.
     */
    public static final int FLOOR_TRADE_TIME_OFFSET = 108;

    /**
     * Where {@link #contraTrader()} starts, from the message's start.
     */
    public static final int CONTRA_TRADER_OFFSET = 116;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 120;

    /**
     * Where {@link #scratchPad()} starts, from the message's start.
     */
    public static final int SCRATCH_PAD_OFFSET = 121;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingOptionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView floorTraderAcronymView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView contraTraderView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddFloorTradeMessage() {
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
     * ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Entire Cboe format symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Entire Cboe format symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * When sending Cboe native symbology, set PutOrCall to ASCII NUL (0x00)
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * When sending Cboe native symbology, set PutOrCall to ASCII NUL (0x00)
     *
     * @return the value as it was sent
     */
    public char putOrCallRaw() {
        return (char) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Strike Price for option
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * When sending Cboe native symbology, set MaturityDate to zero
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the type of Order Execution message
     *
     * @return the value, or null when the protocol declares none for {@link #multilegReportingTypeRaw()}
     */
    public MultilegReportingType multilegReportingType() {
        return MultilegReportingType.get(multilegReportingTypeRaw());
    }

    /**
     * Indicates the type of Order Execution message
     *
     * @return the value as it was sent
     */
    public char multilegReportingTypeRaw() {
        return (char) (buffer.getByte(offset + MULTILEG_REPORTING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Declare the order as a Combo
     *
     * @return the value, or null when the protocol declares none for {@link #comboOrderRaw()}
     */
    public ComboOrder comboOrder() {
        return ComboOrder.get(comboOrderRaw());
    }

    /**
     * Declare the order as a Combo
     *
     * @return the value as it was sent
     */
    public char comboOrderRaw() {
        return (char) (buffer.getByte(offset + COMBO_ORDER_OFFSET) & 0xFF);
    }

    /**
     * Reflected back on execution reports associated with this order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Clearing optional data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingOptionalData() {
        return clearingOptionalDataView.wrap(buffer, offset + CLEARING_OPTIONAL_DATA_OFFSET);
    }

    /**
     * Corresponds to OnBehalfOfSubID (116) and ClearingAccount (440) in
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Corresponds to OnBehalfOfSubID (116) and ClearingAccount (440) in
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * CMTA Number of the firm that will clear the trade
     *
     * @return the value
     */
    public long cmtaNumber() {
        return Codec.getIntLE(buffer, offset + CMTA_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Floor Acronym of member submitting trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView floorTraderAcronym() {
        return floorTraderAcronymView.wrap(buffer, offset + FLOOR_TRADER_ACRONYM_OFFSET);
    }

    /**
     * Floor Acronym of member submitting trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long floorTraderAcronymRaw() {
        return Codec.getUnsigned3BE(buffer, offset + FLOOR_TRADER_ACRONYM_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The time a Floor Trade is reported
     *
     * @return nanoseconds since the Unix epoch
     */
    public long reportTime() {
        return Codec.getLongLE(buffer, offset + REPORT_TIME_OFFSET);
    }

    /**
     * Indicates status of member position in the option
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Indicates status of member position in the option
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Trade time reported by the trading floor
     *
     * @return nanoseconds since the Unix epoch
     */
    public long floorTradeTime() {
        return Codec.getLongLE(buffer, offset + FLOOR_TRADE_TIME_OFFSET);
    }

    /**
     * Only present on local book trades, not present on routed trades
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraTrader() {
        return contraTraderView.wrap(buffer, offset + CONTRA_TRADER_OFFSET);
    }

    /**
     * Only present on local book trades, not present on routed trades
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraTraderRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_TRADER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * PriceType
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * PriceType
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Field ignored by Cboe (any value is accepted)
     *
     * @return the value
     */
    public int scratchPad() {
        return Codec.getShortLE(buffer, offset + SCRATCH_PAD_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(clOrdId());
        builder.append(", symbol=").append(symbol());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", maturityDate=").append(maturityDate());
        MultilegReportingType multilegReportingType = multilegReportingType();
        if (multilegReportingType == null) {
            builder.append(", multilegReportingType=").append(multilegReportingTypeRaw());
        }
        else {
            builder.append(", multilegReportingType=").append(multilegReportingType.name());
        }
        ComboOrder comboOrder = comboOrder();
        if (comboOrder == null) {
            builder.append(", comboOrder=").append(comboOrderRaw());
        }
        else {
            builder.append(", comboOrder=").append(comboOrder.name());
        }
        builder.append(", account=").append(account());
        builder.append(", clearingOptionalData=").append(clearingOptionalData());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", cmtaNumber=").append(cmtaNumber());
        builder.append(", floorTraderAcronym=").append(floorTraderAcronym());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQty=").append(orderQty());
        builder.append(", price=").append(price());
        builder.append(", reportTime=").append(reportTime());
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", floorTradeTime=").append(floorTradeTime());
        builder.append(", contraTrader=").append(contraTrader());
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        builder.append(", scratchPad=").append(scratchPad());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
