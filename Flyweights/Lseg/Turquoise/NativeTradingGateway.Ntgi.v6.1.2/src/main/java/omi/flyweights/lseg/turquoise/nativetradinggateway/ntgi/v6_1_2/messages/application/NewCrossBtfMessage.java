package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.BuyClientId;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.BuyExecutingTrader;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.BuyInvestmentDecisionMaker;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.BuySideClearingAccount;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.BuySideOrderCapacity;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.BuySidePartyRole;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.CrossType;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.OrderType;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.SellClientId;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.SellExecutingTrader;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.SellInvestmentDecisionMaker;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.SellSideClearingAccount;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.SellSideOrderCapacity;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.SellSidePartyRole;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.Tif;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Codec;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.TextView;

/**
 * Represents the NewCrossBtfMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Allows the client to submit a BTF pre-arranged Trade.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewCrossBtfMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Cross Btf Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 151;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 0;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 20;

    /**
     * Where {@link #buySideClOrdId()} starts, from the message's start.
     */
    public static final int BUY_SIDE_CL_ORD_ID_OFFSET = 21;

    /**
     * Where {@link #buySideOrderCapacity()} starts, from the message's start.
     */
    public static final int BUY_SIDE_ORDER_CAPACITY_OFFSET = 41;

    /**
     * Where {@link #buySideClearingAccount()} starts, from the message's start.
     */
    public static final int BUY_SIDE_CLEARING_ACCOUNT_OFFSET = 42;

    /**
     * Where {@link #buySideOrderQuantity()} starts, from the message's start.
     */
    public static final int BUY_SIDE_ORDER_QUANTITY_OFFSET = 43;

    /**
     * Where {@link #buySideFirmId()} starts, from the message's start.
     */
    public static final int BUY_SIDE_FIRM_ID_OFFSET = 51;

    /**
     * Where {@link #buySidePartyRole()} starts, from the message's start.
     */
    public static final int BUY_SIDE_PARTY_ROLE_OFFSET = 62;

    /**
     * Where {@link #buyMiFidFlags()} starts, from the message's start.
     */
    public static final int BUY_MI_FID_FLAGS_OFFSET = 63;

    /**
     * Where {@link #buyClientId()} starts, from the message's start.
     */
    public static final int BUY_CLIENT_ID_OFFSET = 64;

    /**
     * Where {@link #buyInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int BUY_INVESTMENT_DECISION_MAKER_OFFSET = 68;

    /**
     * Where {@link #buyExecutingTrader()} starts, from the message's start.
     */
    public static final int BUY_EXECUTING_TRADER_OFFSET = 72;

    /**
     * Where {@link #buyPartyRoleQualifiers()} starts, from the message's start.
     */
    public static final int BUY_PARTY_ROLE_QUALIFIERS_OFFSET = 76;

    /**
     * Where {@link #sellSideClOrdId()} starts, from the message's start.
     */
    public static final int SELL_SIDE_CL_ORD_ID_OFFSET = 77;

    /**
     * Where {@link #sellSideOrderCapacity()} starts, from the message's start.
     */
    public static final int SELL_SIDE_ORDER_CAPACITY_OFFSET = 97;

    /**
     * Where {@link #sellSideClearingAccount()} starts, from the message's start.
     */
    public static final int SELL_SIDE_CLEARING_ACCOUNT_OFFSET = 98;

    /**
     * Where {@link #sellSideOrderQuantity()} starts, from the message's start.
     */
    public static final int SELL_SIDE_ORDER_QUANTITY_OFFSET = 99;

    /**
     * Where {@link #sellSideFirmId()} starts, from the message's start.
     */
    public static final int SELL_SIDE_FIRM_ID_OFFSET = 107;

    /**
     * Where {@link #sellSidePartyRole()} starts, from the message's start.
     */
    public static final int SELL_SIDE_PARTY_ROLE_OFFSET = 118;

    /**
     * Where {@link #sellMiFidFlags()} starts, from the message's start.
     */
    public static final int SELL_MI_FID_FLAGS_OFFSET = 119;

    /**
     * Where {@link #sellClientId()} starts, from the message's start.
     */
    public static final int SELL_CLIENT_ID_OFFSET = 120;

    /**
     * Where {@link #sellInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int SELL_INVESTMENT_DECISION_MAKER_OFFSET = 124;

    /**
     * Where {@link #sellExecutingTrader()} starts, from the message's start.
     */
    public static final int SELL_EXECUTING_TRADER_OFFSET = 128;

    /**
     * Where {@link #sellPartyRoleQualifiers()} starts, from the message's start.
     */
    public static final int SELL_PARTY_ROLE_QUALIFIERS_OFFSET = 132;

    /**
     * Where {@link #mtfCommonSymbol()} starts, from the message's start.
     */
    public static final int MTF_COMMON_SYMBOL_OFFSET = 133;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 141;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 149;

    /**
     * Where {@link #tif()} starts, from the message's start.
     */
    public static final int TIF_OFFSET = 150;

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView buySideClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView buySideFirmIdView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView sellSideClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView sellSideFirmIdView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView mtfCommonSymbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewCrossBtfMessage() {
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
     * An identifier of the BTF pre-arranged Trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView crossId() {
        return crossIdView.wrap(buffer, offset + CROSS_ID_OFFSET);
    }

    /**
     * The type of the BTF pre-arranged Trade.
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * The type of the BTF pre-arranged Trade.
     *
     * @return the value as it was sent
     */
    public short crossTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Client specified identifier of the buy side.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buySideClOrdId() {
        return buySideClOrdIdView.wrap(buffer, offset + BUY_SIDE_CL_ORD_ID_OFFSET);
    }

    /**
     * Capacity of the buy side.
     *
     * @return the value, or null when the protocol declares none for {@link #buySideOrderCapacityRaw()}
     */
    public BuySideOrderCapacity buySideOrderCapacity() {
        return BuySideOrderCapacity.get(buySideOrderCapacityRaw());
    }

    /**
     * Capacity of the buy side.
     *
     * @return the value as it was sent
     */
    public short buySideOrderCapacityRaw() {
        return (short) (buffer.getByte(offset + BUY_SIDE_ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Clearing Account Type.
     *
     * @return the value, or null when the protocol declares none for {@link #buySideClearingAccountRaw()}
     */
    public BuySideClearingAccount buySideClearingAccount() {
        return BuySideClearingAccount.get(buySideClearingAccountRaw());
    }

    /**
     * Clearing Account Type.
     *
     * @return the value as it was sent
     */
    public short buySideClearingAccountRaw() {
        return (short) (buffer.getByte(offset + BUY_SIDE_CLEARING_ACCOUNT_OFFSET) & 0xFF);
    }

    /**
     * Total quantity of the BTF pre-arranged Trade.
     *
     * @return the value
     */
    public int buySideOrderQuantity() {
        return Codec.getIntLE(buffer, offset + BUY_SIDE_ORDER_QUANTITY_OFFSET);
    }

    /**
     * Identifier of the Buy Side Firm.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buySideFirmId() {
        return buySideFirmIdView.wrap(buffer, offset + BUY_SIDE_FIRM_ID_OFFSET);
    }

    /**
     * Role of the specified Firm.
     *
     * @return the value, or null when the protocol declares none for {@link #buySidePartyRoleRaw()}
     */
    public BuySidePartyRole buySidePartyRole() {
        return BuySidePartyRole.get(buySidePartyRoleRaw());
    }

    /**
     * Role of the specified Firm.
     *
     * @return the value as it was sent
     */
    public short buySidePartyRoleRaw() {
        return (short) (buffer.getByte(offset + BUY_SIDE_PARTY_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Buy side flags identifying DEA involvement, Algo and liquidity provision activity
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte buyMiFidFlags() {
        return buffer.getByte(offset + BUY_MI_FID_FLAGS_OFFSET);
    }

    /**
     * Direct electronic access involvement
     *
     * @return bit 0 of {@link #buyMiFidFlags()}
     */
    public boolean buyMiFidFlagsDeaFlag() {
        return (buyMiFidFlags() & 1L) != 0L;
    }

    /**
     * Liquidity provision activity
     *
     * @return bit 1 of {@link #buyMiFidFlags()}
     */
    public boolean buyMiFidFlagsLiquidityProvision() {
        return ((buyMiFidFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Algorithmic trading activity
     *
     * @return bit 2 of {@link #buyMiFidFlags()}
     */
    public boolean buyMiFidFlagsAlgo() {
        return ((buyMiFidFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 3 through 7 of {@link #buyMiFidFlags()}
     */
    public int buyMiFidFlagsReserved() {
        return (int) ((buyMiFidFlags() >>> 3) & 0x1FL);
    }

    /**
     * Identifier of the client. Short codes 4 - 4294967295.
     *
     * @return the value, or null when the protocol declares none for {@link #buyClientIdRaw()}
     */
    public BuyClientId buyClientId() {
        return BuyClientId.get(buyClientIdRaw());
    }

    /**
     * Identifier of the client. Short codes 4 - 4294967295.
     *
     * @return the value as it was sent
     */
    public long buyClientIdRaw() {
        return Codec.getIntLE(buffer, offset + BUY_CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the value, or null when the protocol declares none for {@link #buyInvestmentDecisionMakerRaw()}
     */
    public BuyInvestmentDecisionMaker buyInvestmentDecisionMaker() {
        return BuyInvestmentDecisionMaker.get(buyInvestmentDecisionMakerRaw());
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the value as it was sent
     */
    public long buyInvestmentDecisionMakerRaw() {
        return Codec.getIntLE(buffer, offset + BUY_INVESTMENT_DECISION_MAKER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the value, or null when the protocol declares none for {@link #buyExecutingTraderRaw()}
     */
    public BuyExecutingTrader buyExecutingTrader() {
        return BuyExecutingTrader.get(buyExecutingTraderRaw());
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the value as it was sent
     */
    public long buyExecutingTraderRaw() {
        return Codec.getIntLE(buffer, offset + BUY_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Further qualification for the buy side Client ID, Investment Decision Maker and Executing Trader identifiers
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte buyPartyRoleQualifiers() {
        return buffer.getByte(offset + BUY_PARTY_ROLE_QUALIFIERS_OFFSET);
    }

    /**
     * Qualifies the Client ID
     *
     * @return bits 0 through 1 of {@link #buyPartyRoleQualifiers()}
     */
    public int buyPartyRoleQualifiersClientIdQualifier() {
        return (int) (buyPartyRoleQualifiers() & 0x3L);
    }

    /**
     * Qualifies the Investment Decision Maker
     *
     * @return bits 2 through 3 of {@link #buyPartyRoleQualifiers()}
     */
    public int buyPartyRoleQualifiersInvestorInformationQualifier() {
        return (int) ((buyPartyRoleQualifiers() >>> 2) & 0x3L);
    }

    /**
     * Qualifies the Executing Trader
     *
     * @return bits 4 through 5 of {@link #buyPartyRoleQualifiers()}
     */
    public int buyPartyRoleQualifiersExecutingTraderQualifier() {
        return (int) ((buyPartyRoleQualifiers() >>> 4) & 0x3L);
    }

    /**
     * Reserved for future use
     *
     * @return bits 6 through 7 of {@link #buyPartyRoleQualifiers()}
     */
    public int buyPartyRoleQualifiersReserved() {
        return (int) ((buyPartyRoleQualifiers() >>> 6) & 0x3L);
    }

    /**
     * Client specified identifier of the sell side.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellSideClOrdId() {
        return sellSideClOrdIdView.wrap(buffer, offset + SELL_SIDE_CL_ORD_ID_OFFSET);
    }

    /**
     * Capacity of the sell side.
     *
     * @return the value, or null when the protocol declares none for {@link #sellSideOrderCapacityRaw()}
     */
    public SellSideOrderCapacity sellSideOrderCapacity() {
        return SellSideOrderCapacity.get(sellSideOrderCapacityRaw());
    }

    /**
     * Capacity of the sell side.
     *
     * @return the value as it was sent
     */
    public short sellSideOrderCapacityRaw() {
        return (short) (buffer.getByte(offset + SELL_SIDE_ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Clearing Account Type.
     *
     * @return the value, or null when the protocol declares none for {@link #sellSideClearingAccountRaw()}
     */
    public SellSideClearingAccount sellSideClearingAccount() {
        return SellSideClearingAccount.get(sellSideClearingAccountRaw());
    }

    /**
     * Clearing Account Type.
     *
     * @return the value as it was sent
     */
    public short sellSideClearingAccountRaw() {
        return (short) (buffer.getByte(offset + SELL_SIDE_CLEARING_ACCOUNT_OFFSET) & 0xFF);
    }

    /**
     * Total quantity of the BTF pre-arranged Trade.
     *
     * @return the value
     */
    public int sellSideOrderQuantity() {
        return Codec.getIntLE(buffer, offset + SELL_SIDE_ORDER_QUANTITY_OFFSET);
    }

    /**
     * Identifier of the Sell Side Firm.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellSideFirmId() {
        return sellSideFirmIdView.wrap(buffer, offset + SELL_SIDE_FIRM_ID_OFFSET);
    }

    /**
     * Role of the specified Firm.
     *
     * @return the value, or null when the protocol declares none for {@link #sellSidePartyRoleRaw()}
     */
    public SellSidePartyRole sellSidePartyRole() {
        return SellSidePartyRole.get(sellSidePartyRoleRaw());
    }

    /**
     * Role of the specified Firm.
     *
     * @return the value as it was sent
     */
    public short sellSidePartyRoleRaw() {
        return (short) (buffer.getByte(offset + SELL_SIDE_PARTY_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Sell side flags identifying DEA involvement, Algo and liquidity provision activity
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte sellMiFidFlags() {
        return buffer.getByte(offset + SELL_MI_FID_FLAGS_OFFSET);
    }

    /**
     * Direct electronic access involvement
     *
     * @return bit 0 of {@link #sellMiFidFlags()}
     */
    public boolean sellMiFidFlagsDeaFlag() {
        return (sellMiFidFlags() & 1L) != 0L;
    }

    /**
     * Liquidity provision activity
     *
     * @return bit 1 of {@link #sellMiFidFlags()}
     */
    public boolean sellMiFidFlagsLiquidityProvision() {
        return ((sellMiFidFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Algorithmic trading activity
     *
     * @return bit 2 of {@link #sellMiFidFlags()}
     */
    public boolean sellMiFidFlagsAlgo() {
        return ((sellMiFidFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 3 through 7 of {@link #sellMiFidFlags()}
     */
    public int sellMiFidFlagsReserved() {
        return (int) ((sellMiFidFlags() >>> 3) & 0x1FL);
    }

    /**
     * Identifier of the client. Short codes 4 - 4294967295.
     *
     * @return the value, or null when the protocol declares none for {@link #sellClientIdRaw()}
     */
    public SellClientId sellClientId() {
        return SellClientId.get(sellClientIdRaw());
    }

    /**
     * Identifier of the client. Short codes 4 - 4294967295.
     *
     * @return the value as it was sent
     */
    public long sellClientIdRaw() {
        return Codec.getIntLE(buffer, offset + SELL_CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the value, or null when the protocol declares none for {@link #sellInvestmentDecisionMakerRaw()}
     */
    public SellInvestmentDecisionMaker sellInvestmentDecisionMaker() {
        return SellInvestmentDecisionMaker.get(sellInvestmentDecisionMakerRaw());
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the value as it was sent
     */
    public long sellInvestmentDecisionMakerRaw() {
        return Codec.getIntLE(buffer, offset + SELL_INVESTMENT_DECISION_MAKER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the value, or null when the protocol declares none for {@link #sellExecutingTraderRaw()}
     */
    public SellExecutingTrader sellExecutingTrader() {
        return SellExecutingTrader.get(sellExecutingTraderRaw());
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the value as it was sent
     */
    public long sellExecutingTraderRaw() {
        return Codec.getIntLE(buffer, offset + SELL_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Further qualification for the sell side Client ID, Investment Decision Maker and Executing Trader identifiers
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte sellPartyRoleQualifiers() {
        return buffer.getByte(offset + SELL_PARTY_ROLE_QUALIFIERS_OFFSET);
    }

    /**
     * Qualifies the Client ID
     *
     * @return bits 0 through 1 of {@link #sellPartyRoleQualifiers()}
     */
    public int sellPartyRoleQualifiersClientIdQualifier() {
        return (int) (sellPartyRoleQualifiers() & 0x3L);
    }

    /**
     * Qualifies the Investment Decision Maker
     *
     * @return bits 2 through 3 of {@link #sellPartyRoleQualifiers()}
     */
    public int sellPartyRoleQualifiersInvestorInformationQualifier() {
        return (int) ((sellPartyRoleQualifiers() >>> 2) & 0x3L);
    }

    /**
     * Qualifies the Executing Trader
     *
     * @return bits 4 through 5 of {@link #sellPartyRoleQualifiers()}
     */
    public int sellPartyRoleQualifiersExecutingTraderQualifier() {
        return (int) ((sellPartyRoleQualifiers() >>> 4) & 0x3L);
    }

    /**
     * Reserved for future use
     *
     * @return bits 6 through 7 of {@link #sellPartyRoleQualifiers()}
     */
    public int sellPartyRoleQualifiersReserved() {
        return (int) ((sellPartyRoleQualifiers() >>> 6) & 0x3L);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mtfCommonSymbol() {
        return mtfCommonSymbolView.wrap(buffer, offset + MTF_COMMON_SYMBOL_OFFSET);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mtfCommonSymbolRaw() {
        return Codec.getLongBE(buffer, offset + MTF_COMMON_SYMBOL_OFFSET);
    }

    /**
     * Price of the BTF.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Type of order.
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Type of order.
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Time qualifier of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #tifRaw()}
     */
    public Tif tif() {
        return Tif.get(tifRaw());
    }

    /**
     * Time qualifier of the order.
     *
     * @return the value as it was sent
     */
    public short tifRaw() {
        return (short) (buffer.getByte(offset + TIF_OFFSET) & 0xFF);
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
        builder.append(", buySideClOrdId=").append(buySideClOrdId());
        BuySideOrderCapacity buySideOrderCapacity = buySideOrderCapacity();
        if (buySideOrderCapacity == null) {
            builder.append(", buySideOrderCapacity=").append(buySideOrderCapacityRaw());
        }
        else {
            builder.append(", buySideOrderCapacity=").append(buySideOrderCapacity.name());
        }
        BuySideClearingAccount buySideClearingAccount = buySideClearingAccount();
        if (buySideClearingAccount == null) {
            builder.append(", buySideClearingAccount=").append(buySideClearingAccountRaw());
        }
        else {
            builder.append(", buySideClearingAccount=").append(buySideClearingAccount.name());
        }
        builder.append(", buySideOrderQuantity=").append(buySideOrderQuantity());
        builder.append(", buySideFirmId=").append(buySideFirmId());
        BuySidePartyRole buySidePartyRole = buySidePartyRole();
        if (buySidePartyRole == null) {
            builder.append(", buySidePartyRole=").append(buySidePartyRoleRaw());
        }
        else {
            builder.append(", buySidePartyRole=").append(buySidePartyRole.name());
        }
        builder.append(", buyMiFidFlags=").append(buyMiFidFlags());
        BuyClientId buyClientId = buyClientId();
        if (buyClientId == null) {
            builder.append(", buyClientId=").append(buyClientIdRaw());
        }
        else {
            builder.append(", buyClientId=").append(buyClientId.name());
        }
        BuyInvestmentDecisionMaker buyInvestmentDecisionMaker = buyInvestmentDecisionMaker();
        if (buyInvestmentDecisionMaker == null) {
            builder.append(", buyInvestmentDecisionMaker=").append(buyInvestmentDecisionMakerRaw());
        }
        else {
            builder.append(", buyInvestmentDecisionMaker=").append(buyInvestmentDecisionMaker.name());
        }
        BuyExecutingTrader buyExecutingTrader = buyExecutingTrader();
        if (buyExecutingTrader == null) {
            builder.append(", buyExecutingTrader=").append(buyExecutingTraderRaw());
        }
        else {
            builder.append(", buyExecutingTrader=").append(buyExecutingTrader.name());
        }
        builder.append(", buyPartyRoleQualifiers=").append(buyPartyRoleQualifiers());
        builder.append(", sellSideClOrdId=").append(sellSideClOrdId());
        SellSideOrderCapacity sellSideOrderCapacity = sellSideOrderCapacity();
        if (sellSideOrderCapacity == null) {
            builder.append(", sellSideOrderCapacity=").append(sellSideOrderCapacityRaw());
        }
        else {
            builder.append(", sellSideOrderCapacity=").append(sellSideOrderCapacity.name());
        }
        SellSideClearingAccount sellSideClearingAccount = sellSideClearingAccount();
        if (sellSideClearingAccount == null) {
            builder.append(", sellSideClearingAccount=").append(sellSideClearingAccountRaw());
        }
        else {
            builder.append(", sellSideClearingAccount=").append(sellSideClearingAccount.name());
        }
        builder.append(", sellSideOrderQuantity=").append(sellSideOrderQuantity());
        builder.append(", sellSideFirmId=").append(sellSideFirmId());
        SellSidePartyRole sellSidePartyRole = sellSidePartyRole();
        if (sellSidePartyRole == null) {
            builder.append(", sellSidePartyRole=").append(sellSidePartyRoleRaw());
        }
        else {
            builder.append(", sellSidePartyRole=").append(sellSidePartyRole.name());
        }
        builder.append(", sellMiFidFlags=").append(sellMiFidFlags());
        SellClientId sellClientId = sellClientId();
        if (sellClientId == null) {
            builder.append(", sellClientId=").append(sellClientIdRaw());
        }
        else {
            builder.append(", sellClientId=").append(sellClientId.name());
        }
        SellInvestmentDecisionMaker sellInvestmentDecisionMaker = sellInvestmentDecisionMaker();
        if (sellInvestmentDecisionMaker == null) {
            builder.append(", sellInvestmentDecisionMaker=").append(sellInvestmentDecisionMakerRaw());
        }
        else {
            builder.append(", sellInvestmentDecisionMaker=").append(sellInvestmentDecisionMaker.name());
        }
        SellExecutingTrader sellExecutingTrader = sellExecutingTrader();
        if (sellExecutingTrader == null) {
            builder.append(", sellExecutingTrader=").append(sellExecutingTraderRaw());
        }
        else {
            builder.append(", sellExecutingTrader=").append(sellExecutingTrader.name());
        }
        builder.append(", sellPartyRoleQualifiers=").append(sellPartyRoleQualifiers());
        builder.append(", mtfCommonSymbol=").append(mtfCommonSymbol());
        builder.append(", price=").append(price());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        Tif tif = tif();
        if (tif == null) {
            builder.append(", tif=").append(tifRaw());
        }
        else {
            builder.append(", tif=").append(tif.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
