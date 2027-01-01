package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.AttributedQuote;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.Capacity;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.DisplayIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.ExDestination;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.ExecInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.MtpModifier;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.OpenClose;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.OrdType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.RoutingModifier;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.RoutingType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.SessionEligibility;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.TimeInForce;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.UniqueIdLevel;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.TextView;

/**
 * Represents the NewOrderShortMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Submission of a new simple (single leg) order to Cboe
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 117;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 20;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 21;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 25;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 29;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 41;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 42;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 43;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 44;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 48;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 52;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 60;

    /**
     * Where {@link #routingType()} starts, from the message's start.
     */
    public static final int ROUTING_TYPE_OFFSET = 61;

    /**
     * Where {@link #routingModifier()} starts, from the message's start.
     */
    public static final int ROUTING_MODIFIER_OFFSET = 62;

    /**
     * Where {@link #routingReserved()} starts, from the message's start.
     */
    public static final int ROUTING_RESERVED_OFFSET = 63;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 65;

    /**
     * Where {@link #displayIndicator()} starts, from the message's start.
     */
    public static final int DISPLAY_INDICATOR_OFFSET = 81;

    /**
     * Where {@link #mtpModifier()} starts, from the message's start.
     */
    public static final int MTP_MODIFIER_OFFSET = 82;

    /**
     * Where {@link #uniqueIdLevel()} starts, from the message's start.
     */
    public static final int UNIQUE_ID_LEVEL_OFFSET = 83;

    /**
     * Where {@link #tradingGroupId()} starts, from the message's start.
     */
    public static final int TRADING_GROUP_ID_OFFSET = 84;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 85;

    /**
     * Where {@link #cmtaNumber()} starts, from the message's start.
     */
    public static final int CMTA_NUMBER_OFFSET = 86;

    /**
     * Where {@link #sessionEligibility()} starts, from the message's start.
     */
    public static final int SESSION_ELIGIBILITY_OFFSET = 90;

    /**
     * Where {@link #attributedQuote()} starts, from the message's start.
     */
    public static final int ATTRIBUTED_QUOTE_OFFSET = 91;

    /**
     * Where {@link #routStrategy()} starts, from the message's start.
     */
    public static final int ROUT_STRATEGY_OFFSET = 92;

    /**
     * Where {@link #exDestination()} starts, from the message's start.
     */
    public static final int EX_DESTINATION_OFFSET = 98;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 99;

    /**
     * Where {@link #customGroupId()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_ID_OFFSET = 107;

    /**
     * Where {@link #frequentTraderId()} starts, from the message's start.
     */
    public static final int FREQUENT_TRADER_ID_OFFSET = 109;

    /**
     * Where {@link #scratchPad()} starts, from the message's start.
     */
    public static final int SCRATCH_PAD_OFFSET = 115;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView routingReservedView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView routStrategyView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderShortMessage() {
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
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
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
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * ExecInst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * ExecInst
     *
     * @return the value as it was sent
     */
    public char execInstRaw() {
        return (char) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * OrdType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * OrdType
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * TimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * TimeInForce
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Minimum fill quantity for IOC orders which only interact with liquidity
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Portion of OrderQty to display
     *
     * @return the value
     */
    public long maxFloor() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_OFFSET) & 0xFFFFFFFFL;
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
     * The capacity of the order
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * The capacity of the order
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * 1st character
     *
     * @return the value, or null when the protocol declares none for {@link #routingTypeRaw()}
     */
    public RoutingType routingType() {
        return RoutingType.get(routingTypeRaw());
    }

    /**
     * 1st character
     *
     * @return the value as it was sent
     */
    public char routingTypeRaw() {
        return (char) (buffer.getByte(offset + ROUTING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * 2nd character (C1, C2, and EDGX only for simple instruments)
     *
     * @return the value, or null when the protocol declares none for {@link #routingModifierRaw()}
     */
    public RoutingModifier routingModifier() {
        return RoutingModifier.get(routingModifierRaw());
    }

    /**
     * 2nd character (C1, C2, and EDGX only for simple instruments)
     *
     * @return the value as it was sent
     */
    public char routingModifierRaw() {
        return (char) (buffer.getByte(offset + ROUTING_MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * 3rd and 4th characters, not specified
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routingReserved() {
        return routingReservedView.wrap(buffer, offset + ROUTING_RESERVED_OFFSET);
    }

    /**
     * 3rd and 4th characters, not specified
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routingReservedRaw() {
        return (Codec.getShortBE(buffer, offset + ROUTING_RESERVED_OFFSET) & 0xFFFFL);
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
     * DisplayIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #displayIndicatorRaw()}
     */
    public DisplayIndicator displayIndicator() {
        return DisplayIndicator.get(displayIndicatorRaw());
    }

    /**
     * DisplayIndicator
     *
     * @return the value as it was sent
     */
    public char displayIndicatorRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Instrument type filter
     *
     * @return the value, or null when the protocol declares none for {@link #mtpModifierRaw()}
     */
    public MtpModifier mtpModifier() {
        return MtpModifier.get(mtpModifierRaw());
    }

    /**
     * Instrument type filter
     *
     * @return the value as it was sent
     */
    public char mtpModifierRaw() {
        return (char) (buffer.getByte(offset + MTP_MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * Gtc Order Filter
     *
     * @return the value, or null when the protocol declares none for {@link #uniqueIdLevelRaw()}
     */
    public UniqueIdLevel uniqueIdLevel() {
        return UniqueIdLevel.get(uniqueIdLevelRaw());
    }

    /**
     * Gtc Order Filter
     *
     * @return the value as it was sent
     */
    public char uniqueIdLevelRaw() {
        return (char) (buffer.getByte(offset + UNIQUE_ID_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Trading Group Id
     *
     * @return the character
     */
    public char tradingGroupId() {
        return (char) (buffer.getByte(offset + TRADING_GROUP_ID_OFFSET) & 0xFF);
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
     * CMTA Number of the firm that will clear the trade
     *
     * @return the value
     */
    public long cmtaNumber() {
        return Codec.getIntLE(buffer, offset + CMTA_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Session Eligibility
     *
     * @return the value, or null when the protocol declares none for {@link #sessionEligibilityRaw()}
     */
    public SessionEligibility sessionEligibility() {
        return SessionEligibility.get(sessionEligibilityRaw());
    }

    /**
     * Session Eligibility
     *
     * @return the value as it was sent
     */
    public char sessionEligibilityRaw() {
        return (char) (buffer.getByte(offset + SESSION_ELIGIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Allows for an order to be attributed to a firm's Executing Broker ID in Cboe market data feeds
     *
     * @return the value, or null when the protocol declares none for {@link #attributedQuoteRaw()}
     */
    public AttributedQuote attributedQuote() {
        return AttributedQuote.get(attributedQuoteRaw());
    }

    /**
     * Allows for an order to be attributed to a firm's Executing Broker ID in Cboe market data feeds
     *
     * @return the value as it was sent
     */
    public char attributedQuoteRaw() {
        return (char) (buffer.getByte(offset + ATTRIBUTED_QUOTE_OFFSET) & 0xFF);
    }

    /**
     * Routing Strategy
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routStrategy() {
        return routStrategyView.wrap(buffer, offset + ROUT_STRATEGY_OFFSET);
    }

    /**
     * Routing Strategy
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routStrategyRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROUT_STRATEGY_OFFSET);
    }

    /**
     * Used to specify the designated away venue
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationRaw()}
     */
    public ExDestination exDestination() {
        return ExDestination.get(exDestinationRaw());
    }

    /**
     * Used to specify the designated away venue
     *
     * @return the value as it was sent
     */
    public char exDestinationRaw() {
        return (char) (buffer.getByte(offset + EX_DESTINATION_OFFSET) & 0xFF);
    }

    /**
     * Auction order identifier supplied by Cboe
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongLE(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * Used to group orders for use inPurge Ordersmessages where multiple orders can be cancelled by specifying a list of CustomGroupIds
     *
     * @return the value
     */
    public int customGroupId() {
        return Codec.getShortLE(buffer, offset + CUSTOM_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Identifies the frequent trader program in which the order is participating
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView frequentTraderId() {
        return frequentTraderIdView.wrap(buffer, offset + FREQUENT_TRADER_ID_OFFSET);
    }

    /**
     * Identifies the frequent trader program in which the order is participating
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long frequentTraderIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + FREQUENT_TRADER_ID_OFFSET);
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
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQty=").append(orderQty());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", price=").append(price());
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", minQty=").append(minQty());
        builder.append(", maxFloor=").append(maxFloor());
        builder.append(", symbol=").append(symbol());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        RoutingType routingType = routingType();
        if (routingType == null) {
            builder.append(", routingType=").append(routingTypeRaw());
        }
        else {
            builder.append(", routingType=").append(routingType.name());
        }
        RoutingModifier routingModifier = routingModifier();
        if (routingModifier == null) {
            builder.append(", routingModifier=").append(routingModifierRaw());
        }
        else {
            builder.append(", routingModifier=").append(routingModifier.name());
        }
        builder.append(", routingReserved=").append(routingReserved());
        builder.append(", account=").append(account());
        DisplayIndicator displayIndicator = displayIndicator();
        if (displayIndicator == null) {
            builder.append(", displayIndicator=").append(displayIndicatorRaw());
        }
        else {
            builder.append(", displayIndicator=").append(displayIndicator.name());
        }
        MtpModifier mtpModifier = mtpModifier();
        if (mtpModifier == null) {
            builder.append(", mtpModifier=").append(mtpModifierRaw());
        }
        else {
            builder.append(", mtpModifier=").append(mtpModifier.name());
        }
        UniqueIdLevel uniqueIdLevel = uniqueIdLevel();
        if (uniqueIdLevel == null) {
            builder.append(", uniqueIdLevel=").append(uniqueIdLevelRaw());
        }
        else {
            builder.append(", uniqueIdLevel=").append(uniqueIdLevel.name());
        }
        builder.append(", tradingGroupId=").append(tradingGroupId());
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", cmtaNumber=").append(cmtaNumber());
        SessionEligibility sessionEligibility = sessionEligibility();
        if (sessionEligibility == null) {
            builder.append(", sessionEligibility=").append(sessionEligibilityRaw());
        }
        else {
            builder.append(", sessionEligibility=").append(sessionEligibility.name());
        }
        AttributedQuote attributedQuote = attributedQuote();
        if (attributedQuote == null) {
            builder.append(", attributedQuote=").append(attributedQuoteRaw());
        }
        else {
            builder.append(", attributedQuote=").append(attributedQuote.name());
        }
        builder.append(", routStrategy=").append(routStrategy());
        ExDestination exDestination = exDestination();
        if (exDestination == null) {
            builder.append(", exDestination=").append(exDestinationRaw());
        }
        else {
            builder.append(", exDestination=").append(exDestination.name());
        }
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        builder.append(", customGroupId=").append(customGroupId());
        builder.append(", frequentTraderId=").append(frequentTraderId());
        builder.append(", scratchPad=").append(scratchPad());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
