package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.AttributedQuote;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.AutoMatch;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.Compression;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.CrossPrioritization;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.CrossType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.EquityTradeVenue;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.ExecInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.LastPriority;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.MtpModifier;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.OrderRouterSubsidy;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.PutOrCall;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.UniqueIdLevel;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.groups.AllocationEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.groups.AllocationList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.TextView;

/**
 * Represents the NewOrderCrossMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A New Order Cross message contains the details for both the agency (initiating) and contra ide(s) of a cross order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderCrossMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Cross Message";

    /**
     * The least length of the message in bytes, with no Allocation entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 116;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 0;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 20;

    /**
     * Where {@link #crossPrioritization()} starts, from the message's start.
     */
    public static final int CROSS_PRIORITIZATION_OFFSET = 21;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 30;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 34;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 42;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 46;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 54;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 55;

    /**
     * Where {@link #attributedQuote()} starts, from the message's start.
     */
    public static final int ATTRIBUTED_QUOTE_OFFSET = 56;

    /**
     * Where {@link #targetPartyId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_OFFSET = 57;

    /**
     * Where {@link #mtpModifier()} starts, from the message's start.
     */
    public static final int MTP_MODIFIER_OFFSET = 61;

    /**
     * Where {@link #uniqueIdLevel()} starts, from the message's start.
     */
    public static final int UNIQUE_ID_LEVEL_OFFSET = 62;

    /**
     * Where {@link #tradingGroupId()} starts, from the message's start.
     */
    public static final int TRADING_GROUP_ID_OFFSET = 63;

    /**
     * Where {@link #autoMatch()} starts, from the message's start.
     */
    public static final int AUTO_MATCH_OFFSET = 64;

    /**
     * Where {@link #autoMatchPrice()} starts, from the message's start.
     */
    public static final int AUTO_MATCH_PRICE_OFFSET = 65;

    /**
     * The decimal places of {@link #autoMatchPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUTO_MATCH_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lastPriority()} starts, from the message's start.
     */
    public static final int LAST_PRIORITY_OFFSET = 73;

    /**
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 74;

    /**
     * Where {@link #clientIdAttr()} starts, from the message's start.
     */
    public static final int CLIENT_ID_ATTR_OFFSET = 78;

    /**
     * Where {@link #equityTradePrice()} starts, from the message's start.
     */
    public static final int EQUITY_TRADE_PRICE_OFFSET = 82;

    /**
     * The decimal places of {@link #equityTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EQUITY_TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #equityTradeSize()} starts, from the message's start.
     */
    public static final int EQUITY_TRADE_SIZE_OFFSET = 90;

    /**
     * Where {@link #equityTradeVenue()} starts, from the message's start.
     */
    public static final int EQUITY_TRADE_VENUE_OFFSET = 94;

    /**
     * Where {@link #equityTransactTime()} starts, from the message's start.
     */
    public static final int EQUITY_TRANSACT_TIME_OFFSET = 95;

    /**
     * Where {@link #equityBuyClearingFirm()} starts, from the message's start.
     */
    public static final int EQUITY_BUY_CLEARING_FIRM_OFFSET = 103;

    /**
     * Where {@link #equitySellClearingFirm()} starts, from the message's start.
     */
    public static final int EQUITY_SELL_CLEARING_FIRM_OFFSET = 107;

    /**
     * Where {@link #compression()} starts, from the message's start.
     */
    public static final int COMPRESSION_OFFSET = 111;

    /**
     * Where {@link #orderRouterSubsidy()} starts, from the message's start.
     */
    public static final int ORDER_ROUTER_SUBSIDY_OFFSET = 112;

    /**
     * Where {@link #scratchPad()} starts, from the message's start.
     */
    public static final int SCRATCH_PAD_OFFSET = 113;

    /**
     * Where {@link #allocCnt()} starts, from the message's start.
     */
    public static final int ALLOC_CNT_OFFSET = 115;

    /**
     * Where {@link #allocation()} starts, from the message's start.
     */
    public static final int ALLOCATION_OFFSET = 116;

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clientIdAttrView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView equityBuyClearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView equitySellClearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final AllocationList allocationList = new AllocationList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderCrossMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Allocation entries as {@link #allocCnt()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = ALLOCATION_OFFSET + (long) allocCnt() * AllocationEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Day-unique identifier for the cross order chosen by the member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView crossId() {
        return crossIdView.wrap(buffer, offset + CROSS_ID_OFFSET);
    }

    /**
     * Type of auction order being submitted
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Type of auction order being submitted
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates which side of the cross order will be prioritized for execution
     *
     * @return the value, or null when the protocol declares none for {@link #crossPrioritizationRaw()}
     */
    public CrossPrioritization crossPrioritization() {
        return CrossPrioritization.get(crossPrioritizationRaw());
    }

    /**
     * Indicates which side of the cross order will be prioritized for execution
     *
     * @return the value as it was sent
     */
    public char crossPrioritizationRaw() {
        return (char) (buffer.getByte(offset + CROSS_PRIORITIZATION_OFFSET) & 0xFF);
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
     * Order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * When sending Cboe native symbology, set MaturityDate to zero
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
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
     * A valid Parent ID of the Directed Market Maker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyId() {
        return targetPartyIdView.wrap(buffer, offset + TARGET_PARTY_ID_OFFSET);
    }

    /**
     * A valid Parent ID of the Directed Market Maker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyIdRaw() {
        return (Codec.getIntBE(buffer, offset + TARGET_PARTY_ID_OFFSET) & 0xFFFFFFFFL);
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
     * Better-priced responses will be matched by the Contra side
     *
     * @return the value, or null when the protocol declares none for {@link #autoMatchRaw()}
     */
    public AutoMatch autoMatch() {
        return AutoMatch.get(autoMatchRaw());
    }

    /**
     * Better-priced responses will be matched by the Contra side
     *
     * @return the value as it was sent
     */
    public char autoMatchRaw() {
        return (char) (buffer.getByte(offset + AUTO_MATCH_OFFSET) & 0xFF);
    }

    /**
     * Sets the limit price at which the Contra Order will Auto Match
     *
     * @return the raw integer, the value times ten to the power of AUTO_MATCH_PRICE_DECIMALS
     */
    public long autoMatchPrice() {
        return Codec.getLongLE(buffer, offset + AUTO_MATCH_PRICE_OFFSET);
    }

    /**
     * When enabled, allocation will go to other members’ responses before requiring the Contra Order to satisfy remaining contracts of the Agency Order
     *
     * @return the value, or null when the protocol declares none for {@link #lastPriorityRaw()}
     */
    public LastPriority lastPriority() {
        return LastPriority.get(lastPriorityRaw());
    }

    /**
     * When enabled, allocation will go to other members’ responses before requiring the Contra Order to satisfy remaining contracts of the Agency Order
     *
     * @return the value as it was sent
     */
    public char lastPriorityRaw() {
        return (char) (buffer.getByte(offset + LAST_PRIORITY_OFFSET) & 0xFF);
    }

    /**
     * Used to optionally convey the routing firm of the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routingFirmId() {
        return routingFirmIdView.wrap(buffer, offset + ROUTING_FIRM_ID_OFFSET);
    }

    /**
     * Used to optionally convey the routing firm of the order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routingFirmIdRaw() {
        return (Codec.getIntBE(buffer, offset + ROUTING_FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * User defined identifier for quote attribution
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientIdAttr() {
        return clientIdAttrView.wrap(buffer, offset + CLIENT_ID_ATTR_OFFSET);
    }

    /**
     * User defined identifier for quote attribution
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clientIdAttrRaw() {
        return (Codec.getIntBE(buffer, offset + CLIENT_ID_ATTR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Price at which the equity associated with a QCC trade
     *
     * @return the raw integer, the value times ten to the power of EQUITY_TRADE_PRICE_DECIMALS
     */
    public long equityTradePrice() {
        return Codec.getLongLE(buffer, offset + EQUITY_TRADE_PRICE_OFFSET);
    }

    /**
     * Number of shares executed in the equity associated with a QCC trade
     *
     * @return the value
     */
    public long equityTradeSize() {
        return Codec.getIntLE(buffer, offset + EQUITY_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Exchange venue where equity associated with a QCC traded
     *
     * @return the value, or null when the protocol declares none for {@link #equityTradeVenueRaw()}
     */
    public EquityTradeVenue equityTradeVenue() {
        return EquityTradeVenue.get(equityTradeVenueRaw());
    }

    /**
     * Exchange venue where equity associated with a QCC traded
     *
     * @return the value as it was sent
     */
    public char equityTradeVenueRaw() {
        return (char) (buffer.getByte(offset + EQUITY_TRADE_VENUE_OFFSET) & 0xFF);
    }

    /**
     * Time of equity trade associated with a QCC trade
     *
     * @return nanoseconds since the Unix epoch
     */
    public long equityTransactTime() {
        return Codec.getLongLE(buffer, offset + EQUITY_TRANSACT_TIME_OFFSET);
    }

    /**
     * Clearing firm on buy side of the equity trade associated with a QCC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView equityBuyClearingFirm() {
        return equityBuyClearingFirmView.wrap(buffer, offset + EQUITY_BUY_CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing firm on buy side of the equity trade associated with a QCC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long equityBuyClearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + EQUITY_BUY_CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Clearing firm on sell side of the equity trade associated with a QCC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView equitySellClearingFirm() {
        return equitySellClearingFirmView.wrap(buffer, offset + EQUITY_SELL_CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing firm on sell side of the equity trade associated with a QCC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long equitySellClearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + EQUITY_SELL_CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Order is a compression trade
     *
     * @return the value, or null when the protocol declares none for {@link #compressionRaw()}
     */
    public Compression compression() {
        return Compression.get(compressionRaw());
    }

    /**
     * Order is a compression trade
     *
     * @return the value as it was sent
     */
    public char compressionRaw() {
        return (char) (buffer.getByte(offset + COMPRESSION_OFFSET) & 0xFF);
    }

    /**
     * Order router subsidy eligibility
     *
     * @return the value, or null when the protocol declares none for {@link #orderRouterSubsidyRaw()}
     */
    public OrderRouterSubsidy orderRouterSubsidy() {
        return OrderRouterSubsidy.get(orderRouterSubsidyRaw());
    }

    /**
     * Order router subsidy eligibility
     *
     * @return the value as it was sent
     */
    public char orderRouterSubsidyRaw() {
        return (char) (buffer.getByte(offset + ORDER_ROUTER_SUBSIDY_OFFSET) & 0xFF);
    }

    /**
     * Field ignored by Cboe (any value is accepted)
     *
     * @return the value
     */
    public int scratchPad() {
        return Codec.getShortLE(buffer, offset + SCRATCH_PAD_OFFSET) & 0xFFFF;
    }

    /**
     * Number of allocation party repeating groups in the message
     *
     * @return the value
     */
    public short allocCnt() {
        return (short) (buffer.getByte(offset + ALLOC_CNT_OFFSET) & 0xFF);
    }

    /**
     * Allocation
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #allocCnt()} counts
     */
    public AllocationList allocation() {
        return allocationList.wrap(buffer, offset + ALLOCATION_OFFSET, (int) allocCnt());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("crossId=").append(crossId());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        CrossPrioritization crossPrioritization = crossPrioritization();
        if (crossPrioritization == null) {
            builder.append(", crossPrioritization=").append(crossPrioritizationRaw());
        }
        else {
            builder.append(", crossPrioritization=").append(crossPrioritization.name());
        }
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", symbol=").append(symbol());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", strikePrice=").append(strikePrice());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        AttributedQuote attributedQuote = attributedQuote();
        if (attributedQuote == null) {
            builder.append(", attributedQuote=").append(attributedQuoteRaw());
        }
        else {
            builder.append(", attributedQuote=").append(attributedQuote.name());
        }
        builder.append(", targetPartyId=").append(targetPartyId());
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
        AutoMatch autoMatch = autoMatch();
        if (autoMatch == null) {
            builder.append(", autoMatch=").append(autoMatchRaw());
        }
        else {
            builder.append(", autoMatch=").append(autoMatch.name());
        }
        builder.append(", autoMatchPrice=").append(autoMatchPrice());
        LastPriority lastPriority = lastPriority();
        if (lastPriority == null) {
            builder.append(", lastPriority=").append(lastPriorityRaw());
        }
        else {
            builder.append(", lastPriority=").append(lastPriority.name());
        }
        builder.append(", routingFirmId=").append(routingFirmId());
        builder.append(", clientIdAttr=").append(clientIdAttr());
        builder.append(", equityTradePrice=").append(equityTradePrice());
        builder.append(", equityTradeSize=").append(equityTradeSize());
        EquityTradeVenue equityTradeVenue = equityTradeVenue();
        if (equityTradeVenue == null) {
            builder.append(", equityTradeVenue=").append(equityTradeVenueRaw());
        }
        else {
            builder.append(", equityTradeVenue=").append(equityTradeVenue.name());
        }
        builder.append(", equityTransactTime=").append(equityTransactTime());
        builder.append(", equityBuyClearingFirm=").append(equityBuyClearingFirm());
        builder.append(", equitySellClearingFirm=").append(equitySellClearingFirm());
        Compression compression = compression();
        if (compression == null) {
            builder.append(", compression=").append(compressionRaw());
        }
        else {
            builder.append(", compression=").append(compression.name());
        }
        OrderRouterSubsidy orderRouterSubsidy = orderRouterSubsidy();
        if (orderRouterSubsidy == null) {
            builder.append(", orderRouterSubsidy=").append(orderRouterSubsidyRaw());
        }
        else {
            builder.append(", orderRouterSubsidy=").append(orderRouterSubsidy.name());
        }
        builder.append(", scratchPad=").append(scratchPad());
        builder.append(", allocCnt=").append(allocCnt());
        builder.append(", allocation=[");
        AllocationList entries = allocation();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
