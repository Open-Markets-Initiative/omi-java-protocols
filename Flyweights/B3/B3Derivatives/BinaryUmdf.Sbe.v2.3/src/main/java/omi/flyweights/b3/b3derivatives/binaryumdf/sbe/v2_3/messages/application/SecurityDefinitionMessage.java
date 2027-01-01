package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.DatedDate;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.EndDate;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.ExerciseStyle;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.GovernanceIndicator;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.ImpliedMarketIndicator;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.IssueDate;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.LastFragment;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.LotType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.MaturityDate;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.MultiLegModel;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.MultiLegPriceMethod;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.OptPayoutType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.PriceTypeOptional;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.Product;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.PutOrCall;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.SecurityIdSource;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.SecurityMatchType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.SecurityType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.SecurityUpdateAction;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.SecurityValidityTimestamp;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.SettlDateLocalMktDate32Optional;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums.StartDate;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.groups.InstrAttribsGroupEntry;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.groups.InstrAttribsGroupList;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.groups.LegsGroupEntry;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.groups.LegsGroupList;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.groups.UnderlyingsGroupEntry;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.groups.UnderlyingsGroupList;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.types.Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.types.TextView;

/**
 * Represents the SecurityDefinitionMessage message from the BinaryUmdf protocol.
 *
 * <p>
 * SecurityDefinition_12Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 242;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #securityExchange()} starts, from the message's start.
     */
    public static final int SECURITY_EXCHANGE_OFFSET = 8;

    /**
     * Where {@link #securityIdSource()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SOURCE_OFFSET = 12;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 13;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 16;

    /**
     * Where {@link #securityUpdateAction()} starts, from the message's start.
     */
    public static final int SECURITY_UPDATE_ACTION_OFFSET = 36;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 37;

    /**
     * Where {@link #securitySubType()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OFFSET = 38;

    /**
     * Where {@link #totNoRelatedSym()} starts, from the message's start.
     */
    public static final int TOT_NO_RELATED_SYM_OFFSET = 40;

    /**
     * Where {@link #minPriceIncrement()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_OFFSET = 44;

    /**
     * The decimal places of {@link #minPriceIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_DECIMALS = 8;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 52;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #contractMultiplier()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_OFFSET = 60;

    /**
     * The decimal places of {@link #contractMultiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int CONTRACT_MULTIPLIER_DECIMALS = 8;

    /**
     * Where {@link #priceDivisor()} starts, from the message's start.
     */
    public static final int PRICE_DIVISOR_OFFSET = 68;

    /**
     * The decimal places of {@link #priceDivisor()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DIVISOR_DECIMALS = 8;

    /**
     * Where {@link #securityValidityTimestamp()} starts, from the message's start.
     */
    public static final int SECURITY_VALIDITY_TIMESTAMP_OFFSET = 76;

    /**
     * Where {@link #noSharesIssued()} starts, from the message's start.
     */
    public static final int NO_SHARES_ISSUED_OFFSET = 84;

    /**
     * Where {@link #clearingHouseId()} starts, from the message's start.
     */
    public static final int CLEARING_HOUSE_ID_OFFSET = 92;

    /**
     * Where {@link #minOrderQty()} starts, from the message's start.
     */
    public static final int MIN_ORDER_QTY_OFFSET = 100;

    /**
     * Where {@link #maxOrderQty()} starts, from the message's start.
     */
    public static final int MAX_ORDER_QTY_OFFSET = 108;

    /**
     * Where {@link #minLotSize()} starts, from the message's start.
     */
    public static final int MIN_LOT_SIZE_OFFSET = 116;

    /**
     * Where {@link #minTradeVol()} starts, from the message's start.
     */
    public static final int MIN_TRADE_VOL_OFFSET = 124;

    /**
     * Where {@link #corporateActionEventId()} starts, from the message's start.
     */
    public static final int CORPORATE_ACTION_EVENT_ID_OFFSET = 132;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 136;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 140;

    /**
     * Where {@link #countryOfIssue()} starts, from the message's start.
     */
    public static final int COUNTRY_OF_ISSUE_OFFSET = 144;

    /**
     * Where {@link #startDate()} starts, from the message's start.
     */
    public static final int START_DATE_OFFSET = 146;

    /**
     * Where {@link #endDate()} starts, from the message's start.
     */
    public static final int END_DATE_OFFSET = 150;

    /**
     * Where {@link #settlType()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OFFSET = 154;

    /**
     * Where {@link #settlDateLocalMktDate32Optional()} starts, from the message's start.
     */
    public static final int SETTL_DATE_LOCAL_MKT_DATE_32_OPTIONAL_OFFSET = 156;

    /**
     * Where {@link #datedDate()} starts, from the message's start.
     */
    public static final int DATED_DATE_OFFSET = 160;

    /**
     * Where {@link #isinNumber()} starts, from the message's start.
     */
    public static final int ISIN_NUMBER_OFFSET = 164;

    /**
     * Where {@link #asset()} starts, from the message's start.
     */
    public static final int ASSET_OFFSET = 176;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 182;

    /**
     * Where {@link #maturityMonthYearYear()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_YEAR_YEAR_OFFSET = 188;

    /**
     * Where {@link #maturityMonthYearMonth()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_YEAR_MONTH_OFFSET = 190;

    /**
     * Where {@link #maturityMonthYearDay()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_YEAR_DAY_OFFSET = 191;

    /**
     * Where {@link #maturityMonthYearWeek()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_YEAR_WEEK_OFFSET = 192;

    /**
     * Where {@link #contractSettlMonthYear()} starts, from the message's start.
     */
    public static final int CONTRACT_SETTL_MONTH_YEAR_OFFSET = 193;

    /**
     * Where {@link #contractSettlMonthMonth()} starts, from the message's start.
     */
    public static final int CONTRACT_SETTL_MONTH_MONTH_OFFSET = 195;

    /**
     * Where {@link #contractSettlMonthDay()} starts, from the message's start.
     */
    public static final int CONTRACT_SETTL_MONTH_DAY_OFFSET = 196;

    /**
     * Where {@link #contractSettlMonthWeek()} starts, from the message's start.
     */
    public static final int CONTRACT_SETTL_MONTH_WEEK_OFFSET = 197;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 198;

    /**
     * Where {@link #strikeCurrency()} starts, from the message's start.
     */
    public static final int STRIKE_CURRENCY_OFFSET = 201;

    /**
     * Where {@link #settlCurrency()} starts, from the message's start.
     */
    public static final int SETTL_CURRENCY_OFFSET = 204;

    /**
     * Where {@link #securityStrategyType()} starts, from the message's start.
     */
    public static final int SECURITY_STRATEGY_TYPE_OFFSET = 207;

    /**
     * Where {@link #lotType()} starts, from the message's start.
     */
    public static final int LOT_TYPE_OFFSET = 210;

    /**
     * Where {@link #tickSizeDenominator()} starts, from the message's start.
     */
    public static final int TICK_SIZE_DENOMINATOR_OFFSET = 211;

    /**
     * Where {@link #product()} starts, from the message's start.
     */
    public static final int PRODUCT_OFFSET = 212;

    /**
     * Where {@link #exerciseStyle()} starts, from the message's start.
     */
    public static final int EXERCISE_STYLE_OFFSET = 213;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 214;

    /**
     * Where {@link #priceTypeOptional()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OPTIONAL_OFFSET = 215;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 216;

    /**
     * Where {@link #governanceIndicator()} starts, from the message's start.
     */
    public static final int GOVERNANCE_INDICATOR_OFFSET = 217;

    /**
     * Where {@link #securityMatchType()} starts, from the message's start.
     */
    public static final int SECURITY_MATCH_TYPE_OFFSET = 218;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 219;

    /**
     * Where {@link #multiLegModel()} starts, from the message's start.
     */
    public static final int MULTI_LEG_MODEL_OFFSET = 220;

    /**
     * Where {@link #multiLegPriceMethod()} starts, from the message's start.
     */
    public static final int MULTI_LEG_PRICE_METHOD_OFFSET = 221;

    /**
     * Where {@link #minCrossQty()} starts, from the message's start.
     */
    public static final int MIN_CROSS_QTY_OFFSET = 222;

    /**
     * Where {@link #impliedMarketIndicator()} starts, from the message's start.
     */
    public static final int IMPLIED_MARKET_INDICATOR_OFFSET = 230;

    /**
     * Where {@link #optPayoutType()} starts, from the message's start.
     */
    public static final int OPT_PAYOUT_TYPE_OFFSET = 231;

    /**
     * Where {@link #underlyingsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int UNDERLYINGS_GROUPS_BLOCK_LENGTH_OFFSET = 232;

    /**
     * Where {@link #underlyingsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int UNDERLYINGS_GROUPS_NUM_IN_GROUP_OFFSET = 234;

    /**
     * Where {@link #underlyingsGroup()} starts, from the message's start.
     */
    public static final int UNDERLYINGS_GROUP_OFFSET = 235;

    private final TextView securityExchangeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView countryOfIssueView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView isinNumberView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView assetView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView strikeCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView settlCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityStrategyTypeView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityDescDataView = new TextView(0, (byte) ' ', false, false);

    private final UnderlyingsGroupList underlyingsGroupList = new UnderlyingsGroupList();

    private final LegsGroupList legsGroupList = new LegsGroupList();

    private final InstrAttribsGroupList instrAttribsGroupList = new InstrAttribsGroupList();

    private int underlyingsGroupStart;

    private int underlyingsGroupCount;

    private int underlyingsGroupStride;

    private int underlyingsGroupEnd;

    private int legsGroupStart;

    private int legsGroupCount;

    private int legsGroupStride;

    private int legsGroupEnd;

    private int instrAttribsGroupStart;

    private int instrAttribsGroupCount;

    private int instrAttribsGroupStride;

    private int instrAttribsGroupEnd;

    private int securityDescDataStart;

    private int securityDescDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = UNDERLYINGS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = underlyingsGroupsNumInGroup();
        stride = underlyingsGroupsBlockLength();
        if (stride < UnderlyingsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Underlyings Group entries are " + stride + " bytes, fewer than the " + UnderlyingsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        underlyingsGroupStart = (int) at;
        underlyingsGroupCount = (int) count;
        underlyingsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        underlyingsGroupEnd = (int) at;

        at = underlyingsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = legsGroupsNumInGroup();
        stride = legsGroupsBlockLength();
        if (stride < LegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Legs Group entries are " + stride + " bytes, fewer than the " + LegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        legsGroupStart = (int) at;
        legsGroupCount = (int) count;
        legsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        legsGroupEnd = (int) at;

        at = legsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = instrAttribsGroupsNumInGroup();
        stride = instrAttribsGroupsBlockLength();
        if (stride < InstrAttribsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Instr Attribs Group entries are " + stride + " bytes, fewer than the " + InstrAttribsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        instrAttribsGroupStart = (int) at;
        instrAttribsGroupCount = (int) count;
        instrAttribsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrAttribsGroupEnd = (int) at;

        at = instrAttribsGroupEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityDescSecurityDescLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Security Desc Data of " + count + " bytes");
        }
        securityDescDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityDescDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * securityExchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityExchange() {
        return securityExchangeView.wrap(buffer, offset + SECURITY_EXCHANGE_OFFSET);
    }

    /**
     * securityExchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityExchangeRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_EXCHANGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * securityIDSource
     *
     * @return the value, or null when the protocol declares none for {@link #securityIdSourceRaw()}
     */
    public SecurityIdSource securityIdSource() {
        return SecurityIdSource.get(securityIdSourceRaw());
    }

    /**
     * securityIDSource
     *
     * @return the value as it was sent
     */
    public char securityIdSourceRaw() {
        return (char) (buffer.getByte(offset + SECURITY_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * securityGroup
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * securityGroup
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * securityUpdateAction
     *
     * @return the value, or null when the protocol declares none for {@link #securityUpdateActionRaw()}
     */
    public SecurityUpdateAction securityUpdateAction() {
        return SecurityUpdateAction.get(securityUpdateActionRaw());
    }

    /**
     * securityUpdateAction
     *
     * @return the value as it was sent
     */
    public char securityUpdateActionRaw() {
        return (char) (buffer.getByte(offset + SECURITY_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * securityType
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * securityType
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * securitySubType
     *
     * @return the value
     */
    public int securitySubType() {
        return Codec.getShortLE(buffer, offset + SECURITY_SUB_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * totNoRelatedSym
     *
     * @return the value
     */
    public long totNoRelatedSym() {
        return Codec.getIntLE(buffer, offset + TOT_NO_RELATED_SYM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * minPriceIncrement
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_DECIMALS
     */
    public long minPriceIncrement() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_OFFSET);
    }

    /**
     * strikePrice
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * contractMultiplier
     *
     * @return the raw integer, the value times ten to the power of CONTRACT_MULTIPLIER_DECIMALS
     */
    public long contractMultiplier() {
        return Codec.getLongLE(buffer, offset + CONTRACT_MULTIPLIER_OFFSET);
    }

    /**
     * priceDivisor
     *
     * @return the raw integer, the value times ten to the power of PRICE_DIVISOR_DECIMALS
     */
    public long priceDivisor() {
        return Codec.getLongLE(buffer, offset + PRICE_DIVISOR_OFFSET);
    }

    /**
     * securityValidityTimestamp
     *
     * @return the value, or null when the protocol declares none for {@link #securityValidityTimestampRaw()}
     */
    public SecurityValidityTimestamp securityValidityTimestamp() {
        return SecurityValidityTimestamp.get(securityValidityTimestampRaw());
    }

    /**
     * securityValidityTimestamp
     *
     * @return the value as it was sent
     */
    public long securityValidityTimestampRaw() {
        return Codec.getLongLE(buffer, offset + SECURITY_VALIDITY_TIMESTAMP_OFFSET);
    }

    /**
     * noSharesIssued
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long noSharesIssued() {
        return Codec.getLongLE(buffer, offset + NO_SHARES_ISSUED_OFFSET);
    }

    /**
     * clearingHouseID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clearingHouseId() {
        return Codec.getLongLE(buffer, offset + CLEARING_HOUSE_ID_OFFSET);
    }

    /**
     * minOrderQty
     *
     * @return the value
     */
    public long minOrderQty() {
        return Codec.getLongLE(buffer, offset + MIN_ORDER_QTY_OFFSET);
    }

    /**
     * maxOrderQty
     *
     * @return the value
     */
    public long maxOrderQty() {
        return Codec.getLongLE(buffer, offset + MAX_ORDER_QTY_OFFSET);
    }

    /**
     * minLotSize
     *
     * @return the value
     */
    public long minLotSize() {
        return Codec.getLongLE(buffer, offset + MIN_LOT_SIZE_OFFSET);
    }

    /**
     * minTradeVol
     *
     * @return the value
     */
    public long minTradeVol() {
        return Codec.getLongLE(buffer, offset + MIN_TRADE_VOL_OFFSET);
    }

    /**
     * corporateActionEventId
     *
     * @return the value
     */
    public long corporateActionEventId() {
        return Codec.getIntLE(buffer, offset + CORPORATE_ACTION_EVENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * issueDate
     *
     * @return the value, or null when the protocol declares none for {@link #issueDateRaw()}
     */
    public IssueDate issueDate() {
        return IssueDate.get(issueDateRaw());
    }

    /**
     * issueDate
     *
     * @return the value as it was sent
     */
    public int issueDateRaw() {
        return Codec.getIntLE(buffer, offset + ISSUE_DATE_OFFSET);
    }

    /**
     * maturityDate
     *
     * @return the value, or null when the protocol declares none for {@link #maturityDateRaw()}
     */
    public MaturityDate maturityDate() {
        return MaturityDate.get(maturityDateRaw());
    }

    /**
     * maturityDate
     *
     * @return the value as it was sent
     */
    public int maturityDateRaw() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * countryOfIssue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView countryOfIssue() {
        return countryOfIssueView.wrap(buffer, offset + COUNTRY_OF_ISSUE_OFFSET);
    }

    /**
     * countryOfIssue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long countryOfIssueRaw() {
        return (Codec.getShortBE(buffer, offset + COUNTRY_OF_ISSUE_OFFSET) & 0xFFFFL);
    }

    /**
     * startDate
     *
     * @return the value, or null when the protocol declares none for {@link #startDateRaw()}
     */
    public StartDate startDate() {
        return StartDate.get(startDateRaw());
    }

    /**
     * startDate
     *
     * @return the value as it was sent
     */
    public int startDateRaw() {
        return Codec.getIntLE(buffer, offset + START_DATE_OFFSET);
    }

    /**
     * endDate
     *
     * @return the value, or null when the protocol declares none for {@link #endDateRaw()}
     */
    public EndDate endDate() {
        return EndDate.get(endDateRaw());
    }

    /**
     * endDate
     *
     * @return the value as it was sent
     */
    public int endDateRaw() {
        return Codec.getIntLE(buffer, offset + END_DATE_OFFSET);
    }

    /**
     * settlType
     *
     * @return the value
     */
    public int settlType() {
        return Codec.getShortLE(buffer, offset + SETTL_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * settlDate
     *
     * @return the value, or null when the protocol declares none for {@link #settlDateLocalMktDate32OptionalRaw()}
     */
    public SettlDateLocalMktDate32Optional settlDateLocalMktDate32Optional() {
        return SettlDateLocalMktDate32Optional.get(settlDateLocalMktDate32OptionalRaw());
    }

    /**
     * settlDate
     *
     * @return the value as it was sent
     */
    public int settlDateLocalMktDate32OptionalRaw() {
        return Codec.getIntLE(buffer, offset + SETTL_DATE_LOCAL_MKT_DATE_32_OPTIONAL_OFFSET);
    }

    /**
     * datedDate
     *
     * @return the value, or null when the protocol declares none for {@link #datedDateRaw()}
     */
    public DatedDate datedDate() {
        return DatedDate.get(datedDateRaw());
    }

    /**
     * datedDate
     *
     * @return the value as it was sent
     */
    public int datedDateRaw() {
        return Codec.getIntLE(buffer, offset + DATED_DATE_OFFSET);
    }

    /**
     * isinNumber
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinNumber() {
        return isinNumberView.wrap(buffer, offset + ISIN_NUMBER_OFFSET);
    }

    /**
     * asset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView asset() {
        return assetView.wrap(buffer, offset + ASSET_OFFSET);
    }

    /**
     * asset
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long assetRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ASSET_OFFSET);
    }

    /**
     * cfiCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * cfiCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * year
     *
     * @return the value
     */
    public int maturityMonthYearYear() {
        return Codec.getShortLE(buffer, offset + MATURITY_MONTH_YEAR_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * month
     *
     * @return the value
     */
    public short maturityMonthYearMonth() {
        return (short) (buffer.getByte(offset + MATURITY_MONTH_YEAR_MONTH_OFFSET) & 0xFF);
    }

    /**
     * day
     *
     * @return the value
     */
    public short maturityMonthYearDay() {
        return (short) (buffer.getByte(offset + MATURITY_MONTH_YEAR_DAY_OFFSET) & 0xFF);
    }

    /**
     * week
     *
     * @return the value
     */
    public short maturityMonthYearWeek() {
        return (short) (buffer.getByte(offset + MATURITY_MONTH_YEAR_WEEK_OFFSET) & 0xFF);
    }

    /**
     * year
     *
     * @return the value
     */
    public int contractSettlMonthYear() {
        return Codec.getShortLE(buffer, offset + CONTRACT_SETTL_MONTH_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * month
     *
     * @return the value
     */
    public short contractSettlMonthMonth() {
        return (short) (buffer.getByte(offset + CONTRACT_SETTL_MONTH_MONTH_OFFSET) & 0xFF);
    }

    /**
     * day
     *
     * @return the value
     */
    public short contractSettlMonthDay() {
        return (short) (buffer.getByte(offset + CONTRACT_SETTL_MONTH_DAY_OFFSET) & 0xFF);
    }

    /**
     * week
     *
     * @return the value
     */
    public short contractSettlMonthWeek() {
        return (short) (buffer.getByte(offset + CONTRACT_SETTL_MONTH_WEEK_OFFSET) & 0xFF);
    }

    /**
     * currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * strikeCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strikeCurrency() {
        return strikeCurrencyView.wrap(buffer, offset + STRIKE_CURRENCY_OFFSET);
    }

    /**
     * strikeCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strikeCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + STRIKE_CURRENCY_OFFSET);
    }

    /**
     * settlCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlCurrency() {
        return settlCurrencyView.wrap(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * settlCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * securityStrategyType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityStrategyType() {
        return securityStrategyTypeView.wrap(buffer, offset + SECURITY_STRATEGY_TYPE_OFFSET);
    }

    /**
     * securityStrategyType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityStrategyTypeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SECURITY_STRATEGY_TYPE_OFFSET);
    }

    /**
     * lotType
     *
     * @return the value, or null when the protocol declares none for {@link #lotTypeRaw()}
     */
    public LotType lotType() {
        return LotType.get(lotTypeRaw());
    }

    /**
     * lotType
     *
     * @return the value as it was sent
     */
    public short lotTypeRaw() {
        return (short) (buffer.getByte(offset + LOT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * tickSizeDenominator
     *
     * @return the value
     */
    public short tickSizeDenominator() {
        return (short) (buffer.getByte(offset + TICK_SIZE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * product
     *
     * @return the value, or null when the protocol declares none for {@link #productRaw()}
     */
    public Product product() {
        return Product.get(productRaw());
    }

    /**
     * product
     *
     * @return the value as it was sent
     */
    public short productRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * exerciseStyle
     *
     * @return the value, or null when the protocol declares none for {@link #exerciseStyleRaw()}
     */
    public ExerciseStyle exerciseStyle() {
        return ExerciseStyle.get(exerciseStyleRaw());
    }

    /**
     * exerciseStyle
     *
     * @return the value as it was sent
     */
    public short exerciseStyleRaw() {
        return (short) (buffer.getByte(offset + EXERCISE_STYLE_OFFSET) & 0xFF);
    }

    /**
     * putOrCall
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * putOrCall
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * priceType
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeOptionalRaw()}
     */
    public PriceTypeOptional priceTypeOptional() {
        return PriceTypeOptional.get(priceTypeOptionalRaw());
    }

    /**
     * priceType
     *
     * @return the value as it was sent
     */
    public short priceTypeOptionalRaw() {
        return (short) (buffer.getByte(offset + PRICE_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * marketSegmentID
     *
     * @return the value
     */
    public short marketSegmentId() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * governanceIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #governanceIndicatorRaw()}
     */
    public GovernanceIndicator governanceIndicator() {
        return GovernanceIndicator.get(governanceIndicatorRaw());
    }

    /**
     * governanceIndicator
     *
     * @return the value as it was sent
     */
    public short governanceIndicatorRaw() {
        return (short) (buffer.getByte(offset + GOVERNANCE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * securityMatchType
     *
     * @return the value, or null when the protocol declares none for {@link #securityMatchTypeRaw()}
     */
    public SecurityMatchType securityMatchType() {
        return SecurityMatchType.get(securityMatchTypeRaw());
    }

    /**
     * securityMatchType
     *
     * @return the value as it was sent
     */
    public short securityMatchTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_MATCH_TYPE_OFFSET) & 0xFF);
    }

    /**
     * lastFragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * lastFragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * multiLegModel
     *
     * @return the value, or null when the protocol declares none for {@link #multiLegModelRaw()}
     */
    public MultiLegModel multiLegModel() {
        return MultiLegModel.get(multiLegModelRaw());
    }

    /**
     * multiLegModel
     *
     * @return the value as it was sent
     */
    public short multiLegModelRaw() {
        return (short) (buffer.getByte(offset + MULTI_LEG_MODEL_OFFSET) & 0xFF);
    }

    /**
     * multiLegPriceMethod
     *
     * @return the value, or null when the protocol declares none for {@link #multiLegPriceMethodRaw()}
     */
    public MultiLegPriceMethod multiLegPriceMethod() {
        return MultiLegPriceMethod.get(multiLegPriceMethodRaw());
    }

    /**
     * multiLegPriceMethod
     *
     * @return the value as it was sent
     */
    public short multiLegPriceMethodRaw() {
        return (short) (buffer.getByte(offset + MULTI_LEG_PRICE_METHOD_OFFSET) & 0xFF);
    }

    /**
     * minCrossQty
     *
     * @return the value
     */
    public long minCrossQty() {
        return Codec.getLongLE(buffer, offset + MIN_CROSS_QTY_OFFSET);
    }

    /**
     * impliedMarketIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #impliedMarketIndicatorRaw()}
     */
    public ImpliedMarketIndicator impliedMarketIndicator() {
        return ImpliedMarketIndicator.get(impliedMarketIndicatorRaw());
    }

    /**
     * impliedMarketIndicator
     *
     * @return the value as it was sent
     */
    public short impliedMarketIndicatorRaw() {
        return (short) (buffer.getByte(offset + IMPLIED_MARKET_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * optPayoutType
     *
     * @return the value, or null when the protocol declares none for {@link #optPayoutTypeRaw()}
     */
    public OptPayoutType optPayoutType() {
        return OptPayoutType.get(optPayoutTypeRaw());
    }

    /**
     * optPayoutType
     *
     * @return the value as it was sent
     */
    public short optPayoutTypeRaw() {
        return (short) (buffer.getByte(offset + OPT_PAYOUT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int underlyingsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + UNDERLYINGS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short underlyingsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + UNDERLYINGS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int legsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfLegsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsBlockLength() {
        return underlyingsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short legsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLegsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLegsGroupsNumInGroup() {
        return underlyingsGroupEnd + 2;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int instrAttribsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfInstrAttribsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfInstrAttribsGroupsBlockLength() {
        return legsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short instrAttribsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfInstrAttribsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfInstrAttribsGroupsNumInGroup() {
        return legsGroupEnd + 2;
    }

    /**
     * Length in bytes of the security description text
     *
     * @return the value
     */
    public short securityDescSecurityDescLength() {
        return (short) (buffer.getByte(offset + offsetOfSecurityDescSecurityDescLength()) & 0xFF);
    }

    private int offsetOfSecurityDescSecurityDescLength() {
        return instrAttribsGroupEnd;
    }

    /**
     * textual description for the financial instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView securityDescData() {
        return securityDescDataView.wrap(buffer, offset + offsetOfSecurityDescData(), securityDescDataEnd - securityDescDataStart);
    }

    private int offsetOfSecurityDescData() {
        return instrAttribsGroupEnd + 1;
    }

    /**
     * noUnderlyings
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #underlyingsGroupsNumInGroup()} counts
     */
    public UnderlyingsGroupList underlyingsGroup() {
        return underlyingsGroupList.wrap(buffer, offset + underlyingsGroupStart, underlyingsGroupCount, underlyingsGroupStride);
    }

    /**
     * noLegs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legsGroupsNumInGroup()} counts
     */
    public LegsGroupList legsGroup() {
        return legsGroupList.wrap(buffer, offset + legsGroupStart, legsGroupCount, legsGroupStride);
    }

    /**
     * noInstrAttribs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #instrAttribsGroupsNumInGroup()} counts
     */
    public InstrAttribsGroupList instrAttribsGroup() {
        return instrAttribsGroupList.wrap(buffer, offset + instrAttribsGroupStart, instrAttribsGroupCount, instrAttribsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", securityExchange=").append(securityExchange());
        SecurityIdSource securityIdSource = securityIdSource();
        if (securityIdSource == null) {
            builder.append(", securityIdSource=").append(securityIdSourceRaw());
        }
        else {
            builder.append(", securityIdSource=").append(securityIdSource.name());
        }
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", symbol=").append(symbol());
        SecurityUpdateAction securityUpdateAction = securityUpdateAction();
        if (securityUpdateAction == null) {
            builder.append(", securityUpdateAction=").append(securityUpdateActionRaw());
        }
        else {
            builder.append(", securityUpdateAction=").append(securityUpdateAction.name());
        }
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", securitySubType=").append(securitySubType());
        builder.append(", totNoRelatedSym=").append(totNoRelatedSym());
        builder.append(", minPriceIncrement=").append(minPriceIncrement());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", contractMultiplier=").append(contractMultiplier());
        builder.append(", priceDivisor=").append(priceDivisor());
        SecurityValidityTimestamp securityValidityTimestamp = securityValidityTimestamp();
        if (securityValidityTimestamp == null) {
            builder.append(", securityValidityTimestamp=").append(securityValidityTimestampRaw());
        }
        else {
            builder.append(", securityValidityTimestamp=").append(securityValidityTimestamp.name());
        }
        builder.append(", noSharesIssued=").append(Long.toUnsignedString(noSharesIssued()));
        builder.append(", clearingHouseId=").append(Long.toUnsignedString(clearingHouseId()));
        builder.append(", minOrderQty=").append(minOrderQty());
        builder.append(", maxOrderQty=").append(maxOrderQty());
        builder.append(", minLotSize=").append(minLotSize());
        builder.append(", minTradeVol=").append(minTradeVol());
        builder.append(", corporateActionEventId=").append(corporateActionEventId());
        IssueDate issueDate = issueDate();
        if (issueDate == null) {
            builder.append(", issueDate=").append(issueDateRaw());
        }
        else {
            builder.append(", issueDate=").append(issueDate.name());
        }
        MaturityDate maturityDate = maturityDate();
        if (maturityDate == null) {
            builder.append(", maturityDate=").append(maturityDateRaw());
        }
        else {
            builder.append(", maturityDate=").append(maturityDate.name());
        }
        builder.append(", countryOfIssue=").append(countryOfIssue());
        StartDate startDate = startDate();
        if (startDate == null) {
            builder.append(", startDate=").append(startDateRaw());
        }
        else {
            builder.append(", startDate=").append(startDate.name());
        }
        EndDate endDate = endDate();
        if (endDate == null) {
            builder.append(", endDate=").append(endDateRaw());
        }
        else {
            builder.append(", endDate=").append(endDate.name());
        }
        builder.append(", settlType=").append(settlType());
        SettlDateLocalMktDate32Optional settlDateLocalMktDate32Optional = settlDateLocalMktDate32Optional();
        if (settlDateLocalMktDate32Optional == null) {
            builder.append(", settlDateLocalMktDate32Optional=").append(settlDateLocalMktDate32OptionalRaw());
        }
        else {
            builder.append(", settlDateLocalMktDate32Optional=").append(settlDateLocalMktDate32Optional.name());
        }
        DatedDate datedDate = datedDate();
        if (datedDate == null) {
            builder.append(", datedDate=").append(datedDateRaw());
        }
        else {
            builder.append(", datedDate=").append(datedDate.name());
        }
        builder.append(", isinNumber=").append(isinNumber());
        builder.append(", asset=").append(asset());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", maturityMonthYearYear=").append(maturityMonthYearYear());
        builder.append(", maturityMonthYearMonth=").append(maturityMonthYearMonth());
        builder.append(", maturityMonthYearDay=").append(maturityMonthYearDay());
        builder.append(", maturityMonthYearWeek=").append(maturityMonthYearWeek());
        builder.append(", contractSettlMonthYear=").append(contractSettlMonthYear());
        builder.append(", contractSettlMonthMonth=").append(contractSettlMonthMonth());
        builder.append(", contractSettlMonthDay=").append(contractSettlMonthDay());
        builder.append(", contractSettlMonthWeek=").append(contractSettlMonthWeek());
        builder.append(", currency=").append(currency());
        builder.append(", strikeCurrency=").append(strikeCurrency());
        builder.append(", settlCurrency=").append(settlCurrency());
        builder.append(", securityStrategyType=").append(securityStrategyType());
        LotType lotType = lotType();
        if (lotType == null) {
            builder.append(", lotType=").append(lotTypeRaw());
        }
        else {
            builder.append(", lotType=").append(lotType.name());
        }
        builder.append(", tickSizeDenominator=").append(tickSizeDenominator());
        Product product = product();
        if (product == null) {
            builder.append(", product=").append(productRaw());
        }
        else {
            builder.append(", product=").append(product.name());
        }
        ExerciseStyle exerciseStyle = exerciseStyle();
        if (exerciseStyle == null) {
            builder.append(", exerciseStyle=").append(exerciseStyleRaw());
        }
        else {
            builder.append(", exerciseStyle=").append(exerciseStyle.name());
        }
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        PriceTypeOptional priceTypeOptional = priceTypeOptional();
        if (priceTypeOptional == null) {
            builder.append(", priceTypeOptional=").append(priceTypeOptionalRaw());
        }
        else {
            builder.append(", priceTypeOptional=").append(priceTypeOptional.name());
        }
        builder.append(", marketSegmentId=").append(marketSegmentId());
        GovernanceIndicator governanceIndicator = governanceIndicator();
        if (governanceIndicator == null) {
            builder.append(", governanceIndicator=").append(governanceIndicatorRaw());
        }
        else {
            builder.append(", governanceIndicator=").append(governanceIndicator.name());
        }
        SecurityMatchType securityMatchType = securityMatchType();
        if (securityMatchType == null) {
            builder.append(", securityMatchType=").append(securityMatchTypeRaw());
        }
        else {
            builder.append(", securityMatchType=").append(securityMatchType.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        MultiLegModel multiLegModel = multiLegModel();
        if (multiLegModel == null) {
            builder.append(", multiLegModel=").append(multiLegModelRaw());
        }
        else {
            builder.append(", multiLegModel=").append(multiLegModel.name());
        }
        MultiLegPriceMethod multiLegPriceMethod = multiLegPriceMethod();
        if (multiLegPriceMethod == null) {
            builder.append(", multiLegPriceMethod=").append(multiLegPriceMethodRaw());
        }
        else {
            builder.append(", multiLegPriceMethod=").append(multiLegPriceMethod.name());
        }
        builder.append(", minCrossQty=").append(minCrossQty());
        ImpliedMarketIndicator impliedMarketIndicator = impliedMarketIndicator();
        if (impliedMarketIndicator == null) {
            builder.append(", impliedMarketIndicator=").append(impliedMarketIndicatorRaw());
        }
        else {
            builder.append(", impliedMarketIndicator=").append(impliedMarketIndicator.name());
        }
        OptPayoutType optPayoutType = optPayoutType();
        if (optPayoutType == null) {
            builder.append(", optPayoutType=").append(optPayoutTypeRaw());
        }
        else {
            builder.append(", optPayoutType=").append(optPayoutType.name());
        }
        builder.append(", underlyingsGroupsBlockLength=").append(underlyingsGroupsBlockLength());
        builder.append(", underlyingsGroupsNumInGroup=").append(underlyingsGroupsNumInGroup());
        builder.append(", legsGroupsBlockLength=").append(legsGroupsBlockLength());
        builder.append(", legsGroupsNumInGroup=").append(legsGroupsNumInGroup());
        builder.append(", instrAttribsGroupsBlockLength=").append(instrAttribsGroupsBlockLength());
        builder.append(", instrAttribsGroupsNumInGroup=").append(instrAttribsGroupsNumInGroup());
        builder.append(", securityDescSecurityDescLength=").append(securityDescSecurityDescLength());
        builder.append(", securityDescData=").append(securityDescData());
        builder.append(", underlyingsGroup=[");
        UnderlyingsGroupList entries = underlyingsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", legsGroup=[");
        LegsGroupList entries1 = legsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instrAttribsGroup=[");
        InstrAttribsGroupList entries2 = instrAttribsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
