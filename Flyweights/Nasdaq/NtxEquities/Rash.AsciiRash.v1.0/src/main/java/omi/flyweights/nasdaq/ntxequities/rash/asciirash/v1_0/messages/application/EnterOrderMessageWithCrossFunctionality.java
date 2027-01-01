package omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.messages.application;

import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.enums.CrossType;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.enums.CustomerType;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.enums.DiscretionPegDifferenceSign;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.enums.DiscretionPegType;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.enums.Display;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.enums.InterMarketSweepEligibility;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.enums.PegDifferenceSign;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.enums.PegType;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.enums.ReactiveTradeNow;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.enums.Side;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.types.Codec;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.types.Flyweight;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.types.Message;
import omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_0.types.TextView;

/**
 * Represents the EnterOrderMessageWithCrossFunctionality message from the Rash protocol.
 *
 * <p>
 * Enters orders in much the same way as the Enter Order Message, with a few additional fields. Notably, the Cross Type Flag allows you to specify that an order begins participation in a cross.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EnterOrderMessageWithCrossFunctionality extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Enter Order Message With Cross Functionality";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 140;

    /**
     * Where {@link #orderTokenClientOrderId()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 14;

    /**
     * Where {@link #sharesOrderQty()} starts, from the message's start.
     */
    public static final int SHARES_ORDER_QTY_OFFSET = 15;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 21;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 37;

    /**
     * Where {@link #firmClientId()} starts, from the message's start.
     */
    public static final int FIRM_CLIENT_ID_OFFSET = 42;

    /**
     * Where {@link #display()} starts, from the message's start.
     */
    public static final int DISPLAY_OFFSET = 46;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 47;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 53;

    /**
     * Where {@link #pegType()} starts, from the message's start.
     */
    public static final int PEG_TYPE_OFFSET = 59;

    /**
     * Where {@link #pegDifferenceSign()} starts, from the message's start.
     */
    public static final int PEG_DIFFERENCE_SIGN_OFFSET = 60;

    /**
     * Where {@link #pegDifference()} starts, from the message's start.
     */
    public static final int PEG_DIFFERENCE_OFFSET = 61;

    /**
     * The decimal places of {@link #pegDifference()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_DIFFERENCE_DECIMALS = 4;

    /**
     * Where {@link #discretionPrice()} starts, from the message's start.
     */
    public static final int DISCRETION_PRICE_OFFSET = 71;

    /**
     * The decimal places of {@link #discretionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISCRETION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #discretionPegType()} starts, from the message's start.
     */
    public static final int DISCRETION_PEG_TYPE_OFFSET = 81;

    /**
     * Where {@link #discretionPegDifferenceSign()} starts, from the message's start.
     */
    public static final int DISCRETION_PEG_DIFFERENCE_SIGN_OFFSET = 82;

    /**
     * Where {@link #discretionPegDifference()} starts, from the message's start.
     */
    public static final int DISCRETION_PEG_DIFFERENCE_OFFSET = 83;

    /**
     * The decimal places of {@link #discretionPegDifference()}: its raw integer is the value times ten to this power.
     */
    public static final int DISCRETION_PEG_DIFFERENCE_DECIMALS = 4;

    /**
     * Where {@link #capacityRule80AIndicator()} starts, from the message's start.
     */
    public static final int CAPACITY_RULE_80A_INDICATOR_OFFSET = 93;

    /**
     * Where {@link #randomReserve()} starts, from the message's start.
     */
    public static final int RANDOM_RESERVE_OFFSET = 94;

    /**
     * Where {@link #routeDestExecBroker()} starts, from the message's start.
     */
    public static final int ROUTE_DEST_EXEC_BROKER_OFFSET = 100;

    /**
     * Where {@link #custTerminalIdSenderSubId()} starts, from the message's start.
     */
    public static final int CUST_TERMINAL_ID_SENDER_SUB_ID_OFFSET = 104;

    /**
     * Where {@link #interMarketSweepEligibility()} starts, from the message's start.
     */
    public static final int INTER_MARKET_SWEEP_ELIGIBILITY_OFFSET = 136;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 137;

    /**
     * Where {@link #customerType()} starts, from the message's start.
     */
    public static final int CUSTOMER_TYPE_OFFSET = 138;

    /**
     * Where {@link #reactiveTradeNow()} starts, from the message's start.
     */
    public static final int REACTIVE_TRADE_NOW_OFFSET = 139;

    private final TextView orderTokenClientOrderIdView = new TextView(14, (byte) ' ', false, true);

    private final TextView stockSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView firmClientIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView routeDestExecBrokerView = new TextView(4, (byte) ' ', false, true);

    private final TextView custTerminalIdSenderSubIdView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EnterOrderMessageWithCrossFunctionality() {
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
     * Token must be day unique for each RASH port account.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderTokenClientOrderId() {
        return orderTokenClientOrderIdView.wrap(buffer, offset + ORDER_TOKEN_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * B/S/T/E: Buy, Sell, Short, Short Exempt. For sell short and sell short exempt, the subscriber affirms the ability to borrow securities in good deliverable form for delivery within three business days.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * B/S/T/E: Buy, Sell, Short, Short Exempt. For sell short and sell short exempt, the subscriber affirms the ability to borrow securities in good deliverable form for delivery within three business days.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Total number of shares entered. Must be greater than zero.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sharesOrderQty() {
        return Codec.getDigits(buffer, offset + SHARES_ORDER_QTY_OFFSET, 6);
    }

    /**
     * Stock symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbol() {
        return stockSymbolView.wrap(buffer, offset + STOCK_SYMBOL_OFFSET);
    }

    /**
     * Stock symbol.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + STOCK_SYMBOL_OFFSET);
    }

    /**
     * Price, 6 whole and 4 implied decimal digits.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long price() {
        return Codec.getTextDecimal(buffer, offset + PRICE_OFFSET, 10, 4, false);
    }

    /**
     * The number of seconds that this order should live before being automatically canceled; special values (0 = Immediate or Cancel, 99998 = Market Day, 99999 = system day and the others the document lists) are listed in section 2.1.1.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long timeInForce() {
        return Codec.getDigits(buffer, offset + TIME_IN_FORCE_OFFSET, 5);
    }

    /**
     * MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmClientId() {
        return firmClientIdView.wrap(buffer, offset + FIRM_CLIENT_ID_OFFSET);
    }

    /**
     * MPID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmClientIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_CLIENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Display instruction; see the Display values.
     *
     * @return the value, or null when the protocol declares none for {@link #displayRaw()}
     */
    public Display display() {
        return Display.get(displayRaw());
    }

    /**
     * Display instruction; see the Display values.
     *
     * @return the value as it was sent
     */
    public char displayRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_OFFSET) & 0xFF);
    }

    /**
     * Minimum fill amount allowed.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long minQty() {
        return Codec.getDigits(buffer, offset + MIN_QTY_OFFSET, 6);
    }

    /**
     * Shares to display. If zero this field will default to the order quantity. Use the display field to specify a hidden order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long maxFloor() {
        return Codec.getDigits(buffer, offset + MAX_FLOOR_OFFSET, 6);
    }

    /**
     * Peg type.
     *
     * @return the value, or null when the protocol declares none for {@link #pegTypeRaw()}
     */
    public PegType pegType() {
        return PegType.get(pegTypeRaw());
    }

    /**
     * Peg type.
     *
     * @return the value as it was sent
     */
    public char pegTypeRaw() {
        return (char) (buffer.getByte(offset + PEG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * + or -. If peg type is set to N, specify +.
     *
     * @return the value, or null when the protocol declares none for {@link #pegDifferenceSignRaw()}
     */
    public PegDifferenceSign pegDifferenceSign() {
        return PegDifferenceSign.get(pegDifferenceSignRaw());
    }

    /**
     * + or -. If peg type is set to N, specify +.
     *
     * @return the value as it was sent
     */
    public char pegDifferenceSignRaw() {
        return (char) (buffer.getByte(offset + PEG_DIFFERENCE_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Amount; 6.4 (implied decimal). If peg type is set to N, specify 0.
     *
     * @return the raw integer, the value times ten to the power of PEG_DIFFERENCE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long pegDifference() {
        return Codec.getTextDecimal(buffer, offset + PEG_DIFFERENCE_OFFSET, 10, 4, false);
    }

    /**
     * Discretion Price for Discretionary Order. If set to 0, this order does not have discretion.
     *
     * @return the raw integer, the value times ten to the power of DISCRETION_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long discretionPrice() {
        return Codec.getTextDecimal(buffer, offset + DISCRETION_PRICE_OFFSET, 10, 4, false);
    }

    /**
     * Discretion peg type.
     *
     * @return the value, or null when the protocol declares none for {@link #discretionPegTypeRaw()}
     */
    public DiscretionPegType discretionPegType() {
        return DiscretionPegType.get(discretionPegTypeRaw());
    }

    /**
     * Discretion peg type.
     *
     * @return the value as it was sent
     */
    public char discretionPegTypeRaw() {
        return (char) (buffer.getByte(offset + DISCRETION_PEG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * + or -. If peg type is set to N, specify +.
     *
     * @return the value, or null when the protocol declares none for {@link #discretionPegDifferenceSignRaw()}
     */
    public DiscretionPegDifferenceSign discretionPegDifferenceSign() {
        return DiscretionPegDifferenceSign.get(discretionPegDifferenceSignRaw());
    }

    /**
     * + or -. If peg type is set to N, specify +.
     *
     * @return the value as it was sent
     */
    public char discretionPegDifferenceSignRaw() {
        return (char) (buffer.getByte(offset + DISCRETION_PEG_DIFFERENCE_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Amount; 6.4 (implied decimal). If peg type is set to N, specify 0.
     *
     * @return the raw integer, the value times ten to the power of DISCRETION_PEG_DIFFERENCE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long discretionPegDifference() {
        return Codec.getTextDecimal(buffer, offset + DISCRETION_PEG_DIFFERENCE_OFFSET, 10, 4, false);
    }

    /**
     * Capacity code.
     *
     * @return the character
     */
    public char capacityRule80AIndicator() {
        return (char) (buffer.getByte(offset + CAPACITY_RULE_80A_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Shares to do random reserve with.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long randomReserve() {
        return Codec.getDigits(buffer, offset + RANDOM_RESERVE_OFFSET, 6);
    }

    /**
     * Target ID: a routing strategy or a directed order destination code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routeDestExecBroker() {
        return routeDestExecBrokerView.wrap(buffer, offset + ROUTE_DEST_EXEC_BROKER_OFFSET);
    }

    /**
     * Target ID: a routing strategy or a directed order destination code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routeDestExecBrokerRaw() {
        return (Codec.getIntBE(buffer, offset + ROUTE_DEST_EXEC_BROKER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client initiated; pass-thru. Must be left-justified.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView custTerminalIdSenderSubId() {
        return custTerminalIdSenderSubIdView.wrap(buffer, offset + CUST_TERMINAL_ID_SENDER_SUB_ID_OFFSET);
    }

    /**
     * Inter-market sweep eligibility.
     *
     * @return the value, or null when the protocol declares none for {@link #interMarketSweepEligibilityRaw()}
     */
    public InterMarketSweepEligibility interMarketSweepEligibility() {
        return InterMarketSweepEligibility.get(interMarketSweepEligibilityRaw());
    }

    /**
     * Inter-market sweep eligibility.
     *
     * @return the value as it was sent
     */
    public char interMarketSweepEligibilityRaw() {
        return (char) (buffer.getByte(offset + INTER_MARKET_SWEEP_ELIGIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Cross type.
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Cross type.
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the order is a retail designated order (optional field).
     *
     * @return the value, or null when the protocol declares none for {@link #customerTypeRaw()}
     */
    public CustomerType customerType() {
        return CustomerType.get(customerTypeRaw());
    }

    /**
     * Indicates if the order is a retail designated order (optional field).
     *
     * @return the value as it was sent
     */
    public char customerTypeRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the order is a reactive trade now order (optional field).
     *
     * @return the value, or null when the protocol declares none for {@link #reactiveTradeNowRaw()}
     */
    public ReactiveTradeNow reactiveTradeNow() {
        return ReactiveTradeNow.get(reactiveTradeNowRaw());
    }

    /**
     * Indicates if the order is a reactive trade now order (optional field).
     *
     * @return the value as it was sent
     */
    public char reactiveTradeNowRaw() {
        return (char) (buffer.getByte(offset + REACTIVE_TRADE_NOW_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderTokenClientOrderId=").append(orderTokenClientOrderId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", sharesOrderQty=");
        Codec.appendText(builder, buffer, offset + SHARES_ORDER_QTY_OFFSET, 6);
        builder.append(", stockSymbol=").append(stockSymbol());
        builder.append(", price=");
        Codec.appendText(builder, buffer, offset + PRICE_OFFSET, 10);
        builder.append(", timeInForce=");
        Codec.appendText(builder, buffer, offset + TIME_IN_FORCE_OFFSET, 5);
        builder.append(", firmClientId=").append(firmClientId());
        Display display = display();
        if (display == null) {
            builder.append(", display=").append(displayRaw());
        }
        else {
            builder.append(", display=").append(display.name());
        }
        builder.append(", minQty=");
        Codec.appendText(builder, buffer, offset + MIN_QTY_OFFSET, 6);
        builder.append(", maxFloor=");
        Codec.appendText(builder, buffer, offset + MAX_FLOOR_OFFSET, 6);
        PegType pegType = pegType();
        if (pegType == null) {
            builder.append(", pegType=").append(pegTypeRaw());
        }
        else {
            builder.append(", pegType=").append(pegType.name());
        }
        PegDifferenceSign pegDifferenceSign = pegDifferenceSign();
        if (pegDifferenceSign == null) {
            builder.append(", pegDifferenceSign=").append(pegDifferenceSignRaw());
        }
        else {
            builder.append(", pegDifferenceSign=").append(pegDifferenceSign.name());
        }
        builder.append(", pegDifference=");
        Codec.appendText(builder, buffer, offset + PEG_DIFFERENCE_OFFSET, 10);
        builder.append(", discretionPrice=");
        Codec.appendText(builder, buffer, offset + DISCRETION_PRICE_OFFSET, 10);
        DiscretionPegType discretionPegType = discretionPegType();
        if (discretionPegType == null) {
            builder.append(", discretionPegType=").append(discretionPegTypeRaw());
        }
        else {
            builder.append(", discretionPegType=").append(discretionPegType.name());
        }
        DiscretionPegDifferenceSign discretionPegDifferenceSign = discretionPegDifferenceSign();
        if (discretionPegDifferenceSign == null) {
            builder.append(", discretionPegDifferenceSign=").append(discretionPegDifferenceSignRaw());
        }
        else {
            builder.append(", discretionPegDifferenceSign=").append(discretionPegDifferenceSign.name());
        }
        builder.append(", discretionPegDifference=");
        Codec.appendText(builder, buffer, offset + DISCRETION_PEG_DIFFERENCE_OFFSET, 10);
        builder.append(", capacityRule80AIndicator=").append(capacityRule80AIndicator());
        builder.append(", randomReserve=");
        Codec.appendText(builder, buffer, offset + RANDOM_RESERVE_OFFSET, 6);
        builder.append(", routeDestExecBroker=").append(routeDestExecBroker());
        builder.append(", custTerminalIdSenderSubId=").append(custTerminalIdSenderSubId());
        InterMarketSweepEligibility interMarketSweepEligibility = interMarketSweepEligibility();
        if (interMarketSweepEligibility == null) {
            builder.append(", interMarketSweepEligibility=").append(interMarketSweepEligibilityRaw());
        }
        else {
            builder.append(", interMarketSweepEligibility=").append(interMarketSweepEligibility.name());
        }
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        CustomerType customerType = customerType();
        if (customerType == null) {
            builder.append(", customerType=").append(customerTypeRaw());
        }
        else {
            builder.append(", customerType=").append(customerType.name());
        }
        ReactiveTradeNow reactiveTradeNow = reactiveTradeNow();
        if (reactiveTradeNow == null) {
            builder.append(", reactiveTradeNow=").append(reactiveTradeNowRaw());
        }
        else {
            builder.append(", reactiveTradeNow=").append(reactiveTradeNow.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
